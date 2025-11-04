package sio.devoir2magazine.controllers;
import javafx.collections.FXCollections;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.springframework.stereotype.Component;
import sio.devoir2magazine.entities.Article;
import sio.devoir2magazine.entities.Magazine;
import sio.devoir2magazine.services.*;

import java.net.URL;
import java.util.ResourceBundle;

@Component
public class Devoir2Controller implements Initializable {

    private Alert alert;
    private MagasineService magazineService;
    private ArticleService articleService;
    private PigisteService pigisteService;
    private SpecialiteService specialiteService;
    private PossederService possederService;
    private PossederIdService possederIdService;

    @FXML
    private Button btnAjouterArticle;
    @FXML
    private TableColumn tcNomSpecialite;
    @FXML
    private TextField txtMontantMagazine;
    @FXML
    private ComboBox cboChoixPigiste;
    @FXML
    private TableColumn tcNbPages;
    @FXML
    private Slider sldNbPages;
    @FXML
    private TableView tvMagazines;
    @FXML
    private TableColumn tcNumeroMagazine;
    @FXML
    private TableView tvArticles;
    @FXML
    private TextField txtMontantArticle;
    @FXML
    private TableColumn tcNomMagazine;
    @FXML
    private TableColumn tcNomPigiste;
    @FXML
    private TableColumn tcNomArticle;
    @FXML
    private TextField txtNomArticle;
    @FXML
    private TableColumn tcNumeroArticle;

    //jai un probleme avec la connexion  a la base

    public Devoir2Controller(MagasineService magazineService, ArticleService articleService, PigisteService pigisteService, SpecialiteService specialiteService, PossederService possederService, PossederIdService possederIdService) {
        this.magazineService = magazineService;
        this.articleService = articleService;
        this.pigisteService = pigisteService;
        this.specialiteService = specialiteService;
        this.possederService = possederService;
        this.possederIdService = possederIdService;
    }

    @FXML
    public void tvArticlesClicked(Event event) {
        // A vous de jouer

        //txtMontantArticle.

    }

    @FXML
    public void btnAjouterArticleClicked(Event event) {
        // A vous de jouer

        //pour lzs eerreur
        if(tvArticles.getSelectionModel().getSelectedItem() == null)
        {
            alert.setHeaderText("Veuillez selectionner un magazine");
            alert.showAndWait();
            return;
        }
        else if (txtNomArticle.getText().isEmpty())
        {
            alert.setHeaderText("Veuillez entrer un titre pour votre article");
            alert.showAndWait();
            return;
        }
        else {

            //pour ajouter
            Article article = new Article();
            article.setTitreArticle(txtNomArticle.getText());
            article.setNbFeuillets((int) sldNbPages.getValue());
            //article.setNumPig(pigisteService.findByIdPigiste(cboChoixPigiste.getValue()));
            //article.setNumMag(magazineService.findByIdMagazine(tvMagazines.getSelectionModel().getSelectedItem()));
            //articleService.addArticle(article);
        }

    }

    @FXML
    public void tvMagazinesClicked(Event event) {
        // A vous de jouer
        //tvMagazines.setItems(FXCollections.observableList(tvArticles.findByIdMagazine(tvArticles.getSelectionModel().getSelectedItem())));

        //tvArticles.setItems(FXCollections.observableList(magazineService.findByIdMagazine(tvMagazines.getSelectionModel().getSelectedItem())));


            Magazine magazine = (Magazine) tvMagazines.getSelectionModel().getSelectedItem();
            tvArticles.setItems(FXCollections.observableList(magazineService.findByIdMagazine(magazine)));



    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText("");

        // Le TableView des magazines
        tcNumeroMagazine.setCellValueFactory( new PropertyValueFactory<>("idMagazine"));
        tcNomMagazine.setCellValueFactory( new PropertyValueFactory<>("nomMagazine"));
        tcNomSpecialite.setCellValueFactory( new PropertyValueFactory<>("nomSpecialite"));

        // Le TableView des articles
        tcNumeroArticle.setCellValueFactory( new PropertyValueFactory<>("idArticle"));
        tcNomArticle.setCellValueFactory( new PropertyValueFactory<>("titreArticle"));
        tcNbPages.setCellValueFactory( new PropertyValueFactory<>("nbFeuillets"));
        tcNomPigiste.setCellValueFactory( new PropertyValueFactory<>("nomPigiste"));

        // A vous de jouer
        tvMagazines.setItems(FXCollections.observableList(magazineService.getAllMagazines()));

    }
}