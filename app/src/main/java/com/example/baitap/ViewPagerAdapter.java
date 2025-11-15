package com.example.baitap;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

public class ViewPagerAdapter extends FragmentPagerAdapter {

    public ViewPagerAdapter(FragmentManager fm) {
        super(fm);
    }

    @Override
    public Fragment getItem(int position) {
        switch (position) {
            case 0: return new LinearFragment();
            case 1: return new GridFragment();
            case 2: return new StaggeredFragment();
        }
        return null; // Mặc định trả về null nếu vị trí không hợp lệ
    }

    @Override
    public int getCount() {
        return 3; // Chúng ta có 3 tab
    }

    @Nullable
    @Override
    public CharSequence getPageTitle(int position) {
        // Đặt tiêu đề cho mỗi tab
        switch (position) {
            case 0:
                return "Linear";
            case 1:
                return "Grid";
            case 2:
                return "Staggered";
            default:
                return null;
        }
    }
}
