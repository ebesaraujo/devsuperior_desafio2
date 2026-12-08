package com.devsuperior.desafio2.entities;

import java.time.Instant;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_activity_bloco")
public class ActivityBloco {
	
	 @EmbeddedId
	 private ActivityBlocoPK id = new ActivityBlocoPK();

	 public ActivityBloco() {
	 }

	 public ActivityBloco(Activity activity, Bloco bloco) {
		id.setActivity(activity);
		id.setBloco(bloco);
	 }
	 
	 @Column(columnDefinition = "TIMESTAMP WITHOUT TIME ZONE")
	 private Instant start;
	    
	 @Column(columnDefinition = "TIMESTAMP WITHOUT TIME ZONE")
	 private Instant finish;

	 public Activity getActivity() {
		 return id.getActivity();
	 }

	 public void setActivity(Activity activity) {
		 id.setActivity(activity);;
	 }
	 
	 public Bloco getBloco() {
		 return id.getBloco();
	 }

	 public void setBloco(Bloco bloco) {
		 id.setBloco(bloco);
	 }

	 public Instant getStart() {
		 return start;
	 }

	 public void setStart(Instant start) {
		 this.start = start;
	 }

	 public Instant getFinish() {
		 return finish;
	 }

	public void setFinish(Instant finish) {
		this.finish = finish;
	}
		
	 @Override
	 public int hashCode() {
		return Objects.hash(id);
	 }

	 @Override
	 public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ActivityBloco other = (ActivityBloco) obj;
		return Objects.equals(id, other.id);
	 }

	 
}
