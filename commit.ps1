git add tugas_20240140046/.mvn tugas_20240140046/mvnw tugas_20240140046/mvnw.cmd tugas_20240140046/HELP.md tugas_20240140046/.gitignore tugas_20240140046/.gitattributes
git commit -m "build: setup maven wrapper and git ignore"

git add tugas_20240140046/pom.xml
git commit -m "build: define project dependencies"

git add "tugas_20240140046/src/main/resources/application.properties" "tugas_20240140046/.env"
git commit -m "config: configure database connection"

git add "tugas_20240140046/src/main/java/com/example/tugas_20240140046/Tugas20240140046Application.java"
git commit -m "feat: initialize spring boot application"

git add "tugas_20240140046/src/main/java/com/example/tugas_20240140046/entity/Ktp.java"
git commit -m "feat: build ktp entity mapping"

git add "tugas_20240140046/src/main/java/com/example/tugas_20240140046/repository/KtpRepository.java"
git commit -m "feat: create jpa repository layer"

git add "tugas_20240140046/src/main/java/com/example/tugas_20240140046/service/"
git commit -m "feat: design service interface and implementation"

git add "tugas_20240140046/src/main/java/com/example/tugas_20240140046/controller/"
git commit -m "feat: develop rest api endpoints"

git add "tugas_20240140046/src/main/resources/static/index.html"
git commit -m "feat: attach ajax frontend interface"

git branch -M main
git remote add origin https://github.com/Kysohee18/Tugas_CRUD_20240140046.git
