package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f7740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f7741b;

    public q(r rVar, MaterialCalendarGridView materialCalendarGridView) {
        this.f7741b = rVar;
        this.f7740a = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        MaterialCalendarGridView materialCalendarGridView = this.f7740a;
        p adapter = materialCalendarGridView.getAdapter();
        if (i10 >= adapter.b() && i10 <= adapter.d()) {
            MaterialCalendar.b bVar = this.f7741b.f7744i;
            materialCalendarGridView.getAdapter().getItem(i10).longValue();
            MaterialCalendar materialCalendar = ((g) bVar).f7719a;
            if (materialCalendar.c0.d.isValid()) {
                materialCalendar.f7692b0.b();
                for (s sVar : materialCalendar.Z) {
                    materialCalendar.f7692b0.m();
                    sVar.a();
                }
                materialCalendar.f7697h0.getAdapter().notifyDataSetChanged();
                RecyclerView recyclerView = materialCalendar.f7696g0;
                if (recyclerView != null) {
                    recyclerView.getAdapter().notifyDataSetChanged();
                }
            }
        }
    }
}
