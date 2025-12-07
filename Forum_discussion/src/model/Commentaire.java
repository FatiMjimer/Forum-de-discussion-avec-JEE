package model;


import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.PrePersist;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "commentaire")
public class Commentaire {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int id;
	    
	    private String message;
	    @Lob
		@Column(name = "importations")
		private byte[] importation;
	    @Temporal(TemporalType.TIMESTAMP)
	    private Date dateCreation;
	    
	    @ManyToOne
	    @JoinColumn(name = "forum_id")
	    private Forum forum;
	    
	    @ManyToOne
		@JoinColumn(name = "id_utilisateur")
		private Utilisateur utilisateur;
	    
	    @PrePersist
	    protected void onCreate() {
	        dateCreation = new Date(); 
	    }

		


		public Commentaire(int id, String message, byte[] importation, Date dateCreation, Forum forum,
				Utilisateur utilisateur) {
			super();
			this.id = id;
			this.message = message;
			this.importation = importation;
			this.dateCreation = dateCreation;
			this.forum = forum;
			this.utilisateur = utilisateur;
		}




		public Commentaire() {
			super();
		}

		public int getId() {
			return id;
		}

		public void setId(int id) {
			this.id = id;
		}

		public String getMessage() {
			return message;
		}

		public void setMessage(String message) {
			this.message = message;
		}

		public Date getDateCreation() {
			return dateCreation;
		}

		public void setDateCreation(Date dateCreation) {
			this.dateCreation = dateCreation;
		}

		public Forum getForum() {
			return forum;
		}

		public void setForum(Forum forum) {
			this.forum = forum;
		}



		public Utilisateur getUtilisateur() {
			return utilisateur;
		}



		public void setUtilisateur(Utilisateur utilisateur) {
			this.utilisateur = utilisateur;
		}




		public byte[] getImportation() {
			return importation;
		}




		public void setImportation(byte[] importation) {
			this.importation = importation;
		}




	
	    
	    

}
