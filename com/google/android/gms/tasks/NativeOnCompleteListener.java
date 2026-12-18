package com.google.android.gms.tasks;

import zb.c;
import zb.g;

/* JADX INFO: loaded from: classes2.dex */
public class NativeOnCompleteListener implements c<Object> {
    public native void nativeOnComplete(long j10, Object obj, boolean z10, boolean z11, String str);

    @Override // zb.c
    public final void onComplete(g<Object> gVar) {
        Object objL;
        String message;
        Exception excK;
        if (gVar.o()) {
            objL = gVar.l();
            message = null;
        } else if (gVar.m() || (excK = gVar.k()) == null) {
            objL = null;
            message = null;
        } else {
            message = excK.getMessage();
            objL = null;
        }
        nativeOnComplete(0L, objL, gVar.o(), gVar.m(), message);
    }
}
