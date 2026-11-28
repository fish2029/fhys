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
import com.fongmi.android.tv.ui.custom.SpaceItemDecoration;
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
        binding.recycler.addItemDecoration(new SpaceItemDecoration(1, 16));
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
     * 按内容实际高度设置窗口，并限制最大高度为屏幕 60%。
     * 手机/模拟器上内容矮，窗口按内容撑开；TV 上 AutoSize 放大后内容会超过屏幕，
     * 这里封顶并交给内部 RecyclerView 滚动，避免弹窗铺满整屏且保持居中。
     */
    private void adjustWindow(Window window) {
        View decor = window.getDecorView();
        decor.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                decor.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                if (binding == null || binding.recycler == null) return;
                int content = binding.recycler.getHeight();
                if (content <= 0) return;
                int maxHeight = (int) (ResUtil.getScreenHeight() * 0.6f);
                WindowManager.LayoutParams params = window.getAttributes();
                params.width = (int) (ResUtil.getScreenWidth() * 0.4f);
                params.height = Math.min(content, maxHeight);
                params.gravity = Gravity.CENTER;
                window.setAttributes(params);
            }
        });
    }

    public interface Listener {
        void setSearchThreads(int threads);
    }
}
