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
[INFO] Nothing to compile - all classes are up to date.
[INFO] 
[INFO] --- resources:3.3.1:testResources (default-testResources) @ api ---
[INFO] skip non existing resourceDirectory D:\IdeaProjects\Java_EE\homework\api\src\test\resources
[INFO] 
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ api ---
[INFO] No sources to compile
[INFO] 
[INFO] --- surefire:3.3.0:test (default-test) @ api ---
[INFO] No tests to run.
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
[INFO] Nothing to compile - all classes are up to date.
[INFO] 
[INFO] --- resources:3.3.1:testResources (default-testResources) @ core ---
[INFO] skip non existing resourceDirectory D:\IdeaProjects\Java_EE\homework\core\src\test\resources
[INFO] 
[INFO] --- compiler:3.13.0:testCompile (default-testCompile) @ core ---
[INFO] No sources to compile
[INFO] 
[INFO] --- surefire:3.3.0:test (default-test) @ core ---
[INFO] No tests to run.
[INFO] ------------------------------------------------------------------------
[INFO] Reactor Summary for homework 1.0-SNAPSHOT:
[INFO] 
[INFO] homework ........................................... SUCCESS [  0.000 s]
[INFO] api ................................................ SUCCESS [  0.926 s]
[INFO] core ............................................... SUCCESS [  0.049 s]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  1.160 s
[INFO] Finished at: 2026-05-09T09:29:53+03:00
[INFO] ------------------------------------------------------------------------
