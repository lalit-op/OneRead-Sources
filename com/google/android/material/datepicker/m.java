package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f7729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendar f7730b;

    public m(MaterialCalendar materialCalendar, r rVar) {
        this.f7730b = materialCalendar;
        this.f7729a = rVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MaterialCalendar materialCalendar = this.f7730b;
        int iFindLastVisibleItemPosition = ((LinearLayoutManager) materialCalendar.f7697h0.getLayoutManager()).findLastVisibleItemPosition() - 1;
        if (iFindLastVisibleItemPosition >= 0) {
            Calendar calendarA = w.a(this.f7729a.f7742g.f7704a.f7731a);
            calendarA.add(2, iFindLastVisibleItemPosition);
            materialCalendar.s0(new o(calendarA));
        }
    }
}
