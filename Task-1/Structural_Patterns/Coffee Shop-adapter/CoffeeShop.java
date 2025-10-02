interface Coffee {
    double getCost();

    String getDescription();
}

class SimpleCoffee implements Coffee {
    public double getCost() {
        return 2.0;
    }

    public String getDescription() {
        return "Simple coffee";
    }
}

abstract class CoffeeDecorator implements Coffee {
    protected Coffee decoratedCoffee;

    public CoffeeDecorator(Coffee coffee) {
        this.decoratedCoffee = coffee;
    }

    public double getCost() {
        return decoratedCoffee.getCost();
    }

    public String getDescription() {
        return decoratedCoffee.getDescription();
    }
}

class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    public double getCost() {
        return super.getCost() + 0.5;
    }

    public String getDescription() {
        return super.getDescription() + ", milk";
    }
}

class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    public double getCost() {
        return super.getCost() + 0.2;
    }

    public String getDescription() {
        return super.getDescription() + ", sugar";
    }
}

class WhippedCreamDecorator extends CoffeeDecorator {
    public WhippedCreamDecorator(Coffee coffee) {
        super(coffee);
    }

    public double getCost() {
        return super.getCost() + 0.7;
    }

    public String getDescription() {
        return super.getDescription() + ", whipped cream";
    }
}

public class CoffeeShop {
    public static void main(String[] args) {
        System.out.println("Coffee Orders:");

        Coffee simple = new SimpleCoffee();
        System.out.println(simple.getDescription() + " - $" + simple.getCost());

        Coffee withMilk = new MilkDecorator(new SimpleCoffee());
        System.out.println(withMilk.getDescription() + " - $" + withMilk.getCost());

        Coffee withMilkSugar = new SugarDecorator(new MilkDecorator(new SimpleCoffee()));
        System.out.println(withMilkSugar.getDescription() + " - $" + withMilkSugar.getCost());

        Coffee fancy = new WhippedCreamDecorator(new SugarDecorator(new MilkDecorator(new SimpleCoffee())));
        System.out.println(fancy.getDescription() + " - $" + fancy.getCost());

        Coffee justSugar = new SugarDecorator(new SimpleCoffee());
        System.out.println(justSugar.getDescription() + " - $" + justSugar.getCost());
    }
}