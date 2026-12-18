package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends i0<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8371b;

    public o(Object obj) {
        this.f8371b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f8370a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f8370a) {
            throw new NoSuchElementException();
        }
        this.f8370a = true;
        return this.f8371b;
    }
}
