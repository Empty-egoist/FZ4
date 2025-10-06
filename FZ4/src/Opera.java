import java.util.ArrayList;

public class Opera extends MusicalShow {

    private Integer choirSize ;
    private String libertToText ;
    private String musicAuthor ;

    protected Opera(String title, Integer duration, ArrayList<Actor> listOfActors, ArrayList<Director> listOfDirectors,  String libertToText, String musicAuthor, Integer choirSize) {
        super( title,  duration, listOfActors,  libertToText,  musicAuthor,  listOfDirectors);
        this.libertToText = libertToText ;
        this.musicAuthor = musicAuthor ;
        this.choirSize = choirSize ;


    }

    public Integer getChoirSize() {
        return choirSize ;
    }



}
