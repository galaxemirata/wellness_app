package com.collins.simba_wellnessapp

import android.content.Intent
import com.google.android.gms.ads.AdRequest
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {

//    a variable to store an Interstitial ad
    private var mInterstitialAd: InterstitialAd? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

//        Initialize this- prepares your app to load ads


        MobileAds.initialize(this)
//        find adview id
        val adView = findViewById<AdView>(R.id.adView)
//        requests AdMob for ads to load into your app
        val adRequest = AdRequest.Builder().build()
//        loads the ad
//        sends request to AdMob
        adView.loadAd(adRequest)

        loadInterstitialAd()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


//        finding ID's using finf view byiD from the layout
//        create a variable to store the button
        val recipe=findViewById<Button>(R.id.recipes)
//        set On Click listener
        recipe.setOnClickListener {
//            enable our intent
            val recipeIntent= Intent(applicationContext, HealthyRecipes::class.java)
            startActivity(recipeIntent)
            showInterstitialAd()

        }


//        Nutrition intent
        val nutrition=findViewById<Button>(R.id.advice)
        nutrition.setOnClickListener {
            val adviceIntent= Intent(applicationContext, NutritionalAdvice::class.java)
            startActivity(adviceIntent)
        }


//        meditation
        val meditation=findViewById<Button>(R.id.meditation)
        meditation.setOnClickListener {
            val meditationIntent= Intent(applicationContext,Meditation::class.java )
        startActivity(meditationIntent)
        }

//        Hydration exercise
        val hydration=findViewById<Button>(R.id.hydration)
        hydration.setOnClickListener {
            val hydrationIntent= Intent(applicationContext, HydrationAlert::class.java)
            startActivity(hydrationIntent)
        }


        val start=findViewById<Button>(R.id.start)
        start.setOnClickListener {
            val startIntent=Intent(applicationContext, StartExercise::class.java)
            startActivity(startIntent)
        }


        val motivation=findViewById< Button>(R.id.motivation)
        motivation.setOnClickListener {
            val motivationIntent= Intent(applicationContext, DailyMotivation::class.java)
            startActivity(motivationIntent)
        }

        val goals=findViewById< Button>(R.id.goals)
        goals.setOnClickListener {
            val goalsIntent= Intent(applicationContext, WeeklyGoals::class.java)
            startActivity(goalsIntent)
        }

        val progress=findViewById< Button>(R.id.progress)
        progress.setOnClickListener {
            val progressIntent= Intent(applicationContext, CheckProgress::class.java)
            startActivity(progressIntent)
        }


    }

    fun loadInterstitialAd() {
        val adRequest = AdRequest.Builder().build()

        InterstitialAd.load(
            this,
            "ca-app-pub-3940256099942544/1033173712", // Test ID
            adRequest,
            object : InterstitialAdLoadCallback() {

                override fun onAdLoaded(ad: InterstitialAd) {
                    mInterstitialAd = ad
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    mInterstitialAd = null
                }
            }
        )
    }
    //Show Interstitial ad
    fun showInterstitialAd() {
        if (mInterstitialAd != null) {
            mInterstitialAd?.show(this)
        }
    }

}