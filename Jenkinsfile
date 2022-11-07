pipeline {
  agent any
  stages {
    stage('Git Clone') {
      steps {
        checkout([
          $class: 'GitSCM',
          branches: [[name: env.GIT_BUILD_REF]],
          userRemoteConfigs: [[
            url: env.GIT_REPO_URL,
            credentialsId: env.CREDENTIALS_ID
          ]]])
        }
      }
    }

    stage('Maven Package') {
      steps {
        sh "mvn clean package -U -DskipTests"
      }
    }

    stage('Deploy') {
      steps {
        withCredentials([sshUserPrivateKey(
          credentialsId: "${REMOTE_CRED}",
          keyFileVariable: "privateKeyFilePath"
        )]) {

        }
      }
    }
  }
}