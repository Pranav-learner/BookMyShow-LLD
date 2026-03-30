# BookMyShow LLD

# UML Design
![alt text](image.png)

## How to Run

Compile and execute the project from the root directory:

```bash
# 1. Create the output directory
mkdir -p out

# 2. Compile all Java files
javac -d out src/com/bookmyshow/enums/*.java src/com/bookmyshow/model/*.java src/com/bookmyshow/exception/*.java src/com/bookmyshow/payment/*.java src/com/bookmyshow/user/*.java src/com/bookmyshow/service/*.java src/com/bookmyshow/Main.java

# 3. Run the Main class
java -cp out com.bookmyshow.Main
```
