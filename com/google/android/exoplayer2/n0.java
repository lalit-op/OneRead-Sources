package com.google.android.exoplayer2;

import android.net.Uri;
import android.os.Bundle;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements com.google.android.exoplayer2.h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a0 f6344f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f6346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f6347c;
    public final o0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f6348e;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f6349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Uri f6350b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b.a f6351c = new b.a();
        public final d.a d = new d.a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List<t9.c> f6352e = Collections.emptyList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ImmutableList<i> f6353f = ImmutableList.of();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final e.a f6354g = new e.a();

        public final n0 a() {
            d.a aVar = this.d;
            aVar.getClass();
            aVar.getClass();
            ka.a.e(true);
            Uri uri = this.f6350b;
            g gVar = uri != null ? new g(uri, null, null, this.f6352e, null, this.f6353f, null) : null;
            String str = this.f6349a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            b.a aVar2 = this.f6351c;
            aVar2.getClass();
            c cVar = new c(aVar2);
            e.a aVar3 = this.f6354g;
            return new n0(str2, cVar, gVar, new e(aVar3.f6380a, aVar3.f6381b, aVar3.f6382c, aVar3.d, aVar3.f6383e), o0.H);
        }
    }

    public static class b implements com.google.android.exoplayer2.h {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a5.a f6355f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f6356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f6357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f6358c;
        public final boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f6359e;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public long f6360a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public long f6361b = Long.MIN_VALUE;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f6362c;
            public boolean d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f6363e;
        }

        static {
            new c(new a());
            f6355f = new a5.a(4);
        }

        public b(a aVar) {
            this.f6356a = aVar.f6360a;
            this.f6357b = aVar.f6361b;
            this.f6358c = aVar.f6362c;
            this.d = aVar.d;
            this.f6359e = aVar.f6363e;
        }

        public static String a(int i10) {
            return Integer.toString(i10, 36);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f6356a == bVar.f6356a && this.f6357b == bVar.f6357b && this.f6358c == bVar.f6358c && this.d == bVar.d && this.f6359e == bVar.f6359e;
        }

        public final int hashCode() {
            long j10 = this.f6356a;
            int i10 = ((int) (j10 ^ (j10 >>> 32))) * 31;
            long j11 = this.f6357b;
            return ((((((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f6358c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f6359e ? 1 : 0);
        }

        @Override // com.google.android.exoplayer2.h
        public final Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putLong(a(0), this.f6356a);
            bundle.putLong(a(1), this.f6357b);
            bundle.putBoolean(a(2), this.f6358c);
            bundle.putBoolean(a(3), this.d);
            bundle.putBoolean(a(4), this.f6359e);
            return bundle;
        }
    }

    @Deprecated
    public static final class c extends b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final c f6364g = new c(new b.a());

        public c(b.a aVar) {
            super(aVar);
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f6365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Uri f6366b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ImmutableMap<String, String> f6367c;
        public final boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f6368e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f6369f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final ImmutableList<Integer> f6370g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final byte[] f6371h;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ImmutableMap<String, String> f6372a = ImmutableMap.of();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final ImmutableList<Integer> f6373b = ImmutableList.of();
        }

        public d(a aVar) {
            aVar.getClass();
            aVar.getClass();
            ka.a.e(true);
            aVar.getClass();
            throw null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f6365a.equals(dVar.f6365a) && ka.z.a(this.f6366b, dVar.f6366b) && ka.z.a(this.f6367c, dVar.f6367c) && this.d == dVar.d && this.f6369f == dVar.f6369f && this.f6368e == dVar.f6368e && this.f6370g.equals(dVar.f6370g) && Arrays.equals(this.f6371h, dVar.f6371h);
        }

        public final int hashCode() {
            int iHashCode = this.f6365a.hashCode() * 31;
            Uri uri = this.f6366b;
            return Arrays.hashCode(this.f6371h) + ((this.f6370g.hashCode() + ((((((((this.f6367c.hashCode() + ((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f6369f ? 1 : 0)) * 31) + (this.f6368e ? 1 : 0)) * 31)) * 31);
        }
    }

    public static final class e implements com.google.android.exoplayer2.h {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final e f6374f = new e(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a5.b f6375g = new a5.b(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f6376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f6377b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f6378c;
        public final float d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f6379e;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public long f6380a = -9223372036854775807L;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final long f6381b = -9223372036854775807L;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final long f6382c = -9223372036854775807L;
            public float d = -3.4028235E38f;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public float f6383e = -3.4028235E38f;
        }

        @Deprecated
        public e(long j10, long j11, long j12, float f10, float f11) {
            this.f6376a = j10;
            this.f6377b = j11;
            this.f6378c = j12;
            this.d = f10;
            this.f6379e = f11;
        }

        public static String a(int i10) {
            return Integer.toString(i10, 36);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f6376a == eVar.f6376a && this.f6377b == eVar.f6377b && this.f6378c == eVar.f6378c && this.d == eVar.d && this.f6379e == eVar.f6379e;
        }

        public final int hashCode() {
            long j10 = this.f6376a;
            long j11 = this.f6377b;
            int i10 = ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f6378c;
            int i11 = (i10 + ((int) (j12 ^ (j12 >>> 32)))) * 31;
            float f10 = this.d;
            int iFloatToIntBits = (i11 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
            float f11 = this.f6379e;
            return iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0);
        }

        @Override // com.google.android.exoplayer2.h
        public final Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putLong(a(0), this.f6376a);
            bundle.putLong(a(1), this.f6377b);
            bundle.putLong(a(2), this.f6378c);
            bundle.putFloat(a(3), this.d);
            bundle.putFloat(a(4), this.f6379e);
            return bundle;
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f6384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f6385b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f6386c;
        public final List<t9.c> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f6387e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ImmutableList<i> f6388f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Object f6389g;

        public f() {
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public f(Uri uri, String str, d dVar, List list, String str2, ImmutableList immutableList, Object obj) {
            this.f6384a = uri;
            this.f6385b = str;
            this.f6386c = dVar;
            this.d = list;
            this.f6387e = str2;
            this.f6388f = immutableList;
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            for (int i10 = 0; i10 < immutableList.size(); i10++) {
                i iVar = (i) immutableList.get(i10);
                iVar.getClass();
                aVarBuilder.c(new h(new i.a(iVar)));
            }
            aVarBuilder.f();
            this.f6389g = obj;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f6384a.equals(fVar.f6384a) && ka.z.a(this.f6385b, fVar.f6385b) && ka.z.a(this.f6386c, fVar.f6386c) && ka.z.a(null, null) && this.d.equals(fVar.d) && ka.z.a(this.f6387e, fVar.f6387e) && this.f6388f.equals(fVar.f6388f) && ka.z.a(this.f6389g, fVar.f6389g);
        }

        public final int hashCode() {
            int iHashCode = this.f6384a.hashCode() * 31;
            String str = this.f6385b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            d dVar = this.f6386c;
            int iHashCode3 = (this.d.hashCode() + ((((iHashCode2 + (dVar == null ? 0 : dVar.hashCode())) * 31) + 0) * 31)) * 31;
            String str2 = this.f6387e;
            int iHashCode4 = (this.f6388f.hashCode() + ((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
            Object obj = this.f6389g;
            return iHashCode4 + (obj != null ? obj.hashCode() : 0);
        }
    }

    @Deprecated
    public static final class g extends f {
        public g(Uri uri, String str, d dVar, List list, String str2, ImmutableList immutableList, Object obj) {
            super(uri, str, dVar, list, str2, immutableList, obj);
        }
    }

    @Deprecated
    public static final class h extends i {
        public h(i.a aVar) {
            super(aVar);
        }
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f6390a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f6391b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f6392c;
        public final int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f6393e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f6394f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f6395g;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Uri f6396a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f6397b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f6398c;
            public final int d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final int f6399e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final String f6400f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final String f6401g;

            public a(i iVar) {
                this.f6396a = iVar.f6390a;
                this.f6397b = iVar.f6391b;
                this.f6398c = iVar.f6392c;
                this.d = iVar.d;
                this.f6399e = iVar.f6393e;
                this.f6400f = iVar.f6394f;
                this.f6401g = iVar.f6395g;
            }
        }

        public i(a aVar) {
            this.f6390a = aVar.f6396a;
            this.f6391b = aVar.f6397b;
            this.f6392c = aVar.f6398c;
            this.d = aVar.d;
            this.f6393e = aVar.f6399e;
            this.f6394f = aVar.f6400f;
            this.f6395g = aVar.f6401g;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return this.f6390a.equals(iVar.f6390a) && ka.z.a(this.f6391b, iVar.f6391b) && ka.z.a(this.f6392c, iVar.f6392c) && this.d == iVar.d && this.f6393e == iVar.f6393e && ka.z.a(this.f6394f, iVar.f6394f) && ka.z.a(this.f6395g, iVar.f6395g);
        }

        public final int hashCode() {
            int iHashCode = this.f6390a.hashCode() * 31;
            String str = this.f6391b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f6392c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.d) * 31) + this.f6393e) * 31;
            String str3 = this.f6394f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f6395g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }
    }

    static {
        new a().a();
        f6344f = new a0(1);
    }

    public n0(String str, c cVar, g gVar, e eVar, o0 o0Var) {
        this.f6345a = str;
        this.f6346b = gVar;
        this.f6347c = eVar;
        this.d = o0Var;
        this.f6348e = cVar;
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return ka.z.a(this.f6345a, n0Var.f6345a) && this.f6348e.equals(n0Var.f6348e) && ka.z.a(this.f6346b, n0Var.f6346b) && ka.z.a(this.f6347c, n0Var.f6347c) && ka.z.a(this.d, n0Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.f6345a.hashCode() * 31;
        g gVar = this.f6346b;
        return this.d.hashCode() + ((this.f6348e.hashCode() + ((this.f6347c.hashCode() + ((iHashCode + (gVar != null ? gVar.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    @Override // com.google.android.exoplayer2.h
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString(a(0), this.f6345a);
        bundle.putBundle(a(1), this.f6347c.toBundle());
        bundle.putBundle(a(2), this.d.toBundle());
        bundle.putBundle(a(3), this.f6348e.toBundle());
        return bundle;
    }
}
