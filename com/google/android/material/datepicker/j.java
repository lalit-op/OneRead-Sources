package com.google.android.material.datepicker;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends RecyclerView.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f7723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f7724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendar f7725c;

    public j(MaterialCalendar materialCalendar, r rVar, MaterialButton materialButton) {
        this.f7725c = materialCalendar;
        this.f7723a = rVar;
        this.f7724b = materialButton;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public final void onScrollStateChanged(RecyclerView recyclerView, int i10) {
        if (i10 == 0) {
            recyclerView.announceForAccessibility(this.f7724b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public final void onScrolled(RecyclerView recyclerView, int i10, int i11) {
        MaterialCalendar materialCalendar = this.f7725c;
        int iFindFirstVisibleItemPosition = i10 < 0 ? ((LinearLayoutManager) materialCalendar.f7697h0.getLayoutManager()).findFirstVisibleItemPosition() : ((LinearLayoutManager) materialCalendar.f7697h0.getLayoutManager()).findLastVisibleItemPosition();
        r rVar = this.f7723a;
        Calendar calendarA = w.a(rVar.f7742g.f7704a.f7731a);
        calendarA.add(2, iFindFirstVisibleItemPosition);
        materialCalendar.f7693d0 = new o(calendarA);
        Calendar calendarA2 = w.a(rVar.f7742g.f7704a.f7731a);
        calendarA2.add(2, iFindFirstVisibleItemPosition);
        calendarA2.set(5, 1);
        Calendar calendarA3 = w.a(calendarA2);
        calendarA3.get(2);
        calendarA3.get(1);
        calendarA3.getMaximum(7);
        calendarA3.getActualMaximum(5);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("LLLL, yyyy", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String str = simpleDateFormat.format(calendarA3.getTime());
        calendarA3.getTimeInMillis();
        this.f7724b.setText(str);
    }
}
