import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner ;

public class Show {
    private String title ;
    private Integer duration ;
    private Director director ;
    private ArrayList<Actor> listOfActors ;

    Scanner scanner = new Scanner ;
    Person person = new Person() ;

    protected Show(String title, Integer duration , Director director, ArrayList<Actor> listOfActors) {
        this.title = title ;
        this.duration = duration ;
        this.director = director ;
        this.listOfActors = listOfActors ;
    }


    public showAllActors {
        System.out.println(listOfActors) ;
    }


    public addNewActor {
        System.out.println("Введите имя, фамилию и рос актера: ") ;
        String vvod = scanner.nextLine() ;
        for (int i = 0 ; i < listOfActors.size() ; i++) {
            if (vvod.equals(listOfActors[i])) {
                System.out.println("Такой актер уже есть") ;
            } else {
                listOfActors.add(vvod) ;
            }
        }
    }

    public changeActor {
        System.out.println("Введите фамилию нового актера: ") ;
        String surnameNewActor = scanner.nextLine() ;
        System.out.println("Введите фамилию того, кого он заменяет: ") ;
        String replacementActor = scanner.nextLine() ;
        for (int i = 0 ; i < ....) {
            if (...equals(replacementActor)) {
                System.out.println("Такой актер уже есть") ;
            } else {
                String newActor = person.setPersonSurname(surnameNewActor) ;
                listOfActors.add(newActor) ;
                }
            }
        }
    }
}
