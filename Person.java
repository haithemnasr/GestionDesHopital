public abstract class Person implements Displayable, Manageable {

    private static int totalPersons = 0;

    protected final int id;
    protected String name;
    protected int age;

    public Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
    static void incrementCounter() { totalPersons++; }

    public int getId()       { return id; }
    public String getName()  { return name; }
    public int getAge()      { return age; }

    public static int getTotalPersons() {
        return totalPersons;
    }

    public abstract String getRole();

    @Override
    public boolean isValid() {
        return id > 0 && name != null && !name.isBlank() && age > 0;
    }

    @Override
    public void display() {
        System.out.println(this);
    }

    @Override
    public String getSummary() {
        return getRole() + " #" + id + " - " + name;
    }

    @Override
    public String toString() {
        return getRole() + "{id=" + id + ", nom='" + name + "', age=" + age + "}";
    }
}
