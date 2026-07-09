import java.io.Serializable;

public class Group implements Serializable {
    private int id;
    private String name;
    private transient int averageAge;

    public Group(int id, String name, int averageAge) {
        this.id = id;
        this.name = name;
        this.averageAge = averageAge;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAverageAge() {
        return averageAge;
    }

    public void setAverageAge(int averageAge) {
        this.averageAge = averageAge;
    }
    


}