package w2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.appcompat.widget.wps.fc.ppt.attribute.ParaAttr;
import androidx.appcompat.widget.wps.fc.ppt.attribute.RunAttr;
import i2.h;
import i2.i;
import i2.j;
import i2.k;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f17452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f17453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f17454c;
    public float d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t2.a f17457g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f17459i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t2.e f17455e = new t2.e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t2.f f17456f = new t2.f(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public StringBuilder f17460j = new StringBuilder();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public s2.e f17461k = new s2.e();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RectF f17458h = new RectF();

    public b(g gVar) {
        this.f17452a = null;
        this.f17452a = gVar;
        this.f17453b = new a(gVar);
    }

    public static String a(String str) {
        int iIndexOf = str.indexOf(46);
        if (iIndexOf > 0) {
            char[] charArray = str.toCharArray();
            int length = charArray.length - 1;
            while (length > iIndexOf && charArray[length] == '9') {
                length--;
            }
            if (length > iIndexOf) {
                charArray[length] = (char) (charArray[length] + 1);
                return String.valueOf(charArray, 0, length + 1);
            }
        } else if (str.length() != 1) {
            return str;
        }
        return String.valueOf(((int) Double.parseDouble(str)) + 1);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:103:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:109:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:113:0x0319  */
    /* JADX WARN: Code duplicated, block: B:116:0x031d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0320  */
    /* JADX WARN: Code duplicated, block: B:119:0x0325  */
    /* JADX WARN: Code duplicated, block: B:120:0x0327  */
    /* JADX WARN: Code duplicated, block: B:124:0x0344  */
    /* JADX WARN: Code duplicated, block: B:127:0x0352  */
    /* JADX WARN: Code duplicated, block: B:129:0x0360  */
    /* JADX WARN: Code duplicated, block: B:131:0x0377  */
    /* JADX WARN: Code duplicated, block: B:132:0x037c  */
    /* JADX WARN: Code duplicated, block: B:137:0x0390  */
    /* JADX WARN: Code duplicated, block: B:139:0x039a  */
    /* JADX WARN: Code duplicated, block: B:150:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:152:0x03db  */
    /* JADX WARN: Code duplicated, block: B:153:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:160:0x040a  */
    /* JADX WARN: Code duplicated, block: B:162:0x0418  */
    /* JADX WARN: Code duplicated, block: B:164:0x042f  */
    /* JADX WARN: Code duplicated, block: B:165:0x0434  */
    /* JADX WARN: Code duplicated, block: B:170:0x0448  */
    /* JADX WARN: Code duplicated, block: B:172:0x0458  */
    /* JADX WARN: Code duplicated, block: B:174:0x0462  */
    /* JADX WARN: Code duplicated, block: B:176:0x0478  */
    /* JADX WARN: Code duplicated, block: B:178:0x047e  */
    /* JADX WARN: Code duplicated, block: B:184:0x0493  */
    /* JADX WARN: Code duplicated, block: B:189:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:192:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:194:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:195:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:196:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:202:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:204:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:206:0x050c  */
    /* JADX WARN: Code duplicated, block: B:207:0x0511  */
    /* JADX WARN: Code duplicated, block: B:212:0x0525  */
    /* JADX WARN: Code duplicated, block: B:214:0x052f  */
    /* JADX WARN: Code duplicated, block: B:225:0x056d  */
    /* JADX WARN: Code duplicated, block: B:227:0x0570  */
    /* JADX WARN: Code duplicated, block: B:228:0x0575  */
    /* JADX WARN: Code duplicated, block: B:235:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:237:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:238:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:316:0x085c  */
    /* JADX WARN: Code duplicated, block: B:317:0x085e  */
    /* JADX WARN: Code duplicated, block: B:394:0x0b32  */
    /* JADX WARN: Code duplicated, block: B:416:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:68:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:83:0x0272  */
    /* JADX WARN: Code duplicated, block: B:85:0x0280  */
    /* JADX WARN: Code duplicated, block: B:87:0x0297  */
    /* JADX WARN: Code duplicated, block: B:88:0x029c  */
    /* JADX WARN: Code duplicated, block: B:93:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:95:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:99:0x02cc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r8v57 */
    public final void b(Canvas canvas, n2.a aVar, t2.a aVar2) {
        n2.a aVar3;
        int i10;
        n2.a aVar4;
        b1.c cVar;
        Integer num;
        float f10;
        float f11;
        a aVar5;
        RectF rectF;
        Paint paintA;
        n2.e workbook;
        ?? r10;
        n2.d dVar;
        n2.a aVar6;
        String strF;
        short s10;
        float f12;
        Paint paint;
        float f13;
        float f14;
        float f15;
        float f16;
        Paint paint2;
        h cVar2;
        float f17;
        n2.b bVarH;
        l2.a aVar7;
        r2.e eVarC;
        n2.d dVar2;
        n2.a aVarE;
        n2.b bVarI;
        short s11;
        n2.a aVarE2;
        Integer num2;
        int iIntValue;
        r2.e eVarC2;
        n2.d dVar3;
        n2.a aVarE3;
        n2.a aVarE4;
        short s12;
        boolean z10;
        r2.e eVarC3;
        n2.a aVarE5;
        boolean z11;
        Integer num3;
        int iIntValue2;
        r2.e eVarC4;
        n2.d dVar4;
        n2.a aVarE6;
        n2.b bVarI2;
        short s13;
        n2.a aVarE7;
        Integer num4;
        int iIntValue3;
        r2.e eVarC5;
        n2.d dVar5;
        n2.a aVarE8;
        n2.b bVarI3;
        short s14;
        boolean z12;
        n2.a aVarE9;
        r2.e eVarC6;
        n2.a aVarE10;
        Integer num5;
        int iIntValue4;
        if (aVar != null) {
            g gVar = this.f17452a;
            if (gVar.d.f2738c) {
                return;
            }
            n2.d dVar6 = gVar.f17472a;
            this.f17457g = aVar2;
            this.f17454c = aVar2.f16152c;
            this.d = aVar2.d;
            t2.e eVar = this.f17455e;
            eVar.f16165a = aVar2.f16153e;
            eVar.f16166b = aVar2.f16154f;
            eVar.f16168e = 0.0f;
            eVar.f16169f = 0.0f;
            if (aVar.g() >= 0) {
                l2.a aVarG = dVar6.g(aVar.g());
                if (!this.f17456f.d(this.f17452a, aVarG, aVar2.f16150a, aVar2.f16151b)) {
                    return;
                }
                this.f17455e = this.f17456f.b(this.f17452a, aVarG);
                n2.a aVarE11 = dVar6.h(aVarG.f13709a).e(aVarG.f13710b, true);
                e(canvas, aVarG);
                aVar3 = aVarE11;
            } else {
                aVar3 = aVar;
            }
            RectF rectF2 = this.f17458h;
            float f18 = this.f17454c;
            float f19 = this.d;
            t2.e eVar2 = this.f17455e;
            rectF2.set(f18, f19, ((eVar2.f16165a + f18) - eVar2.f16168e) - (aVar2.f16153e - aVar2.f16155g), ((eVar2.f16166b + f19) - eVar2.f16169f) - (aVar2.f16154f - aVar2.f16156h));
            Object obj = aVar3.f14665g.f15381b.get((short) 5);
            s2.a aVar8 = obj != null ? (s2.a) obj : null;
            s2.b bVarD = aVar8 != null ? d(aVar8, this.f17452a.f17472a.f14675a, aVar3.f14662c, aVar3.d) : null;
            b1.c cVar3 = b1.c.f4683c;
            Paint paintA2 = cVar3.a();
            int color = paintA2.getColor();
            r2.e eVarC7 = aVar3.c();
            if (eVarC7 == null || eVarC7.h() != 0) {
                i10 = color;
                if (eVarC7 == null || !(eVarC7.h() == 7 || eVarC7.h() == 4)) {
                    aVar4 = aVar3;
                    cVar = cVar3;
                    if (bVarD != null && (num = (Integer) bVarD.d) != null) {
                        paintA2.setColor(num.intValue());
                        if (Math.abs(this.f17458h.left - this.f17452a.f17473b.f17466b) < 1.0f) {
                            RectF rectF3 = this.f17458h;
                            canvas.drawRect(rectF3.left + 1.0f, rectF3.top, rectF3.right, rectF3.bottom, paintA2);
                        } else {
                            canvas.drawRect(this.f17458h, paintA2);
                        }
                    }
                } else {
                    androidx.appcompat.widget.wps.system.g control = this.f17452a.d.getControl();
                    int iG = this.f17452a.g();
                    p1.b bVar = eVarC7.f15696e;
                    RectF rectF4 = this.f17458h;
                    float f20 = this.f17452a.f17475e;
                    p1.a aVar9 = bVar.f15140f;
                    if (aVar9 != null) {
                        Shader shaderA = aVar9.f15135b;
                        if (shaderA == null) {
                            float f21 = 1.0f / f20;
                            aVar4 = aVar3;
                            cVar = cVar3;
                            shaderA = aVar9.a(control, iG, new Rect(Math.round(rectF4.left * f21), Math.round(rectF4.top * f21), Math.round(rectF4.right * f21), Math.round(rectF4.bottom * f21)));
                            if (shaderA == null) {
                            }
                        } else {
                            aVar4 = aVar3;
                            cVar = cVar3;
                        }
                        Matrix matrix = new Matrix();
                        float f22 = rectF4.left;
                        float fHeight = rectF4.top;
                        if (aVar9 instanceof p1.g) {
                            p1.g gVar2 = (p1.g) aVar9;
                            f22 += gVar2.f15150g * f20;
                            fHeight += gVar2.f15151h * f20;
                            matrix.postScale(f20, f20);
                        } else if (!(aVar9 instanceof p1.e)) {
                            if (aVar9 instanceof p1.d) {
                                p1.d dVar7 = (p1.d) aVar9;
                                if (((int) dVar7.f15143f) == 90) {
                                    int i11 = dVar7.f15142e;
                                    if (i11 != -50) {
                                        if (i11 != 0) {
                                            if (i11 == 50) {
                                                f10 = -0.5f;
                                                f11 = -0.5f;
                                            } else if (i11 == 100) {
                                                f10 = 0.0f;
                                                f11 = 0.0f;
                                            }
                                        }
                                        f10 = 1.0f;
                                        f11 = 1.0f;
                                    } else {
                                        f10 = 0.5f;
                                        f11 = 0.5f;
                                    }
                                } else {
                                    int i12 = dVar7.f15142e;
                                    if (i12 != -50) {
                                        if (i12 != 0) {
                                            if (i12 == 50) {
                                                f10 = 0.5f;
                                                f11 = 0.5f;
                                            } else if (i12 == 100) {
                                                f10 = 0.0f;
                                                f11 = 0.0f;
                                            }
                                        }
                                        f10 = 1.0f;
                                        f11 = 1.0f;
                                    } else {
                                        f10 = -0.5f;
                                        f11 = -0.5f;
                                    }
                                }
                                float fWidth = (rectF4.width() * f10) + f22;
                                fHeight = (rectF4.height() * f11) + fHeight;
                                f22 = fWidth;
                            }
                            matrix.postScale(rectF4.width() / 100.0f, rectF4.height() / 100.0f);
                        }
                        matrix.postTranslate(f22, fHeight);
                        shaderA.setLocalMatrix(matrix);
                        paintA2.setShader(shaderA);
                        canvas.drawRect(rectF4, paintA2);
                        paintA2.setShader(null);
                    }
                }
                paintA2.setColor(i10);
                aVar5 = this.f17453b;
                rectF = this.f17458h;
                aVar5.getClass();
                paintA = cVar.a();
                int color2 = paintA.getColor();
                workbook = aVar5.f17451a.d.getWorkbook();
                canvas.save();
                if (rectF.left > aVar5.f17451a.f17473b.f17466b) {
                    eVarC5 = aVar4.c();
                    dVar5 = aVar5.f17451a.f17472a;
                    if (aVar4.g() >= 0) {
                        l2.a aVarG2 = dVar5.g(aVar4.g());
                        aVarE8 = dVar5.h(aVarG2.f13709a).e(aVarG2.f13710b, true);
                        if (aVarE8 != null) {
                            eVarC5 = aVarE8.c();
                        } else {
                            aVarE8 = aVar4;
                        }
                    } else {
                        aVarE8 = aVar4;
                    }
                    if (eVarC5 != null || eVarC5.e() <= 0) {
                        bVarI3 = dVar5.i(aVarE8.f14662c);
                        if (bVarI3 != null && (aVarE9 = bVarI3.e(aVarE8.d - 1, true)) != null) {
                            eVarC6 = aVarE9.c();
                            if (aVarE9.g() >= 0) {
                                l2.a aVarG3 = dVar5.g(aVarE9.g());
                                aVarE10 = dVar5.h(aVarG3.f13711c).e(aVarG3.d, true);
                                if (aVarE10 != null) {
                                    eVarC6 = aVarE10.c();
                                }
                            }
                            if (eVarC6 == null && eVarC6.f() > 0) {
                                eVarC6.b();
                                s14 = eVarC6.d.f15692c.f15688b;
                            }
                            if (z12 && aVarE8.e() >= 0) {
                                if (aVarE8.d != dVar5.h(aVarE8.f14662c).c(aVarE8.e()).f16157a.f13710b) {
                                    z12 = false;
                                }
                            }
                            if (!z12) {
                                s14 = -1;
                            }
                            if (s14 > -1) {
                                iIntValue4 = workbook.g(s14, false);
                            } else if (bVarD != null || (num5 = (Integer) bVarD.f15975c) == null) {
                                r10 = 0;
                            } else {
                                iIntValue4 = num5.intValue();
                            }
                            paintA.setColor(iIntValue4);
                            float f23 = rectF.left;
                            r10 = 0;
                            canvas.drawRect(f23, rectF.top, f23 + 1.0f, rectF.bottom, paintA);
                        }
                        s14 = -1;
                        z12 = false;
                        if (z12) {
                            if (aVarE8.d != dVar5.h(aVarE8.f14662c).c(aVarE8.e()).f16157a.f13710b) {
                                z12 = false;
                            }
                        }
                        if (!z12) {
                            s14 = -1;
                        }
                        if (s14 > -1) {
                            iIntValue4 = workbook.g(s14, false);
                        } else {
                            if (bVarD != null) {
                            }
                            r10 = 0;
                        }
                        paintA.setColor(iIntValue4);
                        float f24 = rectF.left;
                        r10 = 0;
                        canvas.drawRect(f24, rectF.top, f24 + 1.0f, rectF.bottom, paintA);
                    } else {
                        eVarC5.b();
                        s14 = eVarC5.d.f15690a.f15688b;
                    }
                    z12 = true;
                    if (z12) {
                        if (aVarE8.d != dVar5.h(aVarE8.f14662c).c(aVarE8.e()).f16157a.f13710b) {
                            z12 = false;
                        }
                    }
                    if (!z12) {
                        s14 = -1;
                    }
                    if (s14 > -1) {
                        iIntValue4 = workbook.g(s14, false);
                    } else {
                        if (bVarD != null) {
                        }
                        r10 = 0;
                    }
                    paintA.setColor(iIntValue4);
                    float f25 = rectF.left;
                    r10 = 0;
                    canvas.drawRect(f25, rectF.top, f25 + 1.0f, rectF.bottom, paintA);
                } else {
                    r10 = 0;
                }
                if (rectF.top > aVar5.f17451a.f17474c.f17463b) {
                    eVarC4 = aVar4.c();
                    dVar4 = aVar5.f17451a.f17472a;
                    if (aVar4.g() >= 0) {
                        l2.a aVarG4 = dVar4.g(aVar4.g());
                        aVarE6 = dVar4.h(aVarG4.f13709a).e(aVarG4.f13710b, true);
                        if (aVarE6 != null) {
                            eVarC4 = aVarE6.c();
                        } else {
                            aVarE6 = aVar4;
                        }
                    } else {
                        aVarE6 = aVar4;
                    }
                    if (eVarC4 != null || eVarC4.g() <= 0) {
                        bVarI2 = dVar4.i(aVarE6.f14662c - 1);
                        if (bVarI2 != null || (aVarE7 = bVarI2.e(aVarE6.d, true)) == null) {
                            s13 = -1;
                        } else {
                            r2.e eVarC8 = aVarE7.c();
                            if (aVarE7.g() >= 0) {
                                l2.a aVarG5 = dVar4.g(aVarE7.g());
                                n2.a aVarE12 = dVar4.h(aVarG5.f13711c).e(aVarG5.d, true);
                                if (aVarE12 != null) {
                                    eVarC8 = aVarE12.c();
                                }
                            }
                            if (eVarC8 == null || eVarC8.d() <= 0) {
                                s13 = -1;
                            } else {
                                eVarC8.b();
                                s13 = eVarC8.d.d.f15688b;
                            }
                        }
                    } else {
                        eVarC4.b();
                        s13 = eVarC4.d.f15691b.f15688b;
                    }
                    if (s13 > -1) {
                        iIntValue3 = workbook.g(s13, r10);
                    } else if (bVarD != null && (num4 = (Integer) bVarD.f15975c) != null) {
                        iIntValue3 = num4.intValue();
                    }
                    paintA.setColor(iIntValue3);
                    float f26 = rectF.left;
                    float f27 = rectF.top;
                    canvas.drawRect(f26, f27, rectF.right, f27 + 1.0f, paintA);
                }
                if (rectF.right > aVar5.f17451a.f17473b.f17466b) {
                    eVarC2 = aVar4.c();
                    dVar3 = aVar5.f17451a.f17472a;
                    if (aVar4.g() >= 0) {
                        l2.a aVarG6 = dVar3.g(aVar4.g());
                        aVarE3 = dVar3.h(aVarG6.f13711c).e(aVarG6.d, true);
                        if (aVarE3 != null) {
                            eVarC2 = aVarE3.c();
                        } else {
                            aVarE3 = aVar4;
                        }
                    } else {
                        aVarE3 = aVar4;
                    }
                    if (eVarC2 != null || eVarC2.f() <= 0) {
                        aVarE4 = dVar3.i(aVarE3.f14662c).e(aVarE3.d + 1, true);
                        if (aVarE4 != null) {
                            eVarC3 = aVarE4.c();
                            if (aVarE4.g() >= 0) {
                                l2.a aVarG7 = dVar3.g(aVarE4.g());
                                aVarE5 = dVar3.h(aVarG7.f13709a).e(aVarG7.f13710b, true);
                                if (aVarE5 != null) {
                                    eVarC3 = aVarE5.c();
                                }
                            }
                            if (eVarC3 == null && eVarC3.e() > 0) {
                                eVarC3.b();
                                s12 = eVarC3.d.f15690a.f15688b;
                            }
                            if (z10 || aVarE3.e() < 0) {
                                z11 = z10;
                            } else if (aVarE3.d != dVar3.h(aVarE3.f14662c).c(aVarE3.e()).f16157a.d) {
                                z11 = false;
                            } else {
                                z11 = z10;
                            }
                            if (!z11) {
                                s12 = -1;
                            }
                            if (s12 > -1) {
                                iIntValue2 = workbook.g(s12, r10);
                            } else if (bVarD != null && (num3 = (Integer) bVarD.f15975c) != null) {
                                iIntValue2 = num3.intValue();
                            }
                            paintA.setColor(iIntValue2);
                            float f28 = rectF.right;
                            canvas.drawRect(f28, rectF.top, f28 + 1.0f, rectF.bottom, paintA);
                        }
                        s12 = -1;
                        z10 = false;
                        if (z10) {
                            z11 = z10;
                        } else {
                            z11 = z10;
                        }
                        if (!z11) {
                            s12 = -1;
                        }
                        if (s12 > -1) {
                            iIntValue2 = workbook.g(s12, r10);
                        } else if (bVarD != null) {
                            iIntValue2 = num3.intValue();
                        }
                        paintA.setColor(iIntValue2);
                        float f29 = rectF.right;
                        canvas.drawRect(f29, rectF.top, f29 + 1.0f, rectF.bottom, paintA);
                    } else {
                        eVarC2.b();
                        s12 = eVarC2.d.f15692c.f15688b;
                    }
                    z10 = true;
                    if (z10) {
                        z11 = z10;
                    } else {
                        z11 = z10;
                    }
                    if (!z11) {
                        s12 = -1;
                    }
                    if (s12 > -1) {
                        iIntValue2 = workbook.g(s12, r10);
                    } else if (bVarD != null) {
                        iIntValue2 = num3.intValue();
                    }
                    paintA.setColor(iIntValue2);
                    float f210 = rectF.right;
                    canvas.drawRect(f210, rectF.top, f210 + 1.0f, rectF.bottom, paintA);
                }
                if (rectF.bottom > aVar5.f17451a.f17474c.f17463b) {
                    eVarC = aVar4.c();
                    dVar2 = aVar5.f17451a.f17472a;
                    if (aVar4.g() >= 0) {
                        l2.a aVarG8 = dVar2.g(aVar4.g());
                        aVarE = dVar2.h(aVarG8.f13711c).e(aVarG8.d, true);
                        if (aVarE != null) {
                            eVarC = aVarE.c();
                        } else {
                            aVarE = aVar4;
                        }
                    } else {
                        aVarE = aVar4;
                    }
                    if (eVarC != null || eVarC.d() <= 0) {
                        bVarI = dVar2.i(aVarE.f14662c + 1);
                        if (bVarI != null || (aVarE2 = bVarI.e(aVarE.d, true)) == null) {
                            s11 = -1;
                        } else {
                            r2.e eVarC9 = aVarE2.c();
                            if (aVarE2.g() >= 0) {
                                l2.a aVarG9 = dVar2.g(aVarE2.g());
                                n2.a aVarE13 = dVar2.h(aVarG9.f13709a).e(aVarG9.f13710b, true);
                                if (aVarE13 != null) {
                                    eVarC9 = aVarE13.c();
                                }
                            }
                            if (eVarC9 == null || eVarC9.g() <= 0) {
                                s11 = -1;
                            } else {
                                eVarC9.b();
                                s11 = eVarC9.d.f15691b.f15688b;
                            }
                        }
                    } else {
                        eVarC.b();
                        s11 = eVarC.d.d.f15688b;
                    }
                    if (s11 > -1) {
                        iIntValue = workbook.g(s11, r10);
                    } else if (bVarD != null && (num2 = (Integer) bVarD.f15975c) != null) {
                        iIntValue = num2.intValue();
                    }
                    paintA.setColor(iIntValue);
                    float f30 = rectF.left;
                    float f31 = rectF.bottom;
                    canvas.drawRect(f30, f31, rectF.right, f31 + 1.0f, paintA);
                }
                paintA.setColor(color2);
                canvas.restore();
                dVar = this.f17452a.f17472a;
                if (aVar4.e() >= 0) {
                    bVarH = dVar.h(aVar2.f16150a);
                    aVar7 = bVarH.c(aVar4.e()).f16157a;
                    if (this.f17456f.d(this.f17452a, aVar7, aVar2.f16150a, aVar2.f16151b)) {
                        return;
                    }
                    this.f17455e = this.f17456f.b(this.f17452a, aVar7);
                    aVar6 = bVarH.c(aVar4.e()).f16158b;
                    RectF rectF5 = this.f17458h;
                    float f32 = this.f17454c;
                    float f33 = this.d;
                    t2.e eVar3 = this.f17455e;
                    rectF5.set(f32, f33, ((eVar3.f16165a + f32) - eVar3.f16168e) - (aVar2.f16153e - aVar2.f16155g), ((eVar3.f16166b + f33) - eVar3.f16169f) - (aVar2.f16154f - aVar2.f16156h));
                } else {
                    aVar6 = aVar4;
                }
                u2.a aVar10 = u2.a.f16410b;
                n2.e eVar4 = dVar.f14675a;
                aVar10.getClass();
                strF = u2.a.f(eVar4, aVar6);
                if (strF != null || strF.length() == 0) {
                }
                h2.b bVar2 = h2.b.f11744b;
                n2.e eVar5 = dVar.f14675a;
                bVar2.getClass();
                Paint paintA3 = h2.b.a(aVar6, eVar5, bVarD);
                float textSize = paintA3.getTextSize();
                paintA3.setTextSize(this.f17452a.f17475e * textSize);
                this.f17459i = r10;
                short s15 = aVar6.f14661b;
                if (s15 == 4 || (s15 == 0 && aVar6.b() != 11)) {
                    s10 = 1;
                    this.f17459i = true;
                } else {
                    s10 = 1;
                }
                if (this.f17459i) {
                    c(canvas, aVar6, strF, paintA3);
                    paint = paintA3;
                    f17 = textSize;
                } else {
                    int i13 = 2;
                    if ((aVar6.f14661b != s10 || aVar6.i() < 0) ? false : aVar6.f14660a.f14675a.i(aVar6.i()) instanceof k) {
                        if (aVar6.c().l()) {
                            canvas.save();
                            canvas.clipRect(this.f17458h);
                            j2.h hVarH = aVar6.h();
                            if (hVarH == null) {
                                Rect rectA = u2.a.a(this.f17452a.f17472a, aVar6.f14662c, aVar6.d);
                                k kVar = (k) aVar6.f14660a.f14675a.i(aVar6.i());
                                if (kVar != null && kVar.f12265b - kVar.f12264a != 0) {
                                    i2.e eVar6 = kVar.f12266c;
                                    float fWidth2 = rectA.width();
                                    float f34 = x1.a.f18673i;
                                    i2.b bVar3 = (i2.b) eVar6;
                                    bVar3.e((short) 8192, Math.round(fWidth2 * f34));
                                    bVar3.e((short) 8193, Math.round(rectA.height() * f34));
                                    j jVar = new j();
                                    jVar.f12277a = kVar;
                                    j2.h hVar = new j2.h(this.f17452a.d.getEditor(), jVar);
                                    hVar.f12710p = true;
                                    hVar.G();
                                    aVar6.j(hVar);
                                    hVarH = hVar;
                                    float f35 = this.f17454c - this.f17455e.f16168e;
                                    t2.a aVar11 = this.f17457g;
                                    int iRound = Math.round(f35 - (aVar11.f16153e - aVar11.f16155g));
                                    float f36 = this.d - this.f17455e.f16169f;
                                    t2.a aVar12 = this.f17457g;
                                    hVarH.s(iRound, Math.round(f36 - (aVar12.f16154f - aVar12.f16156h)), this.f17452a.f17475e, canvas);
                                }
                            } else {
                                float f37 = this.f17454c - this.f17455e.f16168e;
                                t2.a aVar13 = this.f17457g;
                                int iRound2 = Math.round(f37 - (aVar13.f16153e - aVar13.f16155g));
                                float f38 = this.d - this.f17455e.f16169f;
                                t2.a aVar14 = this.f17457g;
                                hVarH.s(iRound2, Math.round(f38 - (aVar14.f16154f - aVar14.f16156h)), this.f17452a.f17475e, canvas);
                            }
                            canvas.restore();
                        } else {
                            canvas.save();
                            canvas.clipRect(this.f17458h);
                            r2.e eVarC10 = aVar6.c();
                            j2.h hVarH2 = aVar6.h();
                            if (hVarH2 != null) {
                                j2.e eVarX = hVarH2.f12670m.x();
                                int iA = (int) (eVarX.a(r10) * this.f17452a.f17475e);
                                eVarX.getHeight();
                                g gVar3 = this.f17452a;
                                float f39 = gVar3.f17475e;
                                int iF = gVar3.f(eVarC10.j());
                                if (iF + 4 < this.f17455e.f16165a) {
                                    switch (eVarC10.i()) {
                                        case 0:
                                        case 1:
                                        case 4:
                                        case 5:
                                        case 6:
                                            this.f17454c += 2.0f;
                                            this.f17455e.f16165a -= iF;
                                            break;
                                        case 2:
                                            this.f17454c = ((this.f17455e.f16165a - iA) / 2.0f) + this.f17454c;
                                            break;
                                        case 3:
                                            t2.e eVar7 = this.f17455e;
                                            float f40 = eVar7.f16165a - iF;
                                            eVar7.f16165a = f40;
                                            this.f17454c = ((f40 - iA) - 2.0f) + this.f17454c;
                                            break;
                                    }
                                    short sK = eVarC10.k();
                                    if (sK == 0 || sK == 1 || sK == 2 || sK == 3) {
                                        this.d += 2.0f;
                                    }
                                    float f41 = this.f17454c;
                                    t2.e eVar8 = this.f17455e;
                                    float f42 = f41 - eVar8.f16168e;
                                    t2.a aVar15 = this.f17457g;
                                    float f43 = f42 - (aVar15.f16153e - aVar15.f16155g);
                                    float f44 = (this.d - eVar8.f16169f) - (aVar15.f16154f - aVar15.f16156h);
                                    if (aVar6.e() >= 0) {
                                        this.f17452a.f17489s.add(new g.a(aVar6, new RectF(this.f17458h), f43, f44, hVarH2));
                                    } else {
                                        hVarH2.s((int) f43, (int) f44, this.f17452a.f17475e, canvas);
                                    }
                                }
                            }
                            canvas.restore();
                        }
                        f12 = textSize;
                        paint = paintA3;
                    } else if (!aVar6.c().l() || (!strF.contains("\n") && paintA3.measureText(strF) + 4.0f <= this.f17455e.f16165a)) {
                        f12 = textSize;
                        if (strF.length() > 1024) {
                            strF = strF.substring(0, 1024);
                        }
                        Paint.FontMetrics fontMetrics = paintA3.getFontMetrics();
                        paint = paintA3;
                        int iMeasureText = (int) paint.measureText(strF);
                        int iCeil = (int) Math.ceil(fontMetrics.descent - fontMetrics.ascent);
                        r2.e eVarC11 = aVar6.c();
                        int iF2 = this.f17452a.f(eVarC11.j());
                        if (iF2 + 4 < this.f17455e.f16165a) {
                            if (aVar6.b() == 10) {
                                float f45 = iMeasureText + iF2 + 4;
                                float f46 = this.f17455e.f16165a;
                                if (f45 > f46) {
                                    int iMeasureText2 = (int) ((f46 - 4.0f) / paint.measureText("#"));
                                    StringBuilder sb2 = this.f17460j;
                                    sb2.delete(0, sb2.length());
                                    for (int i14 = 0; i14 < iMeasureText2; i14++) {
                                        this.f17460j.append('#');
                                    }
                                    strF = this.f17460j.toString();
                                    iMeasureText = (int) paint.measureText(strF);
                                    iF2 = 0;
                                }
                            }
                            canvas.save();
                            canvas.clipRect(this.f17458h);
                            short sI = eVarC11.i();
                            if (sI == 0 && aVar6.b() == 10) {
                                sI = 3;
                            }
                            switch (sI) {
                                case 0:
                                case 1:
                                case 4:
                                case 5:
                                case 6:
                                    this.f17454c += iF2 + 2;
                                    t2.e eVar9 = this.f17455e;
                                    float f47 = eVar9.f16165a - iF2;
                                    eVar9.f16165a = f47;
                                    if (iMeasureText + 2 > f47) {
                                        int length = strF.length();
                                        float[] fArr = new float[length];
                                        paint.getTextWidths(strF, 0, strF.length(), fArr);
                                        float f48 = fArr[0];
                                        int i15 = 0;
                                        while (f48 < this.f17455e.f16165a - 2.0f) {
                                            i15++;
                                            f48 += i15 < length ? fArr[i15] : fArr[length - 1];
                                        }
                                        strF = strF.substring(0, i15);
                                    }
                                    break;
                                case 2:
                                    f15 = this.f17454c;
                                    f16 = (this.f17455e.f16165a - iMeasureText) / 2.0f;
                                    this.f17454c = f16 + f15;
                                    break;
                                case 3:
                                    t2.e eVar10 = this.f17455e;
                                    float f49 = eVar10.f16165a - iF2;
                                    eVar10.f16165a = f49;
                                    if (iMeasureText + 2 > f49) {
                                        float[] fArr2 = new float[strF.length()];
                                        paint.getTextWidths(strF, 0, strF.length(), fArr2);
                                        int length2 = strF.length();
                                        float f50 = 0.0f;
                                        while (f50 < this.f17455e.f16165a - 2.0f) {
                                            length2--;
                                            f50 += fArr2[length2];
                                        }
                                        strF = strF.substring(length2 + 1, strF.length());
                                        iMeasureText = (int) paint.measureText(strF);
                                    }
                                    f15 = this.f17454c;
                                    f16 = (this.f17455e.f16165a - iMeasureText) - 2.0f;
                                    this.f17454c = f16 + f15;
                                    break;
                            }
                            short sK2 = eVarC11.k();
                            if (sK2 == 0) {
                                this.d += 2.0f;
                            } else if (sK2 == 1) {
                                f13 = this.d;
                                f14 = (this.f17455e.f16166b - iCeil) / 2.0f;
                                this.d = f14 + f13;
                            } else if (sK2 == 2) {
                                f13 = this.d;
                                f14 = this.f17455e.f16166b - iCeil;
                                this.d = f14 + f13;
                            } else if (sK2 == 3) {
                                f13 = this.d;
                                f14 = (this.f17455e.f16166b - iCeil) / 2.0f;
                                this.d = f14 + f13;
                            }
                            float f51 = this.f17454c;
                            t2.e eVar11 = this.f17455e;
                            float f52 = f51 - eVar11.f16168e;
                            t2.a aVar16 = this.f17457g;
                            float f53 = f52 - (aVar16.f16153e - aVar16.f16155g);
                            float f54 = ((this.d - fontMetrics.ascent) - eVar11.f16169f) - (aVar16.f16154f - aVar16.f16156h);
                            if (aVar6.e() >= 0) {
                                this.f17452a.f17489s.add(new g.a(aVar6, new RectF(this.f17458h), f53, f54, strF));
                            } else {
                                paint.setTextAlign(Paint.Align.LEFT);
                                canvas.drawText(strF, f53, f54, paint);
                            }
                        }
                        canvas.restore();
                    } else {
                        canvas.save();
                        canvas.clipRect(this.f17458h);
                        j2.h hVarH3 = aVar6.h();
                        if (hVarH3 == null) {
                            Rect rectA2 = u2.a.a(this.f17452a.f17472a, aVar6.f14662c, aVar6.d);
                            int iWidth = rectA2.width();
                            int iHeight = rectA2.height();
                            k kVar2 = new k();
                            kVar2.f12264a = 0L;
                            i2.e eVar12 = kVar2.f12266c;
                            short sK3 = aVar6.c().k();
                            if (sK3 == 0) {
                                i13 = 0;
                            } else if (sK3 == 1) {
                                i13 = 1;
                            } else {
                                if (sK3 != 2) {
                                    if (sK3 != 3) {
                                        i13 = 0;
                                    } else {
                                        i13 = 1;
                                    }
                                }
                                canvas.restore();
                                paint = paint2;
                            }
                            i2.b bVar4 = (i2.b) eVar12;
                            bVar4.e((short) 8198, i13);
                            float f55 = x1.a.f18673i;
                            bVar4.e((short) 8192, Math.round(iWidth * f55));
                            bVar4.e((short) 8193, Math.round(iHeight * f55));
                            float f56 = f55 * 2.0f;
                            bVar4.e((short) 8194, Math.round(f56));
                            bVar4.e((short) 8195, Math.round(f56));
                            bVar4.e((short) 8196, 0);
                            bVar4.e((short) 8197, 0);
                            String[] strArrSplit = strF.split("\n");
                            int length3 = strArrSplit.length;
                            int i16 = 0;
                            int i17 = 0;
                            while (i16 < length3) {
                                String str = strArrSplit[i16];
                                i iVar = new i();
                                long j10 = i17;
                                iVar.f12264a = j10;
                                i2.b bVar5 = new i2.b();
                                String[] strArr = strArrSplit;
                                int i18 = length3;
                                float f57 = textSize;
                                ParaAttr.instance().setParaAttribute(aVar6.c(), iVar.f12266c, bVar5);
                                if (str.length() == 0) {
                                    i2.c cVar4 = new i2.c(aVar6, 0, 0);
                                    cVar4.f12274i = true;
                                    RunAttr.instance().setRunAttribute(this.f17452a.f17472a, aVar6, cVar4.f12266c, bVar5);
                                    cVar4.f12264a = j10;
                                    i17++;
                                    cVar4.f12265b = i17;
                                    iVar.a(cVar4);
                                    paintA3 = paintA3;
                                } else {
                                    int length4 = str.length();
                                    if (length4 > 0) {
                                        String strJ = aVar6.f14660a.f14675a.j(aVar6.i());
                                        if (strJ == null) {
                                            cVar2 = new h(str);
                                        } else {
                                            int iIndexOf = strJ.indexOf(str);
                                            cVar2 = new i2.c(aVar6, iIndexOf, str.length() + iIndexOf);
                                        }
                                        RunAttr.instance().setRunAttribute(this.f17452a.f17472a, aVar6, cVar2.f12266c, bVar5);
                                        cVar2.f12264a = j10;
                                        i17 += length4;
                                        cVar2.f12265b = i17;
                                        iVar.a(cVar2);
                                    } else {
                                        cVar2 = null;
                                    }
                                    if (cVar2 != null) {
                                        if (cVar2 instanceof i2.c) {
                                            ((i2.c) cVar2).f12274i = true;
                                            i17++;
                                            cVar2.f12265b = i17;
                                        } else {
                                            cVar2.a(cVar2.getText() + "\n");
                                        }
                                    }
                                }
                                iVar.f12265b = i17;
                                kVar2.a(iVar);
                                i16++;
                                strArrSplit = strArr;
                                textSize = f57;
                                length3 = i18;
                                paintA3 = paintA3;
                            }
                            paint2 = paintA3;
                            f12 = textSize;
                            long j11 = i17;
                            kVar2.f12265b = j11;
                            if (j11 - kVar2.f12264a != 0) {
                                j jVar2 = new j();
                                jVar2.f12277a = kVar2;
                                hVarH3 = new j2.h(this.f17452a.d.getEditor(), jVar2);
                                hVarH3.f12710p = true;
                                hVarH3.G();
                                aVar6.j(hVarH3);
                            }
                            canvas.restore();
                            paint = paint2;
                        } else {
                            paint2 = paintA3;
                            f12 = textSize;
                        }
                        float f58 = this.f17454c - this.f17455e.f16168e;
                        t2.a aVar17 = this.f17457g;
                        int iRound3 = Math.round(f58 - (aVar17.f16153e - aVar17.f16155g));
                        float f59 = this.d - this.f17455e.f16169f;
                        t2.a aVar18 = this.f17457g;
                        hVarH3.s(iRound3, Math.round(f59 - (aVar18.f16154f - aVar18.f16156h)), this.f17452a.f17475e, canvas);
                        canvas.restore();
                        paint = paint2;
                    }
                    f17 = f12;
                }
                paint.setTextSize(f17);
                return;
            }
            eVarC7.c();
            paintA2.setColor(eVarC7.f15696e.d);
            if (Math.abs(this.f17458h.left - this.f17452a.f17473b.f17466b) < 1.0f) {
                RectF rectF6 = this.f17458h;
                i10 = color;
                canvas.drawRect(rectF6.left + 1.0f, rectF6.top, rectF6.right, rectF6.bottom, paintA2);
            } else {
                i10 = color;
                canvas.drawRect(this.f17458h, paintA2);
            }
            aVar4 = aVar3;
            cVar = cVar3;
            paintA2.setColor(i10);
            aVar5 = this.f17453b;
            rectF = this.f17458h;
            aVar5.getClass();
            paintA = cVar.a();
            int color3 = paintA.getColor();
            workbook = aVar5.f17451a.d.getWorkbook();
            canvas.save();
            if (rectF.left > aVar5.f17451a.f17473b.f17466b) {
                eVarC5 = aVar4.c();
                dVar5 = aVar5.f17451a.f17472a;
                if (aVar4.g() >= 0) {
                    l2.a aVarG10 = dVar5.g(aVar4.g());
                    aVarE8 = dVar5.h(aVarG10.f13709a).e(aVarG10.f13710b, true);
                    if (aVarE8 != null) {
                        eVarC5 = aVarE8.c();
                    } else {
                        aVarE8 = aVar4;
                    }
                } else {
                    aVarE8 = aVar4;
                }
                if (eVarC5 != null) {
                    bVarI3 = dVar5.i(aVarE8.f14662c);
                    if (bVarI3 != null) {
                        eVarC6 = aVarE9.c();
                        if (aVarE9.g() >= 0) {
                            l2.a aVarG11 = dVar5.g(aVarE9.g());
                            aVarE10 = dVar5.h(aVarG11.f13711c).e(aVarG11.d, true);
                            if (aVarE10 != null) {
                                eVarC6 = aVarE10.c();
                            }
                        }
                        if (eVarC6 == null) {
                        }
                    }
                    s14 = -1;
                    z12 = false;
                } else {
                    bVarI3 = dVar5.i(aVarE8.f14662c);
                    if (bVarI3 != null) {
                        eVarC6 = aVarE9.c();
                        if (aVarE9.g() >= 0) {
                            l2.a aVarG12 = dVar5.g(aVarE9.g());
                            aVarE10 = dVar5.h(aVarG12.f13711c).e(aVarG12.d, true);
                            if (aVarE10 != null) {
                                eVarC6 = aVarE10.c();
                            }
                        }
                        if (eVarC6 == null) {
                        }
                    }
                    s14 = -1;
                    z12 = false;
                }
                if (z12) {
                    if (aVarE8.d != dVar5.h(aVarE8.f14662c).c(aVarE8.e()).f16157a.f13710b) {
                        z12 = false;
                    }
                }
                if (!z12) {
                    s14 = -1;
                }
                if (s14 > -1) {
                    iIntValue4 = workbook.g(s14, false);
                } else {
                    if (bVarD != null) {
                    }
                    r10 = 0;
                }
                paintA.setColor(iIntValue4);
                float f211 = rectF.left;
                r10 = 0;
                canvas.drawRect(f211, rectF.top, f211 + 1.0f, rectF.bottom, paintA);
            } else {
                r10 = 0;
            }
            if (rectF.top > aVar5.f17451a.f17474c.f17463b) {
                eVarC4 = aVar4.c();
                dVar4 = aVar5.f17451a.f17472a;
                if (aVar4.g() >= 0) {
                    l2.a aVarG13 = dVar4.g(aVar4.g());
                    aVarE6 = dVar4.h(aVarG13.f13709a).e(aVarG13.f13710b, true);
                    if (aVarE6 != null) {
                        eVarC4 = aVarE6.c();
                    } else {
                        aVarE6 = aVar4;
                    }
                } else {
                    aVarE6 = aVar4;
                }
                if (eVarC4 != null) {
                    bVarI2 = dVar4.i(aVarE6.f14662c - 1);
                    if (bVarI2 != null) {
                        s13 = -1;
                    } else {
                        s13 = -1;
                    }
                } else {
                    bVarI2 = dVar4.i(aVarE6.f14662c - 1);
                    if (bVarI2 != null) {
                        s13 = -1;
                    } else {
                        s13 = -1;
                    }
                }
                if (s13 > -1) {
                    iIntValue3 = workbook.g(s13, r10);
                } else if (bVarD != null) {
                    iIntValue3 = num4.intValue();
                }
                paintA.setColor(iIntValue3);
                float f212 = rectF.left;
                float f213 = rectF.top;
                canvas.drawRect(f212, f213, rectF.right, f213 + 1.0f, paintA);
            }
            if (rectF.right > aVar5.f17451a.f17473b.f17466b) {
                eVarC2 = aVar4.c();
                dVar3 = aVar5.f17451a.f17472a;
                if (aVar4.g() >= 0) {
                    l2.a aVarG14 = dVar3.g(aVar4.g());
                    aVarE3 = dVar3.h(aVarG14.f13711c).e(aVarG14.d, true);
                    if (aVarE3 != null) {
                        eVarC2 = aVarE3.c();
                    } else {
                        aVarE3 = aVar4;
                    }
                } else {
                    aVarE3 = aVar4;
                }
                if (eVarC2 != null) {
                    aVarE4 = dVar3.i(aVarE3.f14662c).e(aVarE3.d + 1, true);
                    if (aVarE4 != null) {
                        eVarC3 = aVarE4.c();
                        if (aVarE4.g() >= 0) {
                            l2.a aVarG15 = dVar3.g(aVarE4.g());
                            aVarE5 = dVar3.h(aVarG15.f13709a).e(aVarG15.f13710b, true);
                            if (aVarE5 != null) {
                                eVarC3 = aVarE5.c();
                            }
                        }
                        if (eVarC3 == null) {
                        }
                    }
                    s12 = -1;
                    z10 = false;
                } else {
                    aVarE4 = dVar3.i(aVarE3.f14662c).e(aVarE3.d + 1, true);
                    if (aVarE4 != null) {
                        eVarC3 = aVarE4.c();
                        if (aVarE4.g() >= 0) {
                            l2.a aVarG16 = dVar3.g(aVarE4.g());
                            aVarE5 = dVar3.h(aVarG16.f13709a).e(aVarG16.f13710b, true);
                            if (aVarE5 != null) {
                                eVarC3 = aVarE5.c();
                            }
                        }
                        if (eVarC3 == null) {
                        }
                    }
                    s12 = -1;
                    z10 = false;
                }
                if (z10) {
                    z11 = z10;
                } else {
                    z11 = z10;
                }
                if (!z11) {
                    s12 = -1;
                }
                if (s12 > -1) {
                    iIntValue2 = workbook.g(s12, r10);
                } else if (bVarD != null) {
                    iIntValue2 = num3.intValue();
                }
                paintA.setColor(iIntValue2);
                float f214 = rectF.right;
                canvas.drawRect(f214, rectF.top, f214 + 1.0f, rectF.bottom, paintA);
            }
            if (rectF.bottom > aVar5.f17451a.f17474c.f17463b) {
                eVarC = aVar4.c();
                dVar2 = aVar5.f17451a.f17472a;
                if (aVar4.g() >= 0) {
                    l2.a aVarG17 = dVar2.g(aVar4.g());
                    aVarE = dVar2.h(aVarG17.f13711c).e(aVarG17.d, true);
                    if (aVarE != null) {
                        eVarC = aVarE.c();
                    } else {
                        aVarE = aVar4;
                    }
                } else {
                    aVarE = aVar4;
                }
                if (eVarC != null) {
                    bVarI = dVar2.i(aVarE.f14662c + 1);
                    if (bVarI != null) {
                        s11 = -1;
                    } else {
                        s11 = -1;
                    }
                } else {
                    bVarI = dVar2.i(aVarE.f14662c + 1);
                    if (bVarI != null) {
                        s11 = -1;
                    } else {
                        s11 = -1;
                    }
                }
                if (s11 > -1) {
                    iIntValue = workbook.g(s11, r10);
                } else if (bVarD != null) {
                    iIntValue = num2.intValue();
                }
                paintA.setColor(iIntValue);
                float f310 = rectF.left;
                float f311 = rectF.bottom;
                canvas.drawRect(f310, f311, rectF.right, f311 + 1.0f, paintA);
            }
            paintA.setColor(color3);
            canvas.restore();
            dVar = this.f17452a.f17472a;
            if (aVar4.e() >= 0) {
                bVarH = dVar.h(aVar2.f16150a);
                aVar7 = bVarH.c(aVar4.e()).f16157a;
                if (this.f17456f.d(this.f17452a, aVar7, aVar2.f16150a, aVar2.f16151b)) {
                    return;
                }
                this.f17455e = this.f17456f.b(this.f17452a, aVar7);
                aVar6 = bVarH.c(aVar4.e()).f16158b;
                RectF rectF7 = this.f17458h;
                float f312 = this.f17454c;
                float f313 = this.d;
                t2.e eVar13 = this.f17455e;
                rectF7.set(f312, f313, ((eVar13.f16165a + f312) - eVar13.f16168e) - (aVar2.f16153e - aVar2.f16155g), ((eVar13.f16166b + f313) - eVar13.f16169f) - (aVar2.f16154f - aVar2.f16156h));
            } else {
                aVar6 = aVar4;
            }
            u2.a aVar19 = u2.a.f16410b;
            n2.e eVar14 = dVar.f14675a;
            aVar19.getClass();
            strF = u2.a.f(eVar14, aVar6);
            if (strF != null) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:161:0x03eb A[LOOP:6: B:159:0x03cd->B:161:0x03eb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:247:0x05c8 A[LOOP:11: B:245:0x05aa->B:247:0x05c8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:274:0x0646  */
    /* JADX WARN: Code duplicated, block: B:277:0x064b  */
    /* JADX WARN: Code duplicated, block: B:279:0x065d  */
    /* JADX WARN: Code duplicated, block: B:281:0x067a A[LOOP:5: B:280:0x0678->B:281:0x067a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:283:0x068e  */
    /* JADX WARN: Code duplicated, block: B:286:0x0696  */
    /* JADX WARN: Code duplicated, block: B:287:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:288:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    /* JADX WARN: Code duplicated, block: B:341:0x05cd A[EDGE_INSN: B:341:0x05cd->B:248:0x05cd BREAK  A[LOOP:6: B:159:0x03cd->B:161:0x03eb], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x05cd A[EDGE_INSN: B:349:0x05cd->B:248:0x05cd BREAK  A[LOOP:11: B:245:0x05aa->B:247:0x05c8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d0  */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x05f6, code lost:
    
        if (r7 != 3) goto L262;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x071c, code lost:
    
        if (r9 != 3) goto L306;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01e1, code lost:
    
        if (r2 != 3) goto L78;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(android.graphics.Canvas r21, n2.a r22, java.lang.String r23, android.graphics.Paint r24) {
        /*
            Method dump skipped, instruction units count: 2090
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.b.c(android.graphics.Canvas, n2.a, java.lang.String, android.graphics.Paint):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:39:0x00de
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public final s2.b d(s2.a r10, n2.e r11, int r12, int r13) {
        /*
            Method dump skipped, instruction units count: 494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.b.d(s2.a, n2.e, int, int):s2.b");
    }

    public final void e(Canvas canvas, l2.a aVar) {
        canvas.save();
        float f10 = this.f17454c;
        float f11 = this.d;
        t2.e eVar = this.f17455e;
        float f12 = (eVar.f16165a + f10) - eVar.f16168e;
        t2.a aVar2 = this.f17457g;
        canvas.clipRect(f10, f11, f12 - (aVar2.f16153e - aVar2.f16155g), ((eVar.f16166b + f11) - eVar.f16169f) - (aVar2.f16154f - aVar2.f16156h));
        canvas.drawColor(z0.c.f19624f ? -16777216 : -1);
        Paint paintA = b1.c.f4683c.a();
        int color = paintA.getColor();
        Paint.Style style = paintA.getStyle();
        paintA.setColor(-2236445);
        paintA.setStyle(Paint.Style.STROKE);
        float f13 = this.f17454c;
        float f14 = this.d;
        t2.e eVar2 = this.f17455e;
        canvas.drawRect(f13, f14, (eVar2.f16165a + f13) - eVar2.f16168e, (eVar2.f16166b + f14) - eVar2.f16169f, paintA);
        paintA.setStyle(style);
        t2.g gVar = this.f17452a.f17482l;
        int i10 = gVar.f16173a;
        int i11 = gVar.f16174b;
        t2.e eVar3 = this.f17455e;
        if (eVar3.f16167c) {
            i10 = 0;
        }
        int i12 = eVar3.d ? 0 : i11;
        if (i10 >= aVar.f13709a) {
            paintA.setColor(-2236445);
            paintA.setStyle(Paint.Style.FILL_AND_STROKE);
            paintA.setStrokeWidth(1.0f);
            float f15 = this.f17454c;
            float f16 = this.d;
            t2.e eVar4 = this.f17455e;
            canvas.drawRect(f15, f16, (eVar4.f16165a + f15) - eVar4.f16168e, f16 + 1.0f, paintA);
        }
        if (i12 >= aVar.f13710b) {
            paintA.setColor(-2236445);
            paintA.setStyle(Paint.Style.FILL_AND_STROKE);
            paintA.setStrokeWidth(1.0f);
            float f17 = this.f17454c;
            float f18 = this.d;
            t2.e eVar5 = this.f17455e;
            canvas.drawRect(f17, f18, f17 + 1.0f, (eVar5.f16166b + f18) - eVar5.f16169f, paintA);
        }
        paintA.setColor(color);
        canvas.restore();
    }
}
