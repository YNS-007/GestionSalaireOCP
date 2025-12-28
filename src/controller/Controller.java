package controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.List;
import java.util.Optional;

import models.*;
import implementation.GestionEmployeDB;

public class Controller {

    // --- 1. Déclaration des composants FXML ---
    // Ces noms doivent correspondre aux fx:id du fichier FXML
    @FXML private TextField txtName;
    @FXML private TextField txtAge;
    @FXML private TextField txtDate;
    @FXML private TextField txtValue; // Sert pour : Chiffre d'Affaire, Heures ou Unités
    
    @FXML private ComboBox<String> comboType;
    @FXML private CheckBox checkRisque; // Case "Produit dangereux"
    
    @FXML private TableView<Employe> table;
    @FXML private TableColumn<Employe, Integer> colId;
    @FXML private TableColumn<Employe, String> colName;
    @FXML private TableColumn<Employe, Integer> colAge; // Nouvelle colonne ajoutée
    @FXML private TableColumn<Employe, String> colDate;
    @FXML private TableColumn<Employe, Double> colSalary;

    // Liste observable pour lier les données au tableau JavaFX
    private ObservableList<Employe> employeeList = FXCollections.observableArrayList();

    // --- 2. Initialisation ---
    @FXML
    public void initialize() {
        // Remplir la liste déroulante des types d'employés
        comboType.getItems().addAll("VENDEUR", "REPRESENTANT", "PRODUCTEUR", "MANUTENTIONNAIRE");
        
        // Lier les colonnes du tableau aux attributs de la classe Employe
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colAge.setCellValueFactory(new PropertyValueFactory<>("age")); // Liaison de l'âge
        colDate.setCellValueFactory(new PropertyValueFactory<>("dateEntree"));
        
        // Pour le salaire, on appelle la méthode calculerSalaire() dynamiquement
        colSalary.setCellValueFactory(cellData -> 
            new SimpleDoubleProperty(cellData.getValue().calculerSalaire()).asObject()
        );

        // Lier la liste de données au tableau
        table.setItems(employeeList);
        
        // Charger les données de la base dès le lancement
        afficherAction();
    }

    // --- 3. Méthodes d'Action (Boutons) ---

    @FXML
    private void ajouterAction() {
        try {
            // Vérification basique
            if (comboType.getValue() == null) {
                showAlert("Attention", "Veuillez sélectionner un type d'employé.");
                return;
            }

            // Récupération des données du formulaire
            String nom = txtName.getText();
            int age = Integer.parseInt(txtAge.getText());
            String date = txtDate.getText();
            String type = comboType.getValue();
            double value = Double.parseDouble(txtValue.getText()); // CA, Heures ou Unités
            boolean risk = checkRisque.isSelected();

            // Création de l'objet Employé selon le type sélectionné
            Employe emp = null;
            switch (type) {
                case "VENDEUR":
                    emp = new Vendeur(0, nom, age, date, value);
                    break;
                case "REPRESENTANT":
                    emp = new Representant(0, nom, age, date, value);
                    break;
                case "PRODUCTEUR":
                    // Si la case "Risque" est cochée, on crée un ProdARisque, sinon un Producteur normal
                    emp = risk ? new ProdARisque(0, nom, age, date, (int)value) 
                               : new Producteur(0, nom, age, date, (int)value);
                    break;
                case "MANUTENTIONNAIRE":
                    // Idem pour Manutentionnaire
                    emp = risk ? new ManutARisque(0, nom, age, date, (int)value) 
                               : new Manutentionnaire(0, nom, age, date, (int)value);
                    break;
            }

            // Enregistrement dans la base de données
            if (emp != null) {
                GestionEmployeDB.addEmployee(emp, type, value, risk);
                afficherAction(); // Mise à jour du tableau
                clearFields();    // Nettoyage du formulaire
            }

        } catch (NumberFormatException e) {
            showAlert("Erreur de format", "L'âge et la valeur doivent être des nombres entiers ou décimaux.");
        } catch (Exception e) {
            showAlert("Erreur", "Une erreur est survenue : " + e.getMessage());
        }
    }

    @FXML
    private void modifierAction() {
        // Demande de l'ID via une boîte de dialogue
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Modification");
        dialog.setHeaderText("Modifier un employé");
        dialog.setContentText("Entrez l'ID de l'employé à modifier :");

        Optional<String> result = dialog.showAndWait();
        result.ifPresent(idStr -> {
            try {
                int id = Integer.parseInt(idStr);
                
                // On récupère les nouvelles valeurs depuis les champs de texte
                String nom = txtName.getText();
                int age = Integer.parseInt(txtAge.getText());
                String date = txtDate.getText();
                double value = Double.parseDouble(txtValue.getText());
                boolean risk = checkRisque.isSelected();

                // Appel à la base de données pour la mise à jour
                GestionEmployeDB.updateEmployee(id, nom, age, date, value, risk);
                
                // Rafraîchir l'affichage
                afficherAction();
                clearFields();
                
            } catch (Exception e) {
                showAlert("Erreur", "Vérifiez l'ID et assurez-vous que les champs du formulaire sont remplis pour la modification.");
            }
        });
    }

    @FXML
    private void supprimerAction() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Suppression");
        dialog.setHeaderText("Supprimer un employé");
        dialog.setContentText("Entrez l'ID de l'employé à supprimer :");

        Optional<String> result = dialog.showAndWait();
        result.ifPresent(idStr -> {
            try {
                int id = Integer.parseInt(idStr);
                GestionEmployeDB.deleteEmployee(id);
                afficherAction();
            } catch (NumberFormatException e) {
                showAlert("Erreur", "L'ID doit être un nombre entier.");
            }
        });
    }

    @FXML
    private void afficherAction() {
        // Récupère la liste complète depuis la BDD et met à jour le TableView
        List<Employe> list = GestionEmployeDB.getAllEmployees();
        employeeList.setAll(list);
    }

    @FXML
    private void salaireMoyenAction() {
        // Calcule et affiche la moyenne
        double avg = GestionEmployeDB.getAverageSalary();
        showAlert("Statistiques", String.format("Le salaire moyen de l'entreprise est de : %.2f Dhs", avg));
    }

    // --- 4. Méthodes Utilitaires ---

    private void clearFields() {
        txtName.clear();
        txtAge.clear();
        txtDate.clear();
        txtValue.clear();
        comboType.setValue(null);
        checkRisque.setSelected(false);
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}