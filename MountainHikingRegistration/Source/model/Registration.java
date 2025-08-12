package Source.model;

import java.io.Serializable;

// Implement serializable interface to work with ObjectOutputStream
public class Registration implements Serializable{
    private static final long serialVersionUID = 1L;
    private String id, name, phone, email, mountain, tuition;

    public String getEmail() {
        return email;
    }

    public String getMountain() {
        return mountain;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getTuition() {
        return tuition;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setMountain(String mountain) {
        this.mountain = mountain;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setTuition(String tuition) {
        this.tuition = tuition;
    }
}
