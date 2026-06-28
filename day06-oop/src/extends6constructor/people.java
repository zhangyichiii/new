package extends6constructor;

public class people {
    private String name;
    private char sex;

    public people(){}

    public people(String name, char sex) {
        this.name=name;
        this.sex=sex;
    }

    public char getSex() {
        return sex;
    }

    public void setSex(char sex) {
        this.sex = sex;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
