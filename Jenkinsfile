pipeline {

    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking source code...'
            }
        }

        stage('Compile') {
            steps {
                bat 'javac -cp ".;lib\\mysql-connector-j-9.7.0.jar" *.java'
            }
        }

        stage('Run') {
            steps {
                bat '''
(
echo 1
echo 10
echo 20
echo 5
) | java -cp ".;lib\\mysql-connector-j-9.7.0.jar" Calculator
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
