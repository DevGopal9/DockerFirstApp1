
FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY src/com/example/demo/MyServer.java ./src/com/example/demo/MyServer.java

RUN mkdir -p out && javac --add-modules jdk.httpserver -d out src/com/example/demo/MyServer.java

EXPOSE 8080

CMD ["java", "--add-modules", "jdk.httpserver", "-cp", "out", "com.example.demo.MyServer"]
