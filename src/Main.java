public class Main {
    public static <animal1> void main(String[] args) {
        Animal[] animals = {new Shark(), new Turtle(), new Eagle()};

        for (Animal animal : animals) {
            if (animal instanceof Shark) {
                ((Shark) animal).attack();
            } else if (animal instanceof Turtle) {
                ((Turtle) animal).swim();
            } else if (animal instanceof Eagle) {
                ((Eagle) animal).fly();
            }
        }
        Shark[] sharks = new Shark[1];
        Turtle[] turtles = new Turtle[1];
        Eagle[] eagles = new Eagle[1];

        int s = 0, t = 0, e = 0;

        for (Animal animal : animals) {
            if (animal instanceof Shark) {
                sharks[s++] = (Shark) animal;
            } else if (animal instanceof Turtle) {
                turtles[t++] = (Turtle) animal;
            } else if (animal instanceof Eagle) {
                eagles[e++] = (Eagle) animal;
            }
       if (animal.getClass()==Animal.class);
       if (animal.getClass()==Shark.class);
       if (animal.getClass()==Turtle.class);
       if (animal.getClass()==Eagle.class);
            }
        }
    }
