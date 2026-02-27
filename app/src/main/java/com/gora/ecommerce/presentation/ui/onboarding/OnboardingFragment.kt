package com.gora.ecommerce.presentation.ui.onboarding

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.gora.ecommerce.R
import com.gora.ecommerce.databinding.FragmentOnboadingBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER

/**
 * A simple [Fragment] subclass.
 * Use the [OnboardingFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class OnboardingFragment : Fragment(R.layout.fragment_onboading) {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null
    private var param3: Int? = null

    private var _binding: FragmentOnboadingBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(TITLE)
            param2 = it.getString(DESC)
            param3 = it.getInt(IMAGE)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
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