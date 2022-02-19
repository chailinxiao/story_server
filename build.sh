#打包
mvn clean package -P prod -Dmaven.test.skip=true

#移动到运行目录下
mv target/story.prod.jar ../story_run/

#启动
nohup java -jar ../story_run/story.prod.jar &
