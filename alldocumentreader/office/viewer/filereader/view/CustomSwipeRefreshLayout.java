package alldocumentreader.office.viewer.filereader.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: loaded from: classes.dex */
public class CustomSwipeRefreshLayout extends SwipeRefreshLayout {
    public CustomSwipeRefreshLayout(Context context) {
        super(context);
    }

    public CustomSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout, n4.h
    public final void k(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (isEnabled()) {
            super.k(view, i10, i11, i12, i13, i14, iArr);
        }
    }
}
