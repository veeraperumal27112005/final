FROM openjdk:17-alpine

# Set working directory
WORKDIR /app

# Copy everything to /app
COPY . /app

# Compile the Java program
RUN javac bmi.java

# Run the compiled Java class
CMD ["java", "bmi"]