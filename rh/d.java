package rh;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes2.dex */
public final class d<T> extends e<T> implements Iterator<T>, kotlin.coroutines.c<eh.d>, mh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f15893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlin.coroutines.c<? super eh.d> f15894c;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rh.e
    public final CoroutineSingletons a(String str, kotlin.coroutines.c frame) {
        this.f15893b = str;
        this.f15892a = 3;
        this.f15894c = frame;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.jvm.internal.f.f(frame, "frame");
        return coroutineSingletons;
    }

    public final RuntimeException b() {
        int i10 = this.f15892a;
        if (i10 == 4) {
            return new NoSuchElementException();
        }
        if (i10 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f15892a);
    }

    @Override // kotlin.coroutines.c
    public final CoroutineContext getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10;
        while (true) {
            i10 = this.f15892a;
            if (i10 != 0) {
                break;
            }
            this.f15892a = 5;
            kotlin.coroutines.c<? super eh.d> cVar = this.f15894c;
            kotlin.jvm.internal.f.c(cVar);
            this.f15894c = null;
            cVar.resumeWith(Result.m11constructorimpl(eh.d.f10775a));
        }
        if (i10 == 1) {
            kotlin.jvm.internal.f.c(null);
            throw null;
        }
        if (i10 == 2 || i10 == 3) {
            return true;
        }
        if (i10 == 4) {
            return false;
        }
        throw b();
    }

    @Override // java.util.Iterator
    public final T next() {
        int i10 = this.f15892a;
        if (i10 == 0 || i10 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i10 == 2) {
            this.f15892a = 1;
            kotlin.jvm.internal.f.c(null);
            throw null;
        }
        if (i10 != 3) {
            throw b();
        }
        this.f15892a = 0;
        T t = this.f15893b;
        this.f15893b = null;
        return t;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kotlin.coroutines.c
    public final void resumeWith(Object obj) {
        rb.a.n0(obj);
        this.f15892a = 4;
    }
}
