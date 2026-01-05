public abstract class Human {
    protected int age;
    protected String name;
    protected boolean isAlive;

    public Human(int age, String name, boolean isAlive) {
        this.age = age;
        this.name = name;
        this.isAlive = isAlive;
    }

    public abstract void dailyRoutine();

    public void introduce() {
        System.out.println("Hello, my name is " + name + " and I am " + age + " years old.");
    }

    public void displayStatus() {
        System.out.println("Living status: " + (isAlive ? "Alive" : "Not alive"));
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public boolean isAlive() {
        return isAlive;
    }
    public void setAlive(boolean alive) {
        isAlive = alive;
    }
}
