package com.devsuperior.desafio2.entities;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "tb_activity")
public class Activity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private double price;
    
    @ManyToMany
    @JoinTable(name = "tb_activity_participant",
            joinColumns = @JoinColumn(name = "activity_id"),
            inverseJoinColumns = @JoinColumn(name = "participant_id"))
    private Set<Participant> participants = new HashSet<>();
    
    @ManyToMany
    @JoinTable(name = "tb_activity_bloco",
            joinColumns = @JoinColumn(name = "activity_id"),
            inverseJoinColumns = @JoinColumn(name = "bloco_id"))
    private Set<Bloco> blocos = new HashSet<>();
    
    
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
    
    @OneToMany(mappedBy = "id.activity")
    private Set<ActivityParticipant> items = new HashSet<>();
    
    @OneToMany(mappedBy = "id.activity")
    private Set<ActivityBloco> itens_blocos = new HashSet<>();
    
    public Activity() {
    }

    public Activity(Long id, String name, String description, double price, Category category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
    }
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}


	public Set<ActivityParticipant> getItems() {
		return items;
	}

	public List<Participant> getParticipants() {
	    return items.stream().map(x -> x.getParticipant()).toList();
	}
	
	public Set<ActivityBloco> getItensBlocos() {
		return itens_blocos;
	}

	public List<Bloco> getBlocos() {
	    return itens_blocos.stream().map(x -> x.getBloco()).toList();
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
		Activity other = (Activity) obj;
		return Objects.equals(id, other.id);
	}
   
}
    
   
