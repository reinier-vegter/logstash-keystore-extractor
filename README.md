# Background

Logstash-keystores are a pkcs#12 keystore with some quirks (custom crypto footer, pkcs#7 secret entries.).
Also the distributed logstash-keystore package does not contain functionality to extract secrets from an existing keystore.
This makes it harder to merge/migrate secrets.

Hence this small tool.

# Prerequisites
- docker
- curl / tar

# Build

Get distributed logstash-core jar:

```bash
curl -sL https://artifacts.elastic.co/downloads/logstash/logstash-8.16.0-linux-x86_64.tar.gz | \
  tar -xzf - -C lib/ --strip-components=4 \
  logstash-8.16.0/logstash-core/lib/jars/logstash-core.jar
```

Build:
```bash
mkdir -p ~/.m2; docker run --user=$UID -it --rm \                                                                         
  -v ~/.m2:/me/.m2 -v "$(pwd)":/app \
  -w /app -e MAVEN_CONFIG=/me/.m2 maven:3-eclipse-temurin-21 \
  mvn install:install-file -Duser.home=/me -Dfile=lib/logstash-core.jar -DgroupId=org.logstash -DartifactId=logstash-core -Dversion=8.16.0 -Dpackaging=jar \
  clean package
```

# Run

```bash
java -jar target/logstash-keystore-extractor-1.0.0.jar [keystore-path] [keystore-password (optional)]
````

# AI usage

Just for the maven boiler plating..
