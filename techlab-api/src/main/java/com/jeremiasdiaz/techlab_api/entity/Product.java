package com.jeremiasdiaz.techlab_api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Private Long id;

    Private String name;
    Private Double price;
    Private String image;
    Private Long stock;
    Private String category;
    Private String description;
}
