package com.example.devicelocation;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.core.app.ActivityCompat;



public class DeviceLocation extends  Activity{

    private Activity activity;

    public static double latitude = 0.0;
    public double longitude = 0.0;


    public DeviceLocation(Activity activity) {
        this.activity = activity;
        new FetchCordinates().execute();

    }






    public class FetchCordinates extends AsyncTask<String, Integer, String> {
        ProgressDialog progDailog = null;

        private final int MY_PERMISSIONS_REQUEST_ACCESS_COARSE_LOCATION = 1;

        public DeviceLocationListener deviceLocationListener;
        private LocationManager mLocationManager;


        @SuppressLint("MissingPermission")

        @Override
        protected void onPreExecute() {

            deviceLocationListener = new DeviceLocationListener();
            mLocationManager = (LocationManager) activity.getSystemService(activity.getApplicationContext().LOCATION_SERVICE);

            mLocationManager = (LocationManager) activity.getSystemService(activity.getApplicationContext().LOCATION_SERVICE);
            ActivityCompat.requestPermissions(activity, new String[]
                    {Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION}, MY_PERMISSIONS_REQUEST_ACCESS_COARSE_LOCATION);

            mLocationManager.requestLocationUpdates(
                    LocationManager.NETWORK_PROVIDER, 0, 0,
                    deviceLocationListener);

            progDailog = new ProgressDialog(activity);
            progDailog.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public void onCancel(DialogInterface dialog) {
                    FetchCordinates.this.cancel(true);
                }
            });
            progDailog.setMessage("Loading...");
            progDailog.setIndeterminate(true);
            progDailog.setCancelable(true);
            progDailog.show();
        }

        @Override
        protected void onCancelled() {
            System.out.println("Cancelled by user!");
            progDailog.dismiss();
            mLocationManager.removeUpdates(deviceLocationListener);
        }

        @Override
        protected String doInBackground(String... params) {
            // TODO Auto-generated method stub
            while (latitude == 0.0) {
                SaveCoordinates.setDeviceLatitude(latitude);
                SaveCoordinates.setDeviceLongitude(longitude);
            }
            return null;
        }

        @Override
        protected void onPostExecute(String result) {
            progDailog.dismiss();
            Toast.makeText(activity,
                    "LATITUDE :" + latitude + " LONGITUDE :" + longitude,
                    Toast.LENGTH_LONG).show();
        }

    }

    public class DeviceLocationListener implements LocationListener {
      private  ProgressDialog progDailog = null;
        @Override
        public void onLocationChanged(Location location) {
            int lat = (int) location.getLatitude(); // * 1E6);
            int log = (int) location.getLongitude(); // * 1E6);
            int acc = (int) (location.getAccuracy());
            String info = location.getProvider();
            try {

                latitude = location.getLatitude();
                longitude = location.getLongitude();

                SaveCoordinates.setDeviceLatitude(latitude);
                SaveCoordinates.setDeviceLongitude(longitude);

            } catch (Exception e) {
                progDailog.dismiss();
                Toast.makeText(getApplicationContext(),"Unable to get Location"
                        , Toast.LENGTH_LONG).show();
            }
        }

        @Override
        public void onProviderDisabled(String provider) {
            Log.i("OnProviderDisabled", "OnProviderDisabled");
        }

        @Override
        public void onProviderEnabled(String provider) {
            Log.i("onProviderEnabled", "onProviderEnabled");
        }

        @Override
        public void onStatusChanged(String provider, int status,
                                    Bundle extras) {
            Log.i("onStatusChanged", "onStatusChanged");

        }
    }


}
