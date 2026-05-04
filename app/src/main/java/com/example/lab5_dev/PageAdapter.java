package com.example.lab5_dev;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class PageAdapter extends FragmentStateAdapter {

    public PageAdapter(@NonNull FragmentActivity activiteParent) {
        super(activiteParent);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position == 0) {
            return new CelsiusFragment();
        } else {
            return new KilometreFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}