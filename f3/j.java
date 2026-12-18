package f3;

import android.graphics.Point;

/* JADX INFO: loaded from: classes.dex */
public final class j extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Point f10888c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f10889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f10890f;

    public j() {
        super(41);
    }

    public j(Point point, int i10, float f10, float f11) {
        this();
        this.f10888c = point;
        this.d = i10;
        this.f10889e = f10;
        this.f10890f = f11;
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) {
        return new j(cVar.G(), (int) cVar.m(), cVar.readFloat(), cVar.readFloat());
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  center: " + this.f10888c + "\n  radius: " + this.d + "\n  startAngle: " + this.f10889e + "\n  sweepAngle: " + this.f10890f;
    }
}
