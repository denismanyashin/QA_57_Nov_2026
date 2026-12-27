public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog("Bobik");
        dog.run(450);
        dog.swim(9);

        System.out.println(Animal.getCount());
        System.out.println(Dog.getCount());

        Cat cat1 = new Cat("Sharik");
        cat1.run(150);
        cat1.swim(9);

        System.out.println(Animal.getCount());
        System.out.println(Cat.getCount());
        System.out.println(Dog.getCount());

        Cat cat2 = new Cat("Mr. Puffs");
        Cat cat3 = new Cat("Cat-in-the-Boots");
        Cat[] cats = new Cat[] {cat1, cat2, cat3};
        Bowl bowl = new Bowl(130);

        for (Cat c : cats) {
            c.eat(bowl);
        }
        for (Cat c : cats) {
            System.out.println(c.getName() + " is satiated: " + c.isSatiated());
        }


        bowl.addFood(100);
        for (Cat c : cats) {
            c.eat(bowl);
        }
        for (Cat c : cats) {
            System.out.println(c.getName() + " is satiated: " + c.isSatiated());
        }
    }
}