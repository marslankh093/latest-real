package com.clean.aa;


import android.content.Context;
import android.widget.Toast;

public class MyUtils {

    // Constants: User Types
    public static final String USER_TYPE_GOOGLE = "Google"; // If user creates account using Google Login/SignIn method
    public static final String USER_TYPE_EMAIL = "Email";   // If user creates account using Email method
    public static final String USER_TYPE_PHONE = "Phone";   // If user creates account using Phone Login/SignIn method

    // Property Types
    public static final String[] propertyTypes = {"Homes", "Plots", "Commercial"};
    public static final String[] propertyTypesHomes = {"House", "Flat", "Upper Portion", "Lower Portion", "Farm House", "Room", "Penthouse"};
    public static final String[] propertyTypesPlots = {"Residential Plot", "Commercial Plot", "Agricultural Plot", "Industrial Plot", "Plot File", "Plot Form", "Other"};
    public static final String[] propertyTypesCommercial = {"Office", "Shop", "Warehouse", "Factory", "Building", "Other"};

    // Property Area Size Units
    public static final String[] propertyAreaSizeUnit = {"Square Feet", "Square Yards", "Square Meters", "Marla", "Kanal"};

    // Property Purpose
    public static final String PROPERTY_PURPOSE_ANY = "Any";
    public static final String PROPERTY_PURPOSE_SELL = "Sell";
    public static final String PROPERTY_PURPOSE_RENT = "Rent";

    /**
     *

     Log.d(POST_ADD_TAG, "onTabSelected: category: " + category);


     * A Function to show Toast
     *
     * @param context the context of activity/fragment from where this function will be called
     * @param message the message to be shown in the Toast
     */
    public static void toast(Context context, String message) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
    }


    private void propertyCategoryHomes() {}
    private void propertyCategoryPlots() {}
    private void propertyCategoryCommercial() {}
}
