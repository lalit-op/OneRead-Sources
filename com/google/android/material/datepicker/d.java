package com.google.android.material.datepicker;

import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends BaseAdapter {
    public static final int d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f7714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7716c;

    static {
        d = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public d() {
        Calendar calendarC = w.c(null);
        this.f7714a = calendarC;
        this.f7715b = calendarC.getMaximum(7);
        this.f7716c = calendarC.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f7715b;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i10) {
        int i11 = this.f7715b;
        if (i10 >= i11) {
            return null;
        }
        int i12 = i10 + this.f7716c;
        if (i12 > i11) {
            i12 -= i11;
        }
        return Integer.valueOf(i12);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"WrongConstant"})
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        int i11 = i10 + this.f7716c;
        int i12 = this.f7715b;
        if (i11 > i12) {
            i11 -= i12;
        }
        Calendar calendar = this.f7714a;
        calendar.set(7, i11);
        textView.setText(calendar.getDisplayName(7, d, Locale.getDefault()));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
