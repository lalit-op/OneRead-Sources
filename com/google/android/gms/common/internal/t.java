package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public final class t extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f7348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f7349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7350c = 2;

    public t(Activity activity, Intent intent) {
        this.f7348a = intent;
        this.f7349b = activity;
    }

    @Override // com.google.android.gms.common.internal.v
    public final void a() {
        Intent intent = this.f7348a;
        if (intent != null) {
            this.f7349b.startActivityForResult(intent, this.f7350c);
        }
    }
}
