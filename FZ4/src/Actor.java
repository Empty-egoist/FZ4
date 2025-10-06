import java.util.Objects;

public class Actor extends Person {
    protected Integer height ;

    public Actor (String name, String surname, Gender gender, Integer height) {
        super(name, surname, gender) ;
        this.height = height;
    }

        @Override
        public  boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null) return false;
            if (this.getClass() != obj.getClass()) return false;
            Actor actor = (Actor) obj;
            return Objects.equals(name, actor.name) &&
                    Objects.equals(surname, actor.surname) &&
                    Objects.equals(height, actor.height) &&
                    Objects.equals(gender, actor.gender);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, surname, height, gender) ;
        }

        @Override
        public String toString() {
            return name + " " + surname + " (" + height + ")" ;
        }
}
