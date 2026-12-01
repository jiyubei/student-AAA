#!/usr/bin/env bash
# 部署后轮询健康检查页，数据库就绪且应用可用时退出码为 0
set -e
URL=${1:-http://localhost:8080/score-system/health.jsp}
for i in $(seq 1 30); do
  body=$(curl -fs "$URL" || true)
  echo "[$i] $body"
  if echo "$body" | grep -q "db=UP"; then
    echo "OK: 应用与数据库均可用"
    exit 0
  fi
  sleep 5
done
echo "FAIL: 30 次轮询仍未就绪"
exit 1
