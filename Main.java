class Parent{
    public void sayHello(){
    System.out.println("Hello from Parent");
    }
}

class Child extends Parent{
    @Override
    public void sayHello(){
    System.out.println("Hello from Child");
    }
}

class Cousin extends Parent{
    @Override
    public void sayHello(){
    System.out.println("Hello from Cousin");
    }
}

class Main
{
    public static void main(String[] args)
    {
    Parent c = new Child(); //for calling hello from child
    Parent p = new Parent(); //for calling hello from parent
    Parent co = new Cousin(); //for calling hello from cousin
    c.sayHello();
    p.sayHello();
    co.sayHello();
    }
}