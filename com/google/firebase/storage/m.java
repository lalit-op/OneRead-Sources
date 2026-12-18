package com.google.firebase.storage;

import zb.x;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements zb.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f3.p f8611a;

    public /* synthetic */ m(f3.p pVar) {
        this.f8611a = pVar;
    }

    @Override // zb.b
    public final void b() {
        x xVar = (x) ((k2.c) this.f8611a.f10931b).f13208a;
        synchronized (xVar.f19944a) {
            if (xVar.f19946c) {
                return;
            }
            xVar.f19946c = true;
            xVar.f19947e = null;
            xVar.f19945b.b(xVar);
        }
    }
}
