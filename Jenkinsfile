pipeline {
  agent any
  stages {
    stage('检出') {
      steps {
        checkout([$class: 'GitSCM',
        branches: [[name: GIT_BUILD_REF]],
        userRemoteConfigs: [[
          url: GIT_REPO_URL,
          credentialsId: CREDENTIALS_ID
        ]]])
      }
    }

    stage('编译') {
      steps {
        sh 'mvn clean package'
      }
    }

    stage('部署') {
      steps {
        withCredentials([sshUserPrivateKey(
          credentialsId: "${REMOTE_CRED}",
          keyFileVariable: "privateKeyFilePath"
        )]) {
          // SSH 登录用户名
          remoteConfig.user = "${REMOTE_USER_NAME}"
          // SSH 私钥文件地址
          remoteConfig.identityFile = privateKeyFilePath

          sshCommand(remote: remoteConfig, command: 'for i in {1..5}; do echo -n \"Loop \$i \"; date ; sleep 1; done')

//           stage("通过 SSH 执行命令") {
//             // 本地创建一个 test.sh 脚本，用来发送到远端执行
//             writeFile(file: 'test.sh', text: 'ls')
//             sshCommand(remote: remoteConfig, command: 'for i in {1..5}; do echo -n \"Loop \$i \"; date ; sleep 1; done')
//             sshScript(remote: remoteConfig, script: 'test.sh')
//             sshPut(remote: remoteConfig, from: 'test.sh', into: '.')
//             sshGet(remote: remoteConfig, from: 'test.sh', into: 'test_new.sh', override: true)
//             sshRemove(remote: remoteConfig, path: 'test.sh')
//           }
        }
      }
    }
}