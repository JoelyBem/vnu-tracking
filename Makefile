up:
	docker compose up -d

mvn-install:
	docker compose run --rm cli mvn dependency:resolve

migrations:
	docker compose run --rm cli mvn flyway:migrate

add-administrator:
	docker compose run --rm -it cli mvn spring-boot:run -Dspring-boot.run.arguments="add-administrator"