pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code...'
            }
        }

        stage('Compile') {
            steps {
                echo 'Compiling Calculator.java...'
                bat 'javac Calculator.java'
            }
        }

        stage('Run') {
            steps {
                echo 'Running Calculator Application...'
                bat '''
                (
                echo 1
                echo 10
                echo 20
                echo 5
                ) | java Calculator
                '''
            }
        }
    }

    post {
        success {
            echo 'Build Successful!'
        }

        failure {
            echo 'Build Failed!'
        }

        always {
            echo 'Pipeline Finished.'
        }
    }
}