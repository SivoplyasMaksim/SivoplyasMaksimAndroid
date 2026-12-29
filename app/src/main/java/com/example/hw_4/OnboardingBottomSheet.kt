package com.example.hw_4

import android.content.Context
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ViewFlipper
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class OnboardingBottomSheet : BottomSheetDialogFragment() {

    private data class Slide(val imageRes: Int, val title: String, val text: String)

    private val slides = listOf(
        Slide(R.drawable.img_1, "Добро пожаловать!",
            "Это список аниме."),
        Slide(R.drawable.img_2, "20 в списке",
            "У каждого есть ID, название и дата премьеры."),
        Slide(R.drawable.img_3, "Сортирлвка",
            "по алфавиту, по ID или по дате."),
        Slide(R.drawable.img_4, "Сохраняется",
            "после перезапуска приложения."),
        Slide(R.drawable.img_5, "ЖМИ",
            "завершить")
    )

    private var currentIndex = 0

    private lateinit var flipper: ViewFlipper
    private lateinit var dotsContainer: LinearLayout
    private lateinit var backButton: Button
    private lateinit var nextButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        isCancelable = false
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_onboarding, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        currentIndex = savedInstanceState?.getInt("page", 0) ?: 0

        flipper = view.findViewById(R.id.flipper)
        dotsContainer = view.findViewById(R.id.dots)
        backButton = view.findViewById(R.id.btnBack)
        nextButton = view.findViewById(R.id.btnNext)

        for (slide in slides) {
            val page = layoutInflater.inflate(R.layout.slide_onboarding, flipper, false)
            page.findViewById<ImageView>(R.id.slideImage).setImageResource(slide.imageRes)
            page.findViewById<TextView>(R.id.slideTitle).text = slide.title
            page.findViewById<TextView>(R.id.slideText).text = slide.text
            flipper.addView(page)
        }

        val dotSize = dp(12)
        val dotMargin = dp(5)
        for (i in slides.indices) {
            val dot = View(requireContext())
            val params = LinearLayout.LayoutParams(dotSize, dotSize)
            params.setMargins(dotMargin, 0, dotMargin, 0)
            dotsContainer.addView(dot, params)
        }

        flipper.displayedChild = currentIndex
        updateUi(animate = false)

        backButton.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                flipper.setInAnimation(requireContext(), R.anim.slide_in_left)
                flipper.setOutAnimation(requireContext(), R.anim.slide_out_right)
                flipper.showPrevious()
                updateUi()
            }
        }

        nextButton.setOnClickListener {
            if (currentIndex < slides.lastIndex) {
                currentIndex++
                flipper.setInAnimation(requireContext(), R.anim.slide_in_right)
                flipper.setOutAnimation(requireContext(), R.anim.slide_out_left)
                flipper.showNext()
                updateUi()
            } else {
                requireContext()
                    .getSharedPreferences(MainActivity.PREFS_NAME, Context.MODE_PRIVATE)
                    .edit()
                    .putBoolean(MainActivity.KEY_ONBOARDING_DONE, true)
                    .apply()
                dismiss()
            }
        }
    }

    private fun updateUi(animate: Boolean = true) {
        backButton.isEnabled = currentIndex > 0
        nextButton.text = getString(
            if (currentIndex == slides.lastIndex) R.string.btn_finish else R.string.btn_next
        )
        for (i in 0 until dotsContainer.childCount) {
            val dot = dotsContainer.getChildAt(i)
            val active = i == currentIndex
            dot.setBackgroundResource(
                if (active) R.drawable.bg_dot_active else R.drawable.bg_dot_inactive
            )
            val scale = if (active) 1.25f else 1f
            if (animate) {
                dot.animate().scaleX(scale).scaleY(scale).setDuration(150).start()
            } else {
                dot.scaleX = scale
                dot.scaleY = scale
            }
        }
    }

    override fun onStart() {
        super.onStart()
        val sheet = (dialog as? BottomSheetDialog)
            ?.findViewById<FrameLayout>(com.google.android.material.R.id.design_bottom_sheet)
            ?: return
        sheet.setBackgroundColor(Color.TRANSPARENT)
        val behavior = BottomSheetBehavior.from(sheet)
        behavior.state = BottomSheetBehavior.STATE_EXPANDED
        behavior.skipCollapsed = true
        behavior.isHideable = false
        behavior.isDraggable = false
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("page", currentIndex)
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}