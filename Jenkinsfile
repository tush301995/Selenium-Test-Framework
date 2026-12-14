
pipeline {
    agent any

    tools {
        
        maven 'maven-3.10.3'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code from GitHub'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Building Maven project'
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Executing Selenium TestNG tests'
                bat 'mvn test'
            }
        }

    }

    post {
        always {
            echo 'Publishing test results'

            junit(
                testResults: '**/target/surefire-reports/*.xml',
                allowEmptyResults: true
            )

            archiveArtifacts(
                artifacts: 'src/test/resources/ExtentReport/ExtentReport.html',
                allowEmptyArchive: true
            )
        }

        success {
            echo 'OrangeHRM automation execution successful!'
        }

        failure {
            echo 'OrangeHRM automation execution failed!'
        }
    }
}
