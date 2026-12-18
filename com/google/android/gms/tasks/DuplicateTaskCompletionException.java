package com.google.android.gms.tasks;

import zb.g;

/* JADX INFO: loaded from: classes2.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    public DuplicateTaskCompletionException(String str, Exception exc) {
        super(str, exc);
    }

    public static IllegalStateException of(g<?> gVar) {
        String strConcat;
        if (!gVar.n()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excK = gVar.k();
        if (excK != null) {
            strConcat = "failure";
        } else if (gVar.o()) {
            strConcat = "result ".concat(String.valueOf(gVar.l()));
        } else {
            strConcat = gVar.m() ? "cancellation" : "unknown issue";
        }
        return new DuplicateTaskCompletionException("Complete with: ".concat(strConcat), excK);
    }
}
