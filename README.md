                                                   Selenium Cucumber Automation Framework (Eclipse Setup Guide)

This project demonstrates Login Automation (Valid & Invalid scenarios) using Selenium WebDriver + Cucumber (BDD) + Java following the Page Object Model (POM) design pattern.

                                                               1.Tech Stack

Java (JDK 11 or higher)

Selenium WebDriver

Cucumber (BDD)

JUnit (Runner)

Maven (Build Tool)

WebDriverManager

Chrome Browser

Eclipse IDE

                                                                  2. Project Import in Eclipse

Open Eclipse

Go to File → Import

Select Maven → Existing Maven Projects

Click Next

Browse and select the project root folder

Click Finish

Wait for Maven dependencies to download

																	3. Maven Dependencies (pom.xml)

Ensure the following dependencies are present in your pom.xml:

  
  <dependencies>
		<dependency>
			<groupId>io.cucumber</groupId>
			<artifactId>cucumber-java</artifactId>
			<version>7.27.0</version>
		</dependency>

		<dependency>
			<groupId>org.seleniumhq.selenium</groupId>
			<artifactId>selenium-java</artifactId>
			<version>4.25.0</version>
		</dependency>
		

		<dependency>
			<groupId>io.github.bonigarcia</groupId>
			<artifactId>webdrivermanager</artifactId>
			<version>6.1.0</version>
		</dependency>
		
		<dependency>
    <groupId>io.cucumber</groupId>
    <artifactId>cucumber-junit</artifactId>
    <version>7.27.0</version>
    <scope>test</scope>
</dependency>




<dependency>
    <groupId>org.apache.logging.log4j</groupId>
    <artifactId>log4j-api</artifactId>
    <version>2.23.1</version>
</dependency>

<dependency>
  <groupId>org.apache.logging.log4j</groupId>
  <artifactId>log4j-slf4j-impl</artifactId>
  <version>2.23.1</version>
</dependency>



	</dependencies>
 
  
</project>


																	4. Running Tests in Eclipse
Run via Test Runner

Navigate to TestRunner.java

Right-click → Run As → JUnit Test


																	5. Reports

After execution, Cucumber HTML reports are generated at:
/target/report.html

Open this file in any browser to view execution results.