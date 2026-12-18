package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.fc.codec.CharEncoding;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b2 f10873g;

    public h0() {
        super(84, null, 0, 1.0f, 1.0f);
    }

    public h0(Rectangle rectangle, int i10, float f10, float f11, b2 b2Var) {
        super(84, rectangle, i10, f10, f11);
        this.f10873g = b2Var;
    }

    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) throws EOFException {
        Rectangle rectangleM = cVar.M();
        int iM = (int) cVar.m();
        float f10 = cVar.readFloat();
        float f11 = cVar.readFloat();
        Point pointG = cVar.G();
        int iM2 = (int) cVar.m();
        cVar.m();
        int iM3 = (int) cVar.m();
        Rectangle rectangleM2 = cVar.M();
        cVar.m();
        int i11 = iM2 * 2;
        String str = new String(cVar.u(i11), CharEncoding.UTF_16LE);
        int i12 = i11 % 4;
        if (i12 != 0) {
            for (int i13 = 0; i13 < 4 - i12; i13++) {
                cVar.readByte();
            }
        }
        int[] iArr = new int[iM2];
        for (int i14 = 0; i14 < iM2; i14++) {
            iArr[i14] = (int) cVar.m();
        }
        return new h0(rectangleM, iM, f10, f11, new b2(pointG, str, iM3, rectangleM2, iArr));
    }

    @Override // f3.d
    public final z1 d() {
        return this.f10873g;
    }
}
