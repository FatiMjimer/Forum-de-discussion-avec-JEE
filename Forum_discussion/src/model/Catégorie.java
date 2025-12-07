package model;

import java.util.List; 

import javax.persistence.*;


@Entity
@Table(name = "categorie")
public class Catégorie {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String nom;
	private String description;
	

	@OneToMany(mappedBy = "catégorie")
	private List<Keyword> keyword;
	@OneToMany(mappedBy = "catégorie")
	private List<Forum> forum;

	

	

	public Catégorie(int id, String nom, String description, List<Keyword> keyword, List<Forum> forum) {
		super();
		this.id = id;
		this.nom = nom;
		this.description = description;
		this.keyword = keyword;
		this.forum = forum;
	}

	public Catégorie() {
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

	public List<Forum> getForum() {
		return forum;
	}

	public void setForum(List<Forum> forum) {
		this.forum = forum;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public List<Keyword> getKeyword() {
		return keyword;
	}

	public void setKeyword(List<Keyword> keyword) {
		this.keyword = keyword;
	}

	
	
	
	

}
