package kotlin.jvm.internal;

import lh.k;
import lh.l;
import lh.m;
import lh.n;
import lh.o;
import lh.p;
import lh.q;
import lh.r;
import lh.s;
import lh.t;
import lh.u;
import lh.v;
import lh.w;

/* JADX INFO: loaded from: classes2.dex */
public final class j {
    public static void a(int i10, Object obj) {
        int arity;
        if (obj != null) {
            boolean z10 = false;
            if (obj instanceof eh.a) {
                if (obj instanceof e) {
                    arity = ((e) obj).getArity();
                } else if (obj instanceof lh.a) {
                    arity = 0;
                } else if (obj instanceof l) {
                    arity = 1;
                } else if (obj instanceof p) {
                    arity = 2;
                } else if (obj instanceof q) {
                    arity = 3;
                } else if (obj instanceof r) {
                    arity = 4;
                } else if (obj instanceof s) {
                    arity = 5;
                } else if (obj instanceof t) {
                    arity = 6;
                } else if (obj instanceof u) {
                    arity = 7;
                } else if (obj instanceof v) {
                    arity = 8;
                } else if (obj instanceof w) {
                    arity = 9;
                } else if (obj instanceof lh.b) {
                    arity = 10;
                } else if (obj instanceof lh.c) {
                    arity = 11;
                } else if (obj instanceof lh.d) {
                    arity = 12;
                } else if (obj instanceof lh.e) {
                    arity = 13;
                } else if (obj instanceof lh.f) {
                    arity = 14;
                } else if (obj instanceof lh.g) {
                    arity = 15;
                } else if (obj instanceof lh.h) {
                    arity = 16;
                } else if (obj instanceof lh.i) {
                    arity = 17;
                } else if (obj instanceof lh.j) {
                    arity = 18;
                } else if (obj instanceof k) {
                    arity = 19;
                } else if (obj instanceof m) {
                    arity = 20;
                } else if (obj instanceof n) {
                    arity = 21;
                } else {
                    arity = obj instanceof o ? 22 : -1;
                }
                if (arity == i10) {
                    z10 = true;
                }
            }
            if (z10) {
                return;
            }
            b(obj, "kotlin.jvm.functions.Function" + i10);
            throw null;
        }
    }

    public static void b(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(alldocumentreader.office.viewer.filereader.utils.d.d(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        f.i(j.class.getName(), classCastException);
        throw classCastException;
    }
}
