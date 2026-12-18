package androidx.appcompat.widget.wps.ss.sheetbar;

import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.wps.fc.util.ViewUtil;
import x1.b;
import z0.c;

/* JADX INFO: loaded from: classes.dex */
public class SheetButton extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f2755b;

    public SheetButton(Context context, String str, int i10) {
        TextView textView;
        int i11;
        super(context);
        setOrientation(0);
        this.f2754a = i10;
        TextView textView2 = new TextView(context);
        this.f2755b = textView2;
        if (c.f19624f) {
            textView2.setBackground(context.getResources().getDrawable(R.drawable.lib_wps_shape_sheet_bt_normal_dark));
            textView = this.f2755b;
            i11 = -9015453;
        } else {
            textView2.setBackground(context.getResources().getDrawable(R.drawable.lib_wps_shape_sheet_bt_normal));
            textView = this.f2755b;
            i11 = -7761764;
        }
        textView.setTextColor(i11);
        this.f2755b.setText(str);
        this.f2755b.setTextSize(12.0f);
        this.f2755b.setGravity(17);
        addView(this.f2755b, new LinearLayout.LayoutParams(Math.max((int) (this.f2755b.getPaint().measureText(str) + ViewUtil.dip2px(context, 26.0f)), ViewUtil.dip2px(context, 80.0f)), -1));
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public final void a(boolean z10) {
        TextView textView;
        int i10;
        TextView textView2;
        int i11;
        TextView textView3;
        int i12;
        if (z10) {
            if (c.f19624f) {
                this.f2755b.setBackground(getContext().getResources().getDrawable(R.drawable.lib_wps_shape_sheet_bt_selected_dark));
                textView3 = this.f2755b;
                i12 = b.d;
            } else {
                this.f2755b.setBackground(getContext().getResources().getDrawable(R.drawable.lib_wps_shape_sheet_bt_selected));
                textView3 = this.f2755b;
                i12 = b.f18678c;
            }
            textView3.setTextColor(i12);
            textView2 = this.f2755b;
            i11 = 1;
        } else {
            if (c.f19624f) {
                this.f2755b.setBackground(getContext().getResources().getDrawable(R.drawable.lib_wps_shape_sheet_bt_normal_dark));
                textView = this.f2755b;
                i10 = -9015453;
            } else {
                this.f2755b.setBackground(getContext().getResources().getDrawable(R.drawable.lib_wps_shape_sheet_bt_normal));
                textView = this.f2755b;
                i10 = -7761764;
            }
            textView.setTextColor(i10);
            textView2 = this.f2755b;
            i11 = 0;
        }
        textView2.setTypeface(Typeface.defaultFromStyle(i11));
    }

    public int getSheetIndex() {
        return this.f2754a;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }
}
