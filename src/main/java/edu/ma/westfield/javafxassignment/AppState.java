package edu.ma.westfield.javafxassignment;

import edu.ma.westfield.javafxassignment.monsterdata.HorrorCharacter;
import edu.ma.westfield.javafxassignment.monsterdata.Vampire;
import edu.ma.westfield.javafxassignment.monsterdata.Werewolf;
import edu.ma.westfield.javafxassignment.monsterdata.Zombie;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

public class AppState
{
    private static AppState instance;
    public HorrorCharacter monsterBeingEdited;

    private AppState() {}

    public static AppState getInstance() {
        if (instance == null) {
            instance = new AppState();
        }
        return instance;
    }

    private ObservableList<HorrorCharacter> monsters =  FXCollections.observableArrayList();
    {
            monsters.add(new Zombie("Frank", 250, LocalDate.of(1989, 10, 30)));
            monsters.add(new Zombie("Kevin", 1, LocalDate.of(2003, 12, 6)));
            monsters.add(new Werewolf("Fangbreath", 1000, LocalDate.of(2020, 6, 12)));
            monsters.add(new Vampire("Vlad", 340, LocalDate.of(1999, 4, 1)));
            monsters.add(new Werewolf("Jacob", 10, LocalDate.of(2011, 2, 28)));
            monsters.add(new Zombie("Crank", 600, LocalDate.of(2023, 8, 22)));
            monsters.add(new Vampire("Astarion", 50, LocalDate.of(1965, 7, 14)));
            monsters.add(new Vampire("Count Dracula", 1000, LocalDate.of(1920, 4, 27)));
    }

    public ObservableList<HorrorCharacter> getMonsters()
    {

        return monsters;
    }


}
