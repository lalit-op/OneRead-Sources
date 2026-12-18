package s7;

import a.m;
import a7.h;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.wps.fc.hpsf.Variant;
import c7.f;
import com.bumptech.glide.Priority;
import s7.a;
import w7.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<T extends a<T>> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16020a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f16023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f16025g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16026h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f16031m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Drawable f16033o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f16034p;
    public boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Resources.Theme f16038u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f16039v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f16040w;
    public boolean x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f16042z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f16021b = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f16022c = f.f5025c;
    public Priority d = Priority.NORMAL;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f16027i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16028j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f16029k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a7.b f16030l = v7.a.f17011b;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f16032n = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public a7.e f16035q = new a7.e();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public w7.b f16036r = new w7.b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Class<?> f16037s = Object.class;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f16041y = true;

    public static boolean e(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    public T a(a<?> aVar) {
        if (this.f16039v) {
            return (T) clone().a(aVar);
        }
        if (e(aVar.f16020a, 2)) {
            this.f16021b = aVar.f16021b;
        }
        if (e(aVar.f16020a, 262144)) {
            this.f16040w = aVar.f16040w;
        }
        if (e(aVar.f16020a, 1048576)) {
            this.f16042z = aVar.f16042z;
        }
        if (e(aVar.f16020a, 4)) {
            this.f16022c = aVar.f16022c;
        }
        if (e(aVar.f16020a, 8)) {
            this.d = aVar.d;
        }
        if (e(aVar.f16020a, 16)) {
            this.f16023e = aVar.f16023e;
            this.f16024f = 0;
            this.f16020a &= -33;
        }
        if (e(aVar.f16020a, 32)) {
            this.f16024f = aVar.f16024f;
            this.f16023e = null;
            this.f16020a &= -17;
        }
        if (e(aVar.f16020a, 64)) {
            this.f16025g = aVar.f16025g;
            this.f16026h = 0;
            this.f16020a &= -129;
        }
        if (e(aVar.f16020a, 128)) {
            this.f16026h = aVar.f16026h;
            this.f16025g = null;
            this.f16020a &= -65;
        }
        if (e(aVar.f16020a, 256)) {
            this.f16027i = aVar.f16027i;
        }
        if (e(aVar.f16020a, 512)) {
            this.f16029k = aVar.f16029k;
            this.f16028j = aVar.f16028j;
        }
        if (e(aVar.f16020a, 1024)) {
            this.f16030l = aVar.f16030l;
        }
        if (e(aVar.f16020a, 4096)) {
            this.f16037s = aVar.f16037s;
        }
        if (e(aVar.f16020a, 8192)) {
            this.f16033o = aVar.f16033o;
            this.f16034p = 0;
            this.f16020a &= -16385;
        }
        if (e(aVar.f16020a, 16384)) {
            this.f16034p = aVar.f16034p;
            this.f16033o = null;
            this.f16020a &= -8193;
        }
        if (e(aVar.f16020a, Variant.VT_RESERVED)) {
            this.f16038u = aVar.f16038u;
        }
        if (e(aVar.f16020a, 65536)) {
            this.f16032n = aVar.f16032n;
        }
        if (e(aVar.f16020a, 131072)) {
            this.f16031m = aVar.f16031m;
        }
        if (e(aVar.f16020a, 2048)) {
            this.f16036r.putAll(aVar.f16036r);
            this.f16041y = aVar.f16041y;
        }
        if (e(aVar.f16020a, 524288)) {
            this.x = aVar.x;
        }
        if (!this.f16032n) {
            this.f16036r.clear();
            int i10 = this.f16020a & (-2049);
            this.f16031m = false;
            this.f16020a = i10 & (-131073);
            this.f16041y = true;
        }
        this.f16020a |= aVar.f16020a;
        this.f16035q.f173b.i(aVar.f16035q.f173b);
        h();
        return this;
    }

    @Override // 
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public T clone() {
        try {
            T t = (T) super.clone();
            a7.e eVar = new a7.e();
            t.f16035q = eVar;
            eVar.f173b.i(this.f16035q.f173b);
            w7.b bVar = new w7.b();
            t.f16036r = bVar;
            bVar.putAll(this.f16036r);
            t.t = false;
            t.f16039v = false;
            return t;
        } catch (CloneNotSupportedException e4) {
            throw new RuntimeException(e4);
        }
    }

    public final T c(Class<?> cls) {
        if (this.f16039v) {
            return (T) clone().c(cls);
        }
        this.f16037s = cls;
        this.f16020a |= 4096;
        h();
        return this;
    }

    public final T d(f fVar) {
        if (this.f16039v) {
            return (T) clone().d(fVar);
        }
        m.q(fVar);
        this.f16022c = fVar;
        this.f16020a |= 4;
        h();
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Float.compare(aVar.f16021b, this.f16021b) == 0 && this.f16024f == aVar.f16024f && j.a(this.f16023e, aVar.f16023e) && this.f16026h == aVar.f16026h && j.a(this.f16025g, aVar.f16025g) && this.f16034p == aVar.f16034p && j.a(this.f16033o, aVar.f16033o) && this.f16027i == aVar.f16027i && this.f16028j == aVar.f16028j && this.f16029k == aVar.f16029k && this.f16031m == aVar.f16031m && this.f16032n == aVar.f16032n && this.f16040w == aVar.f16040w && this.x == aVar.x && this.f16022c.equals(aVar.f16022c) && this.d == aVar.d && this.f16035q.equals(aVar.f16035q) && this.f16036r.equals(aVar.f16036r) && this.f16037s.equals(aVar.f16037s) && j.a(this.f16030l, aVar.f16030l) && j.a(this.f16038u, aVar.f16038u)) {
                return true;
            }
        }
        return false;
    }

    public final T f(int i10, int i11) {
        if (this.f16039v) {
            return (T) clone().f(i10, i11);
        }
        this.f16029k = i10;
        this.f16028j = i11;
        this.f16020a |= 512;
        h();
        return this;
    }

    public final T g(Priority priority) {
        if (this.f16039v) {
            return (T) clone().g(priority);
        }
        m.q(priority);
        this.d = priority;
        this.f16020a |= 8;
        h();
        return this;
    }

    public final void h() {
        if (this.t) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
    }

    public final int hashCode() {
        float f10 = this.f16021b;
        char[] cArr = j.f17576a;
        return j.f(j.f(j.f(j.f(j.f(j.f(j.f((((((((((((((j.f((j.f((j.f(((Float.floatToIntBits(f10) + 527) * 31) + this.f16024f, this.f16023e) * 31) + this.f16026h, this.f16025g) * 31) + this.f16034p, this.f16033o) * 31) + (this.f16027i ? 1 : 0)) * 31) + this.f16028j) * 31) + this.f16029k) * 31) + (this.f16031m ? 1 : 0)) * 31) + (this.f16032n ? 1 : 0)) * 31) + (this.f16040w ? 1 : 0)) * 31) + (this.x ? 1 : 0), this.f16022c), this.d), this.f16035q), this.f16036r), this.f16037s), this.f16030l), this.f16038u);
    }

    public final a i(v7.b bVar) {
        if (this.f16039v) {
            return clone().i(bVar);
        }
        this.f16030l = bVar;
        this.f16020a |= 1024;
        h();
        return this;
    }

    public final a j() {
        if (this.f16039v) {
            return clone().j();
        }
        this.f16027i = false;
        this.f16020a |= 256;
        h();
        return this;
    }

    public final a k(h hVar) {
        if (this.f16039v) {
            return clone().k(hVar);
        }
        j7.j jVar = new j7.j(hVar);
        l(Bitmap.class, hVar);
        l(Drawable.class, jVar);
        l(BitmapDrawable.class, jVar);
        l(n7.c.class, new n7.e(hVar));
        h();
        return this;
    }

    public final a l(Class cls, h hVar) {
        if (this.f16039v) {
            return clone().l(cls, hVar);
        }
        m.q(hVar);
        this.f16036r.put(cls, hVar);
        int i10 = this.f16020a | 2048;
        this.f16032n = true;
        this.f16041y = false;
        this.f16020a = i10 | 65536 | 131072;
        this.f16031m = true;
        h();
        return this;
    }

    public final T m(h<Bitmap>... hVarArr) {
        if (hVarArr.length > 1) {
            return (T) k(new a7.c(hVarArr));
        }
        if (hVarArr.length == 1) {
            return (T) k(hVarArr[0]);
        }
        h();
        return this;
    }

    public final a n() {
        if (this.f16039v) {
            return clone().n();
        }
        this.f16042z = true;
        this.f16020a |= 1048576;
        h();
        return this;
    }
}
