import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

public class Show {
    private String title;
    private Integer duration;
    private Director director;
    private ArrayList<Actor> listOfActors;
    private ArrayList<Director> listOfDirectors ;

    Scanner scanner = new Scanner(System.in) ;


    protected Show(String title, Integer duration, ArrayList<Actor> listOfActors, ArrayList<Director> listOfDirectors) {
        this.title = title;
        this.duration = duration;
        this.listOfActors = listOfActors;
        this.listOfDirectors = listOfDirectors ;
    }


    public void showAllActors() {
        System.out.println(listOfActors);
    }


    public void addNewActor() {
        System.out.println("Введите имя, фамилию, рост и гендер актера: ");
        String newName = scanner.nextLine();
        String newSurname = scanner.nextLine();
        Integer newHeight = scanner.nextInt();
        scanner.nextLine() ;
        Gender newGender = Gender.valueOf(scanner.nextLine().toUpperCase()) ;
        Actor newActor = new Actor(newName, newSurname,newGender, newHeight) ;
            if (listOfActors.contains(newActor)) {
                System.out.println("Такой актер уже есть");
            } else {
                listOfActors.add(newActor);
                System.out.println("Актер добавлен") ;
            }

    }

    public void changeActor() {
        System.out.println("Введите имя, фамилию, рост и гендер нового актёра: ");
        String newName = scanner.nextLine();
        String newSurname = scanner.nextLine();
        Integer newHeight = scanner.nextInt();
        scanner.nextLine(); // Для очистки буфера ввода
        Gender newGender = Gender.valueOf(scanner.nextLine().toUpperCase());

        System.out.println("Введите фамилию того, кого он заменяет: ");
        String replacementActor = scanner.nextLine();

        boolean actorFound = false ;

        for (int i = 0; i < listOfActors.size() ; i++) {
            Actor actor = listOfActors.get(i) ;
            if (actor.surname.equals(replacementActor)) {
                listOfActors.set(i, new Actor(newName, newSurname,newGender,newHeight )) ;
                actorFound = true ;
                break ;
            }
        }

        if (!actorFound) {
            System.out.println("Актер с такой фамилией не найден") ;
        }
    }

    public void infoDirector() {
        System.out.println("Введите имя, фамилию , гендер, рост режисера и количество поставленных спектаклей:") ;
        String nameDirector = scanner.nextLine() ;
        String surnameDirector = scanner.nextLine() ;
        Gender genderGender = Gender.valueOf(scanner.nextLine().toUpperCase()) ;
        Integer heightDirector = scanner.nextInt() ;
        scanner.nextLine() ;
        Integer numberOfShowsDirector = scanner.nextInt() ;
        scanner.nextLine() ;
        Director newDirector = new Director(nameDirector, surnameDirector, genderGender, heightDirector, numberOfShowsDirector) ;

        if (listOfDirectors.contains(newDirector)) {
            System.out.println("Такой режисер уже есть");
        } else {
            listOfDirectors.add(newDirector);
            System.out.println("Режисер добавлен") ;
        }
    }
}