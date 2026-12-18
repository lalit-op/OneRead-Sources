package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m1 implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m1 f6272b = new m1(ImmutableList.of());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableList<a> f6273a;

    public static final class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u9.e0 f6274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f6275b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6276c;
        public final boolean[] d;

        static {
            new a0(4);
        }

        public a(u9.e0 e0Var, int[] iArr, int i10, boolean[] zArr) {
            int length = iArr.length;
            int i11 = e0Var.f16567a;
            ka.a.c(i11 == length && i11 == zArr.length);
            this.f6274a = e0Var;
            this.f6275b = (int[]) iArr.clone();
            this.f6276c = i10;
            this.d = (boolean[]) zArr.clone();
        }

        public static String a(int i10) {
            return Integer.toString(i10, 36);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f6276c == aVar.f6276c && this.f6274a.equals(aVar.f6274a) && Arrays.equals(this.f6275b, aVar.f6275b) && Arrays.equals(this.d, aVar.d);
        }

        public final int hashCode() {
            return Arrays.hashCode(this.d) + ((((Arrays.hashCode(this.f6275b) + (this.f6274a.hashCode() * 31)) * 31) + this.f6276c) * 31);
        }

        @Override // com.google.android.exoplayer2.h
        public final Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putBundle(a(0), this.f6274a.toBundle());
            bundle.putIntArray(a(1), this.f6275b);
            bundle.putInt(a(2), this.f6276c);
            bundle.putBooleanArray(a(3), this.d);
            return bundle;
        }
    }

    public m1(List<a> list) {
        this.f6273a = ImmutableList.copyOf((Collection) list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m1.class != obj.getClass()) {
            return false;
        }
        return this.f6273a.equals(((m1) obj).f6273a);
    }

    public final int hashCode() {
        return this.f6273a.hashCode();
    }

    @Override // com.google.android.exoplayer2.h
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(Integer.toString(0, 36), ka.b.d(this.f6273a));
        return bundle;
    }
}
