# 多阶段构建：先在 maven 镜像里打 WAR，再放进 tomcat9 镜像
FROM maven:3.8-eclipse-temurin-11 AS build
WORKDIR /build
COPY pom.xml .
COPY src ./src
COPY WebContent ./WebContent
RUN mvn -q clean package -DskipTests

FROM tomcat:9.0-jdk11-temurin
RUN rm -rf /usr/local/tomcat/webapps/ROOT
COPY --from=build /build/target/score-system.war /usr/local/tomcat/webapps/score-system.war
ENV CATALINA_OPTS="-Ddb.url=jdbc:mysql://db:3306/score_system?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai"
EXPOSE 8080
