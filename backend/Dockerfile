# syntax=docker/dockerfile:1.7

########## BUILD STAGE ##########
FROM eclipse-temurin:17-jdk AS build
WORKDIR /workspace

# Copy wrapper and build metadata first to leverage Docker layer cache
COPY gradlew gradlew.bat ./ 
COPY gradle/ ./gradle/
COPY settings.gradle build.gradle ./
# If you have gradle.properties, include it too:
# COPY gradle.properties ./

# Make wrapper executable
RUN chmod +x ./gradlew

# (Optional but helpful) warm dependency caches
# RUN ./gradlew --no-daemon --stacktrace help

# Copy sources last (so edits don’t bust dependency cache)
COPY src ./src

# Format, then build
RUN ./gradlew --no-daemon --stacktrace spotlessApply
RUN ./gradlew --no-daemon --stacktrace build -x test

########## RUNTIME STAGE ##########
FROM eclipse-temurin:17-jre
WORKDIR /app
# If your build produces a single boot jar named app.jar; adjust if different
COPY --from=build /workspace/build/libs/*.jar /app/app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
