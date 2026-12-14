pipeline {
    agent any  

    tools {
    jdk 'JDK-21'
    maven 'maven-3.10.3'
}

    environment {
        COMPOSE_PATH = "${WORKSPACE}/docker" // 🔁 Adjust if compose file is elsewhere
        SELENIUM_GRID = "true"
    }

    stages {
        stage('Start Selenium Grid via Docker Compose') {
            steps {
                script {
                    echo "Starting Selenium Grid with Docker Compose..."
                    bat "docker compose -f ${COMPOSE_PATH}\\docker-compose.yml up -d"
                    echo "Waiting for Selenium Grid to be ready..."
                    sleep 30 // Add a wait if needed
                }
            }
        }

        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/tush301995/Selenium-Test-Framework.git'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean install -DseleniumGrid=true'
            }
        }

        stage('Test') {
            steps {
                bat "mvn clean test -DseleniumGrid=true"
            }
        }

        stage('Stop Selenium Grid') {
            steps {
                script {
                    echo "Stopping Selenium Grid..."
                    bat "docker compose -f ${COMPOSE_PATH}\\docker-compose.yml down"
                }
            }
        }

        stage('Reports') {
            steps {
                publishHTML(target: [
                    reportDir: 'src/test/resources/ExtentReport',  
                    reportFiles: 'ExtentReport.html',  
                    reportName: 'Extent Report'
                ])
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: '**/src/test/resources/ExtentReport/*.html', fingerprint: true
            junit 'target/surefire-reports/*.xml'
        }

      
    }
}