public class MainPerson {
    public static void main(String[] args){
        Person p1 = new Person();//DEFAULT CONSTRUCTOR//создание обьекта персон 1//
        p1.setName("Kristina Tomash");
        p1.setId(12345);
        p1.setAge(38.11);
        System.out.println("Name: "+ p1.getName());
        System.out.println("Id: "+ p1.getId());
        System.out.println("Age: "+ p1.getAge());

        Person p2 = new Person();//создание обьекта персон 2
        p2.setName("Hanna Cohen");
        p2.setId(12567);
        p2.setAge(34);
        System.out.println("Name: "+ p2.getName());
        System.out.println("Id: " + p2.getId());
        System.out.println("Age: " + p2.getAge());
    }
}
/*

p1->[name='Kristina Tomash' id = 12345 age = 38.11]
p2->[name='Hanna Cohen' id = 12567 age = 34]
 */


/*.  HW
1.      Computer
        _________

        company(String) "Lenovo"
        ram(int).        8 or 16
        cpu(String).     i5 or i9
        sdd(int).        500 Gb
        set/get

        MainComputer -> main
        create 3 objects Computer
        use setters and getters for printing

        2. Advance
        for your choose


 */
