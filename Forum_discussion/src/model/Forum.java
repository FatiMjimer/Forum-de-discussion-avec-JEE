package model;

import java.util.Date;
import java.util.List;

import javax.persistence.*;

@Entity
@Table(name = "forum")
public class Forum {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String titre;
	private String typeSujet;
	private String corpsSujet;
	@Lob
	@Column(name = "importation")
	private byte[] importation;
	@Temporal(TemporalType.TIMESTAMP)
	private Date datePublication;
	private int likes;
	private int dislikes;

	@ManyToOne
	@JoinColumn(name = "id_categorie")
	private Catégorie catégorie;

	@OneToMany(mappedBy = "forum")
	private List<Keyword> keywords;

	@OneToMany(mappedBy = "forum")
	private List<Commentaire> commentaires;

	@ManyToOne
	@JoinColumn(name = "id_utilisateur")
	private Utilisateur utilisateur;

	@PrePersist
	protected void onCreate() {
		datePublication = new Date();
	}

	public Forum(int id, String titre, String typeSujet, String corpsSujet, byte[] importation, Date datePublication,
			int likes, int dislikes, Catégorie catégorie, List<Keyword> keywords, List<Commentaire> commentaires,
			Utilisateur utilisateur) {
		super();
		this.id = id;
		this.titre = titre;
		this.typeSujet = typeSujet;
		this.corpsSujet = corpsSujet;
		this.importation = importation;
		this.datePublication = datePublication;
		this.likes = likes;
		this.dislikes = dislikes;
		this.catégorie = catégorie;
		this.keywords = keywords;
		this.commentaires = commentaires;
		this.utilisateur = utilisateur;
	}

	public Forum() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitre() {
		return titre;
	}

	public void setTitre(String titre) {
		this.titre = titre;
	}

	public String getTypeSujet() {
		return typeSujet;
	}

	public void setTypeSujet(String typeSujet) {
		this.typeSujet = typeSujet;
	}

	public String getCorpsSujet() {
		return corpsSujet;
	}

	public void setCorpsSujet(String corpsSujet) {
		this.corpsSujet = corpsSujet;
	}

	public Catégorie getCatégorie() {
		return catégorie;
	}

	public void setCatégorie(Catégorie catégorie) {
		this.catégorie = catégorie;
	}

	public List<Keyword> getKeywords() {
		return keywords;
	}

	public void setKeywords(List<Keyword> keywords) {
		this.keywords = keywords;
	}

	public List<Commentaire> getCommentaires() {
		return commentaires;
	}

	public void setCommentaires(List<Commentaire> commentaires) {
		this.commentaires = commentaires;
	}

	public Utilisateur getUtilisateur() {
		return utilisateur;
	}

	public void setUtilisateur(Utilisateur utilisateur) {
		this.utilisateur = utilisateur;
	}

	public Date getDatePublication() {
		return datePublication;
	}

	public void setDatePublication(Date datePublication) {
		this.datePublication = datePublication;
	}

	public int getLikes() {
		return likes;
	}

	public void setLikes(int likes) {
		this.likes = likes;
	}

	public int getDislikes() {
		return dislikes;
	}

	public void setDislikes(int dislikes) {
		this.dislikes = dislikes;
	}

	public byte[] getImportation() {
		return importation;
	}

	public void setImportation(byte[] importation) {
		this.importation = importation;
	}

	
}
