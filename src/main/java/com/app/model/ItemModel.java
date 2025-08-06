package com.app.model;

public class ItemModel 
{
   int key;
   String item;
public ItemModel(int key, String item) {
	super();
	this.key = key;
	this.item = item;
}

public int getKey() {
	return key;
}
public void setKey(int key) {
	this.key = key;
}
public String getItem() {
	return item;
}
public void setItem(String item) {
	this.item = item;
}
}
