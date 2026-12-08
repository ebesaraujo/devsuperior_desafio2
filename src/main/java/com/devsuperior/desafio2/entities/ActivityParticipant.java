package com.devsuperior.desafio2.entities;

import java.util.Objects;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_activity_participant")
public class ActivityParticipant {
	
	 @EmbeddedId
	 private ActivityParticipantPK id = new ActivityParticipantPK();

	 public ActivityParticipant() {
	 }

	 public ActivityParticipant(Activity activity, Participant participant) {
		id.setActivity(activity);
		id.setParticipant(participant);
	 }

	 public Activity getActivity() {
		 return id.getActivity();
	 }

	 public void setActivity(Activity activity) {
		 id.setActivity(activity);;
	 }
	 
	 public Participant getParticipant() {
		 return id.getParticipant();
	 }

	 public void setParticipant(Participant participant) {
		 id.setParticipant(participant);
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
		ActivityParticipant other = (ActivityParticipant) obj;
		return Objects.equals(id, other.id);
	 }
	 
	 
}
