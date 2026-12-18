package u8;

import com.google.android.exoplayer2.l1;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public interface b {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f16481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l1 f16482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f16483c;
        public final u9.n.b d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f16484e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final l1 f16485f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f16486g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final u9.n.b f16487h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f16488i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f16489j;

        public a(long j10, l1 l1Var, int i10, u9.n.b bVar, long j11, l1 l1Var2, int i11, u9.n.b bVar2, long j12, long j13) {
            this.f16481a = j10;
            this.f16482b = l1Var;
            this.f16483c = i10;
            this.d = bVar;
            this.f16484e = j11;
            this.f16485f = l1Var2;
            this.f16486g = i11;
            this.f16487h = bVar2;
            this.f16488i = j12;
            this.f16489j = j13;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f16481a == aVar.f16481a && this.f16483c == aVar.f16483c && this.f16484e == aVar.f16484e && this.f16486g == aVar.f16486g && this.f16488i == aVar.f16488i && this.f16489j == aVar.f16489j && com.google.common.base.e.a(this.f16482b, aVar.f16482b) && com.google.common.base.e.a(this.d, aVar.d) && com.google.common.base.e.a(this.f16485f, aVar.f16485f) && com.google.common.base.e.a(this.f16487h, aVar.f16487h);
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{Long.valueOf(this.f16481a), this.f16482b, Integer.valueOf(this.f16483c), this.d, Long.valueOf(this.f16484e), this.f16485f, Integer.valueOf(this.f16486g), this.f16487h, Long.valueOf(this.f16488i), Long.valueOf(this.f16489j)});
        }
    }

    void A();

    void B();

    void C();

    void D();

    @Deprecated
    void E();

    @Deprecated
    void F();

    void G();

    void H();

    void I();

    void J();

    void K();

    void L();

    @Deprecated
    void M();

    void N();

    void O();

    void P();

    void Q();

    void R();

    void S();

    void T();

    void U();

    @Deprecated
    void V();

    @Deprecated
    void W();

    @Deprecated
    void X();

    void Y();

    void Z();

    void a();

    void a0();

    void b();

    void b0();

    void c();

    void c0();

    void d();

    void d0();

    @Deprecated
    void e();

    void e0();

    void f();

    void f0();

    void g();

    void g0();

    void h();

    void h0();

    void i();

    void i0();

    void j();

    void j0();

    void k();

    void k0();

    void l();

    @Deprecated
    void l0();

    void m();

    void m0();

    void n();

    @Deprecated
    void n0();

    void o();

    void o0();

    void onRenderedFirstFrame();

    @Deprecated
    void onSeekProcessed();

    void p();

    @Deprecated
    void p0();

    @Deprecated
    void q();

    void q0();

    @Deprecated
    void r();

    void s();

    void t();

    @Deprecated
    void u();

    void v();

    @Deprecated
    void w();

    void x();

    @Deprecated
    void y();

    void z();
}
