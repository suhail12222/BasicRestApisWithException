package com.SpringbootStating.starting.Week2.HomeWork.OnlyInfoAboutFindHere;

public class MavenBuildTool {
}
/**
 * Maven is a build automation tool used primarily for Java projects. It simplifies the process of managing project dependencies, building, and packaging applications. Maven uses an XML file called `pom.xml` (Project Object Model) to define project structure, dependencies, and build configurations.
 * It provides a standardized way to manage project lifecycles, including compiling code, running tests, and creating JAR or WAR files. Maven also supports plugins for additional functionality, such as code analysis and deployment.
 * Maven's dependency management system allows developers to specify libraries and their versions, automatically downloading them from remote repositories. This helps ensure that projects are reproducible and consistent across different environments.
 * Maven promotes best practices in project organization and encourages a modular approach to software development. It is widely used in the Java ecosystem and has a large community that contributes to its extensive library of plugins and extensions.
 * Maven is a powerful tool that enhances productivity and simplifies the build process for Java projects
 * =============================================
 * builld tool to create java applications
 * helps us to build spring boot application
 * plays crucial role in development build and deployment of java applications
 * dependencies can be managed usig maven
 * test case can be managed using maven
 * we can shift spring boot from talk pakage and deploy it on server using maven
 * or we can shift it to the remote repository as well whic is usally maven central repository
 * ================================================
 * example of maven build tool is as follows:
 * pom.xml file is like recipe
 * maven is chef
 * .jar file is like food
 * dependencies are like ingredients
 * chef(maven) uses recipe (pom.xml) to prepare food (.jar file) using ingredients (dependencies).
 * pom.xml is a file which contains how to prepare food
 * .jar file is the food which is prepared by the chef
 * dependencies are the ingredent which are use to prepare food so ingredents are dependent on maven to prepare food
 * ==============================================================
 * Build automation can be defined as the process of automating the creation of a software building
 * maven automates the build process including compiling code ,deployment,using predefined build life cycle phases(validate comiple test pakging,integration testing ,verification ,install, deploy)
 *maven facilate the building and packaging of spring applications into deployable artifacts (artifact means the final product ) eg jar or war files for deployment in production enviroment.
 *
 * maven compiles each and every class in the package
 *maven also runs test cases and genrates reports for the test cases
 * maven also packages the application into a deployable artifact such as a JAR or WAR file.
 *
 *
 * */
/**
 * ====================mvn commands =====================
 * mvn compile:(compiles the source code of the project)(./mvnw compile) all gets store in target/classes
 *==============================================================================================================
 * mvn package:(packages the compiled code into a jar or war file)(./mvnw package) gets store in target directory
 * if someone has run this jar file he have to write the command as java -jar target/starting-0.0.1-SNAPSHOT.jar
 *======================================================================
 *mvn clean=: use to clean all the packages which we have create using maven in target directory(.mvnw/clean)
 *
 *===================================================================
 * mvn test=use to run test cases which we have written in the project (command is ./mvnw clean) for overview we can do so as sout suhail is running test cases
 *=====================================================
 * mvn install: installs the package into the local repository, for use as a dependency in other projects locally.
 *
 * mvn run: runs the application using the main method of the project.command is(
 * ===================================================
 * it helps us to manage the dependencies of the project
 * ================
 *can create image of the application using maven.
 *
 * */