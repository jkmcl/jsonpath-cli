# Overview

A simple command-line tool that evaluates JSONPath using `com.jayway.jsonpath:json-path`.

It can be used as a replacement of `jq` in some cases.

# Usage

```
java -jar jsonpath-cli.jar -p <JSONPath>

java -jar jsonpath-cli.jar -p <JSONPath> -s <JSON string>

java -jar jsonpath-cli.jar -p <JSONPath> -f <JSON file>

```

Arguments `-s` and `-f` are mutually exclusive. JSON is expected from standard input if neither is provided.

Other options:

```
--pretty  Pretty-print output
```

Examples:

```
echo '{"name":"value"}' | java -jar jsonpath-cli.jar -p '$.name'

java -jar jsonpath-cli.jar -p '$.name' -s '{"name":"value"}'

java -jar jsonpath-cli.jar -p '$.name' -f example.json

```

# Logging

This tools uses the SLF4J [SimpleLogger](https://www.slf4j.org/api/org/slf4j/simple/SimpleLogger.html) for logging but `src/main/resources/simplelogger.properties` disables it by default. 

To enable logging at run-time, launch the tool using Spring boot's PropertiesLauncher and specify the directory containing an alternative `simplelogger.properties` file. For example:

```shell
echo '{"name":"value"}' | java -Dloader.main=jkml.CommandProcessor -Dloader.path=./src/test/resources -cp ./target/jsonpath-cli-0.0.1-SNAPSHOT.jar org.springframework.boot.loader.launch.PropertiesLauncher -p '$.name'
```
