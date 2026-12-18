package f3;

import androidx.appcompat.widget.wps.java.awt.Color;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10864c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Color f10865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f10867g;

    public e0(e3.c cVar, int i10) {
        this.f10863b = (int) cVar.m();
        this.f10864c = (int) cVar.m();
        this.d = (int) cVar.m();
        this.f10865e = cVar.D();
        this.f10866f = (int) cVar.m();
        int iM = (int) cVar.m();
        if (iM == 0 && i10 > 44) {
            cVar.m();
        }
        int[] iArr = new int[iM];
        for (int i11 = 0; i11 < iM; i11++) {
            iArr[i11] = (int) cVar.m();
        }
        this.f10867g = iArr;
    }

    @Override // f3.j0
    public final void a(e3.d dVar) {
        dVar.f10550p = false;
        dVar.f10545k.setColor(this.f10865e.getRGB());
        dVar.f10543i = e.b(dVar, this.f10863b, this.f10867g, this.f10864c);
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("  ExtLogPen\n    penStyle: ");
        stringBuffer.append(Integer.toHexString(this.f10863b));
        stringBuffer.append("\n    width: ");
        stringBuffer.append(this.f10864c);
        stringBuffer.append("\n    brushStyle: ");
        stringBuffer.append(this.d);
        stringBuffer.append("\n    color: ");
        stringBuffer.append(this.f10865e);
        stringBuffer.append("\n    hatch: ");
        stringBuffer.append(this.f10866f);
        stringBuffer.append("\n");
        int i10 = 0;
        while (true) {
            int[] iArr = this.f10867g;
            if (i10 >= iArr.length) {
                return stringBuffer.toString();
            }
            stringBuffer.append("      style[");
            stringBuffer.append(i10);
            stringBuffer.append("]: ");
            stringBuffer.append(iArr[i10]);
            stringBuffer.append("\n");
            i10++;
        }
    }
}
