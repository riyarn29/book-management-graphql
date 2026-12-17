
pipeline {
    agent any

    environment {
        DB_HOST = 'bookmanagement-mysql'
        DB_PORT = '3306'
        DB_NAME = 'bookmanagement'
        DB_USERNAME = 'root'
        DB_PASSWORD = 'root'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code'
            }
        }

        stage('Build & Test') {
            steps {
                sh 'chmod +x mvnw'

                sh '''
                    ./mvnw -B clean verify \
                    -Dspring.datasource.url=jdbc:mysql://bookmanagement-mysql:3306/bookmanagement \
                    -Dspring.datasource.username=root \
                    -Dspring.datasource.password=root
                '''
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t bookmanagement:latest .'
            }
        }


stage('Deploy') {
    steps {
        sh '''
            echo "Checking MySQL..."

            docker exec bookmanagement-mysql mysqladmin ping -h 127.0.0.1 -uroot -proot --silent

            docker rm -f bookmanagement-app || true

            docker run -d \
                --name bookmanagement-app \
                --network bookmanagement-network \
                --restart unless-stopped \
                -p 8082:8082 \
                -e SPRING_DATASOURCE_URL=jdbc:mysql://bookmanagement-mysql:3306/bookmanagement \
                -e SPRING_DATASOURCE_USERNAME=root \
                -e SPRING_DATASOURCE_PASSWORD=root \
                bookmanagement:latest
        '''
    }
}

    }
}

/*
#Riya123_ and pass Riya@123  */
