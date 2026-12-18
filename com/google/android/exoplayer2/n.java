package com.google.android.exoplayer2;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class n implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6343c;

    public n(int i10, int i11, int i12) {
        this.f6341a = i10;
        this.f6342b = i11;
        this.f6343c = i12;
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f6341a == nVar.f6341a && this.f6342b == nVar.f6342b && this.f6343c == nVar.f6343c;
    }

    public final int hashCode() {
        return ((((527 + this.f6341a) * 31) + this.f6342b) * 31) + this.f6343c;
    }

    @Override // com.google.android.exoplayer2.h
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(a(0), this.f6341a);
        bundle.putInt(a(1), this.f6342b);
        bundle.putInt(a(2), this.f6343c);
        return bundle;
    }
}
