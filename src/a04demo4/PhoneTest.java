package a04demo4;

public class PhoneTest {
    static void main() {
        Person p = new Person();
        p.setName("老王");
        p.setAge(18);
        p.keepPet(new Dog(1, "黄色"), "骨头");
        p.keepPet(new Cat(1, "黄色"), "鱼");



    }

}
