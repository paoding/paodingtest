package com.paoding.controller.dto;
public class SortResponse {
    private final int[] input; private final String order; private final int count; private final int[] sorted;
    public SortResponse(int[] input, String order, int[] sorted) { this.input=input; this.order=order; this.count=sorted.length; this.sorted=sorted; }
    public int[] getInput(){return input;} public String getOrder(){return order;} public int getCount(){return count;} public int[] getSorted(){return sorted;}
}
