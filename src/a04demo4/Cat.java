package a04demo4;

public class Cat extends Animal{
    public Cat() {
    }

    public Cat(int age, String color) {
        super(age, color);
    }
    @Override
    public void eat(String s){
        System.out.println(getAge() + "岁的" + getColor() + "颜色的猫咪侧着头吃" + s);
    }
    public void catHouse(){
        System.out.println("猫抓老鼠");
    }
}
