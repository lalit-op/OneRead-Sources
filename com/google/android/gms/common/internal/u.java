package com.google.android.gms.common.internal;

import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public final class u extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f7353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ mb.f f7354b;

    public u(Intent intent, mb.f fVar) {
        this.f7353a = intent;
        this.f7354b = fVar;
    }

    @Override // com.google.android.gms.common.internal.v
    public final void a() {
        Intent intent = this.f7353a;
        if (intent != null) {
            this.f7354b.startActivityForResult(intent, 2);
        }
    }
}
