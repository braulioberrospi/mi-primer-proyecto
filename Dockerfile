# 1. Imagen base oficial con Java 21 (JDK)
FROM eclipse-temurin:21-jdk

# 2. Carpeta de trabajo dentro del contenedor
WORKDIR /app

# 3. Copiamos el código fuente de la calculadora al contenedor
COPY src/ src/

# 4. Compilamos los archivos Java (excluyendo CalculadoraTest para no necesitar JUnit al ejecutar)
RUN mkdir -p out && javac -d out src/Calculadora.java src/Main.java

# 5. Comando que se ejecutará al arrancar el contenedor
CMD ["java", "-cp", "out", "src.Main"]
