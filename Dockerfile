# Use Tomcat 10 with JDK 17
FROM tomcat:10-jdk17-openjdk-slim
# Remove the default Tomcat ROOT app
RUN rm -rf /usr/local/tomcat/webapps/ROOT
# Copy your project's WAR file as the new ROOT app
COPY target/*.war /usr/local/tomcat/webapps/ROOT.war
EXPOSE 8080
CMD ["catalina.sh", "run"]
