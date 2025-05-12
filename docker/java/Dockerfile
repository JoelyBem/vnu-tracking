FROM maven:3.9.9-amazoncorretto-21-alpine AS base

ARG DOCKER_GID=1000
ARG DOCKER_UID=1000

RUN addgroup -g ${DOCKER_GID} -S app-user && adduser --uid ${DOCKER_UID} --ingroup app-user -S -g app-user app-user \
    && mkdir -p /home/app-user/tmp && chown -R app-user:app-user /home/app-user

USER app-user

ENV MAVEN_CONFIG=/home/app-user/.m2

WORKDIR /app

FROM base AS cli

FROM base AS web

ENTRYPOINT ["mvn", "spring-boot:run"]
