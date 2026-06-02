How to Run

Using IntelliJ IDEA

Make sure your input/sample_instance.json exists.

Create a Run Configuration:
 Main class: com.scoreme.scheduler.Main

Program arguments:
input/sample_instance.json output/result.json

Working directory: project root (where pom.xml is)

Run the configuration. The output will be written to output/result.json.

Using Terminal / Command Line


mvn clean compile

mvn exec:java -Dexec.mainClass="com.scoreme.scheduler.Main" -Dexec.args="input/sample_instance.json output/result.json"