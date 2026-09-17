class constructors{
    public static void main(String[] args) {
        Std s1 = new Std("Sushant",100.0,22);
        System.out.println(s1.name);
    }

    static class Std{
        String name; 
        double marks; 
        int roll; 
        Std(String name , double marks , int roll){
            this.name=name; 
            this.marks = marks ; 
            this.roll = roll;
        }
    }
}