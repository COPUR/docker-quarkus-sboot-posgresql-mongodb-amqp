local-run-skip-test:
	 gradle clean bootRun -x test  --scan

local-run-scan:
	gradle bootRun -x test  --scan

start:
	docker-compose up

stop:
	docker-compose down

test:
	gradle clean test

sonar:
	gradle clean test verify sonar:sonar

report:
	gradle clean package