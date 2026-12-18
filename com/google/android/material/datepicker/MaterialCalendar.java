package com.google.android.material.datepicker;

import alldocumentreader.office.viewer.filereader.R;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes2.dex */
public final class MaterialCalendar<S> extends t<S> {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final /* synthetic */ int f7690k0 = 0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f7691a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public c<S> f7692b0;
    public com.google.android.material.datepicker.a c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public o f7693d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public CalendarSelector f7694e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public wa.q f7695f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public RecyclerView f7696g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public RecyclerView f7697h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public View f7698i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public View f7699j0;

    public enum CalendarSelector {
        DAY,
        YEAR
    }

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f7701a;

        public a(int i10) {
            this.f7701a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MaterialCalendar.this.f7697h0.smoothScrollToPosition(this.f7701a);
        }
    }

    public interface b {
    }

    @Override // androidx.fragment.app.Fragment
    public final void Q(Bundle bundle) {
        super.Q(bundle);
        if (bundle == null) {
            bundle = this.f3635e;
        }
        this.f7691a0 = bundle.getInt("THEME_RES_ID_KEY");
        this.f7692b0 = (c) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.c0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f7693d0 = (o) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public final View R(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i10;
        int i11;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(K(), this.f7691a0);
        this.f7695f0 = new wa.q(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        o oVar = this.c0.f7704a;
        if (n.u0(contextThemeWrapper)) {
            i10 = R.layout.mtrl_calendar_vertical;
            i11 = 1;
        } else {
            i10 = R.layout.mtrl_calendar_horizontal;
            i11 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i10, viewGroup, false);
        GridView gridView = (GridView) viewInflate.findViewById(R.id.mtrl_calendar_days_of_week);
        n4.n.m(gridView, new e());
        gridView.setAdapter((ListAdapter) new d());
        gridView.setNumColumns(oVar.f7734e);
        gridView.setEnabled(false);
        this.f7697h0 = (RecyclerView) viewInflate.findViewById(R.id.mtrl_calendar_months);
        this.f7697h0.setLayoutManager(new f(this, K(), i11, i11));
        this.f7697h0.setTag("MONTHS_VIEW_GROUP_TAG");
        r rVar = new r(contextThemeWrapper, this.f7692b0, this.c0, new g(this));
        this.f7697h0.setAdapter(rVar);
        int integer = contextThemeWrapper.getResources().getInteger(R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
        this.f7696g0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f7696g0.setLayoutManager(new GridLayoutManager(contextThemeWrapper, integer));
            this.f7696g0.setAdapter(new y(this));
            this.f7696g0.addItemDecoration(new h(this));
        }
        if (viewInflate.findViewById(R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            n4.n.m(materialButton, new i(this));
            MaterialButton materialButton2 = (MaterialButton) viewInflate.findViewById(R.id.month_navigation_previous);
            materialButton2.setTag("NAVIGATION_PREV_TAG");
            MaterialButton materialButton3 = (MaterialButton) viewInflate.findViewById(R.id.month_navigation_next);
            materialButton3.setTag("NAVIGATION_NEXT_TAG");
            this.f7698i0 = viewInflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
            this.f7699j0 = viewInflate.findViewById(R.id.mtrl_calendar_day_selector_frame);
            t0(CalendarSelector.DAY);
            materialButton.setText(this.f7693d0.f7732b);
            this.f7697h0.addOnScrollListener(new j(this, rVar, materialButton));
            materialButton.setOnClickListener(new k(this));
            materialButton3.setOnClickListener(new l(this, rVar));
            materialButton2.setOnClickListener(new m(this, rVar));
        }
        if (!n.u0(contextThemeWrapper)) {
            new androidx.recyclerview.widget.p().attachToRecyclerView(this.f7697h0);
        }
        RecyclerView recyclerView2 = this.f7697h0;
        o oVar2 = this.f7693d0;
        o oVar3 = rVar.f7742g.f7704a;
        if (!(oVar3.f7731a instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        recyclerView2.scrollToPosition((oVar2.f7733c - oVar3.f7733c) + ((oVar2.d - oVar3.d) * 12));
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.f7691a0);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f7692b0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.c0);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f7693d0);
    }

    public final void r0(int i10) {
        this.f7697h0.post(new a(i10));
    }

    public final void s0(o oVar) {
        RecyclerView recyclerView;
        int i10;
        o oVar2 = ((r) this.f7697h0.getAdapter()).f7742g.f7704a;
        Calendar calendar = oVar2.f7731a;
        if (!(calendar instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        int i11 = oVar.d;
        int i12 = oVar2.d;
        int i13 = oVar.f7733c;
        int i14 = oVar2.f7733c;
        int i15 = (i13 - i14) + ((i11 - i12) * 12);
        o oVar3 = this.f7693d0;
        if (!(calendar instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        int i16 = i15 - ((oVar3.f7733c - i14) + ((oVar3.d - i12) * 12));
        boolean z10 = Math.abs(i16) > 3;
        boolean z11 = i16 > 0;
        this.f7693d0 = oVar;
        if (!z10 || !z11) {
            if (z10) {
                recyclerView = this.f7697h0;
                i10 = i15 + 3;
            }
            r0(i15);
        }
        recyclerView = this.f7697h0;
        i10 = i15 - 3;
        recyclerView.scrollToPosition(i10);
        r0(i15);
    }

    public final void t0(CalendarSelector calendarSelector) {
        this.f7694e0 = calendarSelector;
        if (calendarSelector == CalendarSelector.YEAR) {
            this.f7696g0.getLayoutManager().scrollToPosition(this.f7693d0.d - ((y) this.f7696g0.getAdapter()).f7753g.c0.f7704a.d);
            this.f7698i0.setVisibility(0);
            this.f7699j0.setVisibility(8);
            return;
        }
        if (calendarSelector == CalendarSelector.DAY) {
            this.f7698i0.setVisibility(8);
            this.f7699j0.setVisibility(0);
            s0(this.f7693d0);
        }
    }
}
