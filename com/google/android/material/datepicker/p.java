package com.google.android.material.datepicker;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.icu.text.DateFormat;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends BaseAdapter {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f7736e = w.c(null).getMaximum(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f7737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c<?> f7738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public wa.q f7739c;
    public final a d;

    public p(o oVar, c<?> cVar, a aVar) {
        this.f7737a = oVar;
        this.f7738b = cVar;
        this.d = aVar;
    }

    public final int b() {
        return this.f7737a.l();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i10) {
        o oVar = this.f7737a;
        if (i10 < oVar.l() || i10 > d()) {
            return null;
        }
        int iL = (i10 - oVar.l()) + 1;
        Calendar calendarA = w.a(oVar.f7731a);
        calendarA.set(5, iL);
        return Long.valueOf(calendarA.getTimeInMillis());
    }

    public final int d() {
        o oVar = this.f7737a;
        return (oVar.l() + oVar.f7735f) - 1;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return b() + this.f7737a.f7735f;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        return i10 / this.f7737a.f7734e;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0100  */
    @Override // android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        Object obj;
        String str;
        Context context = viewGroup.getContext();
        if (this.f7739c == null) {
            this.f7739c = new wa.q(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int iB = i10 - b();
        if (iB >= 0) {
            o oVar = this.f7737a;
            if (iB >= oVar.f7735f) {
                textView.setVisibility(8);
                textView.setEnabled(false);
            } else {
                int i11 = iB + 1;
                textView.setTag(oVar);
                textView.setText(String.valueOf(i11));
                Calendar calendarA = w.a(oVar.f7731a);
                calendarA.set(5, i11);
                long timeInMillis = calendarA.getTimeInMillis();
                Calendar calendarB = w.b();
                calendarB.set(5, 1);
                Calendar calendarA2 = w.a(calendarB);
                calendarA2.get(2);
                int i12 = calendarA2.get(1);
                calendarA2.getMaximum(7);
                calendarA2.getActualMaximum(5);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("LLLL, yyyy", Locale.getDefault());
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                simpleDateFormat.format(calendarA2.getTime());
                calendarA2.getTimeInMillis();
                if (oVar.d == i12) {
                    Locale locale = Locale.getDefault();
                    if (Build.VERSION.SDK_INT >= 24) {
                        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("MMMEd", locale);
                        instanceForSkeleton.setTimeZone(android.icu.util.TimeZone.getTimeZone("UTC"));
                        str = instanceForSkeleton.format(new Date(timeInMillis));
                    } else {
                        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(0, locale);
                        dateInstance.setTimeZone(TimeZone.getTimeZone("UTC"));
                        str = dateInstance.format(new Date(timeInMillis));
                    }
                } else {
                    Locale locale2 = Locale.getDefault();
                    if (Build.VERSION.SDK_INT >= 24) {
                        DateFormat instanceForSkeleton2 = DateFormat.getInstanceForSkeleton("yMMMEd", locale2);
                        instanceForSkeleton2.setTimeZone(android.icu.util.TimeZone.getTimeZone("UTC"));
                        str = instanceForSkeleton2.format(new Date(timeInMillis));
                    } else {
                        java.text.DateFormat dateInstance2 = java.text.DateFormat.getDateInstance(0, locale2);
                        dateInstance2.setTimeZone(TimeZone.getTimeZone("UTC"));
                        str = dateInstance2.format(new Date(timeInMillis));
                    }
                }
                textView.setContentDescription(str);
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
        }
        Long item = getItem(i10);
        if (item != null) {
            a.b bVar = this.d.d;
            item.longValue();
            if (bVar.isValid()) {
                textView.setEnabled(true);
                Iterator<Long> it = this.f7738b.k().iterator();
                while (it.hasNext()) {
                    long jLongValue = it.next().longValue();
                    long jLongValue2 = item.longValue();
                    Calendar calendarC = w.c(null);
                    calendarC.setTimeInMillis(jLongValue2);
                    long timeInMillis2 = w.a(calendarC).getTimeInMillis();
                    Calendar calendarC2 = w.c(null);
                    calendarC2.setTimeInMillis(jLongValue);
                    if (timeInMillis2 == w.a(calendarC2).getTimeInMillis()) {
                        obj = this.f7739c.f17756b;
                    }
                }
                obj = w.b().getTimeInMillis() == item.longValue() ? this.f7739c.f17757c : this.f7739c.f17755a;
            } else {
                textView.setEnabled(false);
                obj = this.f7739c.f17760g;
            }
            ((b) obj).b(textView);
        }
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
