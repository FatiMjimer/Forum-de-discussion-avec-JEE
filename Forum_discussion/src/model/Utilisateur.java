package model;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "utilisateurs")
public class Utilisateur {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "nom_utilisateur", unique = true)
    private String nomUtilisateur;
	private String email;
	private String password;
	
	@OneToMany(mappedBy = "utilisateur")
    private List<Forum> forums;
	
	@OneToMany(mappedBy = "utilisateur")
    private List<Commentaire> commentaires;

	public Utilisateur(int id, String nomUtilisateur, String email, String password, List<Forum> forums,
			List<Commentaire> commentaires) {
		super();
		this.id = id;
		this.nomUtilisateur = nomUtilisateur;
		this.email = email;
		this.password = password;
		this.forums = forums;
		this.commentaires = commentaires;
	}
	public Utilisateur() {
		super();
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNomUtilisateur() {
		return nomUtilisateur;
	}
	public void setNomUtilisateur(String nomUtilisateur) {
		this.nomUtilisateur = nomUtilisateur;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public List<Forum> getForums() {
		return forums;
	}
	public void setForums(List<Forum> forums) {
		this.forums = forums;
	}
	public List<Commentaire> getCommentaires() {
		return commentaires;
	}
	public void setCommentaires(List<Commentaire> commentaires) {
		this.commentaires = commentaires;
	}
	
	

}
