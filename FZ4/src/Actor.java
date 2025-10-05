import java.util.Objects;

public class Actor extends Person {

    private String name ;
    private String surname ;
    private Integer height ;

    public Actor (String name, String surname, Integer height) {
        this.name = name ;
        this.surname = surname ;
        this.height = height ;

    @Override
    public  boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (this.getClass() != obj.getClass()) return false;
        Actor actor = (Actor) obj;
        return Objects.equals(name, actor.name) &&
                Objects.equals(surname, actor.surname) &&
                Objects.equals(height, actor.height);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, surname, height) ;
    }

    @Override
    public String toString() {
        return name + " " + surname + " (" + height + ")" :
    }
}
