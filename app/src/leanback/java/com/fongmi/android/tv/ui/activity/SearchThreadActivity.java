package com.fongmi.android.tv.ui.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.viewbinding.ViewBinding;

import com.fongmi.android.tv.databinding.ActivitySearchThreadBinding;
import com.fongmi.android.tv.setting.Setting;
import com.fongmi.android.tv.ui.base.BaseActivity;
import com.fongmi.android.tv.utils.Task;

/**
 * 搜索线程选择：照 SettingDanmakuActivity 的写法——Theme.Dialog 的弹窗页，
 * 里面一行行 selector_cell 单元格上下排开。
 */
public class SearchThreadActivity extends BaseActivity {

    private ActivitySearchThreadBinding mBinding;

    public static void start(Activity activity) {
        activity.startActivity(new Intent(activity, SearchThreadActivity.class));
    }

    @Override
    protected boolean customWall() {
        return false;
    }

    @Override
    protected ViewBinding getBinding() {
        return mBinding = ActivitySearchThreadBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void initView(Bundle savedInstanceState) {
        // 与弹幕设置同一个方法：宽 40% 屏宽、居中；高度按比例固定，五行才好上下铺满
        setMaxDialogHeight(0.4f, 0.75f);
        int current = Setting.getSearchThreads();
        mBinding.thread12.setSelected(current == 12);
        mBinding.thread16.setSelected(current == 16);
        mBinding.thread24.setSelected(current == 24);
        mBinding.thread36.setSelected(current == 36);
        mBinding.thread48.setSelected(current == 48);
        requestFocus(current);
    }

    @Override
    protected void initEvent() {
        mBinding.thread12.setOnClickListener(view -> select(12));
        mBinding.thread16.setOnClickListener(view -> select(16));
        mBinding.thread24.setOnClickListener(view -> select(24));
        mBinding.thread36.setOnClickListener(view -> select(36));
        mBinding.thread48.setOnClickListener(view -> select(48));
    }

    private void requestFocus(int threads) {
        if (threads == 12) mBinding.thread12.requestFocus();
        else if (threads == 16) mBinding.thread16.requestFocus();
        else if (threads == 24) mBinding.thread24.requestFocus();
        else if (threads == 36) mBinding.thread36.requestFocus();
        else if (threads == 48) mBinding.thread48.requestFocus();
    }

    private void select(int threads) {
        Setting.putSearchThreads(threads);
        Task.setSearchThreads(threads);
        finish();
    }
}
