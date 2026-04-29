public class demo {
    public static void main(String[] args) {
        // Create model
        Employee employee = new Employee(20240655, "Yara Ramy", "yara@gmail.com");

        // Create view
        EmployeeView view = new EmployeeView();

        // Create controller
        EmployeeController controller = new EmployeeController(employee, view);

        // Display initial details
        controller.view();

        // Update model via controller
        controller.setEmployeeName("Yuri");
        controller.setEmployeeEmail("yuri@yahoo.com");

        // Display updated details
        controller.view();
    }
}
