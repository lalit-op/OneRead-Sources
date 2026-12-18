package com.google.android.exoplayer2;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements com.google.common.base.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6489b;

    public /* synthetic */ r(Object obj, int i10) {
        this.f6488a = i10;
        this.f6489b = obj;
    }

    @Override // com.google.common.base.l
    public final Object get() {
        int i10 = this.f6488a;
        Object obj = this.f6489b;
        switch (i10) {
            case 0:
                return new ia.d((Context) obj);
            default:
                return Boolean.valueOf(((h0) obj).f6130z);
        }
    }
}
