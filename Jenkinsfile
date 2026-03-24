pipeline {
    agent any

    parameters {
        choice(name: 'TEST_GROUP', choices: ['smoke', 'regression', 'all'], description: 'Test group to run')
    }

    environment {
        SELENIUM_HUB_URL = 'http://selenium:4444/wd/hub'
        COMPOSE_PROJECT_NAME = 'seleniumai'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Docker Cleanup') {
            steps {
                sh 'docker-compose down -v || true'
            }
        }

        stage('Start Selenium') {
            steps {
                sh 'docker-compose up -d selenium'
                sh 'sleep 10'
                sh 'docker-compose ps'
            }
        }

        stage('Run Tests [' + params.TEST_GROUP + ']') {
            steps {
                sh """
                    export TEST_GROUP=${params.TEST_GROUP}
                    docker-compose run --rm tests mvn clean test -Dgroups=${params.TEST_GROUP}
                """
            }
        }
    }

    post {
        always {
            sh 'docker-compose down -v'
            junit 'target/surefire-reports/*.xml'
            archiveArtifacts artifacts: 'target/*.log,target/screenshots/**', allowEmptyArchive: true
        }
    }
}