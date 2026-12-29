package com.example.hw_4

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class SortBottomSheet : BottomSheetDialogFragment() {

    interface SortListener {
        fun onSortSelected(mode: SortMode)
    }

    companion object {
        private const val ARG_CURRENT = "current"

        fun newInstance(current: SortMode): SortBottomSheet {
            return SortBottomSheet().apply {
                arguments = Bundle().apply { putString(ARG_CURRENT, current.name) }
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_sort, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val current = SortMode.fromName(arguments?.getString(ARG_CURRENT))

        bindRow(view.findViewById(R.id.rowAlpha), R.id.checkAlpha, R.id.labelAlpha, SortMode.ALPHABET, current)
        bindRow(view.findViewById(R.id.rowId), R.id.checkId, R.id.labelId, SortMode.ID, current)
        bindRow(view.findViewById(R.id.rowDate), R.id.checkDate, R.id.labelDate, SortMode.DATE_DESC, current)
    }

    private fun bindRow(row: View, checkId: Int, labelId: Int, mode: SortMode, current: SortMode) {
        val check = row.findViewById<View>(checkId)
        val label = row.findViewById<TextView>(labelId)
        val selected = mode == current

        check.visibility = if (selected) View.VISIBLE else View.INVISIBLE
        label.typeface = if (selected) Typeface.DEFAULT_BOLD else Typeface.DEFAULT
        label.setTextColor(
            ContextCompat.getColor(requireContext(), if (selected) R.color.primary else R.color.textMain)
        )
        row.setBackgroundResource(if (selected) R.drawable.bg_sort_selected else 0)

        row.setOnClickListener {
            (activity as? SortListener)?.onSortSelected(mode)
            dismiss()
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
    }
}