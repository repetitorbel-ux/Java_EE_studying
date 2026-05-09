[INFO] Scanning for projects...
[INFO] ------------------------------------------------------------------------
[INFO] Reactor Build Order:
[INFO] 
[INFO] homework                                                           [pom]
[INFO] api                                                                [jar]
[INFO] core                                                               [jar]
[INFO] 
[INFO] -------------------------< by.study:homework >--------------------------
[INFO] Building homework 1.0-SNAPSHOT                                     [1/3]
[INFO]   from pom.xml
[INFO] --------------------------------[ pom ]---------------------------------
[INFO] 
[INFO] ----------------------------< by.study:api >----------------------------
[INFO] Building api 1.0-SNAPSHOT                                          [2/3]
[INFO]   from api\pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- resources:3.3.1:resources (default-resources) @ api ---
[INFO] skip non existing resourceDirectory D:\IdeaProjects\Java_EE\homework\api\src\main\resources
[INFO] 
[INFO] --- compiler:3.13.0:compile (default-compile) @ api ---
[INFO] Recompiling the module because of changed source code.
[INFO] Compiling 1 source file with javac [debug release 17] to target\classes
[INFO] 
[INFO] ---------------------------< by.study:core >----------------------------
[INFO] Building core 1.0-SNAPSHOT                                         [3/3]
[INFO]   from core\pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- resources:3.3.1:resources (default-resources) @ core ---
[INFO] skip non existing resourceDirectory D:\IdeaProjects\Java_EE\homework\core\src\main\resources
[INFO] 
[INFO] --- compiler:3.13.0:compile (default-compile) @ core ---
[INFO] Recompiling the module because of changed dependency.
[INFO] Compiling 2 source files with javac [debug release 17] to target\classes
[INFO] ------------------------------------------------------------------------
[INFO] Reactor Summary for homework 1.0-SNAPSHOT:
[INFO] 
[INFO] homework ........................................... SUCCESS [  0.001 s]
[INFO] api ................................................ SUCCESS [  1.186 s]
[INFO] core ............................................... SUCCESS [  0.190 s]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  1.548 s
[INFO] Finished at: 2026-05-09T09:28:35+03:00
[INFO] ------------------------------------------------------------------------
