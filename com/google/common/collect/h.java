package com.google.common.collect;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8364a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f8365b = new b(-1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f8366c = new b(1);

    public class a extends h {
        public static h f(int i10) {
            if (i10 < 0) {
                return h.f8365b;
            }
            return i10 > 0 ? h.f8366c : h.f8364a;
        }

        @Override // com.google.common.collect.h
        public final h a(int i10, int i11) {
            int i12;
            if (i10 < i11) {
                i12 = -1;
            } else {
                i12 = i10 > i11 ? 1 : 0;
            }
            return f(i12);
        }

        @Override // com.google.common.collect.h
        public final <T> h b(T t, T t10, Comparator<T> comparator) {
            return f(comparator.compare(t, t10));
        }

        @Override // com.google.common.collect.h
        public final h c(boolean z10, boolean z11) {
            int i10;
            if (z10 == z11) {
                i10 = 0;
            } else {
                i10 = z10 ? 1 : -1;
            }
            return f(i10);
        }

        @Override // com.google.common.collect.h
        public final h d(boolean z10, boolean z11) {
            int i10;
            if (z11 == z10) {
                i10 = 0;
            } else {
                i10 = z11 ? 1 : -1;
            }
            return f(i10);
        }

        @Override // com.google.common.collect.h
        public final int e() {
            return 0;
        }
    }

    public static final class b extends h {
        public final int d;

        public b(int i10) {
            this.d = i10;
        }

        @Override // com.google.common.collect.h
        public final h a(int i10, int i11) {
            return this;
        }

        @Override // com.google.common.collect.h
        public final <T> h b(T t, T t10, Comparator<T> comparator) {
            return this;
        }

        @Override // com.google.common.collect.h
        public final h c(boolean z10, boolean z11) {
            return this;
        }

        @Override // com.google.common.collect.h
        public final h d(boolean z10, boolean z11) {
            return this;
        }

        @Override // com.google.common.collect.h
        public final int e() {
            return this.d;
        }
    }

    public abstract h a(int i10, int i11);

    public abstract <T> h b(T t, T t10, Comparator<T> comparator);

    public abstract h c(boolean z10, boolean z11);

    public abstract h d(boolean z10, boolean z11);

    public abstract int e();
}
