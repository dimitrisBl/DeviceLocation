package com.example.devicelocation;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

import javax.xml.transform.Templates;

public class MainActivity extends AppCompatActivity {

    private TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        textView = findViewById(R.id.locationResult);
        DeviceLocation myDeviceLocation = new DeviceLocation(this);
        textView.setText("Your device latitude: "+SaveCoordinates.getDeviceLatitude());
    }
}
