package com.example.lap3;

import androidx.annotation.NonNull;

public class note {

    String title;
    String content;
    String createdDate;

    void getSummary(){
        System.out.println(title+":"+content+"("+createdDate+")");
    }
}
