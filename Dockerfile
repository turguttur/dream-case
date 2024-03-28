FROM maven:3.8.8-eclipse-temurin-17 AS Builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package


FROM eclipse-temurin:17
WORKDIR /app
# Copy the Maven executable from the builder stage to the final image
COPY --from=Builder /usr/share/maven /usr/share/maven

# Set the environment variable for Maven home
ENV MAVEN_HOME /usr/share/maven

# Add Maven binaries to the system PATH
ENV PATH "${MAVEN_HOME}/bin:${PATH}"
COPY --from=Builder /app/target/*.jar /app/application.jar
CMD ["java", "-jar", "application.jar"]

