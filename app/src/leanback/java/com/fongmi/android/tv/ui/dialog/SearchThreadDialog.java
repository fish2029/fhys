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
        for (int i = 0; i < THREADS.size(); i++) {
            TextView item = (TextView) inflater.inflate(com.fongmi.android.tv.R.layout.adapter_search_thread, binding.container, false);
            item.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));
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

    /**
     * 上下竖排五行等分铺满：宽 50% 屏宽、高 60% 屏高，水平垂直居中。
     * 高度只按比例取，不再和内容估算值取小——之前 min() 取到偏小的高度，
     * 五行被 weight 硬塞进去，就是「挤在一起变形」的原因。
     */
    private void adjustWindow(Window window) {
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (int) (ResUtil.getScreenWidth() * 0.5f);
        params.height = (int) (ResUtil.getScreenHeight() * 0.6f);
        params.gravity = Gravity.CENTER;
        window.setAttributes(params);
    }

    public interface Listener {
        void setSearchThreads(int threads);
    }
}
