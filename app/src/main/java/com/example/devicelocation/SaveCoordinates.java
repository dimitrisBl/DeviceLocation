package com.example.devicelocation;

import android.location.Location;

import java.util.ArrayList;

public class SaveCoordinates {

  private static  double  deviceLatitude;
  private static  double deviceLongitude;

  private ArrayList<Location> deviceCoordinatesList;

    public static double getDeviceLatitude() {
        return deviceLatitude;
    }

    public static void setDeviceLatitude(double deviceLatitude) {
        SaveCoordinates.deviceLatitude = deviceLatitude;
    }

    public static double getDeviceLongitude() {
        return deviceLongitude;
    }

    public static void setDeviceLongitude(double deviceLongitude) {
        SaveCoordinates.deviceLongitude = deviceLongitude;
    }
}
