package models;

public class Student {
    //atributos
    private String firstname;
    private String lastname;
    private String major;
    private float average;

    //Constructor


    public Student()
    {
    }
    public Student(String firstname, String lastname, String major, float average)
    {
        this.firstname = firstname;
        this.lastname = lastname;
        this.major = major;
        this.average = average;
    }
    //getter y setter


    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public String getMajor() {
        return major;
    }

    public float getAverage() {
        return average;
    }

    @Override
    public String toString() {
        return "Student{" +
                "firstname='" + firstname + '\'' +
                ", lastname='" + lastname + '\'' +
                ", major='" + major + '\'' +
                ", average=" + average +
                '}';
    }
}
