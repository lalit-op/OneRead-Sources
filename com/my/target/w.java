package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.internal.appset.zzr;
import com.my.target.z6;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9985a = false;

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10, z6 z6Var, String str, hb.b bVar) {
        int i11 = bVar.f12230b;
        if (i11 != i10) {
            z6Var.a(i11);
            c9.a("AppSetIdProvider: new scope value has been received: " + i11);
            addParam("asis", String.valueOf(i11));
        }
        String str2 = bVar.f12229a;
        if (str2.equals(str)) {
            return;
        }
        z6Var.c(str2);
        addParam("asid", str2);
        c9.a("AppSetIdProvider: new id value has been received: ".concat(str2));
    }

    @Override // com.my.target.i1
    public void collectData(Context context) {
        if (z.a()) {
            c9.a("AppSetIdProvider: You must not call collectData method from main thread");
            return;
        }
        if (this.f9985a) {
            return;
        }
        this.f9985a = true;
        final z6 z6VarA = z6.a(context);
        final String strA = z6VarA.a();
        final int iB = z6VarA.b();
        if (!TextUtils.isEmpty(strA)) {
            addParam("asid", strA);
        }
        if (iB != -1) {
            addParam("asis", String.valueOf(iB));
        }
        try {
            new zzr(context).getAppSetIdInfo().f(z.f10058a, new zb.e() { // from class: ye.m
                @Override // zb.e
                public final void onSuccess(Object obj) {
                    int i10 = iB;
                    z6 z6Var = z6VarA;
                    this.f19604a.a(i10, z6Var, strA, (hb.b) obj);
                }
            });
        } catch (Throwable unused) {
            c9.a("AppSetIdProvider: error occurred while trying to access app set id info");
        }
    }
}
