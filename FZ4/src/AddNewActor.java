import java.util.ArrayList;
import java.util.Scanner ;


public class AddNewActor {

Scanner scanner = new Scanner(System.in) ;
private ArrayList<Actor> listOfActors ;
private ArrayList<Director> listOfDirectors ;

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
