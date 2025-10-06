import java.util.Objects;

public class Person {
    protected String name ;
    protected String surname ;
    protected Gender gender ;

    protected Person (String name, String surname, Gender gender) {
        this.name = name ;
        this.surname = surname ;
        this.gender = gender ;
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
