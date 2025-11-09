class job
{
    int empno;
    String name;
    float sal;

    job(){
        System.out.println("*****");
        empno = 101;
        name = "John Doe";
        sal = 50000f;
    }
    void displayDetials(){
        System.out.println(empno + " " + name + " " + sal);
    }
}

class Main
{
    public static void main(String args[])
    {
        job emp1 = new job();
        job emp2 = new job();
        job emp3 = new job();

        emp1.displayDetials();
        emp2.displayDetials();
        emp3.displayDetials();
    }
}