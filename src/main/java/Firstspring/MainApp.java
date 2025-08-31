package Firstspring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {

    public static void main(String[]args){

        ApplicationContext context= new AnnotationConfigApplicationContext("Firstspring");
         EmployeeService empSer= context.getBean( "employeeService",EmployeeService.class);
         empSer.createEmplo(   1,"7amada","Developer",200000 );
         //empSer.createEmplo();


    }
}
