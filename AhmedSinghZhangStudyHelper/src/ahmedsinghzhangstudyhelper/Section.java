package ahmedsinghzhangstudyhelper;

public class Section {

    private String title;
    private String content;

    public Section() {
        title = "blank";
        content = "blank";
    }

    public Section(String title, String content) {
        this();
        this.title = title;
        this.content = content;
    }

}
