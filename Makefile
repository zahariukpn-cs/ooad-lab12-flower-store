# make help   -- list the commands
# Local targets need only Java 21+ (Maven comes with ./mvnw); docker-* targets need only Docker.
.DEFAULT_GOAL := help
.PHONY: help test build run docker-test docker-run clean

help:  ## show this help
	@grep -E '^[a-z-]+:.*## ' $(MAKEFILE_LIST) | awk -F':.*## ' '{printf "  make %-12s %s\n", $$1, $$2}'

test:  ## run the tests locally (./mvnw verify)
	./mvnw -B verify

build:  ## build the jar locally without running the tests
	./mvnw -B -q -DskipTests package

run: build  ## run the demo locally
	java -jar target/flower-store-1.0.0.jar

docker-test:  ## run the tests in Docker (no Java needed)
	docker compose run --rm test

docker-run:  ## build the image (tests included) and run the demo in Docker
	docker compose up --build app

clean:  ## remove build output and stop containers
	./mvnw -B -q clean || true
	docker compose down -v --remove-orphans
