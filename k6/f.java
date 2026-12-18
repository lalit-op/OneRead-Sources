package k6;

import a.m;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import c6.k;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.model.layer.Layer;
import f6.n;
import f6.p;
import i6.h;
import j6.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import m6.g;

/* JADX INFO: loaded from: classes.dex */
public final class f extends com.airbnb.lottie.model.layer.a {
    public final b A;
    public final HashMap B;
    public final t3.e<String> C;
    public final n D;
    public final k E;
    public final c6.e F;
    public final f6.a<Integer, Integer> G;
    public p H;
    public final f6.a<Integer, Integer> I;
    public p J;
    public final f6.c K;
    public p L;
    public final f6.c M;
    public p N;
    public p O;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final StringBuilder f13344w;
    public final RectF x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Matrix f13345y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final a f13346z;

    public class a extends Paint {
        public a() {
            super(1);
            setStyle(Paint.Style.FILL);
        }
    }

    public class b extends Paint {
        public b() {
            super(1);
            setStyle(Paint.Style.STROKE);
        }
    }

    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13347a;

        static {
            int[] iArr = new int[DocumentData.Justification.values().length];
            f13347a = iArr;
            try {
                iArr[DocumentData.Justification.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13347a[DocumentData.Justification.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13347a[DocumentData.Justification.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public f(k kVar, Layer layer) {
        i6.b bVar;
        i6.b bVar2;
        i6.a aVar;
        i6.a aVar2;
        super(kVar, layer);
        this.f13344w = new StringBuilder(2);
        this.x = new RectF();
        this.f13345y = new Matrix();
        this.f13346z = new a();
        this.A = new b();
        this.B = new HashMap();
        this.C = new t3.e<>();
        this.E = kVar;
        this.F = layer.f5266b;
        n nVar = new n((List) layer.f5280q.f12388b);
        this.D = nVar;
        nVar.a(this);
        d(nVar);
        h hVar = layer.f5281r;
        if (hVar != null && (aVar2 = (i6.a) hVar.f12376a) != null) {
            f6.a<Integer, Integer> aVarE = aVar2.e();
            this.G = aVarE;
            aVarE.a(this);
            d(aVarE);
        }
        if (hVar != null && (aVar = (i6.a) hVar.f12377b) != null) {
            f6.a<Integer, Integer> aVarE2 = aVar.e();
            this.I = aVarE2;
            aVarE2.a(this);
            d(aVarE2);
        }
        if (hVar != null && (bVar2 = (i6.b) hVar.f12378c) != null) {
            f6.a<?, ?> aVarE3 = bVar2.e();
            this.K = (f6.c) aVarE3;
            aVarE3.a(this);
            d(aVarE3);
        }
        if (hVar == null || (bVar = (i6.b) hVar.d) == null) {
            return;
        }
        f6.a<?, ?> aVarE4 = bVar.e();
        this.M = (f6.c) aVarE4;
        aVarE4.a(this);
        d(aVarE4);
    }

    public static void p(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public static void q(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    @Override // com.airbnb.lottie.model.layer.a, e6.d
    public final void c(RectF rectF, Matrix matrix, boolean z10) {
        super.c(rectF, matrix, z10);
        c6.e eVar = this.F;
        rectF.set(0.0f, 0.0f, eVar.f4910j.width(), eVar.f4910j.height());
    }

    @Override // com.airbnb.lottie.model.layer.a, h6.e
    public final void g(n6.c cVar, Object obj) {
        p pVar;
        super.g(cVar, obj);
        if (obj == c6.p.f4978a) {
            p pVar2 = this.H;
            if (pVar2 != null) {
                m(pVar2);
            }
            if (cVar == null) {
                this.H = null;
                return;
            }
            p pVar3 = new p(cVar, null);
            this.H = pVar3;
            pVar3.a(this);
            pVar = this.H;
        } else if (obj == c6.p.f4979b) {
            p pVar4 = this.J;
            if (pVar4 != null) {
                m(pVar4);
            }
            if (cVar == null) {
                this.J = null;
                return;
            }
            p pVar5 = new p(cVar, null);
            this.J = pVar5;
            pVar5.a(this);
            pVar = this.J;
        } else if (obj == c6.p.f4991o) {
            p pVar6 = this.L;
            if (pVar6 != null) {
                m(pVar6);
            }
            if (cVar == null) {
                this.L = null;
                return;
            }
            p pVar7 = new p(cVar, null);
            this.L = pVar7;
            pVar7.a(this);
            pVar = this.L;
        } else if (obj == c6.p.f4992p) {
            p pVar8 = this.N;
            if (pVar8 != null) {
                m(pVar8);
            }
            if (cVar == null) {
                this.N = null;
                return;
            }
            p pVar9 = new p(cVar, null);
            this.N = pVar9;
            pVar9.a(this);
            pVar = this.N;
        } else {
            if (obj != c6.p.B) {
                return;
            }
            p pVar10 = this.O;
            if (pVar10 != null) {
                m(pVar10);
            }
            if (cVar == null) {
                this.O = null;
                return;
            }
            p pVar11 = new p(cVar, null);
            this.O = pVar11;
            pVar11.a(this);
            pVar = this.O;
        }
        d(pVar);
    }

    /* JADX WARN: Code duplicated, block: B:150:0x0441  */
    /* JADX WARN: Code duplicated, block: B:153:0x0450  */
    /* JADX WARN: Code duplicated, block: B:165:0x047e  */
    /* JADX WARN: Code duplicated, block: B:168:0x0482 A[LOOP:7: B:151:0x044a->B:168:0x0482, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:171:0x0494  */
    /* JADX WARN: Code duplicated, block: B:174:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:175:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:177:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:178:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:180:0x04ba A[LOOP:8: B:179:0x04b8->B:180:0x04ba, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:184:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:185:0x04df  */
    /* JADX WARN: Code duplicated, block: B:205:0x048d A[EDGE_INSN: B:205:0x048d->B:169:0x048d BREAK  A[LOOP:7: B:151:0x044a->B:168:0x0482], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:70:0x01be  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:76:0x01fb A[LOOP:4: B:75:0x01f9->B:76:0x01fb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x022d  */
    /* JADX WARN: Code duplicated, block: B:83:0x025d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0268  */
    /* JADX WARN: Code duplicated, block: B:89:0x0299 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x029b  */
    /* JADX WARN: Code duplicated, block: B:91:0x029d A[PHI: r12
  0x029d: PHI (r12v19 f6.a) = (r12v18 f6.a), (r12v23 f6.a) binds: [B:87:0x0296, B:90:0x029b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.airbnb.lottie.model.layer.a
    public final void j(Canvas canvas, Matrix matrix, int i10) {
        g6.a aVar;
        Typeface typefaceCreateFromAsset;
        float f10;
        Canvas canvas2;
        int length;
        int iCodePointAt;
        int iCharCount;
        long j10;
        t3.e<String> eVar;
        boolean z10;
        StringBuilder sb2;
        int iCharCount2;
        String str;
        int iCodePointAt2;
        boolean z11;
        int i11;
        float f11;
        int i12;
        h6.c cVar;
        HashMap map;
        List<i> list;
        int size;
        ArrayList arrayList;
        int i13;
        DocumentData.Justification justification;
        String str2;
        List list2;
        int i14;
        a aVar2;
        DocumentData documentData;
        int i15;
        float fFloatValue;
        f6.a aVar3;
        Path path;
        b bVar;
        a aVar4;
        String str3;
        f fVar = this;
        canvas.save();
        k kVar = fVar.E;
        if (!(kVar.f4932b.f4907g.f() > 0)) {
            canvas.concat(matrix);
        }
        DocumentData documentDataF = fVar.D.f();
        c6.e eVar2 = fVar.F;
        h6.b bVar2 = eVar2.f4905e.get(documentDataF.f5207b);
        if (bVar2 == null) {
            canvas.restore();
            return;
        }
        f6.a aVar5 = fVar.H;
        int iIntValue = (aVar5 == null && (aVar5 = fVar.G) == null) ? documentDataF.f5212h : ((Integer) aVar5.f()).intValue();
        a aVar6 = fVar.f13346z;
        aVar6.setColor(iIntValue);
        f6.a aVar7 = fVar.J;
        int iIntValue2 = (aVar7 == null && (aVar7 = fVar.I) == null) ? documentDataF.f5213i : ((Integer) aVar7.f()).intValue();
        b bVar3 = fVar.A;
        bVar3.setColor(iIntValue2);
        f6.a<Integer, Integer> aVar8 = fVar.f5305u.f11093j;
        int iIntValue3 = ((aVar8 == null ? 100 : aVar8.f().intValue()) * FunctionEval.FunctionID.EXTERNAL_FUNC) / 100;
        aVar6.setAlpha(iIntValue3);
        bVar3.setAlpha(iIntValue3);
        f6.a aVar9 = fVar.L;
        if (aVar9 == null && (aVar9 = fVar.K) == null) {
            bVar3.setStrokeWidth(g.c() * documentDataF.f5214j * g.d(matrix));
        } else {
            bVar3.setStrokeWidth(((Float) aVar9.f()).floatValue());
        }
        boolean z12 = kVar.f4932b.f4907g.f() > 0;
        String str4 = "\n";
        f6.c cVar2 = fVar.M;
        boolean z13 = documentDataF.f5215k;
        DocumentData.Justification justification2 = documentDataF.d;
        int i16 = documentDataF.f5209e;
        float f12 = documentDataF.f5210f;
        int i17 = i16;
        float f13 = documentDataF.f5208c;
        String str5 = documentDataF.f5206a;
        b bVar4 = bVar3;
        String str6 = bVar2.f11804b;
        String str7 = bVar2.f11803a;
        if (z12) {
            p pVar = fVar.O;
            float fFloatValue2 = (pVar != null ? ((Float) pVar.f()).floatValue() : f13) / 100.0f;
            a aVar10 = aVar6;
            float fD = g.d(matrix);
            float fC = g.c() * f12;
            List listAsList = Arrays.asList(str5.replaceAll("\r\n", "\r").replaceAll("\n", "\r").split("\r"));
            int size2 = listAsList.size();
            int i18 = 0;
            while (i18 < size2) {
                String str8 = (String) listAsList.get(i18);
                List list3 = listAsList;
                boolean z14 = z13;
                float fC2 = 0.0f;
                int i19 = 0;
                while (i19 < str8.length()) {
                    DocumentData documentData2 = documentDataF;
                    k kVar2 = kVar;
                    h6.c cVar3 = (h6.c) eVar2.f4907g.d(h6.c.a(str8.charAt(i19), str7, str6), null);
                    c6.e eVar3 = eVar2;
                    if (cVar3 == null) {
                        str3 = str7;
                    } else {
                        str3 = str7;
                        fC2 = (float) ((cVar3.f11807c * ((double) fFloatValue2) * ((double) g.c()) * ((double) fD)) + ((double) fC2));
                    }
                    i19++;
                    eVar2 = eVar3;
                    documentDataF = documentData2;
                    kVar = kVar2;
                    str6 = str6;
                    str7 = str3;
                }
                k kVar3 = kVar;
                DocumentData documentData3 = documentDataF;
                c6.e eVar4 = eVar2;
                String str9 = str7;
                String str10 = str6;
                canvas.save();
                int i20 = c.f13347a[justification2.ordinal()];
                if (i20 != 2) {
                    if (i20 == 3) {
                        f11 = (-fC2) / 2.0f;
                    }
                    canvas.translate(0.0f, (i18 * fC) - (((size2 - 1) * fC) / 2.0f));
                    i12 = 0;
                    while (i12 < str8.length()) {
                        String str11 = str10;
                        String str12 = str9;
                        cVar = (h6.c) eVar4.f4907g.d(h6.c.a(str8.charAt(i12), str12, str11), null);
                        if (cVar == null) {
                            eVar4 = eVar4;
                            justification = justification2;
                            size2 = size2;
                            str2 = str8;
                            i15 = i17;
                            aVar2 = aVar10;
                            documentData = documentData3;
                            kVar3 = kVar3;
                        } else {
                            map = fVar.B;
                            if (map.containsKey(cVar)) {
                                list2 = (List) map.get(cVar);
                                justification = justification2;
                                str2 = str8;
                            } else {
                                list = cVar.f11805a;
                                size = list.size();
                                arrayList = new ArrayList(size);
                                i13 = 0;
                                while (i13 < size) {
                                    arrayList.add(new e6.c(kVar3, fVar, list.get(i13)));
                                    i13++;
                                    str8 = str8;
                                    list = list;
                                    justification2 = justification2;
                                }
                                justification = justification2;
                                str2 = str8;
                                map.put(cVar, arrayList);
                                list2 = arrayList;
                            }
                            i14 = 0;
                            while (i14 < list2.size()) {
                                path = ((e6.c) list2.get(i14)).getPath();
                                path.computeBounds(fVar.x, false);
                                Matrix matrix2 = fVar.f13345y;
                                matrix2.set(matrix);
                                DocumentData documentData4 = documentData3;
                                List list4 = list2;
                                matrix2.preTranslate(0.0f, (-documentData4.f5211g) * g.c());
                                matrix2.preScale(fFloatValue2, fFloatValue2);
                                path.transform(matrix2);
                                if (z14) {
                                    aVar4 = aVar10;
                                    q(path, aVar4, canvas);
                                    bVar = bVar4;
                                    q(path, bVar, canvas);
                                } else {
                                    bVar = bVar4;
                                    aVar4 = aVar10;
                                    q(path, bVar, canvas);
                                    q(path, aVar4, canvas);
                                }
                                i14++;
                                aVar10 = aVar4;
                                bVar4 = bVar;
                                list2 = list4;
                                documentData3 = documentData4;
                            }
                            aVar2 = aVar10;
                            documentData = documentData3;
                            float fC3 = g.c() * ((float) cVar.f11807c) * fFloatValue2 * fD;
                            i15 = i17;
                            fFloatValue = i15 / 10.0f;
                            aVar3 = fVar.N;
                            if (aVar3 == null) {
                                fFloatValue += ((Float) aVar3.f()).floatValue();
                            } else if (cVar2 != null) {
                                aVar3 = cVar2;
                                fFloatValue += ((Float) aVar3.f()).floatValue();
                            }
                            canvas.translate((fFloatValue * fD) + fC3, 0.0f);
                        }
                        i12++;
                        i17 = i15;
                        kVar3 = kVar3;
                        aVar10 = aVar2;
                        documentData3 = documentData;
                        eVar4 = eVar4;
                        size2 = size2;
                        str8 = str2;
                        justification2 = justification;
                        str10 = str11;
                        str9 = str12;
                    }
                    c6.e eVar5 = eVar4;
                    str7 = str9;
                    canvas.restore();
                    i18++;
                    listAsList = list3;
                    kVar = kVar3;
                    documentDataF = documentData3;
                    z13 = z14;
                    justification2 = justification2;
                    str6 = str10;
                    eVar2 = eVar5;
                } else {
                    f11 = -fC2;
                }
                canvas.translate(f11, 0.0f);
                canvas.translate(0.0f, (i18 * fC) - (((size2 - 1) * fC) / 2.0f));
                i12 = 0;
                while (i12 < str8.length()) {
                    String str13 = str10;
                    String str14 = str9;
                    cVar = (h6.c) eVar4.f4907g.d(h6.c.a(str8.charAt(i12), str14, str13), null);
                    if (cVar == null) {
                        eVar4 = eVar4;
                        justification = justification2;
                        size2 = size2;
                        str2 = str8;
                        i15 = i17;
                        aVar2 = aVar10;
                        documentData = documentData3;
                        kVar3 = kVar3;
                    } else {
                        map = fVar.B;
                        if (map.containsKey(cVar)) {
                            list2 = (List) map.get(cVar);
                            justification = justification2;
                            str2 = str8;
                        } else {
                            list = cVar.f11805a;
                            size = list.size();
                            arrayList = new ArrayList(size);
                            i13 = 0;
                            while (i13 < size) {
                                arrayList.add(new e6.c(kVar3, fVar, list.get(i13)));
                                i13++;
                                str8 = str8;
                                list = list;
                                justification2 = justification2;
                            }
                            justification = justification2;
                            str2 = str8;
                            map.put(cVar, arrayList);
                            list2 = arrayList;
                        }
                        i14 = 0;
                        while (i14 < list2.size()) {
                            path = ((e6.c) list2.get(i14)).getPath();
                            path.computeBounds(fVar.x, false);
                            Matrix matrix3 = fVar.f13345y;
                            matrix3.set(matrix);
                            DocumentData documentData5 = documentData3;
                            List list5 = list2;
                            matrix3.preTranslate(0.0f, (-documentData5.f5211g) * g.c());
                            matrix3.preScale(fFloatValue2, fFloatValue2);
                            path.transform(matrix3);
                            if (z14) {
                                aVar4 = aVar10;
                                q(path, aVar4, canvas);
                                bVar = bVar4;
                                q(path, bVar, canvas);
                            } else {
                                bVar = bVar4;
                                aVar4 = aVar10;
                                q(path, bVar, canvas);
                                q(path, aVar4, canvas);
                            }
                            i14++;
                            aVar10 = aVar4;
                            bVar4 = bVar;
                            list2 = list5;
                            documentData3 = documentData5;
                        }
                        aVar2 = aVar10;
                        documentData = documentData3;
                        float fC4 = g.c() * ((float) cVar.f11807c) * fFloatValue2 * fD;
                        i15 = i17;
                        fFloatValue = i15 / 10.0f;
                        aVar3 = fVar.N;
                        if (aVar3 == null) {
                            fFloatValue += ((Float) aVar3.f()).floatValue();
                        } else if (cVar2 != null) {
                            aVar3 = cVar2;
                            fFloatValue += ((Float) aVar3.f()).floatValue();
                        }
                        canvas.translate((fFloatValue * fD) + fC4, 0.0f);
                    }
                    i12++;
                    i17 = i15;
                    kVar3 = kVar3;
                    aVar10 = aVar2;
                    documentData3 = documentData;
                    eVar4 = eVar4;
                    size2 = size2;
                    str8 = str2;
                    justification2 = justification;
                    str10 = str13;
                    str9 = str14;
                }
                c6.e eVar6 = eVar4;
                str7 = str9;
                canvas.restore();
                i18++;
                listAsList = list3;
                kVar = kVar3;
                documentDataF = documentData3;
                z13 = z14;
                justification2 = justification2;
                str6 = str10;
                eVar2 = eVar6;
            }
        } else {
            g.d(matrix);
            if (kVar.getCallback() == null) {
                aVar = null;
            } else {
                if (kVar.f4940k == null) {
                    kVar.f4940k = new g6.a(kVar.getCallback());
                }
                aVar = kVar.f4940k;
            }
            if (aVar != null) {
                t2.f fVar2 = aVar.f11468a;
                fVar2.f16171b = str7;
                fVar2.f16172c = str6;
                HashMap map2 = aVar.f11469b;
                Typeface typeface = (Typeface) map2.get(fVar2);
                if (typeface != null) {
                    typefaceCreateFromAsset = typeface;
                    str4 = "\n";
                } else {
                    HashMap map3 = aVar.f11470c;
                    Typeface typeface2 = (Typeface) map3.get(str7);
                    if (typeface2 != null) {
                        typefaceCreateFromAsset = typeface2;
                    } else {
                        typefaceCreateFromAsset = Typeface.createFromAsset(aVar.d, "fonts/" + str7 + aVar.f11471e);
                        map3.put(str7, typefaceCreateFromAsset);
                    }
                    boolean zContains = str6.contains("Italic");
                    boolean zContains2 = str6.contains("Bold");
                    if (zContains && zContains2) {
                        i11 = 3;
                    } else if (zContains) {
                        i11 = 2;
                    } else {
                        i11 = zContains2 ? 1 : 0;
                    }
                    if (typefaceCreateFromAsset.getStyle() != i11) {
                        typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i11);
                    }
                    map2.put(fVar2, typefaceCreateFromAsset);
                }
            } else {
                str4 = "\n";
                typefaceCreateFromAsset = null;
            }
            if (typefaceCreateFromAsset != null) {
                aVar6.setTypeface(typefaceCreateFromAsset);
                p pVar2 = fVar.O;
                float fFloatValue3 = pVar2 != null ? ((Float) pVar2.f()).floatValue() : f13;
                aVar6.setTextSize(g.c() * fFloatValue3);
                bVar4.setTypeface(aVar6.getTypeface());
                bVar4.setTextSize(aVar6.getTextSize());
                float fC5 = g.c() * f12;
                float fFloatValue4 = i17 / 10.0f;
                f6.a aVar11 = fVar.N;
                if (aVar11 != null) {
                    fFloatValue4 += ((Float) aVar11.f()).floatValue();
                } else if (cVar2 != null) {
                    aVar11 = cVar2;
                    fFloatValue4 += ((Float) aVar11.f()).floatValue();
                }
                float fC6 = ((g.c() * fFloatValue4) * fFloatValue3) / 100.0f;
                List listAsList2 = Arrays.asList(str5.replaceAll("\r\n", "\r").replaceAll(str4, "\r").split("\r"));
                int size3 = listAsList2.size();
                int i21 = 0;
                while (i21 < size3) {
                    String str15 = (String) listAsList2.get(i21);
                    float length2 = ((str15.length() - 1) * fC6) + bVar4.measureText(str15);
                    canvas.save();
                    int i22 = c.f13347a[justification2.ordinal()];
                    if (i22 != 2) {
                        if (i22 != 3) {
                            canvas2 = canvas;
                        } else {
                            f10 = (-length2) / 2.0f;
                        }
                        canvas2.translate(0.0f, (i21 * fC5) - (((size3 - 1) * fC5) / 2.0f));
                        length = 0;
                        while (length < str15.length()) {
                            iCodePointAt = str15.codePointAt(length);
                            iCharCount = Character.charCount(iCodePointAt) + length;
                            while (iCharCount < str15.length()) {
                                iCodePointAt2 = str15.codePointAt(iCharCount);
                                if (Character.getType(iCodePointAt2) != 16 || Character.getType(iCodePointAt2) == 27 || Character.getType(iCodePointAt2) == 6 || Character.getType(iCodePointAt2) == 28 || Character.getType(iCodePointAt2) == 19) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (!z11) {
                                    break;
                                }
                                iCharCount += Character.charCount(iCodePointAt2);
                                iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                            }
                            j10 = iCodePointAt;
                            eVar = fVar.C;
                            if (eVar.f16191a) {
                                eVar.d();
                            }
                            List list6 = listAsList2;
                            if (m.n(eVar.f16192b, eVar.d, j10) >= 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                str = (String) eVar.e(j10, null);
                            } else {
                                sb2 = fVar.f13344w;
                                sb2.setLength(0);
                                iCharCount2 = length;
                                while (iCharCount2 < iCharCount) {
                                    int iCodePointAt3 = str15.codePointAt(iCharCount2);
                                    sb2.appendCodePoint(iCodePointAt3);
                                    iCharCount2 += Character.charCount(iCodePointAt3);
                                }
                                String string = sb2.toString();
                                eVar.f(j10, string);
                                str = string;
                            }
                            length += str.length();
                            if (z13) {
                                p(str, aVar6, canvas2);
                                p(str, bVar4, canvas2);
                            } else {
                                p(str, bVar4, canvas2);
                                p(str, aVar6, canvas2);
                            }
                            canvas2.translate(aVar6.measureText(str) + fC6, 0.0f);
                            listAsList2 = list6;
                            fVar = this;
                        }
                        canvas.restore();
                        i21++;
                        fVar = this;
                        listAsList2 = listAsList2;
                    } else {
                        f10 = -length2;
                    }
                    canvas2 = canvas;
                    canvas2.translate(f10, 0.0f);
                    canvas2.translate(0.0f, (i21 * fC5) - (((size3 - 1) * fC5) / 2.0f));
                    length = 0;
                    while (length < str15.length()) {
                        iCodePointAt = str15.codePointAt(length);
                        iCharCount = Character.charCount(iCodePointAt) + length;
                        while (iCharCount < str15.length()) {
                            iCodePointAt2 = str15.codePointAt(iCharCount);
                            if (Character.getType(iCodePointAt2) != 16) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            if (!z11) {
                                break;
                                break;
                            } else {
                                iCharCount += Character.charCount(iCodePointAt2);
                                iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                            }
                        }
                        j10 = iCodePointAt;
                        eVar = fVar.C;
                        if (eVar.f16191a) {
                            eVar.d();
                        }
                        List list7 = listAsList2;
                        if (m.n(eVar.f16192b, eVar.d, j10) >= 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            str = (String) eVar.e(j10, null);
                        } else {
                            sb2 = fVar.f13344w;
                            sb2.setLength(0);
                            iCharCount2 = length;
                            while (iCharCount2 < iCharCount) {
                                int iCodePointAt4 = str15.codePointAt(iCharCount2);
                                sb2.appendCodePoint(iCodePointAt4);
                                iCharCount2 += Character.charCount(iCodePointAt4);
                            }
                            String string2 = sb2.toString();
                            eVar.f(j10, string2);
                            str = string2;
                        }
                        length += str.length();
                        if (z13) {
                            p(str, aVar6, canvas2);
                            p(str, bVar4, canvas2);
                        } else {
                            p(str, bVar4, canvas2);
                            p(str, aVar6, canvas2);
                        }
                        canvas2.translate(aVar6.measureText(str) + fC6, 0.0f);
                        listAsList2 = list7;
                        fVar = this;
                    }
                    canvas.restore();
                    i21++;
                    fVar = this;
                    listAsList2 = listAsList2;
                }
            }
        }
        canvas.restore();
    }
}
