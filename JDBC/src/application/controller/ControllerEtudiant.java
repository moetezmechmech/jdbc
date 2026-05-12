package application.controller;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;


import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import application.Etudiant;
import application.manager.EtudiantM;

public class ControllerEtudiant implements Initializable {

    // ===== Composants liés au FXML =====
    @FXML private TextField tfNom;
    @FXML private TextField tfPrenom;
    @FXML private RadioButton rbFemme;
    @FXML private RadioButton rbHomme;
    @FXML private ComboBox<String> cbFiliere;

    @FXML private TableView<Etudiant> tableView;
    @FXML private TableColumn<Etudiant, Integer> colId;
    @FXML private TableColumn<Etudiant, String>  colNom;
    @FXML private TableColumn<Etudiant, String>  colPrenom;
    @FXML private TableColumn<Etudiant, String>  colSexe;
    @FXML private TableColumn<Etudiant, String>  colFiliere;

    // ===== Manager pour les opérations CRUD =====
    private EtudiantM manager = new EtudiantM();

    // ===== Groupe de boutons radio pour le sexe =====
    private ToggleGroup sexeGroup = new ToggleGroup();

    // =========================================================
    // initialize : appelée automatiquement au lancement
    // =========================================================
    @Override
    public void initialize(URL url, ResourceBundle rb) {

        // Lier les RadioButton au même groupe
        rbFemme.setToggleGroup(sexeGroup);
        rbHomme.setToggleGroup(sexeGroup);
        rbHomme.setSelected(true); // sélection par défaut

        // Remplir le ComboBox des filières
        cbFiliere.setItems(FXCollections.observableArrayList(
            "DSI", "RSI", "SEM", "GL", "INFO"
        ));
        cbFiliere.getSelectionModel().selectFirst();

        // Configurer les colonnes du TableView
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        colSexe.setCellValueFactory(new PropertyValueFactory<>("sexe"));
        colFiliere.setCellValueFactory(new PropertyValueFactory<>("filiere"));

        // Charger la liste des étudiants au démarrage
        chargerListe();

        // Quand on clique sur une ligne → remplir les champs
        tableView.getSelectionModel().selectedItemProperty()
            .addListener((obs, ancien, nouveau) -> {
                if (nouveau != null) remplirChamps(nouveau);
            });
    }

    // =========================================================
    // AJOUTER un étudiant
    // =========================================================
    @FXML
    private void handleAjouter() {
        String nom     = tfNom.getText().trim();
        String prenom  = tfPrenom.getText().trim();
        String filiere = cbFiliere.getValue();
        String sexe    = rbFemme.isSelected() ? "Femme" : "Homme";

        if (nom.isEmpty() || prenom.isEmpty()) {
            showAlert("Erreur", "Nom et Prénom sont obligatoires !");
            return;
        }

        Etudiant e = new Etudiant(nom, prenom, sexe, filiere);
        boolean ok = manager.create(e);

        if (ok) {
            showAlert("Succès", "Etudiant ajouté avec succès !");
            viderChamps();
            chargerListe();
        } else {
            showAlert("Erreur", "Erreur lors de l'ajout !");
        }
    }

    // =========================================================
    // SUPPRIMER l'étudiant sélectionné
    // =========================================================
    @FXML
    private void handleSupprimer() {
        Etudiant selectionne = tableView.getSelectionModel().getSelectedItem();

        if (selectionne == null) {
            showAlert("Attention", "Veuillez sélectionner un étudiant !");
            return;
        }

        boolean ok = manager.delete(selectionne);

        if (ok) {
            showAlert("Succès", "Etudiant supprimé avec succès !");
            viderChamps();
            chargerListe();
        } else {
            showAlert("Erreur", "Erreur lors de la suppression !");
        }
    }

    // =========================================================
    // MODIFIER l'étudiant sélectionné
    // =========================================================
    @FXML
    private void handleModifier() {
        Etudiant selectionne = tableView.getSelectionModel().getSelectedItem();

        if (selectionne == null) {
            showAlert("Attention", "Veuillez sélectionner un étudiant !");
            return;
        }

        selectionne.setNom(tfNom.getText().trim());
        selectionne.setPrenom(tfPrenom.getText().trim());
        selectionne.setSexe(rbFemme.isSelected() ? "Femme" : "Homme");
        selectionne.setFiliere(cbFiliere.getValue());

        boolean ok = manager.update(selectionne);

        if (ok) {
            showAlert("Succès", "Etudiant modifié avec succès !");
            chargerListe();
        } else {
            showAlert("Erreur", "Erreur lors de la modification !");
        }
    }

    // =========================================================
    // Méthodes utilitaires privées
    // =========================================================

    // Charger et afficher tous les étudiants dans le TableView
    private void chargerListe() {
        List<Etudiant> liste = manager.findAll();
        ObservableList<Etudiant> data = FXCollections.observableArrayList(liste);
        tableView.setItems(data);
    }

    // Remplir les champs avec les données de l'étudiant cliqué
    private void remplirChamps(Etudiant e) {
        tfNom.setText(e.getNom());
        tfPrenom.setText(e.getPrenom());
        cbFiliere.setValue(e.getFiliere());
        if (e.getSexe().equals("Femme")) {
            rbFemme.setSelected(true);
        } else {
            rbHomme.setSelected(true);
        }
    }

    // Vider tous les champs du formulaire
    private void viderChamps() {
        tfNom.clear();
        tfPrenom.clear();
        rbHomme.setSelected(true);
        cbFiliere.getSelectionModel().selectFirst();
    }

    // Afficher une boîte de dialogue
    private void showAlert(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
