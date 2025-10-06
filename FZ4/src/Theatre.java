import java.util.ArrayList;
import java.util.Scanner ;
import java.util.Arrays ;

public class Theatre {

    public void newChoreographer(Ballet ballet) {
        String choreographer = ballet.getChoreographer() ;
    }

    public void newChoirSize(Opera opera) {
        Integer choirSize = opera.getChoirSize() ;
    }

    public void newMusicShow(MusicalShow musicalShow) {
        String musicAuthor = musicalShow.getMusicAuthor() ;
    }




    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Show show = new Show("herth", 1243, new ArrayList<>(), new ArrayList<>());

        String choreographer = "Владимир Высоцкий";
        String musicAuthor = "Владислава";


        Actor actorOne = new Actor("Саша", "Неизвестный", Gender.MALE, 178);
        Actor actorTwo = new Actor("Леша", "Известный", Gender.MALE, 200);
        Actor actorTree = new Actor("Екатерина", "Красивая", Gender.FAMELE, 155);

        ArrayList<Actor> listOfActorsOne = new ArrayList<>();
        listOfActorsOne.add(actorOne);

        ArrayList<Actor> listOfActorsTwo = new ArrayList<>();
        listOfActorsTwo.add(actorTwo);
        listOfActorsTwo.add(actorOne);

        ArrayList<Actor> listOfActorsTree = new ArrayList<>();
        listOfActorsTree.add(actorTree);
        listOfActorsTree.add(actorOne);

        Director directorOne = new Director("Владимир", "Лучший", Gender.MALE, 198, 10);
        Director directorTwo = new Director("Анастасия", "Легенда", Gender.FAMELE, 144, 21);

        ArrayList<Director> directorsOne = new ArrayList<>();
        directorsOne.add(directorOne);
        ArrayList<Director> directorsTwo = new ArrayList<>();
        directorsTwo.add(directorTwo);


        MusicalShow musicalShow = new MusicalShow("Музыкальный спектакль", 120, listOfActorsOne,
                "Очень много музыки и т.п.", choreographer, directorsOne);
        Opera opera = new Opera("Оперный спектакль", 150, listOfActorsTwo, directorsOne,
                "Все поют, поют, и очень много поют в голос", choreographer, 52);
        Ballet ballet = new Ballet("Баллетный спекталь", 180, listOfActorsTree,
                directorsTwo, "Все танцуют, молчат и все в обтягивающей одежде",
                musicAuthor, choreographer);


        musicalShow.showAllActors();
        opera.showAllActors();
        ballet.showAllActors();

        System.out.println("Замена актеров");
        opera.changeActor();
        System.out.println("Замена несуществующего актера");
        ballet.changeActor();

        opera.showAllActors();
        ballet.showAllActors();

        opera.textOutput();
        ballet.textOutput();


   }

}



