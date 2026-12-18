package m3;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f extends j2.a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final StringBuffer f14299u = new StringBuffer();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public j2.b f14300p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Paint f14301q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f14302r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f14303s = false;
    public final int t = 1073779967;

    public f() {
    }

    public f(i2.g gVar, i2.g gVar2) {
        L(gVar2, gVar);
    }

    public static String I(int i10, String str) {
        if (str != null) {
            char[] charArray = str.toCharArray();
            StringBuffer stringBuffer = f14299u;
            stringBuffer.delete(0, stringBuffer.length());
            for (int i11 = 0; i11 < charArray.length; i11++) {
                if (Character.isDigit(charArray[i11])) {
                    stringBuffer.append(charArray[i11]);
                }
            }
            if (stringBuffer.length() > 0) {
                return str.replace(stringBuffer.toString(), String.valueOf(i10));
            }
        }
        return str;
    }

    @Override // j2.a, j2.e
    public long C(int i10, int i11, boolean z10) {
        int i12 = i10 - this.f12660b;
        String text = this.f12659a.getText();
        long j10 = this.f12667j;
        long j11 = ((i2.a) this.f12659a).f12264a;
        String strSubstring = text.substring((int) (j10 - j11), (int) (this.f12668k - j11));
        float[] fArr = new float[strSubstring.length()];
        this.f14301q.getTextWidths(strSubstring, fArr);
        int i13 = 0;
        for (int i14 = 0; i14 < strSubstring.length(); i14++) {
            float f10 = fArr[i14];
            i12 = (int) (i12 - f10);
            if (i12 <= 0) {
                if (i12 + f10 < f10 / 2.0f) {
                    break;
                }
                i13++;
                break;
            }
            i13++;
        }
        return this.f12667j + ((long) i13);
    }

    public int G(j2.c cVar, j2.f fVar, int i10, int i11) {
        long j10 = this.f12667j;
        i2.g gVar = this.f12659a;
        long j11 = ((i2.a) gVar).f12264a;
        String text = gVar.getText();
        if (j10 > j11) {
            text = text.substring((int) (j10 - j11), (int) (((i2.a) this.f12659a).f12265b - j11));
        }
        float[] fArr = new float[text.length()];
        this.f14301q.getTextWidths(text, fArr);
        int i12 = 1;
        boolean z10 = ((i11 >>> 2) & 1) == 1;
        boolean z11 = ((i11 >>> 0) & 1) == 1;
        float f10 = 0.0f;
        int i13 = 0;
        while (true) {
            if (i13 < text.length()) {
                char cCharAt = text.charAt(i13);
                float f11 = fArr[i13];
                f10 += f11;
                if (cCharAt != 7 && cCharAt != '\n' && cCharAt != '\r') {
                    if (!z10 && cCharAt == '\f') {
                        i13++;
                        i12 = 3;
                        break;
                    }
                    if (cCharAt == 11) {
                        i13++;
                        i12 = 2;
                        break;
                    }
                    if (f10 > i10) {
                        f10 -= f11;
                        if (!z11 || i13 != 0) {
                            break;
                            break;
                        }
                        f10 += f11;
                        i13++;
                    } else {
                        i13++;
                    }
                } else {
                    f10 -= f11;
                    i13++;
                    i12 = 2;
                    break;
                }
            }
            i12 = 0;
            break;
        }
        this.f12668k = ((long) i13) + j10;
        int iCeil = (int) Math.ceil(this.f14301q.descent() - this.f14301q.ascent());
        this.d = (int) f10;
        this.f12662e = iCeil;
        return i12;
    }

    public int H() {
        if ("\n".equals(this.f12659a.getText())) {
            return 0;
        }
        return (int) (-this.f14301q.ascent());
    }

    public final int J() {
        try {
            j2.e eVarH = this.f12669l.h().h();
            if (eVarH instanceof c) {
                eVarH = eVarH.h().h().h();
            }
            if (eVarH instanceof k) {
                return ((k) eVarH).f14326q;
            }
            return eVarH instanceof q ? -1 : 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    public float K() {
        String text = this.f12659a.getText();
        long j10 = this.f12667j;
        long j11 = ((i2.a) this.f12659a).f12264a;
        String strSubstring = text.substring((int) (j10 - j11), (int) (this.f12668k - j11));
        float[] fArr = new float[strSubstring.length()];
        this.f14301q.getTextWidths(strSubstring, fArr);
        float f10 = 0.0f;
        for (int i10 = 0; i10 < strSubstring.length(); i10++) {
            f10 += fArr[i10];
        }
        return f10;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0095  */
    /* JADX WARN: Code duplicated, block: B:37:0x0097  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00de  */
    public void L(i2.g gVar, i2.g gVar2) {
        boolean zMatches;
        h2.c cVarF;
        int i10;
        String str;
        String str2;
        Typeface typefaceCreate;
        j2.b bVar;
        Paint paint;
        float f10;
        if (!x1.a.f18666a) {
            try {
                zMatches = gVar.getText().matches("[\\u0600-\\u06ff|\\u0750-\\u077f].*");
            } catch (Throwable th2) {
                th2.printStackTrace();
                zMatches = false;
            }
            if (zMatches) {
                x1.a.f18666a = true;
            }
        }
        if (x1.a.f18666a) {
            this.f12659a = gVar2;
        } else {
            this.f12659a = gVar;
        }
        Paint paint2 = this.f14301q;
        if (paint2 == null) {
            this.f14301q = new Paint();
        } else {
            paint2.reset();
        }
        b1.c.b(this.f14301q);
        this.f14301q.setAntiAlias(true);
        if (this.f14300p == null) {
            this.f14300p = new j2.b();
        }
        a.m.H(this.f14300p, ((i2.a) gVar2).f12266c, ((i2.a) gVar).f12266c);
        j2.b bVar2 = this.f14300p;
        boolean z10 = bVar2.f12676e;
        if (!z10 || !bVar2.f12677f) {
            if (!z10) {
                if (bVar2.f12677f) {
                    this.f14301q.setTextSkewX(-0.25f);
                }
            }
            Paint paint3 = this.f14301q;
            cVarF = h2.c.f();
            i10 = this.f14300p.f12674b;
            if (((LinkedHashMap) cVarF.f11748b) == null) {
                cVarF.f11748b = new LinkedHashMap();
            }
            if (i10 < 0) {
                str = "sans-serif";
            } else {
                str = (String) ((List) cVarF.f11747a).get(i10);
            }
            str2 = str != null ? str : "sans-serif";
            typefaceCreate = (Typeface) ((LinkedHashMap) cVarF.f11748b).get(str2);
            if (typefaceCreate == null) {
                typefaceCreate = Typeface.create(str2, 0);
                if (typefaceCreate == null) {
                    typefaceCreate = Typeface.DEFAULT;
                }
                ((LinkedHashMap) cVarF.f11748b).put(str2, typefaceCreate);
            }
            paint3.setTypeface(typefaceCreate);
            bVar = this.f14300p;
            if (bVar.f12682k > 0) {
                paint = this.f14301q;
                f10 = (((bVar.f12675c / 100.0f) * bVar.f12673a) * x1.a.f18670f) / 2.0f;
            } else {
                paint = this.f14301q;
                f10 = (bVar.f12675c / 100.0f) * bVar.f12673a * x1.a.f18670f;
            }
            paint.setTextSize(f10);
            this.f14301q.setColor(this.f14300p.d);
        }
        this.f14301q.setTextSkewX(-0.2f);
        this.f14301q.setFakeBoldText(true);
        Paint paint4 = this.f14301q;
        cVarF = h2.c.f();
        i10 = this.f14300p.f12674b;
        if (((LinkedHashMap) cVarF.f11748b) == null) {
            cVarF.f11748b = new LinkedHashMap();
        }
        if (i10 < 0) {
            str = "sans-serif";
        } else {
            str = (String) ((List) cVarF.f11747a).get(i10);
        }
        if (str != null) {
        }
        typefaceCreate = (Typeface) ((LinkedHashMap) cVarF.f11748b).get(str2);
        if (typefaceCreate == null) {
            typefaceCreate = Typeface.create(str2, 0);
            if (typefaceCreate == null) {
                typefaceCreate = Typeface.DEFAULT;
            }
            ((LinkedHashMap) cVarF.f11748b).put(str2, typefaceCreate);
        }
        paint4.setTypeface(typefaceCreate);
        bVar = this.f14300p;
        if (bVar.f12682k > 0) {
            paint = this.f14301q;
            f10 = (((bVar.f12675c / 100.0f) * bVar.f12673a) * x1.a.f18670f) / 2.0f;
        } else {
            paint = this.f14301q;
            f10 = (bVar.f12675c / 100.0f) * bVar.f12673a * x1.a.f18670f;
        }
        paint.setTextSize(f10);
        this.f14301q.setColor(this.f14300p.d);
    }

    @Override // j2.a, j2.e
    public void dispose() {
        super.dispose();
        this.f14301q = null;
        this.f14300p = null;
    }

    @Override // j2.e
    public short getType() {
        return (short) 7;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0111  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b4  */
    @Override // j2.a, j2.e
    public synchronized void s(int i10, int i11, float f10, Canvas canvas) {
        boolean z10;
        String str;
        boolean z11;
        int length;
        k kVar;
        float f11;
        float f12;
        int i12;
        j2.e eVar;
        j2.e eVar2;
        b1.c.b(this.f14301q);
        float f13 = i10;
        float f14 = (this.f12660b * f10) + f13;
        float f15 = i11;
        float fCeil = (this.f12661c * f10) + f15;
        int color = this.f14301q.getColor();
        int i13 = this.f14300p.f12683l;
        if (i13 != -1 && (eVar2 = this.f12669l) != null) {
            this.f14301q.setColor(i13);
            canvas.drawRect(f14, f15, (this.d * f10) + f14, (eVar2.getHeight() * f10) + f15, this.f14301q);
            this.f14301q.setColor(color);
        }
        if (this.f14303s && (eVar = this.f12669l) != null) {
            this.f14301q.setColor(this.t);
            canvas.drawRect(f14, f15, (this.d * f10) + f14, (eVar.getHeight() * f10) + f15, this.f14301q);
            this.f14301q.setColor(color);
        }
        float textSize = this.f14301q.getTextSize();
        this.f14301q.setTextSize(textSize * f10);
        if (this.f14300p.f12682k == 1) {
            fCeil -= (int) Math.ceil(this.f14301q.descent() - this.f14301q.ascent());
        }
        String text = this.f12659a.getText();
        long j10 = this.f12667j;
        i2.g gVar = this.f12659a;
        int i14 = (int) (j10 - ((i2.a) gVar).f12264a);
        int length2 = (int) (this.f12668k - ((i2.a) gVar).f12264a);
        byte b10 = this.f14300p.f12685n;
        if (b10 == 1) {
            try {
                j2.e eVarH = this.f12669l.h().h();
                if (eVarH != null) {
                    while (true) {
                        if (eVarH == null) {
                            kVar = null;
                            break;
                        }
                        if ((eVarH instanceof q) && eVarH.h() != null) {
                            eVarH = eVarH.h();
                        } else if (!(eVarH instanceof k)) {
                            if (eVarH instanceof s) {
                                eVarH = eVarH.h().h().h();
                            }
                            eVarH = eVarH.h();
                        }
                        kVar = (k) eVarH;
                        break;
                    }
                    if (kVar != null) {
                        try {
                            text = I(kVar.f14326q, text);
                            try {
                                length2 = text.length();
                            } catch (Exception unused) {
                            }
                            i14 = 0;
                        } catch (Exception unused2) {
                        }
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
            } catch (Exception unused3) {
            }
            int i15 = length2;
            str = text;
            z11 = z10;
            length = i15;
        } else if (b10 != 2 || (i12 = this.f14302r) <= 0) {
            length = length2;
            str = text;
            z11 = false;
        } else {
            String strI = I(i12, text);
            length = strI.length();
            i14 = 0;
            str = strI;
            z11 = true;
        }
        float[] fArr = new float[str.length()];
        this.f14301q.getTextWidths(str, fArr);
        if (x1.a.f18666a) {
            canvas.drawText(str, i14, length, f14, fCeil - this.f14301q.ascent(), this.f14301q);
        } else {
            char c4 = 7;
            if (z11 || f10 == 1.0d) {
                f11 = 0.0f;
            } else {
                float f16 = 0.0f;
                for (int i16 = i14; i16 < length; i16++) {
                    f16 += fArr[i16];
                }
                int i17 = length - 1;
                char cCharAt = str.charAt(i17);
                if (cCharAt == 7 || cCharAt == '\n' || cCharAt == '\r') {
                    f16 -= fArr[i17];
                }
                j2.e eVar3 = this.f12672o;
                float fA = (eVar3 == null || !(eVar3.getType() == 7 || (eVar3.getType() == 13 && ((n) eVar3).f14332y))) ? f16 - (a((byte) 0) * f10) : f16 - (((this.f12672o.getX() * f10) + f13) - f14);
                if (fA != 0.0f) {
                    f11 = fA / (length - i14);
                } else {
                    f11 = 0.0f;
                }
            }
            float fAscent = fCeil - this.f14301q.ascent();
            float f17 = f14;
            while (i14 < length) {
                char cCharAt2 = str.charAt(i14);
                if (cCharAt2 == '\n' || cCharAt2 == '\r' || cCharAt2 == c4 || cCharAt2 == 11 || cCharAt2 == '\f' || cCharAt2 == '\t' || cCharAt2 == ' ' || cCharAt2 == 2 || cCharAt2 == '\f') {
                    f12 = (fArr[i14] - f11) + f17;
                } else {
                    int i18 = i14 + 1;
                    int i19 = 0;
                    for (int i20 = i18; i20 < length && fArr[i20] == 0.0f; i20++) {
                        i19++;
                    }
                    canvas.drawText(str, i14, i18 + i19, f17, fAscent, this.f14301q);
                    f12 = (fArr[i14] - f11) + f17;
                    i14 += i19;
                }
                f17 = f12;
                i14++;
                c4 = 7;
            }
        }
        float fCeil2 = (((int) Math.ceil(this.f14301q.descent() - this.f14301q.ascent())) / 2) + fCeil;
        j2.b bVar = this.f14300p;
        if (bVar.f12680i) {
            canvas.drawRect(f14, fCeil2 - 1.0f, (this.d * f10) + f14, fCeil2 + 1.0f, this.f14301q);
        } else if (bVar.f12681j) {
            canvas.drawRect(f14, fCeil2 - 3.0f, (this.d * f10) + f14, fCeil2 - 1.0f, this.f14301q);
            canvas.drawRect(f14, fCeil2, (this.d * f10) + f14, fCeil2 + 2.0f, this.f14301q);
        }
        this.f14301q.setTextSize(textSize);
    }

    @Override // j2.a, j2.e
    public Rectangle z(long j10, Rectangle rectangle, boolean z10) {
        String text = this.f12659a.getText();
        long j11 = this.f12667j;
        long j12 = ((i2.a) this.f12659a).f12264a;
        rectangle.x = ((int) this.f14301q.measureText(text.substring((int) (j11 - j12), (int) (j10 - j12)))) + this.f12660b;
        rectangle.f2535y += this.f12661c;
        rectangle.height = a((byte) 1);
        return rectangle;
    }
}
