    //TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
    // click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
    public class Main {
        public static void main(String[] args) {

            Person person = new Person("adilet", 22, "it", 80000, 50000);
            Person person1 = new Person("asan", 22, "it", 3000, 500);
            Person person2 = new Person("murat", 22, "it", 60000, 60000);
            Person person3 = new Person("azamat", 22, "it", 90000, 5000);
            Person person4 = new Person("jarkyn", 22, "it", 20000, 90000);


            Person[] people = {person, person1, person2, person3, person4};

            for (Person men: people){
                System.out.println(men.all_info());
            }


            Person max= people[0];
            Person min = people[0];
            Person price = people[0];

            for (Person men: people){
                if (men.salary> max.salary){
                    max =men;
                }
                if (men.salary < min.salary){
                    min = men;
                }
                if (men.phone_price > price.phone_price){
                    price = men;
                }
            }
            System.out.println("<<<<<<<<<<< RESULT>>>>>>>>>>>");
            System.out.println("max salary:  "+max.name+" "+ max.salary);
            System.out.println("min salary:  "+min.name+" "+ min.salary);
            System.out.println("phone_price:  "+price.name+" "+ price.phone_price);


        }
    }