# Use an official Java 8 Development Kit (JDK) as a parent image
FROM openjdk:8-jdk-alpine

# Set Derby version and environment variables
ENV DERBY_VERSION=10.14.2.0
ENV DERBY_HOME=/derby
ENV DERBY_LIB=${DERBY_HOME}/lib
ENV PATH=${DERBY_HOME}/bin:$PATH
ENV CLASSPATH=${DERBY_LIB}/derby.jar:${DERBY_LIB}/derbynet.jar:${DERBY_LIB}/derbytools.jar:${DERBY_LIB}/derbyoptionaltools.jar:${DERBY_LIB}/derbyclient.jar

# Set environment variable for Tomcat
ENV CATALINA_HOME=/usr/local/tomcat

# Install necessary packages and download Derby
RUN apk add --no-cache wget netcat-openbsd && \
    wget https://archive.apache.org/dist/db/derby/db-derby-${DERBY_VERSION}/db-derby-${DERBY_VERSION}-bin.tar.gz && \
    tar xzf db-derby-${DERBY_VERSION}-bin.tar.gz && \
    mv db-derby-${DERBY_VERSION}-bin /derby && \
    rm -Rf /*.tar.gz ${DERBY_HOME}/demo ${DERBY_HOME}/javadoc ${DERBY_HOME}/docs ${DERBY_HOME}/test ${DERBY_HOME}/*.html ${DERBY_HOME}/KEYS && \
    rm -rf /var/lib/apt/lists/*

# Download and install Tomcat
RUN wget https://archive.apache.org/dist/tomcat/tomcat-9/v9.0.58/bin/apache-tomcat-9.0.58.tar.gz && \
    tar xzf apache-tomcat-9.0.58.tar.gz && \
    mv apache-tomcat-9.0.58 /usr/local/tomcat && \
    rm apache-tomcat-9.0.58.tar.gz

# Set the working directory
WORKDIR /app

# Copy the pom.xml and source code
COPY pom.xml /app/
COPY src /app/src

# Run Maven build
RUN apk add --no-cache maven && \
    mvn clean package && \
    apk del maven && \
    rm -rf /var/cache/apk/*

# Copy the WAR file to Tomcat's webapps directory
RUN mv /app/target/software-store.war ${CATALINA_HOME}/webapps/

# Copy the initial SQL script
COPY init.sql /app/init.sql

# Copy the startup script and make it executable
COPY startup.sh /app/startup.sh
RUN chmod +x /app/startup.sh

# Expose Tomcat and Derby ports
EXPOSE 8080 1527

# Healthcheck for Derby
HEALTHCHECK CMD nc -z localhost 1527 || exit 1

# Start the startup script
CMD ["/app/startup.sh"]
