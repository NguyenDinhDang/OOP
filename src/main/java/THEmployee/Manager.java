package THEmployee;

public class Manager extends Employee {

  private int team_size;

  public Manager (int id, String name, double base_salary, int team_size) {
    super(id, name, base_salary); // kế thừa constructor từ class cha 
    this.team_size = team_size;
  }

  @Override
  double caculate_salary () {
    double salaryOfManager = getBaseSalary() + 1000000*team_size;
    return salaryOfManager;
  }

  @Override 
  void work () {
    System.out.println("Quan li may con bo");
  }



}