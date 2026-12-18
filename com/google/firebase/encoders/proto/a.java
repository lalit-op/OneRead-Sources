package com.google.firebase.encoders.proto;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Protobuf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Protobuf.IntEncoding f8470b;

    public a(int i10, Protobuf.IntEncoding intEncoding) {
        this.f8469a = i10;
        this.f8470b = intEncoding;
    }

    @Override // java.lang.annotation.Annotation
    public final Class<? extends Annotation> annotationType() {
        return Protobuf.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Protobuf)) {
            return false;
        }
        Protobuf protobuf = (Protobuf) obj;
        return this.f8469a == ((a) protobuf).f8469a && this.f8470b.equals(((a) protobuf).f8470b);
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (14552422 ^ this.f8469a) + (this.f8470b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f8469a + "intEncoding=" + this.f8470b + ')';
    }
}
