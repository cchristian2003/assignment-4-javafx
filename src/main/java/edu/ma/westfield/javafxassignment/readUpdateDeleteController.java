package edu.ma.westfield.javafxassignment;

import edu.ma.westfield.javafxassignment.monsterdata.HorrorCharacter;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;

import java.io.IOException;

public class readUpdateDeleteController
{
    @FXML
    public Button btnUpdate;

    @FXML
    private Button btnCreate;

    @FXML
    private Button btnDelete;

    @FXML
    private ListView<HorrorCharacter> lstMonsters;

    @FXML
    public void onCreateMonsterClick() throws IOException
    {
        App.setRoot("createMonsterView");
    }

    @FXML
    public void initialize()
    {
        lstMonsters.setItems(AppState.getInstance().getMonsters());

        btnUpdate.disableProperty().bind(
                lstMonsters.getSelectionModel().selectedItemProperty().isNull()
        );

        btnDelete.disableProperty().bind(
                lstMonsters.getSelectionModel().selectedItemProperty().isNull()
        );
    }

    @FXML
    public void onDeleteClick()
    {
        ObservableList<HorrorCharacter> allMonsters = lstMonsters.getItems();
        ObservableList<HorrorCharacter> selectedRows = lstMonsters.getSelectionModel().getSelectedItems();

        for(HorrorCharacter hc : selectedRows)
        {
            lstMonsters.getItems().remove(hc);
        }
    }

    @FXML
    public void onEditClick() throws IOException
    {
        AppState.getInstance().monsterBeingEdited = lstMonsters.getSelectionModel().getSelectedItem();
        App.setRoot("createMonsterView");
    }

}

