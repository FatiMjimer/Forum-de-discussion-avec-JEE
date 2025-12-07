package model;

import java.util.List;

import javax.persistence.*;

@Entity
@Table(name = "keyword")
public class Keyword {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String nom;

	@ManyToOne
	@JoinColumn(name = "forum_id")
	private Forum forum;
	
	

	@ManyToOne
    @JoinColumn(name = "catégorie_id")
    private Catégorie catégorie;
	
	

	public Keyword(int id, String nom, Forum forum, Catégorie catégorie) {
		super();
		this.id = id;
		this.nom = nom;
		this.forum = forum;
		this.catégorie = catégorie;
	}

	public Keyword() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public Forum getForum() {
		return forum;
	}

	public void setForum(Forum forum) {
		this.forum = forum;
	}

	public Catégorie getCatégorie() {
		return catégorie;
	}

	public void setCatégorie(Catégorie catégorie) {
		this.catégorie = catégorie;
	}



}
