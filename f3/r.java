package f3;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10961c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10962e;

    public r() {
        this.f10959a = 1;
        this.f10960b = 0;
        this.f10961c = 0;
        this.d = 0;
        this.f10962e = 32;
    }

    public final String toString() {
        switch (this.f10959a) {
            case 0:
                return "BlendFunction";
            default:
                return super.toString();
        }
    }

    public r(e3.c cVar) {
        this.f10959a = 0;
        this.f10960b = cVar.readUnsignedByte();
        this.f10961c = cVar.readUnsignedByte();
        this.d = cVar.readUnsignedByte();
        this.f10962e = cVar.readUnsignedByte();
    }
}
