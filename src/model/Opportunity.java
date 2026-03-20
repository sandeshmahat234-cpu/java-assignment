package model;

public class Opportunity {
    private int opportunityId;
    private String title;
    private String description;
    private String category;   // job, internship, scholarship
    private String location;
    private String deadline;
    private String postedBy;
    
    public Opportunity() {
		this.opportunityId = 0;
		this.title = "";
		this.description = "";
		this.category = "";
		this.location = "";
		this.deadline = "";
		this.postedBy = "";
	}
    
	public Opportunity(int opportunityId, String title, String description, String category, String location,
			String deadline, String postedBy) {
		this.opportunityId = opportunityId;
		this.title = title;
		this.description = description;
		this.category = category;
		this.location = location;
		this.deadline = deadline;
		this.postedBy = postedBy;
	}
	
	public Opportunity(Opportunity o) {
		this.opportunityId = o.opportunityId;
		this.title = o.title;
		this.description = o.description;
		this.category = o.category;
		this.location = o.location;
		this.deadline = o.deadline;
		this.postedBy = o.postedBy;
	}

	public int getOpportunityId() {
		return opportunityId;
	}

	public void setOpportunityId(int opportunityId) {
		this.opportunityId = opportunityId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getDeadline() {
		return deadline;
	}

	public void setDeadline(String deadline) {
		this.deadline = deadline;
	}

	public String getPostedBy() {
		return postedBy;
	}

	public void setPostedBy(String postedBy) {
		this.postedBy = postedBy;
	}

	@Override
	public String toString() {
		return "Opportunity [opportunityId=" + opportunityId + ", title=" + title + ", description=" + description
				+ ", category=" + category + ", location=" + location + ", deadline=" + deadline + ", postedBy="
				+ postedBy + "]";
	}
	
}