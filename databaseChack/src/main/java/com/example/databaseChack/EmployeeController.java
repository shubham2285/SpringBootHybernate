package com.example.databaseChack;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ReflectionUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
	@Autowired // for repository connection
	EmployeeRepository erepo;
	@RequestMapping("/test")
	public String test() {
		return "this is test jshdsdhshdd only";
	}
	@PostMapping("/save")//postMapping -  data insert and update
	public String save(@RequestBody Employee employee) {
		
		erepo.save(employee);
		return "data saved into table";
	}
	  @GetMapping("/all")
      public List<Employee> alldata()
	  {
   	   return erepo.findAll();
  	  
      }
       @GetMapping("/by/{id}")
       public Optional<Employee> byid(@PathVariable int id ){
    	   return erepo.findById(id);
    	   // Employee ererepo.findById(id).get();
       }
       @GetMapping("/byname/{name}")
       public List<Employee>byname(@PathVariable String name){
    	   return erepo.findByName(name);
    	   
       }
     /*  @PutMapping("/update/{id}")
       public employee update(@RequestBody employee employee,@PathVariable int id)
       {
    	   employee emp=erepo.findById(id).get () ;
    	   emp.setAge(employee.getAge());
    	   emp.setCity(employee.getCity());
    	   emp.setCountry(employee.getCountry());
    	   emp.setName(employee.getName());
    	   erepo.save(emp);
    	   return emp;
       }
       */
       @PatchMapping("/partial/{id}")
       public void partialupd(@PathVariable int id, @RequestBody Map<String,Object> fields) {
    	   Optional<Employee> emp=erepo.findById(id);
    	   fields.forEach((key,value)->
    	   {
    		   Field field=ReflectionUtils.findField(Employee.class,key);
    		   field.setAccessible(true);
    		   ReflectionUtils.setField(field, emp.get(), value);
    		   erepo.save(emp.get());
    	 System.out.println("data succecfully update");
    	   
    	   });
    	   
       }
       
       
}