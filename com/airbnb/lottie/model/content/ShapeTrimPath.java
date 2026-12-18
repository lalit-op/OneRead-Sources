package com.airbnb.lottie.model.content;

import alldocumentreader.office.viewer.filereader.utils.d;
import c6.k;
import e6.r;
import j6.b;

/* JADX INFO: loaded from: classes.dex */
public final class ShapeTrimPath implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f5248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i6.b f5249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i6.b f5250c;
    public final i6.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5251e;

    public enum Type {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static Type forId(int i10) {
            if (i10 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i10 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException(d.b("Unknown trim path type ", i10));
        }
    }

    public ShapeTrimPath(String str, Type type, i6.b bVar, i6.b bVar2, i6.b bVar3, boolean z10) {
        this.f5248a = type;
        this.f5249b = bVar;
        this.f5250c = bVar2;
        this.d = bVar3;
        this.f5251e = z10;
    }

    @Override // j6.b
    public final e6.b a(k kVar, com.airbnb.lottie.model.layer.a aVar) {
        return new r(aVar, this);
    }

    public final String toString() {
        return "Trim Path: {start: " + this.f5249b + ", end: " + this.f5250c + ", offset: " + this.d + "}";
    }
}
