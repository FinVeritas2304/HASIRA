# Hashira Placements Assignment

## Folder Structure
HASHIRA/
│── PolynomialConstant.java
│── input1.json
│── input2.json
│── json-20230227.jar  (download separately)
│── README.md

## How to Compile and Run

### Step 1: Download Library
Download [json-20230227.jar](https://repo1.maven.org/maven2/org/json/json/20230227/json-20230227.jar) 
and put it in the HASHIRA folder.

### Step 2: Compile
On Windows:
```
javac -cp .;json-20230227.jar PolynomialConstant.java
```

On Linux/Mac:
```
javac -cp .:json-20230227.jar PolynomialConstant.java
```

### Step 3: Run
On Windows:
```
java -cp .;json-20230227.jar PolynomialConstant input1.json
```

On Linux/Mac:
```
java -cp .:json-20230227.jar PolynomialConstant input1.json
```

### Expected Output (for input1.json)
```
Constant term (c) = 336
```
