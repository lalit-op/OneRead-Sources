package f3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.io.EOFException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a2 f10870g;

    public g0() {
        super(83, null, 0, 1.0f, 1.0f);
    }

    public g0(Rectangle rectangle, int i10, float f10, float f11, a2 a2Var) {
        super(83, rectangle, i10, f10, f11);
        this.f10870g = a2Var;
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
        String str = new String(cVar.u(iM2), Charset.defaultCharset().name());
        int i11 = iM2 % 4;
        if (i11 != 0) {
            for (int i12 = 0; i12 < 4 - i11; i12++) {
                cVar.readByte();
            }
        }
        int[] iArr = new int[iM2];
        for (int i13 = 0; i13 < iM2; i13++) {
            iArr[i13] = (int) cVar.m();
        }
        return new g0(rectangleM, iM, f10, f11, new a2(pointG, str, iM3, rectangleM2, iArr));
    }

    @Override // f3.d
    public final z1 d() {
        return this.f10870g;
    }
}
