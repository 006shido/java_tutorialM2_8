package module2;



class Bird
{
    void fly()
    {
        System.out.println("Bird can fly.");
    }
}

class Sparrow extends Bird
{
    void fly()
    {
        System.out.println("Sparrow flies short distances.");
    }
}

class Eagle extends Bird
{
    void fly()
    {
        System.out.println("Eagle soars high in the sky.");
    }
}

public class DynamicMethodDispatch
{
    public static void main(String[] args)
    {
        // Array of Bird references
        Bird[] birds = new Bird[3];

        birds[0] = new Bird();
        birds[1] = new Sparrow();
        birds[2] = new Eagle();

        // Calling fly() using loop
        for(int i = 0; i < birds.length; i++)
        {
            birds[i].fly();
        }
    }
}
