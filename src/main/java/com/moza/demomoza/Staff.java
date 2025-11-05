package com.moza.demomoza;

public class Staff {
  private String name;
  private String title;
  private  int salary;


  public Staff(String name, String title, int salary) {
    this.name = name;
    this.title = title;
    this.salary = salary;
  }

  public Staff() {
  }


  public String getName() {
    return this.name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getTitle() {
    return this.title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public int getSalary() {
    return this.salary;
  }

  public void setSalary(int salary) {
    this.salary = salary;
  }

  
}
