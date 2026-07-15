public class Patients{
    String name;
    int Age;
    String Gender;
    Patients(String name, int age, String gender){
        this.name = name;
        this.Age = age;
        this.Gender = gender;
    }
    public void apply() {
        System.out.println(name+"\n"+Age+"\n"+Gender+"\n"+"has been applied on the Patients list!!!");
    }
}