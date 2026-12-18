package com.google.android.material.datepicker;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends u {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f7717h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendar f7718i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(MaterialCalendar materialCalendar, Context context, int i10, int i11) {
        super(context, i10);
        this.f7718i = materialCalendar;
        this.f7717h = i11;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void calculateExtraLayoutSpace(RecyclerView.a0 a0Var, int[] iArr) {
        int i10 = this.f7717h;
        MaterialCalendar materialCalendar = this.f7718i;
        if (i10 == 0) {
            iArr[0] = materialCalendar.f7697h0.getWidth();
            iArr[1] = materialCalendar.f7697h0.getWidth();
        } else {
            iArr[0] = materialCalendar.f7697h0.getHeight();
            iArr[1] = materialCalendar.f7697h0.getHeight();
        }
    }
}
