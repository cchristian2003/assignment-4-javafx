package edu.ma.westfield.javafxassignment;

import edu.ma.westfield.javafxassignment.monsterdata.Vampire;
import edu.ma.westfield.javafxassignment.monsterdata.Werewolf;
import edu.ma.westfield.javafxassignment.monsterdata.Zombie;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class createMonsterController
{

    @FXML private Button btnCreate;

    @FXML private RadioButton rdoVampire;

    @FXML private RadioButton rdoWerewolf;

    @FXML private RadioButton rdoZombie;

    @FXML private TextField txtHP;

    @FXML private TextField txtName;

    @FXML private ToggleGroup type;

    @FXML
    public void onCreateButtonClick()
    {
        Toggle monsterSubtype = type.getSelectedToggle();
        String mName = txtName.getText();
        int mHP = Integer.parseInt(txtHP.getText());

        if(monsterSubtype == rdoVampire)
        {
            Vampire v = new Vampire(mName, mHP);
            System.out.println(v.toString());
        }

        if(monsterSubtype == rdoWerewolf)
        {
            Werewolf w = new Werewolf(mName, mHP);
            System.out.println(w.toString());
        }

        if(monsterSubtype == rdoZombie)
        {
            Zombie z = new Zombie(mName, mHP);
            System.out.println(z.toString());
        }
    }
}