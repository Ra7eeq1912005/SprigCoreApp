package Firstspring;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class RepoEpm {

    public List<Employee> employees=new ArrayList<>();



    public void addEmp(Employee emp){
        employees.add(emp);
        System.out.println("Employee add to list");

    }

    public void deleteEmp(Employee emp){
        employees.remove(emp);
        System.out.println("Employee remove from list");

    }
    public void listEmp( ){
        for(Employee emp: employees){
            System.out.println("Emp ID " + emp.getID()+"Emp Name "+emp.getName()+"Emp job "+emp.getJob()+
                    "Emp salary " +emp.getSalary()
            );
        }

    }


}
