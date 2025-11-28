package com.example.recview;

public class datamodule {

    int image;
    String title;

    public datamodule(int image, String title) {
        this.image = image;
        this.title = title;
    }

    public int getImage() {
        return image;
    }

    public String getTitle() {
        return title;
    }
}
