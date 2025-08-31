package Firstspring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class EmployeeService {
   //private List<Employee> employees=new ArrayList<>();
    private RepoEpm repo ;
//private Employee emp;

    @Autowired
    public EmployeeService (RepoEpm repo ) {
        this.repo = repo;
        //this.emp=emp;
    }

   //   @Autowired

    public void createEmplo( int ID, String Name ,String job, double salary){
         Employee emp=new Employee(ID,Name,job,salary);
         repo.addEmp(emp);

    }

    public void deleteEmplo(Employee emp){
        repo.deleteEmp(emp);
    }
    public void listEmplos(){
        repo.listEmp();
    }





}
