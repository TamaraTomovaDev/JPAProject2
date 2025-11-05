package be.intecbrussel.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class President {
    @Id
    private String name;
    private int age;

    // @OneToOne(mappedBy = "president"
    // private Country country
    protected President() {
    }

    public President(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void updateWith(President president) {
        this.age = president.getAge();
    }

    @Override
    public String toString() {
        return "President{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
