public class Director extends Person {
    private Integer numberOfShows ;
    protected Integer height ;

    public Director(String name, String surname, Gender gender,Integer height, Integer numberOfShows) {
        super(name, surname, gender) ;
        this.height = height ;
        this.numberOfShows = numberOfShows ;
    }

    @Override
    public String toString() {
        return "имя: " + name + ", фамилия: " + surname + ", рост: (" + height + ")" ;
    }
}
