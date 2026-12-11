package THEmployee;

abstract class Employee {

  private int id;
  private String name;
  private double base_salary;

  public Employee (int id, String name, double base_salary) {
    this.id = id;
    this.name = name;
    this.base_salary = base_salary;
  }

  public void displayInfo (int id, String name, double base_salary) {
    System.out.println("id: " + id);
    System.out.println("name: " + name);
    System.out.println("base salary: " + base_salary);
  }

  public double getBaseSalary () {
    return base_salary;
  }

  abstract double caculate_salary();

  abstract void work ();

}