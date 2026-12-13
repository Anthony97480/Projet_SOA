# Projets Maven
MODULES := config discovery inventory order

.PHONY: build clean package

# Compile et package tous les projets
build:
	@for module in $(MODULES); do \
		echo "===================================="; \
		echo " Building $$module"; \
		echo "===================================="; \
		cd $$module && mvn clean package -DskipTests && cd .. || exit 1; \
	done

# test tous les projets
test:
	@for module in $(MODULES); do \
		echo "===================================="; \
		echo " Building $$module"; \
		echo "===================================="; \
		cd $$module && mvn test && cd .. || exit 1; \
	done

start:
	docker compose up --build -d

stop:
	docker compose down