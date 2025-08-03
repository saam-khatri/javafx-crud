package com.saam.desktop.database;

public class TableQueries {

    public static  String[] userTableFields = {
            "id INT PRIMARY KEY AUTO_INCREMENT",
            "name VARCHAR(100)",
            "email VARCHAR(100) UNIQUE",
            "password VARCHAR(255)",
            "role VARCHAR(50)",
            "dob DATE",
            "address TEXT",
            "status BOOLEAN",
            "images BLOB"
    };

}
