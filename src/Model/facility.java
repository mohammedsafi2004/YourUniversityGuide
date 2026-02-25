package Model;
public class facility {
    private String name;
    private String type;  // مثل الكلية أو القاعة الدراسية
    private String location;  // موقع المرفق

    public facility(String name, String type, String location) {
        this.name = name;
        this.type = type;
        this.location = location;
    }

    // getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    @Override
    public String toString() {
        return "Facility [name=" + name + ", type=" + type + ", location=" + location + "]";
    }
}