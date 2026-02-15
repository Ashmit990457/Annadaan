package com.example.annadaan.Adapters;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.example.annadaan.NgoDataFragments.ngoS1;
import com.example.annadaan.NgoDataFragments.ngoS2;
import com.example.annadaan.NgoDataFragments.ngoS3;


public class ngoFragmentAdapter extends FragmentPagerAdapter
{
    public ngoFragmentAdapter(@NonNull FragmentManager fm) {
        super(fm);
    }

    @NonNull
    @Override
    public Fragment getItem(int position) {
        switch (position) {
            case 0:
                return new ngoS1();
            case 1:
                return new ngoS2();
            case 2:
                return new ngoS3();
            default:
                return new ngoS1();
        }

    }

    @Override
    public int getCount() {
        return 3;
    }

    @Nullable
    @Override
    public CharSequence getPageTitle(int position) {
        String title = "";
        if (position == 0) {
            title = "Step 1";
        } else if (position == 1) {
            title = "Step 2";
        } else if (position == 2) {
            title = "Step 3";
        }
        return title;
    }
}
