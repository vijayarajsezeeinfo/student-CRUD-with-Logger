Previous project only. But in this project i added logger feature.

In this project i added
# logback-spring.xml file.
# in application.properties, i added
   logging.level.com.example.studentCRUD2=DEBUG
   logging.file.name=logs/studentCRUD2.log
# then imported Logger, LoggerFactory in Service and Controller class and used it.
