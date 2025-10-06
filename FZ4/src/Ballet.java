import java.util.ArrayList;

public class Ballet extends MusicalShow{

    private String choreographer ;
    private String libertToText ;
    private String musicAuthor ;

    protected Ballet(String title, Integer duration, ArrayList<Actor> listOfActors, ArrayList<Director> listOfDirectors, String libertToText, String musicAuthor, String choreographer) {
        super( title,  duration, listOfActors,  libertToText,  musicAuthor,  listOfDirectors);
        this.choreographer = choreographer ;
        this.libertToText = libertToText ;
        this.musicAuthor = musicAuthor ;

    }

    public String getChoreographer() {
        return choreographer ;
    }
}
