import java.util.Objects;

public class Person {
    private String name ;
    private String surname ;
    private Integer height ;
    private Gender gender ;

    public Person (String name, String surname, Integer height, Gender gender) {
        this.name = name ;
        this.surname = surname ;
        this.height = height ;
        this.gender = gender ;
    }

    @Override
    public  boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (this.getClass() != obj.getClass()) return false;
        Person person = (Person) obj;
        return Objects.equals(name, person.name) &&
                Objects.equals(surname, person.surname) &&
                Objects.equals(height, person.height) &&
                Objects.equals(gender, person.gender);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, surname, height, gender) ;
    }

    @Override
    public String toString() {
        return name + " " + surname + " (" + height + ")" :
    }


    protected String getPersonName(String name) {
        return name;
    }
    protected String getPersonSurname(String surname) {
        return surname ;
    }
    protected String setPersonSurname(String surname) {
        return surname ;
    }
}
