package THEmployee;

public class Developer extends Employee {

  private double bonus;

  public Developer (int id, String name, double base_salary, double bonus) {
    super(id, name, base_salary); // kế thừa constructor từ class cha 
    this.bonus = bonus;
  }

  @Override
  double caculate_salary () {
    return getBaseSalary() + bonus;
  }

  @Override 
  void work () {
    System.out.println("OT khong luong, luong co ban 5tr");
  }

}