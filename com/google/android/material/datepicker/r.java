package com.google.android.material.datepicker;

import alldocumentreader.office.viewer.filereader.R;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends RecyclerView.g<a> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.material.datepicker.a f7742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c<?> f7743h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MaterialCalendar.b f7744i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f7745j;

    public static class a extends RecyclerView.d0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TextView f7746c;
        public final MaterialCalendarGridView d;

        public a(LinearLayout linearLayout, boolean z10) {
            Object tag;
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
            this.f7746c = textView;
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            Boolean bool = Boolean.TRUE;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 28) {
                n4.n.l.g(textView, bool.booleanValue());
            } else {
                n4.a aVar = null;
                if (i10 >= 28) {
                    tag = Boolean.valueOf(n4.n.l.c(textView));
                } else {
                    tag = textView.getTag(R.id.tag_accessibility_heading);
                    if (!Boolean.class.isInstance(tag)) {
                        tag = null;
                    }
                }
                if (!n4.n.a.a((Boolean) tag, bool)) {
                    View.AccessibilityDelegate accessibilityDelegateD = n4.n.d(textView);
                    if (accessibilityDelegateD != null) {
                        aVar = accessibilityDelegateD instanceof n4.a.C0167a ? ((n4.a.C0167a) accessibilityDelegateD).f14717a : new n4.a(accessibilityDelegateD);
                    }
                    n4.n.m(textView, aVar == null ? new n4.a() : aVar);
                    textView.setTag(R.id.tag_accessibility_heading, bool);
                    n4.n.g(0, textView);
                }
            }
            this.d = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
            if (z10) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public r(ContextThemeWrapper contextThemeWrapper, c cVar, com.google.android.material.datepicker.a aVar, g gVar) {
        Calendar calendar = aVar.f7704a.f7731a;
        o oVar = aVar.f7706c;
        if (calendar.compareTo(oVar.f7731a) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (oVar.f7731a.compareTo(aVar.f7705b.f7731a) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        int i10 = p.f7736e;
        int i11 = MaterialCalendar.f7690k0;
        this.f7745j = (contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * i10) + (n.u0(contextThemeWrapper) ? contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
        this.f7742g = aVar;
        this.f7743h = cVar;
        this.f7744i = gVar;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final int getItemCount() {
        return this.f7742g.f7708f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final long getItemId(int i10) {
        Calendar calendarA = w.a(this.f7742g.f7704a.f7731a);
        calendarA.add(2, i10);
        return new o(calendarA).f7731a.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final void onBindViewHolder(RecyclerView.d0 d0Var, int i10) {
        a aVar = (a) d0Var;
        com.google.android.material.datepicker.a aVar2 = this.f7742g;
        Calendar calendarA = w.a(aVar2.f7704a.f7731a);
        calendarA.add(2, i10);
        o oVar = new o(calendarA);
        aVar.f7746c.setText(oVar.f7732b);
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) aVar.d.findViewById(R.id.month_grid);
        if (materialCalendarGridView.getAdapter() == null || !oVar.equals(materialCalendarGridView.getAdapter().f7737a)) {
            p pVar = new p(oVar, this.f7743h, aVar2);
            materialCalendarGridView.setNumColumns(oVar.f7734e);
            materialCalendarGridView.setAdapter((ListAdapter) pVar);
        } else {
            materialCalendarGridView.getAdapter().notifyDataSetChanged();
        }
        materialCalendarGridView.setOnItemClickListener(new q(this, materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final RecyclerView.d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!n.u0(viewGroup.getContext())) {
            return new a(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.p(-1, this.f7745j));
        return new a(linearLayout, true);
    }
}
