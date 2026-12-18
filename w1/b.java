package w1;

import androidx.appcompat.widget.wps.java.awt.Rectangle;

/* JADX INFO: loaded from: classes.dex */
public class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f17398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p1.b f17400c;
    public Rectangle d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f17402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f17403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public r1.c f17405i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f17406j;

    @Override // w1.g
    public final boolean a() {
        return this.f17401e;
    }

    @Override // w1.g
    public final boolean b() {
        return this.f17402f;
    }

    @Override // w1.g
    public final int c() {
        return this.f17399b;
    }

    @Override // w1.g
    public final void d(Rectangle rectangle) {
        this.d = rectangle;
    }

    @Override // w1.g
    public void dispose() {
        g gVar = this.f17398a;
        if (gVar != null) {
            gVar.dispose();
            this.f17398a = null;
        }
        this.d = null;
        p1.b bVar = this.f17400c;
        if (bVar != null) {
            bVar.f15137b = null;
            p1.a aVar = bVar.f15140f;
            if (aVar != null) {
                aVar.f15135b = null;
                bVar.f15140f = null;
            }
            this.f17400c = null;
        }
        r1.c cVar = this.f17405i;
        if (cVar != null) {
            if (cVar.f15682b != null) {
                cVar.f15682b = null;
            }
            this.f17405i = null;
        }
    }

    @Override // w1.g
    public final int e() {
        return this.f17406j;
    }

    @Override // w1.g
    public final void f() {
        this.f17401e = true;
    }

    @Override // w1.g
    public final void g(int i10) {
    }

    @Override // w1.g
    public Rectangle getBounds() {
        return this.d;
    }

    @Override // w1.g
    public final float getRotation() {
        return this.f17403g;
    }

    @Override // w1.g
    public short getType() {
        return (short) -1;
    }

    @Override // w1.g
    public final void h(float f10) {
        this.f17403g = f10;
    }

    @Override // w1.g
    public final void i(k kVar) {
        this.f17398a = kVar;
    }

    @Override // w1.g
    public final boolean isHidden() {
        return this.f17404h;
    }

    @Override // w1.g
    public final void j() {
        this.f17402f = true;
    }

    @Override // w1.g
    public final void k(int i10) {
        this.f17399b = i10;
    }

    @Override // w1.g
    public final void l() {
    }

    public final boolean m() {
        return this.f17405i != null;
    }
}
