@Library('jenkins-shared-lib') 

pipeline {
    agent any
    stages {
        stage ("Test") {
            steps {
                echo "Hello from pipeline"
                script {
                    helloWorld()
                }
            }
        }
    }
}