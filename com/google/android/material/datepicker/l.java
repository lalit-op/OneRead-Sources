package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f7727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendar f7728b;

    public l(MaterialCalendar materialCalendar, r rVar) {
        this.f7728b = materialCalendar;
        this.f7727a = rVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MaterialCalendar materialCalendar = this.f7728b;
        int iFindFirstVisibleItemPosition = ((LinearLayoutManager) materialCalendar.f7697h0.getLayoutManager()).findFirstVisibleItemPosition() + 1;
        if (iFindFirstVisibleItemPosition < materialCalendar.f7697h0.getAdapter().getItemCount()) {
            Calendar calendarA = w.a(this.f7727a.f7742g.f7704a.f7731a);
            calendarA.add(2, iFindFirstVisibleItemPosition);
            materialCalendar.s0(new o(calendarA));
        }
    }
}
