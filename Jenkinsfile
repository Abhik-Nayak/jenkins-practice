pipeline {
    agent any
    stages {
        stage('Checkout Info') {
            steps {
                sh 'ls -la'
                sh 'git log -1 --oneline'
            }
        }
        stage('Run App') {
            steps {
                sh 'chmod +x app.sh && ./app.sh'
            }
        }
        stage('Archive') {
            steps {
                sh './app.sh > output.txt'
                archiveArtifacts artifacts: 'output.txt'
            }
        }
    }
    post {
        always  { echo "Build ${env.BUILD_NUMBER} finished" }
        success { echo 'SUCCESS' }
        failure { echo 'FAILED' }
    }
}