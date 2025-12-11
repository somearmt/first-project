import java.util.ArrayList;

public class Show {
    protected String title;
    protected int duration;
    protected Director director;
    protected ArrayList<Actor> listOfActors;

    public Show(String title, int duration, Director director) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = new ArrayList<>();
    }

    public void addActor(Actor actor) {
        if (listOfActors.contains(actor)) {
            System.out.println("Предупреждение: актер " + actor + " уже есть в спектакле!");
            return;
        }
        listOfActors.add(actor);
    }

    public void printActors() {
        System.out.println("Актеры в спектакле \"" + title + "\":");
        for (Actor actor : listOfActors) {
            System.out.println("  - " + actor);
        }
    }

    public void replaceActor(Actor newActor, String surnameToReplace) {
        boolean found = false;
        for (int i = 0; i < listOfActors.size(); i++) {
            if (listOfActors.get(i).getSurname().equals(surnameToReplace)) {
                listOfActors.set(i, newActor);
                found = true;
                System.out.println("Актер " + surnameToReplace + " заменен на " + newActor.getName() + " " + newActor.getSurname());
                break;
            }
        }
        if (!found) {
            System.out.println("Предупреждение: актер с фамилией " + surnameToReplace + " не найден!");
        }
    }

    public void printDirectorInfo() {
        System.out.println("Режиссер спектакля \"" + title + "\": " + director.getName() + " " + director.getSurname());
    }

    @Override
    public String toString() {
        return title + " (" + duration + " мин)";
    }

    // Геттеры для доступа к полям
    public String getTitle() { return title; }
    public int getDuration() { return duration; }
    public Director getDirector() { return director; }
    public ArrayList<Actor> getListOfActors() { return listOfActors; }
}