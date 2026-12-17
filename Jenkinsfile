pipeline {
    agent any

    environment {
        SPRING_DATASOURCE_URL = 'jdbc:mysql://bookmanagement-mysql:3306/bookmanagement'
        SPRING_DATASOURCE_USERNAME = 'root'
        SPRING_DATASOURCE_PASSWORD = 'root'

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
                sh 'echo "DB_HOST=$DB_HOST"'
                sh 'echo "DB_PORT=$DB_PORT"'
                sh 'echo "DB_NAME=$DB_NAME"'

                sh 'chmod +x mvnw'
                sh './mvnw -B clean verify'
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
                   docker rm -f bookmanagement-app || true

                   docker run -d \
                       --name bookmanagement-app \
                       --network bookmanagement-network \
                       --restart unless-stopped \
                       -p 8082:8082 \
                       -e DB_HOST="$DB_HOST" \
                       -e DB_PORT="$DB_PORT" \
                       -e DB_NAME="$DB_NAME" \
                       -e DB_USERNAME="$DB_USERNAME" \
                       -e DB_PASSWORD="$DB_PASSWORD" \
                       bookmanagement:latest
               '''
           }
       }
    }
}

/*
#Riya123_ and pass Riya@123  */
