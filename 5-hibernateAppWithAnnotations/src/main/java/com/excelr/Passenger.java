package com.excelr;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Passenger {
	
	@Id
	@Column(name="pid")
	private int Passenger_id;
	private String pname;
	private String endtime;
	private double ticketfair;
	//PDC +PPC+pPSM+pgm+tostring()
	public Passenger(int passenger_id, String pname, String endtime, double ticketfair) {
		super();
		Passenger_id = passenger_id;
		this.pname = pname;
		this.endtime = endtime;
		this.ticketfair = ticketfair;
	}

	public int getPassenger_id() {
		return Passenger_id;
	}
	public void setPassenger_id(int passenger_id) {
		Passenger_id = passenger_id;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public String getEndtime() {
		return endtime;
	}
	public void setEndtime(String endtime) {
		this.endtime = endtime;
	}
	public double getTicketfair() {
		return ticketfair;
	}
	public void setTicketfair(double ticketfair) {
		this.ticketfair = ticketfair;
	}
	@Override
	public String toString() {
		return "Passenger [Passenger_id=" + Passenger_id + ", pname=" + pname + ", endtime=" + endtime + ", ticketfair="
				+ ticketfair + "]";
	}
	

}
