package com.languagefundamentals.methods;

public class BugTracker {
	int getBuid;
	String getApplicationName;
	String getBugTitle;
	String getSeverity;
	String getPriority;
	String getStatus;
	String getAssignedDeveloper;
	private int bugid;
	private String assignTodeveloper;
	

	public static void main(String[] args) {
		BugTracker bt = new BugTracker();
		bt.getBuid = 188;
		bt.getApplicationName = "VCUBE";
		bt.getBugTitle = "BUTTON NOT WORKING";
		bt.getSeverity = "HIGH";
		bt.getPriority="p1";
		bt.getStatus = "PENDING";
		bt.getAssignedDeveloper="NOT ASSIGNED";
		
     bt.displayBugSummary();
	}
	

	int getBuid() {
		return getBuid;
	}

	String getApplicationName() {
		return getApplicationName;
	}

	String getBugTitle() {
		return getBugTitle;
	}

	String getSeverity() {
		return getSeverity;
	}
	String getPriority() {
		return getPriority;
	}

	String getStatus() {
		return getStatus;
	}

	String getAssignedDeveloper() {
		return getAssignedDeveloper;
	}
	
	void assignedTodeveloper(int bugid,String developerName) 
	{
		if(this.bugid==bugid) {
			this.assignTodeveloper=developerName;
			updateStatus("in development");
		}
	}

	private void updateStatus(String newstatus) {
		
		getStatus=newstatus;
	}
	void displayBugSummary(){
		System.out.println("BUG ID :"+getBuid);
		System.out.println("APPLICATION NAME :"+getApplicationName);
		System.out.println("TITLE :"+getBugTitle);
		System.out.println("SEVERITY :"+getSeverity);
		System.out.println("PRIORITY :"+getPriority);
		System.out.println("STATUS :"+getStatus);
		System.out.println("ASSIGNED DEVELOPER :"+getAssignedDeveloper);
	}
}
