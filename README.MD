1. Clone the Repo
2. install jboss-eap-8.0 in /
3. import projects in workspace
4. navigate to /config 
5. rename the pom.txt to pom .xml and  run command the command below to pull the configartion jars
mvn dependency:copy-dependencies -DoutputDirectory=lib
5.rename it back to pom.txt