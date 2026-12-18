package com.google.android.material.datepicker;

import alldocumentreader.office.viewer.filereader.R;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends n4.a {
    public final /* synthetic */ MaterialCalendar d;

    public i(MaterialCalendar materialCalendar) {
        this.d = materialCalendar;
    }

    @Override // n4.a
    public final void d(View view, o4.b bVar) {
        this.f14715a.onInitializeAccessibilityNodeInfo(view, bVar.f14968a);
        MaterialCalendar materialCalendar = this.d;
        bVar.j(materialCalendar.L(materialCalendar.f7699j0.getVisibility() == 0 ? R.string.mtrl_picker_toggle_to_year_selection : R.string.mtrl_picker_toggle_to_day_selection));
    }
}
