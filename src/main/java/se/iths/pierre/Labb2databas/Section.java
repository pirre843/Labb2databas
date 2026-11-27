package se.iths.pierre.Labb2databas;

public class Section {
    static void main(String[] args) {


        //konstruktor

    }

    private int sectionId;
    private String sectionName;

    public Section(int sectionId, String sectionName) {
        this.sectionId = sectionId;
        this.sectionName = sectionName;

    }

    public int getSectionid() {
        return sectionId;
    }

    public String getsectionName() {
        return sectionName;
    }

}





