package model;

public class Bookmark {
    private int bookmarkId;
    private int userId;
    private int opportunityId;
    private String savedDate;
    
    public Bookmark() {
		this.bookmarkId = 0;
		this.userId = 0;
		this.opportunityId = 0;
		this.savedDate = "";
	}
    
	public Bookmark(int bookmarkId, int userId, 
			int opportunityId, String savedDate) {
		this.bookmarkId = bookmarkId;
		this.userId = userId;
		this.opportunityId = opportunityId;
		this.savedDate = savedDate;
	}
	public Bookmark(Bookmark b) {
		this.bookmarkId = b.bookmarkId;
		this.userId = b.userId;
		this.opportunityId = b.opportunityId;
		this.savedDate = b.savedDate;
	}

	public int getBookmarkId() {
		return bookmarkId;
	}

	public void setBookmarkId(int bookmarkId) {
		this.bookmarkId = bookmarkId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public int getOpportunityId() {
		return opportunityId;
	}

	public void setOpportunityId(int opportunityId) {
		this.opportunityId = opportunityId;
	}

	public String getSavedDate() {
		return savedDate;
	}

	public void setSavedDate(String savedDate) {
		this.savedDate = savedDate;
	}

	@Override
	public String toString() {
		return "Bookmark [bookmarkId=" + bookmarkId + ", userId=" + userId + ", opportunityId=" + opportunityId
				+ ", savedDate=" + savedDate + "]";
	}
}