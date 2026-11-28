package com.fongmi.android.tv.ui.dialog;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.FragmentActivity;
import androidx.viewbinding.ViewBinding;

import com.fongmi.android.tv.databinding.DialogSearchThreadBinding;
import com.fongmi.android.tv.utils.ResUtil;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.Arrays;
import java.util.List;

public class SearchThreadDialog extends BaseAlertDialog {

    // 固定五个选项
    private static final List<String> THREADS = Arrays.asList("12", "16", "24", "36", "48");

    private DialogSearchThreadBinding binding;
    private int index;

    public static SearchThreadDialog create() {
        return new SearchThreadDialog();
    }

    public SearchThreadDialog index(int index) {
        this.index = index;
        return this;
    }

    public void show(FragmentActivity activity) {
        show(activity.getSupportFragmentManager(), null);
    }

    @Override
    protected ViewBinding getBinding() {
        return binding = DialogSearchThreadBinding.inflate(getLayoutInflater());
    }

    @Override
    protected MaterialAlertDialogBuilder getBuilder() {
        return builder().setView(getBinding().getRoot());
    }

    @Override
    protected void initView() {
        binding.container.removeAllViews();
        LayoutInflater inflater = getLayoutInflater();
        int gap = ResUtil.dp2px(6);
        for (int i = 0; i < THREADS.size(); i++) {
            TextView item = (TextView) inflater.inflate(com.fongmi.android.tv.R.layout.adapter_search_thread, binding.container, false);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, ResUtil.dp2px(56), 1f);
            params.setMargins(gap, 0, gap, 0);
            item.setLayoutParams(params);
            String value = THREADS.get(i);
            item.setText(value);
            item.setSelected(i == index);
            item.setOnClickListener(v -> onItemClick(value));
            binding.container.addView(item);
        }
    }

    private void onItemClick(String item) {
        ((Listener) requireActivity()).setSearchThreads(Integer.parseInt(item));
        dismiss();
    }

    @Override
    public void onStart() {
        super.onStart();
        if (getDialog() != null && getDialog().getWindow() != null) {
            Window window = getDialog().getWindow();
            window.setBackgroundDrawableResource(com.fongmi.android.tv.R.drawable.bg_dialog_search_thread);
            adjustWindow(window);
        }
    }

    /** 宽 62% 屏宽，高度按内容（一行按钮），水平垂直居中。 */
    private void adjustWindow(Window window) {
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (int) (ResUtil.getScreenWidth() * 0.62f);
        params.height = WindowManager.LayoutParams.WRAP_CONTENT;
        params.gravity = Gravity.CENTER;
        window.setAttributes(params);
    }

    public interface Listener {
        void setSearchThreads(int threads);
    }
}
