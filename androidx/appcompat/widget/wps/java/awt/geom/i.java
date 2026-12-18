package androidx.appcompat.widget.wps.java.awt.geom;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f2598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2600c = 0;
    public double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i f2602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f2604h;

    public i(f fVar, int i10) {
        this.f2598a = fVar;
        this.f2599b = i10;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Edge[");
        sb2.append(this.f2598a);
        sb2.append(", ");
        sb2.append(this.f2599b == 0 ? "L" : "R");
        sb2.append(", ");
        int i10 = this.f2600c;
        if (i10 == 1) {
            str = "I";
        } else {
            str = i10 == -1 ? "O" : "N";
        }
        return alldocumentreader.office.viewer.filereader.utils.d.e(sb2, str, "]");
    }
}
