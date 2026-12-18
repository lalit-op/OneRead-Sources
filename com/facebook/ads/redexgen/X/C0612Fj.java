package com.facebook.ads.redexgen.X;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0612Fj {
    public C0606Fd A00;
    public C0608Ff A01;
    public final int A02;
    public final int A03;
    public final SparseArray<C0610Fh> A08 = new SparseArray<>();
    public final SparseArray<C0605Fc> A06 = new SparseArray<>();
    public final SparseArray<C0607Fe> A07 = new SparseArray<>();
    public final SparseArray<C0605Fc> A04 = new SparseArray<>();
    public final SparseArray<C0607Fe> A05 = new SparseArray<>();

    public C0612Fj(int i10, int i11) {
        this.A03 = i10;
        this.A02 = i11;
    }

    public final void A00() {
        this.A08.clear();
        this.A06.clear();
        this.A07.clear();
        this.A04.clear();
        this.A05.clear();
        this.A00 = null;
        this.A01 = null;
    }
}
