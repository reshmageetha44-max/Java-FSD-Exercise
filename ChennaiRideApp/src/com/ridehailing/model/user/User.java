package com.ridehailing.model.user;
import com.ridehailing.model.common.Location;
public abstract class User {
 private final String id,name,phone; private Location location; private int ratingCount,ratingTotal;
 protected User(String id,String n,String p,Location l){if(n==null||n.isBlank()||p==null||!p.matches("\\+91 \\d{5} \\d{5}"))throw new IllegalArgumentException("Enter name and phone as +91 98401 23456");this.id=id;name=n;phone=p;location=l;}
 public abstract String getRole(); public String id(){return id;} public String name(){return name;} public Location location(){return location;} protected final void moveTo(Location l){location=l;}
 public void receiveRating(int stars){if(stars<1||stars>5)throw new IllegalArgumentException("Rating must be 1-5");ratingCount++;ratingTotal+=stars;}
 public double getAverageRating(){return ratingCount==0?5.0:(double)ratingTotal/ratingCount;} public int ratingCount(){return ratingCount;}
 public final boolean equals(Object o){return o instanceof User u&&id.equals(u.id);} public final int hashCode(){return id.hashCode();}
}
