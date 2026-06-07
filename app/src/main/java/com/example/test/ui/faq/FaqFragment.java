package com.example.test.ui.faq;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.test.R;

import java.util.HashMap;
import java.util.Map;

public class FaqFragment extends Fragment {

    // Map to hold dropdown icons and their associated answers
    private final Map<ImageView, TextView> faqMap = new HashMap<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_faq, container, false); // Update with your actual layout file

        // Initialize FAQs
        initializeFAQ(view, R.id.dropdown1, R.id.ans1);
        initializeFAQ(view, R.id.dropdown2, R.id.ans2);
        initializeFAQ(view, R.id.dropdown3, R.id.ans3);
        initializeFAQ(view, R.id.dropdown4, R.id.ans4);

        return view;
    }

    /**
     * Initializes an FAQ by associating a dropdown icon with its corresponding answer.
     *
     * @param view       The fragment's root view
     * @param dropdownId The ID of the dropdown icon
     * @param answerId   The ID of the answer TextView
     */
    private void initializeFAQ(View view, int dropdownId, int answerId) {
        ImageView dropdown = view.findViewById(dropdownId);
        TextView answer = view.findViewById(answerId);

        faqMap.put(dropdown, answer);

        // Set click listener for the dropdown
        dropdown.setOnClickListener(v -> toggleVisibility(answer, dropdown));
    }

    /**
     * Toggles the visibility of the selected answer while collapsing all other answers.
     *
     * @param selectedAnswer The TextView of the selected answer
     * @param selectedIcon   The ImageView of the selected dropdown icon
     */
    private void toggleVisibility(TextView selectedAnswer, ImageView selectedIcon) {
        for (Map.Entry<ImageView, TextView> entry : faqMap.entrySet()) {
            ImageView icon = entry.getKey();
            TextView answer = entry.getValue();

            if (answer == selectedAnswer) {
                // Toggle the visibility of the selected answer
                if (answer.getVisibility() == View.GONE) {
                    answer.setVisibility(View.VISIBLE);
                    icon.setImageResource(android.R.drawable.arrow_up_float);
                } else {
                    answer.setVisibility(View.GONE);
                    icon.setImageResource(android.R.drawable.arrow_down_float);
                }
            } else {
                // Collapse other answers
                answer.setVisibility(View.GONE);
                icon.setImageResource(android.R.drawable.arrow_down_float);
            }
        }
    }
}
