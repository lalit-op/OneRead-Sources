package f3;

import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class l1 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10898c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10900f;

    public l1() {
        super(31);
    }

    public l1(int i10, int i11, int i12, int i13) {
        this();
        this.f10898c = i10;
        this.d = i11;
        this.f10899e = i12;
        this.f10900f = i13;
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) throws EOFException {
        cVar.h(i10);
        return new l1(cVar.readInt(), cVar.readInt(), cVar.readInt(), cVar.readInt());
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  xNum: " + this.f10898c + "\n  xDenom: " + this.d + "\n  yNum: " + this.f10899e + "\n  yDenom: " + this.f10900f;
    }
}
