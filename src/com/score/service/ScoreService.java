package com.score.service;

import com.score.dao.ScoreDao;
import com.score.entity.Score;
import com.score.exception.BusinessException;


import java.math.BigDecimal;
import java.util.List;

/**
 * 成绩业务层：承担全部业务规则校验
 */
public class ScoreService {

    private final ScoreDao dao = new ScoreDao();

    public List<Score> list(String keyword) {
        return dao.findAll(keyword);
    }

    public void add(Score score) throws BusinessException {
        if (isBlank(score.getSno()) || isBlank(score.getStudentName()) || isBlank(score.getCourseName())) {
            throw new BusinessException("学号、姓名、课程名称不能为空！");
        }
        checkScore(score.getScore());
        if (dao.exists(score.getSno(), score.getCourseName())) {
            throw new BusinessException("该学生该课程已存在成绩记录，不能重复录入！");
        }
        if (!dao.add(score)) {
            throw new BusinessException("保存失败，请检查数据库连接！");
        }
    }

    public void update(Score score, String operator) throws BusinessException {
        checkScore(score.getScore());
        if (isBlank(operator)) {
            throw new BusinessException("修改人不能为空，拒绝越权修改！");
        }
        if (!dao.update(score, operator)) {
            throw new BusinessException("修改失败，记录可能已被他人删除！");
        }
    }

    private void checkScore(Double score) throws BusinessException {
        if (score == null || score < 0 || score > 100) {
            throw new BusinessException("成绩必须在 0~100 之间！");
        }
        if (BigDecimal.valueOf(score).scale() > 1) {
            throw new BusinessException("成绩最多保留一位小数！");
        }
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
