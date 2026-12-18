package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public abstract class i0 extends r0 {
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f7311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f7312f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(b bVar, int i10, Bundle bundle) {
        super(bVar, Boolean.TRUE);
        this.f7312f = bVar;
        this.d = i10;
        this.f7311e = bundle;
    }

    @Override // com.google.android.gms.common.internal.r0
    public final /* bridge */ /* synthetic */ void a() {
        lb.b bVar;
        b bVar2 = this.f7312f;
        int i10 = this.d;
        if (i10 != 0) {
            bVar2.zzp(1, null);
            Bundle bundle = this.f7311e;
            bVar = new lb.b(i10, bundle != null ? (PendingIntent) bundle.getParcelable(b.KEY_PENDING_INTENT) : null);
        } else {
            if (f()) {
                return;
            }
            bVar2.zzp(1, null);
            bVar = new lb.b(8, null);
        }
        e(bVar);
    }

    @Override // com.google.android.gms.common.internal.r0
    public final void b() {
    }

    public abstract void e(lb.b bVar);

    public abstract boolean f();
}
