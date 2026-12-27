FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY . .

RUN javac -cp ".:antlr-4.13.2-complete.jar" *.java

EXPOSE 9090

CMD ["sh", "-c", "java -cp '.:antlr-4.13.2-complete.jar' Main"]