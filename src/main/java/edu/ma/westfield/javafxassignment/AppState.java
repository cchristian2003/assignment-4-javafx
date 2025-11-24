package edu.ma.westfield.javafxassignment;

import edu.ma.westfield.javafxassignment.monsterdata.HorrorCharacter;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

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

    public ObservableList<HorrorCharacter> getMonsters()
    {

        return monsters;
    }


}
