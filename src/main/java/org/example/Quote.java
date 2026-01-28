package org.example;

public class Quote {
    public int id;
    public String quote;
    public String quoter;

    public Quote(int id, String quote, String quoter) {
        this.id = id;
        this.quote = quote;
        this.quoter = quoter;
    }

    public String getInfo() {
        return this.id + " / " + this.quoter + " / " + this.quote;
    }
}
