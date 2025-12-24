package com.gorest.model;


import lombok.Data;

@Data
public class PostsPojo {
    private int id;
    private int user_id;
    private String title;
    private String body;
}
