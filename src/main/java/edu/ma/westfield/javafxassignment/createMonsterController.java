package edu.ma.westfield.javafxassignment;

import edu.ma.westfield.javafxassignment.monsterdata.Vampire;
import edu.ma.westfield.javafxassignment.monsterdata.Werewolf;
import edu.ma.westfield.javafxassignment.monsterdata.Zombie;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;
import java.time.LocalDate;

public class createMonsterController
{

    @FXML private Button btnCreate;

    @FXML private RadioButton rdoVampire;

    @FXML private RadioButton rdoWerewolf;

    @FXML private RadioButton rdoZombie;

    @FXML private TextField txtHP;

    @FXML private TextField txtName;

    @FXML private ToggleGroup type;

    @FXML private DatePicker dteRebirthDate;

    @FXML
    public void onCreateButtonClick() throws IOException
    {
        Toggle monsterSubtype = type.getSelectedToggle();
        String mName = txtName.getText();
        int mHP = Integer.parseInt(txtHP.getText());
        LocalDate mDate = dteRebirthDate.getValue();

        if(monsterSubtype == rdoVampire)
        {
            Vampire v = new Vampire(mName, mHP, mDate);
            AppState.getInstance().getMonsters().add(v);
        }

        if(monsterSubtype == rdoWerewolf)
        {
            Werewolf w = new Werewolf(mName, mHP, mDate);
            AppState.getInstance().getMonsters().add(w);
        }

        if(monsterSubtype == rdoZombie)
        {
            Zombie z = new Zombie(mName, mHP, mDate);
            AppState.getInstance().getMonsters().add(z);
        }

        App.setRoot("readUpdateDeleteView");
    }
}