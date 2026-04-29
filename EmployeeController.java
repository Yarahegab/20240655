public class EmployeeController {
    private Employee e;
    private EmployeeView ev;

    // constructor
    public EmployeeController(Employee e, EmployeeView ev) {
        this.e = e;
        this.ev = ev;
    }

    // setters in Model (Employee)
    public void setEmployeeName(String name) {
        e.setName(name);
    }

    public void setEmployeeEmail(String email) {
        e.setEmail(email);
    }

    public void setEmployeeId(int id) {
        e.setId(id);
    }

    // getters from Model (Employee)
    public String getEmployeeName() {
        return e.getName();
    }

    public String getEmployeeEmail() {
        return e.getEmail();
    }

    public int getEmployeeId() {
        return e.getId();
    }

    // print function from view (EmployeeView)
    public void view() {
        ev.printEmployeeDetails(e);
    }
}