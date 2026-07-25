package a04demo4;

public class Dog extends Animal{

    @Override
    public void eat(String s){
        System.out.println(getAge() + "岁的" + getColor() +"颜色的狗两只前脚死死抱住" + s +"猛吃");
    }
    public void LookHome(){
        System.out.println(getAge() + "岁的" + getColor() +"颜色的狗正在看家");
    }

    public Dog() {
    }

    public Dog(int age, String color) {
        super(age, color);
    }
}
