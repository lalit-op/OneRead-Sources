package com.airbnb.lottie.model;

import a.j;

/* JADX INFO: loaded from: classes.dex */
public final class DocumentData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5208c;
    public final Justification d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f5210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f5211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5212h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5213i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f5214j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f5215k;

    public enum Justification {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public DocumentData(String str, String str2, float f10, Justification justification, int i10, float f11, float f12, int i11, int i12, float f13, boolean z10) {
        this.f5206a = str;
        this.f5207b = str2;
        this.f5208c = f10;
        this.d = justification;
        this.f5209e = i10;
        this.f5210f = f11;
        this.f5211g = f12;
        this.f5212h = i11;
        this.f5213i = i12;
        this.f5214j = f13;
        this.f5215k = z10;
    }

    public final int hashCode() {
        int iOrdinal = ((this.d.ordinal() + (((int) (j.g(this.f5207b, this.f5206a.hashCode() * 31, 31) + this.f5208c)) * 31)) * 31) + this.f5209e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f5210f);
        return (((iOrdinal * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f5212h;
    }
}
