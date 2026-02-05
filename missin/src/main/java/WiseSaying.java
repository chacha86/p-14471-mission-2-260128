public class WiseSaying {


    int id ;
    String author ;
    String content;

    public int getId() {
        return id;
    }

    public String getAuthor() {
        return author;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "WiseSaying{" +
                "id=" + id +
                ", author='" + author + '\'' +
                ", content='" + content + '\'' +
                '}';
    }
}
