package com.sammy.bookbackend.mappers;


public interface Mapper<A, B> {

    B mapTo(A a);

    A mapFrom(B b);
}
