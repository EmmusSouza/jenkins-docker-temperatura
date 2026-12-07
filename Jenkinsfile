pipeline {
    agent any

    parameters {
        booleanParam(name: 'INJETAR_ERRO', defaultValue: false,
                     description: 'Cenario 2: quebra a compilacao de proposito')
    }

    environment {
        INJETAR_ERRO = "${params.INJETAR_ERRO}"
    }

    stages {
        stage('Checkout') {
            steps { checkout scm }
        }

        stage('Build (container 1)') {
            steps {
                script {
                    def cmd = 'docker compose -f docker/docker-compose.build.yml up --abort-on-container-exit --exit-code-from build'
                    isUnix() ? sh(cmd) : bat(cmd)
                }
            }
            post {
                always {
                    script {
                        def cmd = 'docker compose -f docker/docker-compose.build.yml down'
                        isUnix() ? sh(cmd) : bat(cmd)
                    }
                }
            }
        }

        stage('Test (container 2)') {
            steps {
                script {
                    def cmd = 'docker compose -f docker/docker-compose.test.yml up --abort-on-container-exit --exit-code-from test'
                    isUnix() ? sh(cmd) : bat(cmd)
                }
            }
            post {
                always {
                    junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
                    script {
                        def cmd = 'docker compose -f docker/docker-compose.test.yml down'
                        isUnix() ? sh(cmd) : bat(cmd)
                    }
                }
            }
        }
    }
}
