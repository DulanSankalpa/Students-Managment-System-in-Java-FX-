package Controller;

import Model.Students;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Properties;

public class methodpage {
    public TextField studentsid;
    public TextField studnetsname;
    public TextField stundetsage;
    public TextField stundetscity;
    public TextField stundetsstate;
    public TableView tblShowData;
    public TableColumn Collem_Students_Id;
    public TableColumn Collem_Students_Name;
    public TableColumn Collem_Students_Age;
    public TableColumn Collem_Students_City;
    public TableColumn Collem_Students_State;

    ArrayList<Students> StudentsList=new ArrayList<Students>();
    public void btnclick(ActionEvent actionEvent) {
        String STD_ID = studentsid.getText();
        String STD_NAME = studnetsname.getText();
        String STD_AGE = stundetsage.getText();
        String STD_CITY = stundetscity.getText();
        String STD_STATE = stundetsstate.getText();

         Students Students= new Students(STD_ID,STD_NAME,STD_CITY,STD_STATE,STD_AGE);
         StudentsList.add(Students);


        System.out.println(Students);
        lodButtong();
    }

    public void btnReaoadOnAction(ActionEvent actionEvent) {
        lodButtong();
    }

    private void lodButtong(){
        Collem_Students_Id.setCellValueFactory(new PropertyValueFactory<>("STD_ID"));
        Collem_Students_Name.setCellValueFactory(new PropertyValueFactory<>("STD_NAME"));
        Collem_Students_Age.setCellValueFactory(new PropertyValueFactory<>("STD_AGE"));
        Collem_Students_City.setCellValueFactory(new PropertyValueFactory<>("STD_CITY"));
        Collem_Students_State.setCellValueFactory(new PropertyValueFactory<>("STD_STATE"));
        ObservableList<Students> list = FXCollections.observableArrayList();

        StudentsList.forEach( Students ->{
            list.add(Students);
        });

        tblShowData.setItems(list);
    }
}
