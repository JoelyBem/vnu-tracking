package com.vnu.trak_in.builder;

import com.github.javafaker.Faker;

abstract public class AbstractBuilder<T> {
    protected Faker faker = new Faker();

    public abstract T build();
}
