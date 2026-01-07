package controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Etudiant;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;
import java.util.List;

public class StudentController {
    @FXML private TextField txtNom, txtPrenom, txtAge, txtEmail;
    @FXML private TableView<Etudiant> tableEtudiants;
    @FXML private TableColumn<Etudiant, Integer> colId, colAge;
    @FXML private TableColumn<Etudiant, String> colNom, colPrenom, colEmail;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        colAge.setCellValueFactory(new PropertyValueFactory<>("age"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        loadStudents();
    }

    @FXML
    private void handleAjouter() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Etudiant e = new Etudiant(txtNom.getText(), txtPrenom.getText(),
                    Integer.parseInt(txtAge.getText()), txtEmail.getText());
            session.save(e);
            tx.commit();
            loadStudents();
            clearFields();
        }
    }

    private void loadStudents() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<Etudiant> list = session.createQuery("from Etudiant", Etudiant.class).list();
            tableEtudiants.setItems(FXCollections.observableArrayList(list));
        }
    }

    private void clearFields() {
        txtNom.clear(); txtPrenom.clear(); txtAge.clear(); txtEmail.clear();
    }
}