package com.example.annadaan.Adapters;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.example.annadaan.VendorDataFragments.Step1Fragment;
import com.example.annadaan.VendorDataFragments.Step2Fragment;
import com.example.annadaan.VendorDataFragments.Step3Fragment;

public class fragmentAdapter extends FragmentPagerAdapter {
    public fragmentAdapter(@NonNull FragmentManager fm) {
        super(fm);
    }

    @NonNull
    @Override
    public Fragment getItem(int position) {
        switch (position) {
            case 0:
                return new Step1Fragment();
            case 1:
                return new Step2Fragment();
            case 2:
                return new Step3Fragment();

            default:
                return new Step1Fragment();

        }
    }

    @Override
    public int getCount() {
        return 3;
    }

    @Nullable
    @Override
    public CharSequence getPageTitle(int position) {

        String title="";
        if(position==0){
            title="Step 1";
        }
        else if(position==1){
            title="Step 2";
        }else if(position==2){
            title="Step 3";
        }
        return title;
    }
}
