package f3;

import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rectangle f10892c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c2[] f10893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.appcompat.widget.wps.system.b[] f10894f;

    public k0() {
        super(ShapeTypes.WEDGE_ROUND_RECT_CALLOUT);
    }

    public k0(Rectangle rectangle, int i10, c2[] c2VarArr, androidx.appcompat.widget.wps.system.b[] bVarArr) {
        this();
        this.f10892c = rectangle;
        this.d = i10;
        this.f10893e = c2VarArr;
        this.f10894f = bVarArr;
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) throws EOFException {
        Rectangle rectangleM = cVar.M();
        int iM = (int) cVar.m();
        c2[] c2VarArr = new c2[iM];
        int iM2 = (int) cVar.m();
        androidx.appcompat.widget.wps.system.b[] bVarArr = new androidx.appcompat.widget.wps.system.b[iM2];
        int iM3 = (int) cVar.m();
        for (int i11 = 0; i11 < iM; i11++) {
            c2VarArr[i11] = new c2(cVar);
        }
        for (int i12 = 0; i12 < iM2; i12++) {
            if (iM3 == 2) {
                bVarArr[i12] = new m0(cVar);
            } else {
                bVarArr[i12] = new l0(cVar);
            }
        }
        return new k0(rectangleM, iM3, c2VarArr, bVarArr);
    }

    @Override // e3.e
    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(super.toString());
        stringBuffer.append("\n  bounds: ");
        stringBuffer.append(this.f10892c);
        stringBuffer.append("\n  mode: ");
        stringBuffer.append(this.d);
        stringBuffer.append("\n");
        int i10 = 0;
        int i11 = 0;
        while (true) {
            c2[] c2VarArr = this.f10893e;
            if (i11 >= c2VarArr.length) {
                break;
            }
            stringBuffer.append("  vertex[");
            stringBuffer.append(i11);
            stringBuffer.append("]: ");
            stringBuffer.append(c2VarArr[i11]);
            stringBuffer.append("\n");
            i11++;
        }
        while (true) {
            androidx.appcompat.widget.wps.system.b[] bVarArr = this.f10894f;
            if (i10 >= bVarArr.length) {
                return stringBuffer.toString();
            }
            stringBuffer.append("  gradient[");
            stringBuffer.append(i10);
            stringBuffer.append("]: ");
            stringBuffer.append(bVarArr[i10]);
            stringBuffer.append("\n");
            i10++;
        }
    }
}
