// Atelier 5 - Integration SonarQube dans un pipeline Jenkins
// Prerequis Jenkins :
//   - Tools > Maven : une installation nommee "M3"
//   - Configurer le systeme > SonarQube servers : un serveur nomme "SonarQube"
//     (URL http://192.168.33.10:9000 + credential "sonar-token" de type Secret text)
//   - Dans SonarQube : webhook vers http://192.168.33.10:8080/sonarqube-webhook/
pipeline {
    agent any

    tools {
        maven 'M3'
    }

    environment {
        REPO_URL = 'https://github.com/Taki-mejri/PROJET-DEVOPS.git'
    }

    options {
        timestamps()
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    stages {
        stage('GIT') {
            steps {
                git branch: 'main', url: "${REPO_URL}"
            }
        }

        stage('Build') {
            steps {
                dir('backend') {
                    sh 'mvn -B clean compile'
                }
            }
        }

        stage('Tests') {
            steps {
                dir('backend') {
                    sh 'mvn -B test'
                }
            }
            post {
                always {
                    junit allowEmptyResults: true, testResults: 'backend/target/surefire-reports/*.xml'
                }
            }
        }

        stage('SonarQube') {
            steps {
                dir('backend') {
                    // URL + token injectes par Jenkins : aucun secret dans le pom ni dans GitHub
                    withSonarQubeEnv('SonarQube') {
                        sh 'mvn -B sonar:sonar'
                    }
                }
            }
        }

        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Package') {
            steps {
                dir('backend') {
                    sh 'mvn -B package -DskipTests'
                }
            }
            post {
                success {
                    archiveArtifacts artifacts: 'backend/target/*.jar', fingerprint: true
                }
            }
        }
    }

    post {
        success { echo 'Pipeline OK : Quality Gate passe, livrable genere.' }
        failure { echo 'Pipeline en echec : voir le stage en rouge.' }
    }
}
