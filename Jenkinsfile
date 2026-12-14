
pipeline {

    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    options {
        timestamps()
        skipDefaultCheckout(true)
    }

    stages {

        stage('Git Checkout') {
            steps {
                echo 'Downloading project from GitHub'
                checkout scm
            }
        }

        stage('Clean Project') {
            steps {
                echo 'Cleaning previous build files'
                bat 'mvn clean'
            }
        }

        stage('Compile Project') {
            steps {
                echo 'Compiling Java code'
                bat 'mvn compile test-compile'
            }
        }

        stage('Execute TestNG Tests') {
            steps {
                echo 'Running Selenium Automation Tests'

                bat '''
                    mvn test -Dsurefire.suiteXmlFiles=src/test/resources/testng.xml
                '''
            }
        }

        stage('Test Results') {
            steps {
                echo 'Test execution completed'
            }
        }
    }

    post {

        always {
            echo 'Publishing TestNG Results'

            junit allowEmptyResults: true,
                  testResults: 'target/surefire-reports/*.xml'

            echo 'Archiving Extent Reports, Logs and Screenshots'

            archiveArtifacts artifacts: '''
                src/test/resources/ExtentReport/**,
                logs/**,
                screenshots/**,
                test-output/**,
                target/surefire-reports/**
            ''',
            allowEmptyArchive: true
        }

        success {
            echo 'BUILD SUCCESSFUL!'
        }

        failure {
            echo 'BUILD FAILED! Please check console output.'
        }

        cleanup {
            echo 'Jenkins Pipeline Completed'
        }
    }
}
