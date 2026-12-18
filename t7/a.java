package t7;

import com.bumptech.glide.request.SingleRequest;
import w7.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<T> implements c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s7.b f16282c;

    public a() {
        if (!j.h(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
        }
        this.f16280a = Integer.MIN_VALUE;
        this.f16281b = Integer.MIN_VALUE;
    }

    @Override // t7.c
    public final void a() {
    }

    @Override // t7.c
    public final void b() {
    }

    @Override // t7.c
    public final void c() {
    }

    @Override // t7.c
    public final void d(b bVar) throws Throwable {
        ((SingleRequest) bVar).o(this.f16280a, this.f16281b);
    }

    @Override // t7.c
    public final void f(s7.b bVar) {
        this.f16282c = bVar;
    }

    @Override // t7.c
    public final s7.b g() {
        return this.f16282c;
    }

    @Override // p7.i
    public final void onDestroy() {
    }

    @Override // p7.i
    public final void onStart() {
    }

    @Override // p7.i
    public final void onStop() {
    }
}
