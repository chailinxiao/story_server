def remoteConfig = [:]
remoteConfig.name = "my-server"
remoteConfig.host = "${REMOTE_HOST}"
remoteConfig.user = "${REMOTE_USER}"
remoteConfig.allowAnyHosts = true

node {
  withCredentials([
      sshUserPrivateKey(credentialsId: "${REMOTE_CRED}",
      keyFileVariable: 'privateKeyFilePath')]
  ) {

    remoteConfig.identityFile = privateKeyFilePath

    stage("检出") {
      checkout([$class: 'GitSCM',
      branches: [[name: GIT_BUILD_REF]],
      userRemoteConfigs: [[
        url: GIT_REPO_URL,
        credentialsId: CREDENTIALS_ID
      ]]])
    }

    stage("打包") {
      sh 'mvn clean package -Dmaven.test.skip=true -Pprod'
    }

    stage("部署") {
      sshPut(remote: remoteConfig, from: 'target/story.prod.jar', into: '/web/java/')
      sshCommand(remote: remoteConfig, command: "ps -aux | grep story.prod | grep -v grep | awk '{print \$2}' | xargs kill -9", failOnError: false)
      sshCommand(remote: remoteConfig, command: 'nohup java -jar /web/java/story.prod.jar -Xms512m -Xmx512m > /web/java/story.prod.log 2>&1 &')
    }

  }
}