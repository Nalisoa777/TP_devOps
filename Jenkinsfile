pipeline {
    agent any

    tools {
        maven 'Maven3'
    }

    stages {

        stage('Checkout') {
            steps {
                git credentialsId: 'git_credentials',
                    url: 'https://github.com/VOTRE_COMPTE/calculatrice.git'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean package'
            }
        }

        stage('Tests') {
            steps {
                sh 'mvn test'
            }
        }

        stage('Build Docker') {
            steps {
                sh 'docker build -t mamisoa777/calculatrice:1.0 .'
            }
        }

        stage('Push DockerHub') {
            steps {
                withCredentials([string(credentialsId: 'dockerhubpass',
                variable: 'dockerHubPass')]) {

                    sh 'docker login -u mamisoa777 -p $dockerHubPass'
                    sh 'docker push mamisoa777/calculatrice:1.0'
                }
            }
        }
    }

    post {
        failure {
            emailext(
                subject: 'Build échoué',
                body: 'Le pipeline a échoué.',
                to: 'nalimamisoa@gmail.com'
            )
        }
    }
}