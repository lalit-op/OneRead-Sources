package androidx.appcompat.widget.wps.ss.sheetbar;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.wps.fc.util.ViewUtil;
import androidx.appcompat.widget.wps.system.g;
import java.util.Vector;
import z0.c;

/* JADX INFO: loaded from: classes.dex */
public class SheetBar extends HorizontalScrollView implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SheetButton f2752c;
    public final g d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LinearLayout f2753e;

    public SheetBar(Context context) {
        super(context);
    }

    public SheetBar(Context context, g gVar, int i10) {
        LinearLayout linearLayout;
        Resources resources;
        int i11;
        super(context);
        this.d = gVar;
        setVerticalFadingEdgeEnabled(false);
        setFadingEdgeLength(0);
        if (i10 == getResources().getDisplayMetrics().widthPixels) {
            this.f2750a = -1;
        } else {
            this.f2750a = i10;
        }
        Context context2 = getContext();
        LinearLayout linearLayout2 = new LinearLayout(context2);
        this.f2753e = linearLayout2;
        linearLayout2.setGravity(80);
        if (c.f19624f) {
            linearLayout = this.f2753e;
            resources = getResources();
            i11 = R.drawable.lib_wps_shape_sheet_bar_dark;
        } else {
            linearLayout = this.f2753e;
            resources = getResources();
            i11 = R.drawable.lib_wps_shape_sheet_bar;
        }
        linearLayout.setBackground(resources.getDrawable(i11));
        this.f2753e.setOrientation(0);
        LinearLayout linearLayout3 = this.f2753e;
        int i12 = this.f2750a;
        linearLayout3.setMinimumWidth(i12 == -1 ? getResources().getDisplayMetrics().widthPixels : i12);
        this.f2751b = ViewUtil.dip2px(context2, 40.0f);
        Vector vector = (Vector) gVar.n(1073741826);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, ViewUtil.dip2px(context2, 40.0f));
        layoutParams.leftMargin = -1;
        int size = vector.size();
        for (int i13 = 0; i13 < size; i13++) {
            SheetButton sheetButton = new SheetButton(context2, (String) vector.get(i13), i13);
            if (this.f2752c == null) {
                this.f2752c = sheetButton;
                sheetButton.a(true);
            }
            sheetButton.setOnClickListener(this);
            this.f2753e.addView(sheetButton, layoutParams);
        }
        addView(this.f2753e, new FrameLayout.LayoutParams(-2, this.f2751b));
    }

    public final void a(int i10, boolean z10) {
        if (this.f2752c.getSheetIndex() != i10 || z10) {
            int childCount = this.f2753e.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = this.f2753e.getChildAt(i11);
                if (childAt instanceof SheetButton) {
                    SheetButton sheetButton = (SheetButton) childAt;
                    if (sheetButton.getSheetIndex() == i10) {
                        this.f2752c = sheetButton;
                        sheetButton.a(true);
                    } else {
                        sheetButton.a(false);
                    }
                }
            }
            SheetButton sheetButton2 = this.f2752c;
            int width = this.d.q().getWindowManager().getDefaultDisplay().getWidth();
            int width2 = this.f2753e.getWidth();
            if (width2 > width) {
                int left = sheetButton2.getLeft();
                int right = left - ((width - (sheetButton2.getRight() - left)) / 2);
                if (right < 0) {
                    right = 0;
                } else if (right + width > width2) {
                    right = width2 - width;
                }
                scrollTo(right, 0);
            }
        }
    }

    public int getSheetbarHeight() {
        return this.f2751b;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f2752c.a(false);
        SheetButton sheetButton = (SheetButton) view;
        sheetButton.a(true);
        this.f2752c = sheetButton;
        this.d.h(1073741825, Integer.valueOf(sheetButton.getSheetIndex()));
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        LinearLayout linearLayout = this.f2753e;
        int i10 = this.f2750a;
        if (i10 == -1) {
            i10 = getResources().getDisplayMetrics().widthPixels;
        }
        linearLayout.setMinimumWidth(i10);
    }
}
