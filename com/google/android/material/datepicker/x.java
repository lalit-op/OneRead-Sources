package com.google.android.material.datepicker;

import android.view.View;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class x implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f7752b;

    public x(y yVar, int i10) {
        this.f7752b = yVar;
        this.f7751a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        y yVar = this.f7752b;
        int i10 = yVar.f7753g.f7693d0.f7733c;
        Calendar calendarC = w.c(null);
        calendarC.set(1, this.f7751a);
        calendarC.set(2, i10);
        o oVar = new o(calendarC);
        MaterialCalendar<?> materialCalendar = yVar.f7753g;
        a aVar = materialCalendar.c0;
        o oVar2 = aVar.f7704a;
        Calendar calendar = oVar2.f7731a;
        Calendar calendar2 = oVar.f7731a;
        if (calendar2.compareTo(calendar) < 0) {
            oVar = oVar2;
        } else {
            o oVar3 = aVar.f7705b;
            if (calendar2.compareTo(oVar3.f7731a) > 0) {
                oVar = oVar3;
            }
        }
        materialCalendar.s0(oVar);
        materialCalendar.t0(MaterialCalendar.CalendarSelector.DAY);
    }
}
