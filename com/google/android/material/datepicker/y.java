package com.google.android.material.datepicker;

import alldocumentreader.office.viewer.filereader.R;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends RecyclerView.g<a> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MaterialCalendar<?> f7753g;

    public static class a extends RecyclerView.d0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TextView f7754c;

        public a(TextView textView) {
            super(textView);
            this.f7754c = textView;
        }
    }

    public y(MaterialCalendar<?> materialCalendar) {
        this.f7753g = materialCalendar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final int getItemCount() {
        return this.f7753g.c0.f7707e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final void onBindViewHolder(RecyclerView.d0 d0Var, int i10) {
        a aVar = (a) d0Var;
        MaterialCalendar<?> materialCalendar = this.f7753g;
        int i11 = materialCalendar.c0.f7704a.d + i10;
        String string = aVar.f7754c.getContext().getString(R.string.mtrl_picker_navigate_to_year_description);
        String str = String.format(Locale.getDefault(), "%d", Integer.valueOf(i11));
        TextView textView = aVar.f7754c;
        textView.setText(str);
        textView.setContentDescription(String.format(string, Integer.valueOf(i11)));
        wa.q qVar = materialCalendar.f7695f0;
        Calendar calendarB = w.b();
        b bVar = (b) (calendarB.get(1) == i11 ? qVar.f17759f : qVar.d);
        Iterator<Long> it = materialCalendar.f7692b0.k().iterator();
        while (it.hasNext()) {
            calendarB.setTimeInMillis(it.next().longValue());
            if (calendarB.get(1) == i11) {
                bVar = (b) qVar.f17758e;
            }
        }
        bVar.b(textView);
        textView.setOnClickListener(new x(this, i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final RecyclerView.d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new a((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
