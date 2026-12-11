package THEmployee;

public class Designer extends Employee {

  private int project_count;

  public Designer (int id, String name, double base_salary, int project_count) {
    super(id, name, base_salary);
    this.project_count = project_count;
  }

  @Override
  double caculate_salary () {
    double salaryOfDesigner = getBaseSalary() + project_count*500000;
    return salaryOfDesigner;
  }

  @Override 
  void work () {
    System.out.println("OT khong luong, luong co ban 5tr sap bi layoff");
  }


}