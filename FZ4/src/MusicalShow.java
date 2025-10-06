import java.util.ArrayList;

public class MusicalShow extends Show{

    private String libertToText ;
    private String musicAuthor ;

    public MusicalShow(String title, Integer duration, ArrayList<Actor> listOfActors, String libertToText, String musicAuthor, ArrayList<Director> listOfDirectors) {
        super(title, duration, listOfActors, listOfDirectors);
        this.libertToText = libertToText ;
        this.musicAuthor = musicAuthor ;
    }

    public String getMusicAuthor() {
        return musicAuthor ;
    }

    public void textOutput() {
        System.out.println(libertToText) ;
    }

}
