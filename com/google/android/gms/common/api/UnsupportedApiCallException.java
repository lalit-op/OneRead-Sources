package com.google.android.gms.common.api;

/* JADX INFO: loaded from: classes.dex */
public final class UnsupportedApiCallException extends UnsupportedOperationException {
    private final lb.d zza;

    public UnsupportedApiCallException(lb.d dVar) {
        this.zza = dVar;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "Missing ".concat(String.valueOf(this.zza));
    }
}
