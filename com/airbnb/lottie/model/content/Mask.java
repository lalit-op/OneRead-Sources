package com.airbnb.lottie.model.content;

import i6.d;

/* JADX INFO: loaded from: classes.dex */
public final class Mask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaskMode f5218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i6.a f5219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f5220c;
    public final boolean d;

    public enum MaskMode {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public Mask(MaskMode maskMode, i6.a aVar, d dVar, boolean z10) {
        this.f5218a = maskMode;
        this.f5219b = aVar;
        this.f5220c = dVar;
        this.d = z10;
    }
}
