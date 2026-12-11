package com.ridehailing.model.common;
import java.util.Objects;
public final class Location {
 private final String name; private final double latitude,longitude;
 public Location(String n,double lat,double lon){if(n==null||n.isBlank()||lat < -90||lat>90||lon < -180||lon>180)throw new IllegalArgumentException("Invalid location");name=n;latitude=lat;longitude=lon;}
 public String name(){return name;} public double latitude(){return latitude;} public double longitude(){return longitude;}
 public double distanceTo(Location o){double a=Math.toRadians(o.latitude-latitude),b=Math.toRadians(o.longitude-longitude);double x=Math.sin(a/2)*Math.sin(a/2)+Math.cos(Math.toRadians(latitude))*Math.cos(Math.toRadians(o.latitude))*Math.sin(b/2)*Math.sin(b/2);return 6371*2*Math.atan2(Math.sqrt(x),Math.sqrt(1-x));}
 public boolean isWithinKm(Location o,double km){return distanceTo(o)<=km;}
 public Location pointTowards(Location d,double f,String n){return new Location(n,latitude+(d.latitude-latitude)*f,longitude+(d.longitude-longitude)*f);}
 public boolean equals(Object o){return o instanceof Location l && Math.abs(latitude-l.latitude)<1e-7&&Math.abs(longitude-l.longitude)<1e-7;}
 public int hashCode(){return Objects.hash(Math.round(latitude*1e7),Math.round(longitude*1e7));}
 public String toString(){return name;}
}
