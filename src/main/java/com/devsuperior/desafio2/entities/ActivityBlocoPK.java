package com.devsuperior.desafio2.entities;

import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.util.Objects;


@Embeddable
public class ActivityBlocoPK {
	
	@ManyToOne
    @JoinColumn(name = "activity_id")
    private Activity activity;

    @ManyToOne
    @JoinColumn(name = "bloco_id")
    private Bloco bloco;

	public ActivityBlocoPK() {
	}

	public Activity getActivity() {
		return activity;
	}

	public void setActivity(Activity activity) {
		this.activity = activity;
	}

	public Bloco getBloco() {
		return bloco;
	}

	public void setBloco(Bloco bloco) {
		this.bloco = bloco;
	}

	@Override
	public int hashCode() {
		return Objects.hash(activity, bloco);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ActivityBlocoPK other = (ActivityBlocoPK) obj;
		return Objects.equals(activity, other.activity) && Objects.equals(bloco, other.bloco);
	}
    
    

}
