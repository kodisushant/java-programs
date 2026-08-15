public class employee {
    String empId;
    double sal; 
    String comp_name; 
    String location; 
    byte experience;

    void displayinfo(){
        System.out.println(empId+sal+comp_name+location);
    }
    public static void main(String[] args) {
        employee e = new employee();
        e.empId = "sdf55536";
        e.sal = 450000;
        e.comp_name = "Google";
        e.location = "hyd"; 
        e.experience = 10; 
        e.displayinfo();
    }
}
