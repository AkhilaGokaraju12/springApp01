package com.pack1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//IOC insted of you create object springCointainer create object
public class TestEmployee {

	public static void main(String[] args) {
///this you create object
//Employee emp =new Employee();
//emp.setEid(1);
//emp.setEname("akhila");
//System.out.println(emp.getEid());
//System.out.println(emp.getEname());
///spring container create object with (beans).xml beans is name of
/// xml that is your wish.bean means class in that beans.xml file
///this is we said dependency injection now we doing this process said DI in above program
/// has dependency but in below program has no dependency
System.out.println("main method");
ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
Employee e= (Employee)context.getBean("emp1");
System.out.println(e.getEid());
System.out.println(e.getEname());
Employee e1= (Employee)context.getBean("emp2");
System.out.println(e1.getEid());
System.out.println(e1.getEname());
	}

}
