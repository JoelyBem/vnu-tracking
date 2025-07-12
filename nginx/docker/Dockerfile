FROM nginx:1.21-alpine AS base

COPY nginx.conf /etc/nginx

FROM base AS dev

COPY ./conf.d/default.dev.conf /etc/nginx/conf.d/default.conf