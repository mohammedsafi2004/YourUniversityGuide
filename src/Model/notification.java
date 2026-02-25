
package Model;

public class notification {
    private String message;
    private String type;  // نوع الإعلان (مثل تنبيه، إعلام، أو حدث)

    /**
     *
     * @param message
     * @param type
     */
    public notification(String message, String type) {
        this.message = message;
        this.type = type;
    }

    // getters and setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Notification [message=" + message + ", type=" + type + "]";
    }
}