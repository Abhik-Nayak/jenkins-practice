pipeline {
    agent any
    tools { nodejs 'node20' }
    triggers { pollSCM('H/2 * * * *') }   // checks GitHub every 2 min

    stages {
        stage('Install') { steps { sh 'npm install' } }
        stage('Test')    { steps { sh 'npm test' } }
        stage('Deploy')  { steps { sh 'npm start' } }
    }
}
