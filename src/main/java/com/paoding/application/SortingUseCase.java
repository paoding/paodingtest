package com.paoding.application;

public interface SortingUseCase {
    String ORDER_ASC = "asc";
    String ORDER_DESC = "desc";

    int[] sort(int[] numbers, String order);
}
