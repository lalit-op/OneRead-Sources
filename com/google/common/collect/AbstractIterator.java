package com.google.common.collect;

import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractIterator<T> extends i0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public State f8177a = State.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @CheckForNull
    public T f8178b;

    public enum State {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8180a;

        static {
            int[] iArr = new int[State.values().length];
            f8180a = iArr;
            try {
                iArr[State.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8180a[State.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @CheckForNull
    public abstract T a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        State state = this.f8177a;
        State state2 = State.FAILED;
        if (!(state != state2)) {
            throw new IllegalStateException();
        }
        int i10 = a.f8180a[state.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            return true;
        }
        this.f8177a = state2;
        this.f8178b = a();
        if (this.f8177a == State.DONE) {
            return false;
        }
        this.f8177a = State.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f8177a = State.NOT_READY;
        T t = this.f8178b;
        this.f8178b = null;
        return t;
    }
}
