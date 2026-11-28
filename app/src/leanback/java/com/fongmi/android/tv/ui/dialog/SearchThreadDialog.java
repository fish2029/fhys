package com.fongmi.android.tv.ui.dialog;

import android.view.Gravity;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;

import androidx.fragment.app.FragmentActivity;
import androidx.viewbinding.ViewBinding;

import com.fongmi.android.tv.databinding.DialogSearchThreadBinding;
import com.fongmi.android.tv.ui.adapter.SearchThreadAdapter;
import com.fongmi.android.tv.utils.ResUtil;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.Arrays;
import java.util.List;

public class SearchThreadDialog extends BaseAlertDialog implements SearchThreadAdapter.OnClickListener {

    // 固定五个选项，与需求完全一致
    private static final List<String> THREADS = Arrays.asList("12", "16", "24", "36", "48");

    private DialogSearchThreadBinding binding;
    private SearchThreadAdapter adapter;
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
        adapter = new SearchThreadAdapter(this, THREADS, index);
        binding.recycler.setAdapter(adapter);
        binding.recycler.setHasFixedSize(true);
        binding.recycler.post(() -> binding.recycler.scrollToPosition(adapter.getSelect()));
    }

    @Override
    public void onItemClick(String item) {
        ((Listener) requireActivity()).setSearchThreads(Integer.parseInt(item));
        dismiss();
    }

    @Override
    public void onStart() {
        super.onStart();
        // 弹窗背景与设置页同款渐变（星河霓虹）+ 四角圆角
        if (getDialog() != null && getDialog().getWindow() != null) {
            Window window = getDialog().getWindow();
            window.setBackgroundDrawableResource(com.fongmi.android.tv.R.drawable.bg_dialog_search_thread);
            adjustWindow(window);
        }
    }

    /**
     * 弹窗宽 40% 屏宽；高在「原内容高 344dp」与「60% 屏高」之间取小，
     * 然后让五个按钮在该高度内均分、正好铺满整个弹窗。
     */
    private void adjustWindow(Window window) {
        int width = (int) (ResUtil.getScreenWidth() * 0.4f);
        int content = ResUtil.dp2px(344);
        int maxHeight = (int) (ResUtil.getScreenHeight() * 0.6f);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = width;
        params.height = Math.min(content, maxHeight);
        params.gravity = Gravity.CENTER;
        window.setAttributes(params);

        View decor = window.getDecorView();
        decor.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                decor.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                if (binding == null || binding.recycler == null || adapter == null) return;
                int padding = binding.recycler.getPaddingTop() + binding.recycler.getPaddingBottom();
                int height = binding.recycler.getHeight() - padding;
                int count = adapter.getItemCount();
                if (height > 0 && count > 0) adapter.setItemHeight(height / count);
            }
        });
    }

    public interface Listener {
        void setSearchThreads(int threads);
    }
}
