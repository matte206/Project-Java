package Models;

public class Staff {
	public int id_staff;
	public String name;
	public String gender;
	public String cccd;
	public String numberPhone;
	public String password;
	
	public Staff(Staff s) {
		id_staff = s.id_staff;
		name = s.name;
		gender = s.gender;
		cccd = s.cccd;
		numberPhone = s.numberPhone;
		password = s.password;
	}
	
	public Staff() {
		id_staff = -1;
		name = "";
		gender = "";
		cccd = "";
		numberPhone = "";
		password = "";
	}
}
