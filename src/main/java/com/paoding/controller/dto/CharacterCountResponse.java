package com.paoding.controller.dto;
public class CharacterCountResponse { private final String text; private final int count; public CharacterCountResponse(String text,int count){this.text=text;this.count=count;} public String getText(){return text;} public int getCount(){return count;} }
