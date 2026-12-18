package e2;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.appcompat.widget.wps.java.awt.Color;
import androidx.appcompat.widget.wps.java.awt.Dimension;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.pg.control.Presentation;
import b2.c;
import c2.d;
import c2.f;
import i2.b;
import i2.i;
import i2.j;
import i2.k;
import j2.h;
import w1.e;
import w1.g;
import w1.l;
import w1.m;
import w1.n;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f10520b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f10521a = new Rect();

    public static void a(f fVar) {
        n nVar;
        h hVar;
        if (fVar != null) {
            int iF = fVar.f();
            for (int i10 = 0; i10 < iF; i10++) {
                g gVarE = fVar.e(i10);
                if (gVarE.getType() == 1) {
                    n nVar2 = (n) gVarE;
                    h hVar2 = nVar2.f17439m;
                    if (hVar2 != null) {
                        hVar2.dispose();
                        nVar2.f17439m = null;
                    }
                } else if (gVarE.getType() == 6) {
                    m mVar = (m) gVarE;
                    int length = mVar.f17428k.length;
                    int i11 = 0;
                    while (i11 < length) {
                        l[] lVarArr = mVar.f17428k;
                        l lVar = i11 >= lVarArr.length ? null : lVarArr[i11];
                        if (lVar != null && (nVar = lVar.f17425e) != null && (hVar = nVar.f17439m) != null) {
                            hVar.dispose();
                            nVar.f17439m = null;
                        }
                        i11++;
                    }
                }
            }
        }
    }

    public static void e(Canvas canvas, d dVar, c cVar, int i10, n nVar, float f10) {
        Rectangle rectangle = nVar.d;
        k kVar = nVar.f17438l;
        if (kVar == null || kVar.f12265b - kVar.f12264a == 0) {
            return;
        }
        canvas.save();
        h hVar = nVar.f17439m;
        Presentation presentation = cVar.f4699c;
        if (presentation != null && hVar == null && (nVar.f17440n == 1 || nVar.f17406j == 8)) {
            j jVar = dVar.f4839a;
            jVar.getClass();
            jVar.f12277a = kVar;
            String text = kVar.getText();
            if (text != null && text.contains("*")) {
                String strReplace = text.replace("*", String.valueOf(i10 + presentation.getPGModel().f4844g));
                kVar = new k();
                kVar.f12264a = 0L;
                kVar.f12265b = strReplace.length();
                kVar.f12266c = ((b) nVar.f17438l.f12266c).clone();
                i iVar = (i) nVar.f17438l.d.d(0);
                i iVar2 = new i();
                iVar2.f12264a = 0L;
                iVar2.f12265b = strReplace.length();
                iVar2.f12266c = ((b) iVar.f12266c).clone();
                kVar.a(iVar2);
                i2.h hVar2 = (i2.h) iVar.b(0);
                i2.h hVar3 = new i2.h(strReplace);
                hVar3.f12264a = 0L;
                hVar3.f12265b = strReplace.length();
                hVar3.f12266c = ((b) hVar2.f12266c).clone();
                iVar2.a(hVar3);
                nVar.f17438l = kVar;
            }
        }
        if (hVar == null) {
            j jVar2 = dVar.f4839a;
            jVar2.getClass();
            jVar2.f12277a = kVar;
            hVar = new h(cVar, jVar2);
            hVar.f12710p = nVar.f17437k;
            hVar.G();
            nVar.f17439m = hVar;
        }
        g2.f fVar = cVar.f4698b;
        fVar.f11431g = nVar;
        ((c) fVar.f11429e).f4697a = nVar;
        fVar.d = cVar.d.contains(nVar);
        hVar.s((int) (rectangle.x * f10), (int) (rectangle.f2535y * f10), f10, canvas);
        fVar.d = false;
        canvas.restore();
    }

    public static Rect f(g gVar, float f10) {
        Rectangle bounds = gVar.getBounds();
        int iRound = Math.round(bounds.x * f10);
        int iRound2 = Math.round(bounds.f2535y * f10);
        return new Rect(iRound, iRound2, Math.round(bounds.width * f10) + iRound, Math.round(bounds.height * f10) + iRound2);
    }

    public static a g() {
        if (f10520b == null) {
            f10520b = new a();
        }
        return f10520b;
    }

    public static void h(Canvas canvas, g gVar, float f10) {
        Rectangle bounds = gVar.getBounds();
        float rotation = gVar.getRotation();
        if (gVar.b()) {
            rotation += 180.0f;
        }
        gVar.l();
        if (rotation != 0.0f) {
            canvas.rotate(rotation, ((bounds.width / 2.0f) + bounds.x) * f10, ((bounds.height / 2.0f) + bounds.f2535y) * f10);
        }
    }

    public final void b(Canvas canvas, d dVar, c cVar, int i10, g gVar, float f10) {
        float f11;
        canvas.save();
        int i11 = 0;
        if (gVar instanceof w1.f) {
            Rect rectF = f(gVar, f10);
            if (gVar.b()) {
                canvas.translate(rectF.left, rectF.bottom);
                canvas.scale(1.0f, -1.0f);
                canvas.translate(-rectF.left, -rectF.top);
            }
            if (gVar.a()) {
                canvas.translate(rectF.right, rectF.top);
                canvas.scale(-1.0f, 1.0f);
                canvas.translate(-rectF.left, -rectF.top);
            }
            if (gVar.getRotation() != 0.0f) {
                canvas.rotate(gVar.getRotation(), rectF.exactCenterX(), rectF.exactCenterY());
            }
            for (g gVar2 : ((w1.f) gVar).o()) {
                if (!gVar.isHidden()) {
                    b(canvas, dVar, cVar, i10, gVar2, f10);
                }
            }
        } else if (gVar.getType() == 8) {
            Rect rectF2 = f(gVar, f10);
            w1.k kVar = (w1.k) gVar;
            b1.a.d(canvas, cVar.getControl(), i10, kVar, rectF2, f10);
            canvas.translate(rectF2.left, rectF2.top);
            for (g gVar3 : kVar.n()) {
                b(canvas, dVar, cVar, i10, gVar3, f10);
            }
        } else if (gVar.getType() == 1) {
            e(canvas, dVar, cVar, i10, (n) gVar, f10);
        } else if (gVar.getType() == 4 || gVar.getType() == 2) {
            c1.a aVar = c1.a.f4819c;
            androidx.appcompat.widget.wps.system.g control = cVar.getControl();
            e eVar = (e) gVar;
            aVar.getClass();
            Rectangle bounds = eVar.getBounds();
            int iRound = Math.round(bounds.x * f10);
            int iRound2 = Math.round(bounds.f2535y * f10);
            int iRound3 = Math.round(bounds.width * f10);
            int iRound4 = Math.round(bounds.height * f10);
            Rect rect = c1.a.f4817a;
            rect.set(iRound, iRound2, iRound3 + iRound, iRound4 + iRound2);
            c1.a.a(canvas, control, i10, eVar, rect, f10);
        } else if (gVar.getType() == 0) {
            w1.i iVar = (w1.i) gVar;
            canvas.save();
            h(canvas, iVar, f10);
            Rectangle rectangle = iVar.d;
            b1.a.d(canvas, cVar.getControl(), i10, iVar, f(iVar, f10), f10);
            u1.c.f16393c.f(canvas, cVar.getControl(), i10, iVar.n(cVar.getControl()), rectangle.x * f10, rectangle.f2535y * f10, f10, rectangle.width * f10, rectangle.height * f10, iVar.f17420l);
            canvas.restore();
        } else {
            float f12 = f10;
            if (gVar.getType() == 5) {
                w1.a aVar2 = (w1.a) gVar;
                canvas.save();
                Rectangle rectangle2 = aVar2.d;
                Paint paintA = b1.c.f4683c.a();
                h(canvas, aVar2, f12);
                aVar2.f17397k.l(f12);
                aVar2.f17397k.a(canvas, cVar.getControl(), (int) (rectangle2.x * f12), (int) (rectangle2.f2535y * f12), (int) (rectangle2.width * f12), (int) (rectangle2.height * f12), paintA);
                canvas.restore();
            } else if (gVar.getType() == 6) {
                m mVar = (m) gVar;
                canvas.save();
                h(canvas, mVar, f12);
                int length = mVar.f17428k.length;
                while (i11 < length) {
                    l[] lVarArr = mVar.f17428k;
                    l lVar = i11 >= lVarArr.length ? null : lVarArr[i11];
                    if (lVar != null) {
                        androidx.appcompat.widget.wps.java.awt.a aVar3 = lVar.f17426f;
                        this.f10521a.set(Math.round(aVar3.f2536a * f12), Math.round(aVar3.f2537b * f12), Math.round((aVar3.f2536a + aVar3.f2538c) * f12), Math.round((aVar3.f2537b + aVar3.d) * f12));
                        f11 = f12;
                        b1.a.a(canvas, cVar.getControl(), i10, lVar.f17427g, this.f10521a, f10);
                        Paint paintA2 = b1.c.f4683c.a();
                        int color = paintA2.getColor();
                        canvas.save();
                        float fMax = Math.max(1.0f, f11);
                        r1.c cVar2 = lVar.f17422a;
                        if (cVar2 != null) {
                            p1.b bVar = cVar2.f15682b;
                            if (bVar != null) {
                                paintA2.setColor(bVar.d);
                            }
                            paintA2.setStrokeWidth(cVar2.f15680a * f11);
                            float f13 = aVar3.f2536a * f11;
                            float f14 = aVar3.f2537b;
                            canvas.drawRect(f13, f14 * f11, f13 + fMax, (f14 + aVar3.d) * f11, paintA2);
                        }
                        r1.c cVar3 = lVar.f17424c;
                        if (cVar3 != null) {
                            p1.b bVar2 = cVar3.f15682b;
                            if (bVar2 != null) {
                                paintA2.setColor(bVar2.d);
                            }
                            paintA2.setStrokeWidth(cVar3.f15680a * f11);
                            float f15 = aVar3.f2536a;
                            float f16 = aVar3.f2537b * f11;
                            canvas.drawRect(f15 * f11, f16, (f15 + aVar3.f2538c) * f11, f16 + fMax, paintA2);
                        }
                        r1.c cVar4 = lVar.f17423b;
                        if (cVar4 != null) {
                            p1.b bVar3 = cVar4.f15682b;
                            if (bVar3 != null) {
                                paintA2.setColor(bVar3.d);
                            }
                            paintA2.setStrokeWidth(cVar4.f15680a * f11);
                            float f17 = (aVar3.f2536a + aVar3.f2538c) * f11;
                            float f18 = aVar3.f2537b;
                            canvas.drawRect(f17, f18 * f11, f17 + fMax, (f18 + aVar3.d) * f11, paintA2);
                        }
                        r1.c cVar5 = lVar.d;
                        if (cVar5 != null) {
                            p1.b bVar4 = cVar5.f15682b;
                            if (bVar4 != null) {
                                paintA2.setColor(bVar4.d);
                            }
                            paintA2.setStrokeWidth(cVar5.f15680a * f11);
                            float f19 = aVar3.f2536a;
                            float f20 = (aVar3.f2537b + aVar3.d) * f11;
                            canvas.drawRect(f19 * f11, f20, (f19 + aVar3.f2538c) * f11, f20 + fMax, paintA2);
                        }
                        paintA2.setColor(color);
                        canvas.restore();
                        n nVar = lVar.f17425e;
                        if (nVar != null) {
                            e(canvas, dVar, cVar, i10, nVar, f10);
                        }
                    } else {
                        f11 = f12;
                    }
                    i11++;
                    f12 = f11;
                }
                canvas.restore();
            }
        }
        canvas.restore();
    }

    public final void c(Canvas canvas, d dVar, c cVar, f fVar, int i10, float f10) {
        if (fVar != null) {
            int iF = fVar.f();
            for (int i11 = 0; i11 < iF; i11++) {
                g gVarE = fVar.e(i11);
                if (!gVarE.isHidden()) {
                    int iE = gVarE.e();
                    if (fVar.f4850c == 2 || iE == 0 || iE == 19 || iE == 20 || iE == 21 || iE == 22 || iE == 23 || iE == 24) {
                        b(canvas, dVar, cVar, i10, gVarE, f10);
                    }
                }
            }
        }
    }

    public final void d(Canvas canvas, d dVar, c cVar, f fVar, float f10) {
        synchronized (this) {
            Dimension dimension = dVar.f4841c;
            this.f10521a.set(0, 0, (int) (dimension.width * f10), (int) (dimension.height * f10));
            if (!b1.a.a(canvas, cVar.getControl(), fVar.f4849b, fVar.f4854h, this.f10521a, f10)) {
                canvas.drawColor(Color.white.getRGB());
            }
            for (int i10 : fVar.f4855i) {
                c(canvas, dVar, cVar, dVar.c(i10), fVar.f4849b, f10);
            }
            c(canvas, dVar, cVar, fVar, fVar.f4849b, f10);
        }
    }
}
