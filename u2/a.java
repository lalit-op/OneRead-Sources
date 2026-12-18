package u2;

import android.graphics.Rect;
import android.graphics.RectF;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.ss.util.format.NumericFormatter;
import java.util.Date;
import n2.d;
import n2.e;
import r2.f;
import w2.g;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f16410b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f16411a = new RectF();

    public static Rect a(d dVar, int i10, int i11) {
        if (dVar.h(i10) != null && dVar.h(i10).e(i11, true) != null) {
            n2.a aVarE = dVar.h(i10).e(i11, true);
            if (aVarE.g() >= 0) {
                l2.a aVarG = dVar.g(aVarE.g());
                Rect rect = new Rect();
                rect.left = Math.round(g(dVar, aVarG.f13710b, 0));
                rect.top = Math.round(i(dVar, aVarG.f13709a, 0));
                rect.right = Math.round(g(dVar, aVarG.d + 1, 0));
                rect.bottom = Math.round(i(dVar, aVarG.f13711c + 1, 0));
                return rect;
            }
        }
        Rect rect2 = new Rect();
        rect2.left = Math.round(g(dVar, i11, 0));
        rect2.top = Math.round(i(dVar, i10, 0));
        rect2.right = Math.round(g(dVar, i11 + 1, 0));
        rect2.bottom = Math.round(i(dVar, i10 + 1, 0));
        return rect2;
    }

    public static Rectangle d(d dVar, o2.b bVar) {
        int iRound;
        Rectangle rectangle = new Rectangle();
        if (bVar == null) {
            return null;
        }
        o2.a aVar = bVar.f14947b;
        rectangle.x = Math.round(g(dVar, aVar.f14944b, aVar.f14945c));
        o2.a aVar2 = bVar.f14947b;
        rectangle.f2535y = Math.round(i(dVar, aVar2.f14943a, aVar2.d));
        short s10 = bVar.f14946a;
        if (s10 != 1) {
            if (s10 == 0) {
                rectangle.width = bVar.d;
                iRound = bVar.f14949e;
            }
            return rectangle;
        }
        o2.a aVar3 = bVar.f14948c;
        rectangle.width = Math.round(g(dVar, aVar3.f14944b, aVar3.f14945c) - rectangle.x);
        o2.a aVar4 = bVar.f14948c;
        iRound = Math.round(i(dVar, aVar4.f14943a, aVar4.d) - rectangle.f2535y);
        rectangle.height = iRound;
        return rectangle;
    }

    public static String f(e eVar, n2.a aVar) {
        short sB;
        String strC;
        Object obj;
        Object obj2;
        boolean zBooleanValue = false;
        if (!(aVar.f14664f != null)) {
            return null;
        }
        r2.e eVarC = aVar.c();
        short s10 = aVar.f14661b;
        if (s10 != 0) {
            if (s10 != 1) {
                if (s10 == 4) {
                    if (s10 == 4 && (obj = aVar.f14664f) != null) {
                        zBooleanValue = ((Boolean) obj).booleanValue();
                    }
                    return String.valueOf(zBooleanValue).toUpperCase();
                }
                if (s10 == 5) {
                    return ErrorEval.getText((s10 != 5 || (obj2 = aVar.f14664f) == null) ? (byte) -1 : ((Byte) obj2).byteValue());
                }
            } else if (aVar.i() >= 0) {
                return eVar.j(aVar.i());
            }
            return "";
        }
        if (eVarC.f15693a == null) {
            eVarC.f15693a = new f();
        }
        String str = eVarC.f15693a.f15698b;
        if (str == null) {
            str = "General";
            sB = 6;
        } else if (aVar.b() > 0) {
            sB = aVar.b();
        } else {
            NumericFormatter.f2756b.getClass();
            short sF = NumericFormatter.f(str);
            if (aVar.f14661b == 0) {
                aVar.f14665g.b((short) 0, Short.valueOf(sF));
            }
            sB = sF;
        }
        try {
            if (sB == 10) {
                NumericFormatter numericFormatter = NumericFormatter.f2756b;
                Date dateD = aVar.d(eVar.f14697b);
                numericFormatter.getClass();
                String strD = NumericFormatter.d(str, dateD);
                aVar.f14661b = (short) 1;
                aVar.f14664f = Integer.valueOf(eVar.d(strD));
                strC = strD;
            } else {
                strC = NumericFormatter.f2756b.c(str, aVar.f(), sB);
            }
            return strC;
        } catch (Exception unused) {
            return String.valueOf(aVar.f());
        }
    }

    public static float g(d dVar, int i10, int i11) {
        float fE = 0.0f;
        for (int i12 = 0; i12 < i10; i12++) {
            if (!dVar.l(i12)) {
                fE = dVar.e(i12) + fE;
            }
        }
        return i11 + fE;
    }

    public static float h(g gVar, int i10, float f10) {
        float fE = gVar.f17473b.f17466b;
        d dVar = gVar.f17472a;
        t2.g gVar2 = gVar.f17482l;
        int i11 = gVar2.f16174b;
        if (i11 <= 0) {
            i11 = 0;
        }
        if (i11 < i10 && !gVar2.f16177f) {
            i11++;
            fE = (float) ((gVar2.f16179h * ((double) gVar.f17475e)) + ((double) fE));
        }
        int i12 = dVar.f14675a.f14706l ? 256 : 16384;
        while (i11 < i10 && i11 <= i12) {
            if (!dVar.l(i11)) {
                fE = (dVar.e(i11) * gVar.f17475e) + fE;
            }
            i11++;
        }
        return f10 + fE;
    }

    public static float i(d dVar, int i10, int i11) {
        float f10 = 0.0f;
        for (int i12 = 0; i12 < i10; i12++) {
            n2.b bVarH = dVar.h(i12);
            if (bVarH == null || !bVarH.d()) {
                f10 += bVarH == null ? dVar.f14692s : bVarH.f14670f;
            }
        }
        return f10 + i11;
    }

    public static float j(g gVar, int i10, float f10) {
        float f11 = gVar.f17475e;
        float f12 = 30.0f * f11;
        d dVar = gVar.f17472a;
        t2.g gVar2 = gVar.f17482l;
        int i11 = gVar2.f16173a;
        if (i11 <= 0) {
            i11 = 0;
        }
        if (i11 < i10 && !gVar2.f16176e) {
            i11++;
            f12 = (float) ((gVar2.f16178g * ((double) f11)) + ((double) f12));
        }
        int i12 = dVar.f14675a.f14706l ? 65536 : 1048576;
        while (i11 < i10 && i11 <= i12) {
            n2.b bVarH = dVar.h(i11);
            if (bVarH == null || !bVarH.d()) {
                f12 = ((bVarH == null ? gVar.f17472a.f14692s : bVarH.f14670f) * gVar.f17475e) + f12;
            }
            i11++;
        }
        return f12 + f10;
    }

    public static void k(Rectangle rectangle, float f10) {
        float f11 = f10 % 360.0f;
        if ((f11 <= 45.0f || f11 > 135.0f) && (f11 <= 225.0f || f11 >= 315.0f)) {
            return;
        }
        double centerX = rectangle.getCenterX();
        double centerY = rectangle.getCenterY();
        rectangle.x = (int) Math.round(centerX - ((double) (rectangle.height / 2)));
        rectangle.f2535y = (int) Math.round(centerY - ((double) (rectangle.width / 2)));
        int i10 = rectangle.width;
        rectangle.width = rectangle.height;
        rectangle.height = i10;
    }

    public final RectF b(g gVar, int i10, int i11) {
        d dVar = gVar.f17472a;
        if (dVar.h(i10) != null && dVar.h(i10).e(i11, true) != null) {
            n2.a aVarE = dVar.h(i10).e(i11, true);
            if (aVarE.g() >= 0 && !x1.b.f18682h.booleanValue()) {
                return e(gVar, dVar.g(aVarE.g()));
            }
        }
        RectF rectF = this.f16411a;
        rectF.left = h(gVar, i11, 0.0f);
        rectF.top = j(gVar, i10, 0.0f);
        rectF.right = h(gVar, i11 + 1, 0.0f);
        rectF.bottom = j(gVar, i10 + 1, 0.0f);
        return rectF;
    }

    public final RectF c(g gVar, int i10, int i11, int i12) {
        d dVar = gVar.f17472a;
        if (dVar.h(i10) != null && dVar.h(i10).e(i11, true) != null && dVar.h(i10).e(i12, true) != null) {
            n2.a aVarE = dVar.h(i10).e(i12, true);
            if (aVarE.g() >= 0) {
                i12 = dVar.g(aVarE.g()).d;
            }
        }
        RectF rectF = this.f16411a;
        rectF.left = h(gVar, i11, 0.0f);
        rectF.top = j(gVar, i10, 0.0f);
        rectF.right = h(gVar, i12 + 1, 0.0f);
        rectF.bottom = j(gVar, i10 + 1, 0.0f);
        return rectF;
    }

    public final RectF e(g gVar, l2.a aVar) {
        RectF rectF = this.f16411a;
        rectF.left = h(gVar, aVar.f13710b, 0.0f);
        rectF.top = j(gVar, aVar.f13709a, 0.0f);
        rectF.right = h(gVar, aVar.d + 1, 0.0f);
        rectF.bottom = j(gVar, aVar.f13711c + 1, 0.0f);
        return rectF;
    }
}
