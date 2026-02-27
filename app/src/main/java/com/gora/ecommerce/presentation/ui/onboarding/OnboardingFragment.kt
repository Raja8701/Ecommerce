package com.gora.ecommerce.presentation.ui.onboarding

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.gora.ecommerce.R
import com.gora.ecommerce.databinding.FragmentOnboadingBinding
/**
 * A simple [Fragment] subclass.
 * Use the [OnboardingFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class OnboardingFragment : Fragment(R.layout.fragment_onboading) {

    private var _binding: FragmentOnboadingBinding? = null
    private val binding get() = _binding!!

    private val param1: String by lazy { arguments?.getString(TITLE) ?: "" }
    private val param2: String by lazy { arguments?.getString(DESC) ?: ""}
    private val param3: Int by lazy { arguments?.getInt(IMAGE) ?: 0 }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate the layout for this fragment
        _binding = FragmentOnboadingBinding.inflate(inflater, container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.onboardingTitle.text = param1
        binding.onboardingDesc.text = param2
        param3?.let { binding.onboardingImage.setImageResource(it) }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {

        private const val TITLE = "title"
        private const val DESC = "description"
        private const val IMAGE = "image"

        @JvmStatic
        fun newInstance(item: OnboardingItems) =
            OnboardingFragment().apply {
                arguments = Bundle().apply {
                    putString(TITLE, item.title)
                    putString(DESC, item.description)
                    putInt(IMAGE, item.image)
                }
            }
    }
}