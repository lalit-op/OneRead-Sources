package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class a<T> implements Iterator<T>, mh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T[] f13510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13511b;

    public a(T[] tArr) {
        this.f13510a = tArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f13511b < this.f13510a.length;
    }

    @Override // java.util.Iterator
    public final T next() {
        try {
            T[] tArr = this.f13510a;
            int i10 = this.f13511b;
            this.f13511b = i10 + 1;
            return tArr[i10];
        } catch (ArrayIndexOutOfBoundsException e4) {
            this.f13511b--;
            throw new NoSuchElementException(e4.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
