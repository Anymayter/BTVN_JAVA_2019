public class notepad {
    private String content;

    public notepad() {
        content = "";
    }

    public void write(String text) {
        content += text;
    }

    public String read() {
        return content;
    }

    public void clear() {
        content = "";
    }
}
