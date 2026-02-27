package com.gora.ecommerce.presentation.ui.onboarding

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.gora.ecommerce.R
import com.gora.ecommerce.databinding.ActivityOnboardingBinding
import androidx.core.content.edit
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayoutMediator
import com.gora.ecommerce.MainActivity

class OnboardingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingBinding

    private val listItems = listOf(OnboardingItems("Choose your Products",
        "Select your items effortlessly.Personalize your order your way.Fast, smooth, and hassle-free."
        ,R.drawable.purchase),
        OnboardingItems("Make Payment",
            "Review your order details and confirm everything is just right before proceeding." +
                    "Choose your preferred payment method and complete the transaction quickly and securely.",
            R.drawable.pay),
        OnboardingItems("Get your Order On time",
            "Get your order delivered right on schedule, fresh and hassle-free. We make sure everything reaches you on time, every time.",
            R.drawable.deliver))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.onboardingViewPager.adapter = OnboardingAdapter(this, listItems)
        //TabLayoutMediator(binding.indicator, binding.onboardingViewPager){_,_ ->}.attach()
        binding.onboardingViewPager.registerOnPageChangeCallback(
            object : ViewPager2.OnPageChangeCallback(){
                override fun onPageSelected(position: Int) {
                    binding.nextButton.text=if (position == listItems.size - 1) "Get Started" else "Next"
                }
            }
        )
        binding.nextButton.setOnClickListener{
            if(binding.onboardingViewPager.currentItem < listItems.size - 1){
                binding.onboardingViewPager.currentItem++
            }else{
                finishOnboarding()
            }
        }
        binding.skipButton.setOnClickListener{

            finishOnboarding()

        }
    }

    private fun finishOnboarding() {
        getSharedPreferences("gora_prefs", MODE_PRIVATE)
            .edit { putBoolean("first_launch", false) }

        startActivity(Intent(this,MainActivity::class.java))

        finish()

    }
}