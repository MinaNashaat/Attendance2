package com.mina.attendance;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

public class BaseActivity extends AppCompatActivity {
    private static InterstitialAd mInterstitialAd;
    private static int navigationCount = 0;
    private static final int NAVIGATION_THRESHOLD = 10; // Show ad every 10 navigations

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_base);
        MobileAds.initialize(this, initializationStatus -> {});

        // Load the ad only if it's null
        if (mInterstitialAd == null) {
            loadInterstitialAd();
        }
    }
    private void loadInterstitialAd() {
        AdRequest adRequest = new AdRequest.Builder().build();
        InterstitialAd.load(this, getString(R.string.interstitial), adRequest, new InterstitialAdLoadCallback() {
            @Override
            public void onAdLoaded(InterstitialAd interstitialAd) {
                mInterstitialAd = interstitialAd;
            }

            @Override
            public void onAdFailedToLoad(com.google.android.gms.ads.LoadAdError adError) {
                mInterstitialAd = null;
            }
        });
    }

    // Show Ad if Navigation Count Reaches Threshold
    protected void checkAndShowAd() {

        navigationCount++;
        Log.d("asd",navigationCount+"");
        if (navigationCount >= NAVIGATION_THRESHOLD && mInterstitialAd != null) {
            mInterstitialAd.show(this);
            navigationCount = 0; // Reset the counter after showing the ad

            mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                @Override
                public void onAdDismissedFullScreenContent() {
                    mInterstitialAd = null; // Clear the ad reference
                    loadInterstitialAd(); // Load a new ad
                }

                @Override
                public void onAdFailedToShowFullScreenContent(com.google.android.gms.ads.AdError adError) {
                    loadInterstitialAd();
                }
            });
        }
    }
    protected void showAd(){
        if (mInterstitialAd != null) {
            mInterstitialAd.show(this);

            mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                @Override
                public void onAdDismissedFullScreenContent() {
                    mInterstitialAd = null; // Clear the ad reference
                    loadInterstitialAd(); // Load a new ad
                }

                @Override
                public void onAdFailedToShowFullScreenContent(com.google.android.gms.ads.AdError adError) {

                }
            });
        }
    }
    protected void exit(){
        AlertDialog.Builder alertDialog = new AlertDialog.Builder(this);
        alertDialog.setTitle("خروج")
                .setMessage("هل تريد الخروج من التطبيق ؟")
                .setCancelable(true)
                .setPositiveButton("نعم", (dialogInterface, i) -> finishAffinity())
                .setNegativeButton("لا", (dialogInterface, i) -> dialogInterface.dismiss())
                .create()
                .show();
    }
}