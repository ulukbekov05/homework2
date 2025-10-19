public class Person {
    String name;
    int age;
    String work;
    int salary;
    int phone_price;

    public Person(String name, int age, String work, int salary, int phone_price){
        this.name= name;
        this.age=age;
        this.work= work;
        this.salary= salary;
        this.phone_price=phone_price;


    }

    public String all_info(){
        return "name: "+name +"\n age: "+ age+"\n work: "+work+"\n salary: "+salary+"\n phone_price: "+phone_price+"\n";



    }

}
