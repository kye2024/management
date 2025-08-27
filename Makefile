
BACKEND_DIR=backend
ADMIN_DIR=admin-dashboard
MOBILE_DIR=mobile-app

.PHONY: up down logs build-backend image-backend start-backend test-backend test-admin test-mobile dev-admin lint-admin lint-mobile format-admin format-mobile docker-prune clean

up: ; docker-compose up --build -d
down: ; docker-compose down
logs: ; docker logs -f gym-backend
build-backend: ; cd $(BACKEND_DIR) && ./gradlew build -x test || docker run --rm -v "$$PWD/$(BACKEND_DIR)":/ws -w /ws gradle:8.7-jdk17 gradle build -x test
image-backend: ; docker build -t gym-backend:local $(BACKEND_DIR)
start-backend: ; cd $(BACKEND_DIR) && ./gradlew bootRun || docker run --rm -p 8080:8080 -v "$$PWD/$(BACKEND_DIR)":/ws -w /ws gradle:8.7-jdk17 gradle bootRun
test-backend: ; cd $(BACKEND_DIR) && ./gradlew test || docker run --rm -v "$$PWD/$(BACKEND_DIR)":/ws -w /ws gradle:8.7-jdk17 gradle test
test-admin: ; cd $(ADMIN_DIR) && yarn test --ci --watchAll=false
test-mobile: ; cd $(MOBILE_DIR) && yarn test --ci --watchAll=false
dev-admin: ; cd $(ADMIN_DIR) && yarn dev
lint-admin: ; cd $(ADMIN_DIR) && yarn lint
lint-mobile: ; cd $(MOBILE_DIR) && yarn lint
format-admin: ; cd $(ADMIN_DIR) && yarn format:fix
format-mobile: ; cd $(MOBILE_DIR) && yarn format:fix
docker-prune: ; docker builder prune -f
clean:
	cd $(BACKEND_DIR) && ./gradlew clean || true
	cd $(ADMIN_DIR) && rm -rf node_modules || true
	cd $(MOBILE_DIR) && rm -rf node_modules || true
