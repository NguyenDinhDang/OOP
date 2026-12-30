package THLop;

public class Student {
    private int id;
    private String name;
    private int age;

    public Student (int id, String name, int age) {
        setID(id);
        setName(name);
        setAge(age);
    }

    public Student () {

    };

    public int getID () {
        return id;
    }

    public String getName () {
        return name;
    }

    public int getAge () {
        return age;
    }

    public void setID (int id) {
        if (id <= 0 ) {
            throw new IllegalArgumentException("Khong hop le");
        }
        this.id = id;
    }

    public void setName (String name) {
        if (name == " " || name.toLowerCase() == null) {
            throw new IllegalArgumentException("Khong hop le");
        }
        this.name = name;
    }

    public void setAge (int age) {
        if (id <= 0 ) {
            throw new IllegalArgumentException("Khong hop le");
        }
        this.age = age;
    }




}
