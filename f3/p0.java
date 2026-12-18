package f3;

/* JADX INFO: loaded from: classes.dex */
public final class p0 implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10934c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f10936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f10937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f10938h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f10939i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f10940j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f10941k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f10942l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f10943m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f10944n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public h2.a f10945o;

    public p0(e3.c cVar) {
        this.f10932a = cVar.readInt();
        this.f10933b = cVar.readInt();
        this.f10934c = cVar.readInt();
        this.d = cVar.readInt();
        this.f10935e = cVar.readInt();
        this.f10936f = cVar.readByte() != 0;
        this.f10937g = cVar.readByte() != 0;
        this.f10938h = cVar.readByte() != 0;
        this.f10939i = cVar.readByte();
        this.f10940j = cVar.readByte();
        this.f10941k = cVar.readByte();
        this.f10942l = cVar.readByte();
        this.f10943m = cVar.readByte();
        this.f10944n = cVar.P(32);
    }

    @Override // f3.j0
    public final void a(e3.d dVar) {
        dVar.l(this.f10945o);
    }

    public final String toString() {
        return "  LogFontW\n    height: " + this.f10932a + "\n    width: " + this.f10933b + "\n    orientation: " + this.d + "\n    weight: " + this.f10935e + "\n    italic: " + this.f10936f + "\n    underline: " + this.f10937g + "\n    strikeout: " + this.f10938h + "\n    charSet: " + this.f10939i + "\n    outPrecision: " + this.f10940j + "\n    clipPrecision: " + this.f10941k + "\n    quality: " + this.f10942l + "\n    pitchAndFamily: " + this.f10943m + "\n    faceFamily: " + this.f10944n;
    }

    public p0(h2.a aVar) {
        this.f10932a = (int) (-aVar.f11737b);
        this.f10933b = 0;
        this.f10934c = 0;
        this.d = 0;
        this.f10935e = aVar.d ? 700 : 400;
        this.f10936f = aVar.f11738c;
        this.f10937g = false;
        this.f10938h = false;
        this.f10939i = 0;
        this.f10940j = 0;
        this.f10941k = 0;
        this.f10942l = 4;
        this.f10943m = 0;
        this.f10944n = aVar.f11736a;
    }
}
