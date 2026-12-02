package com.example.englishapp1;

import androidx.fragment.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public class SettingsFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.geren, container, false);
        view.findViewById(R.id.guest_wordbook).setOnClickListener(button ->
                startActivity(new Intent(requireContext(), WordBookActivity.class)));
        view.findViewById(R.id.guest_vocabulary).setOnClickListener(button ->
                startActivity(new Intent(requireContext(), Wordselect.class)));
        return view;
    }


}
