init: docker-down docker-pull docker-build docker-up init-project

init-project: mvn-install migrations yarn-install

docker-down:
	docker compose down

docker-pull:
	docker compose pull --include-deps

docker-build:
	docker compose build

docker-up:
	docker compose up -d

mvn-install:
	docker compose run --rm cli mvn dependency:resolve

migrations:
	docker compose run --rm cli mvn flyway:migrate

add-administrator:
	docker compose run --rm -it cli mvn spring-boot:run -Dspring-boot.run.arguments="add-administrator"

yarn-install:
	docker compose run --rm yarn install

mvn-compile:
	docker compose run --rm -it cli mvn compile

mvn-test:
	docker compose run --rm -it cli mvn test