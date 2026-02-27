package com.gora.ecommerce.presentation.ui.onboarding

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class OnboardingAdapter(activity: OnboardingActivity,
                        private val listItems: List<OnboardingItems>): FragmentStateAdapter(activity) {
    override fun getItemCount(): Int {
        return listItems.size
    }

    override fun createFragment(position: Int): Fragment {
        return OnboardingFragment.newInstance(listItems[position])
    }
}