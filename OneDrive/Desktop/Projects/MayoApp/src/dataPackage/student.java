package dataPackage;

import java.sql.Date;

import javafx.beans.property.SimpleObjectProperty;

public class student {
	private int id;
    private String firstname;
    private String secondname;
    private String phonenumber;
    private final SimpleObjectProperty<Date> startdate;
    private String group;
    private String  payed;
    private int lastUpdate;

    public int getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(int lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	// Constructor
    public student(int id, String firstname, String secondname, String phonenumber, Date startdate,String group, String  payed, int lastUpdate) {
        this.id = id;
        this.firstname = firstname;
        this.secondname = secondname;
        this.phonenumber = phonenumber;
        this.startdate = new SimpleObjectProperty<>(startdate);
        this.group=group;
        this.payed = payed;
        this.lastUpdate=lastUpdate;
    }

    // Getters and Setters
    public int getId() {
    	return id;
    	}
    
    public String getGroup() {
		return group;
	}

	public void setGroup(String group) {
		this.group = group;
	}

	public void setId(int id) { this.id = id; }

    public String getFirstname() { return firstname; }
    public void setFirstname(String firstname) { this.firstname = firstname; }

    public String getSecondname() { return secondname; }
    public void setSecondname(String secondname) { this.secondname = secondname; }

    public String getPhonenumber() { return phonenumber; }
    public void setPhonenumber(String phonenumber) { this.phonenumber = phonenumber; }

    public SimpleObjectProperty<Date> getDateDEntree() { return startdate; }
    public SimpleObjectProperty<Date> startdateProperty() {
        return startdate;
    }

    public String isPayed() { return payed; }
    public void setPayed(String  payed) { this.payed = payed; }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", firstname='" + firstname + '\'' +
                ", secondname='" + secondname + '\'' +
                ", phonenumber='" + phonenumber + '\'' +
                ", startdate=" + startdate +
                ", group="+group
                +
                ", payed=" + payed +
                '}';
    }
}
