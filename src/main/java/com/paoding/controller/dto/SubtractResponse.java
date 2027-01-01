package com.paoding.controller.dto;
public class SubtractResponse { private final int a; private final int b; private final long difference; public SubtractResponse(int a,int b,long difference){this.a=a;this.b=b;this.difference=difference;} public int getA(){return a;} public int getB(){return b;} public long getDifference(){return difference;} }
