package f3;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10949c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10953h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f10954i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f10955j;

    public q(e3.c cVar) {
        cVar.m();
        this.f10947a = cVar.readInt();
        this.f10948b = cVar.readInt();
        this.f10949c = cVar.readUnsignedShort();
        this.d = cVar.readUnsignedShort();
        this.f10950e = (int) cVar.m();
        this.f10951f = (int) cVar.m();
        this.f10952g = cVar.readInt();
        this.f10953h = cVar.readInt();
        this.f10954i = (int) cVar.m();
        this.f10955j = (int) cVar.m();
    }

    public final String toString() {
        return "    size: 40\n    width: " + this.f10947a + "\n    height: " + this.f10948b + "\n    planes: " + this.f10949c + "\n    bitCount: " + this.d + "\n    compression: " + this.f10950e + "\n    sizeImage: " + this.f10951f + "\n    xPelsPerMeter: " + this.f10952g + "\n    yPelsPerMeter: " + this.f10953h + "\n    clrUsed: " + this.f10954i + "\n    clrImportant: " + this.f10955j;
    }
}
