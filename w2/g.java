package w2;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.DataFormatRecord;
import androidx.appcompat.widget.wps.ss.control.Spreadsheet;
import androidx.appcompat.widget.wps.system.beans.CalloutView.CalloutView;
import i2.j;
import i2.k;
import j2.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n2.d f17472a;
    public Spreadsheet d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Rect f17476f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f17477g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f17478h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b f17481k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f17485o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public t2.d f17486p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public t2.c f17488r;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f17475e = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public t2.g f17482l = new t2.g();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public DashPathEffect f17487q = new DashPathEffect(new float[]{5.0f, 5.0f, 5.0f, 5.0f}, 1.0f);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList f17489s = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f17473b = new d(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f17474c = new c(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f17479i = new e(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k2.c f17480j = new k2.c(this);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final l2.a f17484n = new l2.a(0, 0, 0, 0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public t2.a f17483m = new t2.a();

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public n2.a f17490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RectF f17491b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f17492c;
        public final float d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f17493e;

        public a(n2.a aVar, RectF rectF, float f10, float f11, Object obj) {
            this.f17490a = aVar;
            this.f17491b = rectF;
            this.f17492c = f10;
            this.d = f11;
            if (obj instanceof String) {
                this.f17493e = ((String) obj).intern();
            } else {
                this.f17493e = obj;
            }
        }
    }

    public g(Spreadsheet spreadsheet, n2.d dVar) {
        this.f17481k = null;
        this.d = spreadsheet;
        this.f17472a = dVar;
        this.f17481k = new b(this);
        j();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x009c  */
    /* JADX WARN: Code duplicated, block: B:13:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:17:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:19:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:9:0x0099  */
    public final void a(Canvas canvas) {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        u2.a aVar = u2.a.f16410b;
        n2.d dVar = this.f17472a;
        RectF rectFB = aVar.b(this, dVar.d, dVar.f14678e);
        b bVar = this.f17481k;
        short s10 = this.f17472a.f14684k;
        w2.a aVar2 = bVar.f17453b;
        aVar2.getClass();
        Rect clipBounds = canvas.getClipBounds();
        g gVar = aVar2.f17451a;
        clipBounds.left = gVar.f17473b.f17466b;
        clipBounds.top = gVar.f17474c.f17463b;
        canvas.save();
        canvas.clipRect(clipBounds);
        Paint paintA = b1.c.f4683c.a();
        int color = paintA.getColor();
        paintA.setColor(x1.b.f18681g);
        paintA.setStyle(Paint.Style.FILL_AND_STROKE);
        paintA.setStrokeWidth(2.0f);
        if (s10 == 0) {
            float f19 = rectFB.left;
            if (f19 != rectFB.right) {
                float f20 = rectFB.top;
                float f21 = rectFB.bottom;
                if (f20 != f21) {
                    canvas.drawRect(f19 - 1.0f, f20 - 1.0f, f19 + 1.0f, f21 + 1.0f, paintA);
                    float f22 = rectFB.left - 1.0f;
                    float f23 = rectFB.top;
                    canvas.drawRect(f22, f23 - 1.0f, rectFB.right + 1.0f, f23 + 1.0f, paintA);
                    float f24 = rectFB.right;
                    canvas.drawRect(f24 - 1.0f, rectFB.top - 1.0f, f24 + 1.0f, rectFB.bottom + 1.0f, paintA);
                    f11 = rectFB.left - 1.0f;
                    float f25 = rectFB.bottom;
                    f12 = f25 - 1.0f;
                    f13 = rectFB.right + 1.0f;
                    f14 = f25 + 1.0f;
                } else {
                    if (s10 == 1) {
                        f15 = rectFB.top;
                        if (f15 != rectFB.bottom) {
                            canvas.drawRect(clipBounds.left - 1, f15 - 1.0f, clipBounds.right + 10, f15 + 1.0f, paintA);
                            float f26 = clipBounds.left - 1;
                            float f27 = rectFB.bottom;
                            f12 = f27 - 1.0f;
                            f16 = f27 + 1.0f;
                            f17 = f26;
                            f18 = clipBounds.right + 10;
                            canvas.drawRect(f17, f12, f18, f16, paintA);
                        }
                    }
                    if (s10 == 2) {
                        f10 = rectFB.left;
                        if (f10 != rectFB.right) {
                            canvas.drawRect(f10 - 1.0f, clipBounds.top - 1, f10 + 1.0f, clipBounds.bottom + 1, paintA);
                            float f28 = rectFB.right;
                            f11 = f28 - 1.0f;
                            f12 = clipBounds.top - 1;
                            f13 = f28 + 1.0f;
                            f14 = clipBounds.bottom + 1;
                        }
                    }
                }
                f18 = f13;
                f17 = f11;
                f16 = f14;
                canvas.drawRect(f17, f12, f18, f16, paintA);
            } else {
                if (s10 == 1) {
                    f15 = rectFB.top;
                    if (f15 != rectFB.bottom) {
                        canvas.drawRect(clipBounds.left - 1, f15 - 1.0f, clipBounds.right + 10, f15 + 1.0f, paintA);
                        float f29 = clipBounds.left - 1;
                        float f210 = rectFB.bottom;
                        f12 = f210 - 1.0f;
                        f16 = f210 + 1.0f;
                        f17 = f29;
                        f18 = clipBounds.right + 10;
                        canvas.drawRect(f17, f12, f18, f16, paintA);
                    }
                }
                if (s10 == 2) {
                    f10 = rectFB.left;
                    if (f10 != rectFB.right) {
                        canvas.drawRect(f10 - 1.0f, clipBounds.top - 1, f10 + 1.0f, clipBounds.bottom + 1, paintA);
                        float f211 = rectFB.right;
                        f11 = f211 - 1.0f;
                        f12 = clipBounds.top - 1;
                        f13 = f211 + 1.0f;
                        f14 = clipBounds.bottom + 1;
                        f18 = f13;
                        f17 = f11;
                        f16 = f14;
                        canvas.drawRect(f17, f12, f18, f16, paintA);
                    }
                }
            }
        } else {
            if (s10 == 1) {
                f15 = rectFB.top;
                if (f15 != rectFB.bottom) {
                    canvas.drawRect(clipBounds.left - 1, f15 - 1.0f, clipBounds.right + 10, f15 + 1.0f, paintA);
                    float f212 = clipBounds.left - 1;
                    float f213 = rectFB.bottom;
                    f12 = f213 - 1.0f;
                    f16 = f213 + 1.0f;
                    f17 = f212;
                    f18 = clipBounds.right + 10;
                    canvas.drawRect(f17, f12, f18, f16, paintA);
                }
            }
            if (s10 == 2) {
                f10 = rectFB.left;
                if (f10 != rectFB.right) {
                    canvas.drawRect(f10 - 1.0f, clipBounds.top - 1, f10 + 1.0f, clipBounds.bottom + 1, paintA);
                    float f214 = rectFB.right;
                    f11 = f214 - 1.0f;
                    f12 = clipBounds.top - 1;
                    f13 = f214 + 1.0f;
                    f14 = clipBounds.bottom + 1;
                    f18 = f13;
                    f17 = f11;
                    f16 = f14;
                    canvas.drawRect(f17, f12, f18, f16, paintA);
                }
            }
        }
        paintA.setColor(color);
        canvas.restore();
    }

    public final void b(Canvas canvas) {
        if (!this.f17485o || this.f17486p == null) {
            return;
        }
        Paint paintA = b1.c.f4683c.a();
        int color = paintA.getColor();
        PathEffect pathEffect = paintA.getPathEffect();
        Rect clipBounds = canvas.getClipBounds();
        paintA.setColor(-16777216);
        paintA.setStyle(Paint.Style.STROKE);
        Path path = new Path();
        t2.d dVar = this.f17486p;
        short s10 = dVar.f16162a;
        if (s10 == 1) {
            path.moveTo(0.0f, dVar.d.bottom);
            path.lineTo(clipBounds.right, this.f17486p.d.bottom);
        } else if (s10 == 2) {
            path.moveTo(dVar.d.right, 0.0f);
            path.lineTo(this.f17486p.d.right, clipBounds.bottom);
        }
        paintA.setPathEffect(this.f17487q);
        canvas.drawPath(path, paintA);
        paintA.setPathEffect(pathEffect);
        paintA.setStyle(Paint.Style.FILL);
        paintA.setColor(color);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:104:0x02d3 A[PHI: r7
  0x02d3: PHI (r7v28 s2.a) = (r7v12 s2.a), (r7v13 s2.a), (r7v13 s2.a), (r7v29 s2.a) binds: [B:95:0x028c, B:107:0x02db, B:109:0x02e1, B:136:0x0368] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:105:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:108:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:140:0x0384  */
    /* JADX WARN: Code duplicated, block: B:141:0x0386  */
    /* JADX WARN: Code duplicated, block: B:144:0x038d  */
    /* JADX WARN: Code duplicated, block: B:147:0x039b  */
    /* JADX WARN: Code duplicated, block: B:149:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:150:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:154:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:157:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:158:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:193:0x0470  */
    /* JADX WARN: Code duplicated, block: B:195:0x0487  */
    /* JADX WARN: Code duplicated, block: B:196:0x048a  */
    /* JADX WARN: Code duplicated, block: B:198:0x048d  */
    /* JADX WARN: Code duplicated, block: B:199:0x049c  */
    /* JADX WARN: Code duplicated, block: B:202:0x04be  */
    /* JADX WARN: Code duplicated, block: B:203:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:214:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7 A[LOOP:1: B:41:0x00c0->B:43:0x00c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:54:0x010a  */
    /* JADX WARN: Code duplicated, block: B:69:0x014e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0171  */
    /* JADX WARN: Code duplicated, block: B:73:0x0178  */
    /* JADX WARN: Code duplicated, block: B:76:0x018d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0190  */
    /* JADX WARN: Code duplicated, block: B:80:0x01af  */
    /* JADX WARN: Code duplicated, block: B:95:0x028c  */
    /* JADX WARN: Code duplicated, block: B:96:0x028e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0296  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void c(Canvas canvas) {
        int i10;
        t2.a aVar;
        Iterator it;
        s2.a aVar2;
        s2.a aVar3;
        Rect clipBounds;
        int i11;
        t2.a aVar4;
        n2.a aVar5;
        Object obj;
        s2.a aVar6;
        s2.b bVarD;
        Paint paintA;
        Object obj2;
        boolean z10;
        float f10;
        float f11;
        int i12;
        q2.a aVar7;
        int i13;
        t2.a aVar8;
        Object obj3;
        boolean zBooleanValue;
        List list;
        int size;
        int i14;
        t2.b bVarC;
        int i15;
        n2.a aVarE;
        r2.e eVarC;
        float fRound;
        boolean z11;
        s2.a aVar9;
        float fMeasureText;
        String strF;
        int iE;
        k kVar;
        Rect clipBounds2 = canvas.getClipBounds();
        t2.a aVar10 = this.f17483m;
        aVar10.d = this.f17474c.f17463b;
        aVar10.f16150a = this.f17482l.f16173a;
        int i16 = this.f17472a.f14675a.f14706l ? 65536 : 1048576;
        while (!this.d.f2738c) {
            t2.a aVar11 = this.f17483m;
            if (aVar11.d > clipBounds2.bottom || (i10 = aVar11.f16150a) >= i16) {
                return;
            }
            n2.b bVarH = this.f17472a.h(i10);
            if (bVarH == null || !bVarH.d()) {
                float f12 = bVarH == null ? this.f17472a.f14692s : bVarH.f14670f;
                t2.a aVar12 = this.f17483m;
                float f13 = this.f17475e;
                float f14 = f12 * f13;
                aVar12.f16154f = f14;
                int i17 = aVar12.f16150a;
                t2.g gVar = this.f17482l;
                if (i17 == gVar.f16173a && !gVar.f16176e) {
                    f14 = ((float) gVar.f16178g) * f13;
                }
                aVar12.f16156h = f14;
                if (bVarH == null && this.f17472a.k()) {
                    bVarH = this.f17472a.i(this.f17483m.f16150a);
                }
                if (bVarH != null) {
                    int i18 = 0;
                    boolean z12 = true;
                    if (this.f17472a.k()) {
                        t2.a aVar13 = this.f17483m;
                        aVar13.f16152c = this.f17473b.f17466b;
                        aVar13.f16151b = this.f17482l.f16174b;
                        it = this.f17489s.iterator();
                        while (true) {
                            aVar2 = null;
                            if (it.hasNext()) {
                                a aVar14 = (a) it.next();
                                aVar14.f17490a = null;
                                aVar14.f17491b = null;
                                aVar14.f17493e = null;
                            } else {
                                this.f17489s.clear();
                                if (this.f17472a.k()) {
                                    obj3 = bVarH.f14671g.f14674b.get((short) 2);
                                    if (obj3 != null) {
                                        zBooleanValue = ((Boolean) obj3).booleanValue();
                                    } else {
                                        zBooleanValue = false;
                                    }
                                    if (zBooleanValue) {
                                        aVar3 = null;
                                    } else {
                                        for (n2.a aVar15 : bVarH.f14672h.values()) {
                                            float fE = this.f17472a.e(aVar15.d) * this.f17475e;
                                            if ((aVar15.c() == null && aVar15.c().l()) || aVar15.f14661b == 4 || aVar15.b() == 10 || (aVar15.f14661b == 0 && aVar15.b() != 11)) {
                                                aVar9 = aVar2;
                                            } else {
                                                eVarC = aVar15.c();
                                                if (eVarC != null) {
                                                    fRound = (int) Math.round(this.f17472a.f14675a.h(i18).f11737b * 2.0d * ((double) eVarC.j()) * ((double) x1.a.f18670f));
                                                } else {
                                                    fRound = 0.0f;
                                                }
                                                if (aVar15.f14661b == z12 || aVar15.i() < 0) {
                                                    z11 = false;
                                                } else {
                                                    z11 = aVar15.f14660a.f14675a.i(aVar15.i()) instanceof k;
                                                }
                                                if (z11) {
                                                    u2.a aVar16 = u2.a.f16410b;
                                                    n2.d dVar = this.f17472a;
                                                    int i19 = aVar15.f14662c;
                                                    int i20 = aVar15.d;
                                                    aVar16.getClass();
                                                    Rect rectA = u2.a.a(dVar, i19, i20);
                                                    kVar = (k) aVar15.f14660a.f14675a.i(aVar15.i());
                                                    if (kVar != null || kVar.f12265b - kVar.f12264a == 0) {
                                                        aVar9 = null;
                                                    } else {
                                                        i2.d dVar2 = kVar.d;
                                                        ArrayList arrayList = new ArrayList(dVar2.f12275a);
                                                        int i21 = 0;
                                                        while (i21 < dVar2.f12275a) {
                                                            int iB = ((i2.b) ((i2.a) dVar2.d(i21)).f12266c).b(DataFormatRecord.sid, z12);
                                                            if (iB == Integer.MIN_VALUE) {
                                                                iB = 0;
                                                            }
                                                            arrayList.add(Integer.valueOf(iB));
                                                            ((i2.b) ((i2.a) dVar2.d(i21)).f12266c).e(DataFormatRecord.sid, 0);
                                                            i21++;
                                                            z12 = true;
                                                        }
                                                        i2.e eVar = kVar.f12266c;
                                                        float f15 = x1.a.f18673i;
                                                        i2.b bVar = (i2.b) eVar;
                                                        bVar.e((short) 8192, Math.round(2.1474836E9f * f15));
                                                        bVar.e((short) 8193, Math.round(rectA.height() * f15));
                                                        j jVar = new j();
                                                        jVar.f12277a = kVar;
                                                        h hVar = new h(this.d.getEditor(), jVar);
                                                        hVar.f12710p = false;
                                                        hVar.G();
                                                        int iA = hVar.f12670m.a((byte) 0);
                                                        hVar.dispose();
                                                        float f16 = iA + fRound + 4.0f;
                                                        bVar.e((short) 8192, Math.round(f15 * f16));
                                                        h hVar2 = new h(this.d.getEditor(), jVar);
                                                        hVar2.G();
                                                        for (int i22 = 0; i22 < dVar2.f12275a; i22++) {
                                                            ((i2.b) ((i2.a) dVar2.d(i22)).f12266c).e(DataFormatRecord.sid, ((Integer) arrayList.get(i22)).intValue());
                                                        }
                                                        float f17 = ((int) (f16 * this.f17475e)) - fE;
                                                        aVar15.j(hVar2);
                                                        fMeasureText = f17;
                                                        aVar9 = null;
                                                        if (fMeasureText <= 0.0f && aVar15.g() < 0) {
                                                            int iE2 = aVar15.d;
                                                            switch (eVarC.i()) {
                                                                case 2:
                                                                    fMeasureText /= 2.0f;
                                                                    iE2 = e(bVarH, aVar15.d, fMeasureText);
                                                                case 0:
                                                                case 1:
                                                                case 4:
                                                                case 5:
                                                                case 6:
                                                                    int i23 = aVar15.d;
                                                                    while (true) {
                                                                        i23++;
                                                                        if (fMeasureText > 0.0f) {
                                                                            n2.a aVarE2 = bVarH.e(i23, false);
                                                                            if (aVarE2 != null) {
                                                                                if (aVarE2.g() < 0) {
                                                                                    u2.a aVar17 = u2.a.f16410b;
                                                                                    n2.e eVar2 = this.f17472a.f14675a;
                                                                                    aVar17.getClass();
                                                                                    String strF2 = u2.a.f(eVar2, aVarE2);
                                                                                    if (strF2 == null || strF2.length() == 0) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            fMeasureText -= this.f17472a.e(i23) * this.f17475e;
                                                                        }
                                                                    }
                                                                    iE = iE2;
                                                                    iE2 = i23 - 1;
                                                                    break;
                                                                case 3:
                                                                    iE = e(bVarH, aVar15.d, fMeasureText);
                                                                    break;
                                                                default:
                                                                    iE = iE2;
                                                                    break;
                                                            }
                                                            if (iE != iE2) {
                                                                int i24 = bVarH.d;
                                                                t2.b bVar2 = new t2.b(aVar15, i24, iE, i24, iE2);
                                                                List list2 = (List) bVarH.f14671g.f14674b.get((short) 3);
                                                                if (list2 != null) {
                                                                    list2.size();
                                                                }
                                                                bVarH.f14671g.c((short) 3, bVar2);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    if (aVar15.g() < 0) {
                                                        u2.a aVar18 = u2.a.f16410b;
                                                        n2.e eVar3 = this.f17472a.f14675a;
                                                        aVar18.getClass();
                                                        strF = u2.a.f(eVar3, aVar15);
                                                        if (strF != null || strF.length() == 0) {
                                                            aVar9 = null;
                                                        } else {
                                                            h2.b bVar3 = h2.b.f11744b;
                                                            n2.e eVar4 = this.f17472a.f14675a;
                                                            bVar3.getClass();
                                                            aVar9 = null;
                                                            Paint paintA2 = h2.b.a(aVar15, eVar4, null);
                                                            float textSize = paintA2.getTextSize();
                                                            paintA2.setTextSize(this.f17475e * textSize);
                                                            fMeasureText = ((paintA2.measureText(strF) + fRound) + 2.0f) - fE;
                                                            paintA2.setTextSize(textSize);
                                                        }
                                                    } else {
                                                        aVar9 = null;
                                                        fMeasureText = 0.0f;
                                                    }
                                                    if (fMeasureText <= 0.0f) {
                                                    }
                                                }
                                                aVar2 = aVar9;
                                                i18 = 0;
                                                z12 = true;
                                            }
                                            aVar2 = aVar9;
                                            i18 = 0;
                                            z12 = true;
                                        }
                                        aVar3 = aVar2;
                                        list = (List) bVarH.f14671g.f14674b.get((short) 3);
                                        if (list == null) {
                                            size = 0;
                                        } else {
                                            size = list.size();
                                        }
                                        for (i14 = 0; i14 < size; i14++) {
                                            bVarC = bVarH.c(i14);
                                            for (i15 = bVarC.f16157a.f13710b; i15 <= bVarC.f16157a.d; i15++) {
                                                aVarE = bVarH.e(i15, true);
                                                if (aVarE == null) {
                                                    aVarE = new n2.a((short) 3);
                                                    aVarE.d = i15;
                                                    aVarE.f14662c = bVarH.d;
                                                    aVarE.f14660a = this.f17472a;
                                                    aVarE.f14663e = bVarH.f14669e;
                                                    bVarH.a(aVarE);
                                                }
                                                aVarE.f14665g.b((short) 2, Integer.valueOf(i14));
                                            }
                                        }
                                        bVarH.f(true);
                                    }
                                } else {
                                    aVar3 = null;
                                }
                                clipBounds = canvas.getClipBounds();
                                if (this.f17472a.f14675a.f14706l) {
                                    i11 = 256;
                                } else {
                                    i11 = 16384;
                                }
                                while (true) {
                                    aVar4 = this.f17483m;
                                    if (aVar4.f16152c > clipBounds.right && (i12 = aVar4.f16151b) < i11) {
                                        n2.d dVar3 = this.f17472a;
                                        if (dVar3.f14690q != null) {
                                            int i25 = 0;
                                            while (true) {
                                                if (i25 < dVar3.f14690q.size()) {
                                                    int i26 = i25 + 1;
                                                    aVar7 = (q2.a) dVar3.f14690q.get(i25);
                                                    if (aVar7.f15382a > i12 || aVar7.f15383b < i12) {
                                                        i25 = i26;
                                                    }
                                                } else {
                                                    aVar7 = aVar3;
                                                }
                                            }
                                        } else {
                                            aVar7 = aVar3;
                                        }
                                        if (aVar7 == 0 || !aVar7.d) {
                                            float f18 = aVar7 != 0 ? aVar7.f15384c : this.f17472a.t;
                                            t2.a aVar19 = this.f17483m;
                                            float f19 = this.f17475e;
                                            float f20 = f18 * f19;
                                            aVar19.f16153e = f20;
                                            int i27 = aVar19.f16151b;
                                            t2.g gVar2 = this.f17482l;
                                            if (i27 == gVar2.f16174b && !gVar2.f16177f) {
                                                f20 = ((float) gVar2.f16179h) * f19;
                                            }
                                            aVar19.f16155g = f20;
                                            i13 = 1;
                                            this.f17481k.b(canvas, bVarH.e(i27, true), this.f17483m);
                                            aVar8 = this.f17483m;
                                            aVar8.f16152c += aVar8.f16155g;
                                        } else {
                                            aVar8 = this.f17483m;
                                            i13 = 1;
                                        }
                                        aVar8.f16151b += i13;
                                    }
                                }
                                for (a aVar20 : this.f17489s) {
                                    aVar5 = aVar20.f17490a;
                                    obj = aVar5.f14665g.f15381b.get((short) 5);
                                    if (obj != null) {
                                        aVar6 = (s2.a) obj;
                                    } else {
                                        aVar6 = aVar3;
                                    }
                                    if (aVar6 != null) {
                                        bVarD = this.f17481k.d(aVar6, this.f17472a.f14675a, aVar5.f14662c, aVar5.d);
                                    } else {
                                        bVarD = aVar3;
                                    }
                                    h2.b bVar4 = h2.b.f11744b;
                                    n2.e workbook = this.d.getWorkbook();
                                    bVar4.getClass();
                                    paintA = h2.b.a(aVar5, workbook, bVarD);
                                    canvas.save();
                                    canvas.clipRect(aVar20.f17491b);
                                    obj2 = aVar20.f17493e;
                                    z10 = obj2 instanceof String;
                                    f10 = aVar20.d;
                                    f11 = aVar20.f17492c;
                                    if (z10) {
                                        float textSize2 = paintA.getTextSize();
                                        paintA.setTextSize(this.f17475e * textSize2);
                                        canvas.drawText((String) obj2, f11, f10, paintA);
                                        paintA.setTextSize(textSize2);
                                    } else {
                                        ((h) obj2).s((int) f11, (int) f10, this.f17475e, canvas);
                                    }
                                    canvas.restore();
                                }
                            }
                        }
                    } else {
                        Object obj4 = bVarH.f14671g.f14674b.get((short) 1);
                        if (obj4 != null ? ((Boolean) obj4).booleanValue() : false) {
                            t2.a aVar110 = this.f17483m;
                            aVar110.f16152c = this.f17473b.f17466b;
                            aVar110.f16151b = this.f17482l.f16174b;
                            it = this.f17489s.iterator();
                            while (true) {
                                aVar2 = null;
                                if (it.hasNext()) {
                                    a aVar111 = (a) it.next();
                                    aVar111.f17490a = null;
                                    aVar111.f17491b = null;
                                    aVar111.f17493e = null;
                                } else {
                                    this.f17489s.clear();
                                    if (this.f17472a.k()) {
                                        aVar3 = null;
                                    } else {
                                        obj3 = bVarH.f14671g.f14674b.get((short) 2);
                                        if (obj3 != null) {
                                            zBooleanValue = ((Boolean) obj3).booleanValue();
                                        } else {
                                            zBooleanValue = false;
                                        }
                                        if (zBooleanValue) {
                                            while (r5.hasNext()) {
                                                float fE2 = this.f17472a.e(aVar15.d) * this.f17475e;
                                                if (aVar15.c() == null) {
                                                    eVarC = aVar15.c();
                                                    if (eVarC != null) {
                                                        fRound = (int) Math.round(this.f17472a.f14675a.h(i18).f11737b * 2.0d * ((double) eVarC.j()) * ((double) x1.a.f18670f));
                                                    } else {
                                                        fRound = 0.0f;
                                                    }
                                                    if (aVar15.f14661b == z12) {
                                                        z11 = false;
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    if (z11) {
                                                        u2.a aVar112 = u2.a.f16410b;
                                                        n2.d dVar4 = this.f17472a;
                                                        int i110 = aVar15.f14662c;
                                                        int i28 = aVar15.d;
                                                        aVar112.getClass();
                                                        Rect rectA2 = u2.a.a(dVar4, i110, i28);
                                                        kVar = (k) aVar15.f14660a.f14675a.i(aVar15.i());
                                                        if (kVar != null) {
                                                        }
                                                        aVar9 = null;
                                                    } else {
                                                        if (aVar15.g() < 0) {
                                                            u2.a aVar113 = u2.a.f16410b;
                                                            n2.e eVar5 = this.f17472a.f14675a;
                                                            aVar113.getClass();
                                                            strF = u2.a.f(eVar5, aVar15);
                                                            if (strF != null) {
                                                            }
                                                            aVar9 = null;
                                                        } else {
                                                            aVar9 = null;
                                                            fMeasureText = 0.0f;
                                                        }
                                                        if (fMeasureText <= 0.0f) {
                                                        }
                                                    }
                                                } else {
                                                    eVarC = aVar15.c();
                                                    if (eVarC != null) {
                                                        fRound = (int) Math.round(this.f17472a.f14675a.h(i18).f11737b * 2.0d * ((double) eVarC.j()) * ((double) x1.a.f18670f));
                                                    } else {
                                                        fRound = 0.0f;
                                                    }
                                                    if (aVar15.f14661b == z12) {
                                                        z11 = false;
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    if (z11) {
                                                        u2.a aVar114 = u2.a.f16410b;
                                                        n2.d dVar5 = this.f17472a;
                                                        int i111 = aVar15.f14662c;
                                                        int i29 = aVar15.d;
                                                        aVar114.getClass();
                                                        Rect rectA3 = u2.a.a(dVar5, i111, i29);
                                                        kVar = (k) aVar15.f14660a.f14675a.i(aVar15.i());
                                                        if (kVar != null) {
                                                        }
                                                        aVar9 = null;
                                                    } else {
                                                        if (aVar15.g() < 0) {
                                                            u2.a aVar115 = u2.a.f16410b;
                                                            n2.e eVar6 = this.f17472a.f14675a;
                                                            aVar115.getClass();
                                                            strF = u2.a.f(eVar6, aVar15);
                                                            if (strF != null) {
                                                            }
                                                            aVar9 = null;
                                                        } else {
                                                            aVar9 = null;
                                                            fMeasureText = 0.0f;
                                                        }
                                                        if (fMeasureText <= 0.0f) {
                                                        }
                                                    }
                                                }
                                                aVar2 = aVar9;
                                                i18 = 0;
                                                z12 = true;
                                            }
                                            aVar3 = aVar2;
                                            list = (List) bVarH.f14671g.f14674b.get((short) 3);
                                            if (list == null) {
                                                size = 0;
                                            } else {
                                                size = list.size();
                                            }
                                            while (i14 < size) {
                                                bVarC = bVarH.c(i14);
                                                while (i15 <= bVarC.f16157a.d) {
                                                    aVarE = bVarH.e(i15, true);
                                                    if (aVarE == null) {
                                                        aVarE = new n2.a((short) 3);
                                                        aVarE.d = i15;
                                                        aVarE.f14662c = bVarH.d;
                                                        aVarE.f14660a = this.f17472a;
                                                        aVarE.f14663e = bVarH.f14669e;
                                                        bVarH.a(aVarE);
                                                    }
                                                    aVarE.f14665g.b((short) 2, Integer.valueOf(i14));
                                                }
                                            }
                                            bVarH.f(true);
                                        } else {
                                            aVar3 = null;
                                        }
                                    }
                                    clipBounds = canvas.getClipBounds();
                                    if (this.f17472a.f14675a.f14706l) {
                                        i11 = 256;
                                    } else {
                                        i11 = 16384;
                                    }
                                    while (true) {
                                        aVar4 = this.f17483m;
                                        if (aVar4.f16152c > clipBounds.right) {
                                        }
                                        while (r4.hasNext()) {
                                            aVar5 = aVar20.f17490a;
                                            obj = aVar5.f14665g.f15381b.get((short) 5);
                                            if (obj != null) {
                                                aVar6 = (s2.a) obj;
                                            } else {
                                                aVar6 = aVar3;
                                            }
                                            if (aVar6 != null) {
                                                bVarD = this.f17481k.d(aVar6, this.f17472a.f14675a, aVar5.f14662c, aVar5.d);
                                            } else {
                                                bVarD = aVar3;
                                            }
                                            h2.b bVar5 = h2.b.f11744b;
                                            n2.e workbook2 = this.d.getWorkbook();
                                            bVar5.getClass();
                                            paintA = h2.b.a(aVar5, workbook2, bVarD);
                                            canvas.save();
                                            canvas.clipRect(aVar20.f17491b);
                                            obj2 = aVar20.f17493e;
                                            z10 = obj2 instanceof String;
                                            f10 = aVar20.d;
                                            f11 = aVar20.f17492c;
                                            if (z10) {
                                                float textSize3 = paintA.getTextSize();
                                                paintA.setTextSize(this.f17475e * textSize3);
                                                canvas.drawText((String) obj2, f11, f10, paintA);
                                                paintA.setTextSize(textSize3);
                                            } else {
                                                ((h) obj2).s((int) f11, (int) f10, this.f17475e, canvas);
                                            }
                                            canvas.restore();
                                        }
                                        aVar8.f16151b += i13;
                                    }
                                }
                            }
                        }
                    }
                }
                aVar = this.f17483m;
                aVar.d += aVar.f16156h;
            } else {
                aVar = this.f17483m;
            }
            aVar.a();
        }
    }

    public final void d(Canvas canvas) {
        synchronized (this) {
            this.d.f2738c = false;
            this.f17476f = canvas.getClipBounds();
            int iB = this.f17474c.b(canvas, this.f17475e);
            int iC = this.f17473b.c(canvas, this.f17475e);
            Rect rect = this.f17476f;
            int i10 = rect.right;
            int i11 = i10 + 10;
            if (iB >= i10) {
                iB = i11;
            }
            int i12 = rect.bottom;
            int i13 = i12 + 50;
            if (iC >= i12) {
                iC = i13;
            }
            this.f17473b.b(canvas, iB, this.f17475e);
            this.f17474c.a(canvas, iC, this.f17475e);
            float f10 = this.f17473b.f17466b;
            float f11 = this.f17474c.f17463b;
            canvas.save();
            canvas.clipRect(f10, f11, iB, iC);
            c(canvas);
            this.f17480j.c(canvas);
            a(canvas);
            this.f17479i.a(canvas);
            b(canvas);
            canvas.restore();
        }
    }

    public final int e(n2.b bVar, int i10, float f10) {
        while (true) {
            i10--;
            if (i10 < 0 || f10 <= 0.0f) {
                break;
            }
            n2.a aVarE = bVar.e(i10, false);
            if (aVarE != null) {
                if (aVarE.g() < 0) {
                    u2.a aVar = u2.a.f16410b;
                    n2.e eVar = this.f17472a.f14675a;
                    aVar.getClass();
                    String strF = u2.a.f(eVar, aVarE);
                    if (strF == null || strF.length() == 0) {
                    }
                }
                return i10 + 1;
            }
            f10 -= this.f17472a.e(i10) * this.f17475e;
        }
        return i10 + 1;
    }

    public final int f(int i10) {
        return (int) Math.round(this.f17472a.f14675a.h(0).f11737b * 2.0d * ((double) i10) * ((double) x1.a.f18670f) * ((double) this.f17475e));
    }

    public final int g() {
        n2.d dVar = this.f17472a;
        return dVar.f14675a.m(dVar) + 1;
    }

    public final void h(int i10, int i11) {
        u2.a aVar = u2.a.f16410b;
        n2.d dVar = this.f17472a;
        aVar.getClass();
        Rect rect = new Rect();
        rect.left = Math.round(u2.a.g(dVar, i11, 0));
        rect.top = Math.round(u2.a.i(dVar, i10, 0));
        rect.right = Math.round(u2.a.g(dVar, i11 + 1, 0));
        rect.bottom = Math.round(u2.a.i(dVar, i10 + 1, 0));
        float f10 = rect.left;
        float f11 = rect.top;
        synchronized (this) {
            this.f17477g = f10;
            this.f17477g = Math.min(this.f17472a.f14679f, Math.max(0.0f, f10));
            this.f17478h = f11;
            this.f17478h = Math.min(this.f17472a.f14680g, Math.max(0.0f, f11));
            n2.d dVar2 = this.f17472a;
            int iRound = Math.round(this.f17477g);
            int iRound2 = Math.round(this.f17478h);
            dVar2.f14681h = iRound;
            dVar2.f14682i = iRound2;
            this.f17482l.a(this.f17472a, Math.round(this.f17477g), Math.round(this.f17478h));
        }
    }

    public final void i(n2.a aVar) {
        int i10 = aVar.d;
        int i11 = aVar.f14662c;
        int i12 = i10 > 0 ? i10 - 1 : i10;
        int i13 = i11 > 0 ? i11 - 1 : i11;
        this.f17472a.n(i11, i10);
        m(aVar.f14662c, aVar.d);
        h(i13, i12);
        this.d.postInvalidate();
        this.d.getControl().h(20, null);
        this.d.getControl().h(536870922, null);
    }

    public final void j() {
        n2.d dVar = this.f17472a;
        float f10 = dVar.f14681h;
        this.f17477g = f10;
        this.f17478h = dVar.f14682i;
        this.f17482l.a(dVar, Math.round(f10), Math.round(this.f17478h));
        n(this.f17472a.f14685l, true);
        this.d.getControl().h(536870919, this.f17483m);
    }

    public final void k() {
        if (this.d.getCalloutView() != null) {
            this.d.getCalloutView().setZoom(this.f17475e);
            float f10 = this.f17477g;
            float f11 = this.f17475e;
            int i10 = (int) (f10 * f11);
            int i11 = (int) (this.f17478h * f11);
            this.d.getCalloutView().layout(this.f17473b.f17466b - i10, this.f17474c.f17463b - i11, this.d.getCalloutView().getRight(), this.d.getCalloutView().getBottom());
            CalloutView calloutView = this.d.getCalloutView();
            calloutView.f2768g = i10;
            calloutView.f2769h = i11;
        }
    }

    public final void l(float f10, float f11) {
        synchronized (this) {
            float f12 = (f10 / this.f17475e) + this.f17477g;
            this.f17477g = f12;
            this.f17477g = Math.min(this.f17472a.f14679f, Math.max(0.0f, f12));
            float f13 = (f11 / this.f17475e) + this.f17478h;
            this.f17478h = f13;
            this.f17478h = Math.min(this.f17472a.f14680g, Math.max(0.0f, f13));
            n2.d dVar = this.f17472a;
            int iRound = Math.round(this.f17477g);
            int iRound2 = Math.round(this.f17478h);
            dVar.f14681h = iRound;
            dVar.f14682i = iRound2;
            this.f17482l.a(this.f17472a, Math.round(this.f17477g), Math.round(this.f17478h));
            k();
        }
    }

    public final void m(int i10, int i11) {
        n2.b bVarH = this.f17472a.h(i10);
        l2.a aVar = this.f17484n;
        if (bVarH == null || bVarH.e(i11, true) == null || bVarH.e(i11, true).g() < 0) {
            aVar.f13709a = i10;
            aVar.f13711c = i10;
            aVar.f13710b = i11;
            aVar.d = i11;
        } else {
            l2.a aVarG = this.f17472a.g(bVarH.e(i11, true).g());
            aVar.f13709a = aVarG.f13709a;
            aVar.f13711c = aVarG.f13711c;
            aVar.f13710b = aVarG.f13710b;
            aVar.d = aVarG.d;
        }
        this.f17472a.n(aVar.f13709a, aVar.f13710b);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x029b A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x02a7 A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x02b2 A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x02d7 A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x02e3 A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02ee A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x01d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x0238 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x0265 A[EDGE_INSN: B:143:0x0265->B:97:0x0265 BREAK  A[LOOP:2: B:58:0x0187->B:148:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x02fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x02fc A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:? A[LOOP:2: B:58:0x0187->B:148:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c1 A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x011c A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x017d A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01b9 A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01c9 A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01db A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01e6 A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01f1 A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0202 A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x020e A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x021e A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x022a A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0230 A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0239 A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0244 A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x024b A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0257 A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x025d A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0273 A[Catch: all -> 0x0302, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000e, B:26:0x0086, B:28:0x00a2, B:30:0x00a6, B:97:0x0265, B:35:0x00c1, B:36:0x00d6, B:38:0x00df, B:40:0x00e8, B:43:0x00fa, B:44:0x011c, B:45:0x0131, B:47:0x0136, B:49:0x013f, B:51:0x014b, B:53:0x0153, B:56:0x015b, B:52:0x0151, B:57:0x017d, B:58:0x0187, B:60:0x0197, B:62:0x01a2, B:64:0x01b2, B:66:0x01b9, B:68:0x01c9, B:71:0x01db, B:78:0x020c, B:79:0x020e, B:81:0x021e, B:83:0x022a, B:85:0x0232, B:88:0x0239, B:99:0x027d, B:100:0x027f, B:102:0x029b, B:112:0x02c7, B:114:0x02d7, B:117:0x02e3, B:119:0x02ee, B:121:0x02f4, B:105:0x02a7, B:107:0x02b2, B:109:0x02bd, B:84:0x0230, B:89:0x0244, B:91:0x024b, B:93:0x0257, B:95:0x025f, B:98:0x0273, B:94:0x025d, B:72:0x01e6, B:74:0x01f1, B:77:0x0202, B:11:0x0024, B:14:0x003f, B:17:0x0056, B:19:0x0068, B:21:0x0070), top: B:131:0x0001 }] */
    public final synchronized void n(float f10, boolean z10) {
        int bottomBarHeight;
        boolean z11;
        Rect rect;
        float f11;
        float f12;
        n2.d dVar;
        short s10;
        RectF rectFB;
        float fE;
        t2.g gVar;
        int i10;
        n2.b bVarH;
        float f13;
        t2.g gVar2;
        int i11;
        float f14;
        boolean z12;
        float f15;
        n2.b bVarH2;
        float f16;
        float fE2;
        float fJ;
        float f17;
        float f18;
        float fH;
        float f19;
        float fE3;
        if (this.f17475e < f10 && !z10) {
            bottomBarHeight = this.f17476f.bottom - this.d.getBottomBarHeight();
            n2.d dVar2 = this.f17472a;
            short s11 = dVar2.f14684k;
            if (s11 == 0) {
                RectF rectFB2 = u2.a.f16410b.b(this, dVar2.d, dVar2.f14678e);
                if (rectFB2.width() > 1.0f && rectFB2.height() > 1.0f) {
                    Rect rect2 = this.f17476f;
                    if (rectFB2.intersect(rect2.left, rect2.top, rect2.right, bottomBarHeight)) {
                    }
                }
            } else if (s11 == 1) {
                u2.a aVar = u2.a.f16410b;
                int i12 = dVar2.d + 1;
                float f20 = (float) this.f17482l.f16178g;
                aVar.getClass();
                if (u2.a.j(this, i12, f20) < bottomBarHeight) {
                }
            } else if (s11 == 2) {
                u2.a aVar2 = u2.a.f16410b;
                int i13 = dVar2.f14678e + 1;
                float f21 = (float) this.f17482l.f16179h;
                aVar2.getClass();
                z11 = u2.a.h(this, i13, f21) < ((float) this.f17476f.right);
            }
            this.f17475e = f10;
            this.f17472a.f14685l = f10;
            this.f17473b.a(f10);
            c cVar = this.f17474c;
            cVar.getClass();
            cVar.f17463b = Math.round(30.0f * f10);
            if (z11 && (rect = this.f17476f) != null) {
                f11 = rect.right - this.f17473b.f17466b;
                f12 = bottomBarHeight - this.f17474c.f17463b;
                dVar = this.f17472a;
                s10 = dVar.f14684k;
                if (s10 != 0) {
                    rectFB = u2.a.f16410b.b(this, dVar.d, dVar.f14678e);
                    while (true) {
                        if (Math.abs(rectFB.right - this.f17473b.f17466b) < 1.0f && rectFB.right <= this.f17476f.right && Math.abs(rectFB.bottom - this.f17474c.f17463b) >= 1.0f && rectFB.bottom <= bottomBarHeight) {
                            break;
                        }
                        if (Math.abs(rectFB.right - this.f17473b.f17466b) < 1.0f) {
                            fE2 = this.f17472a.e(this.f17482l.f16174b);
                            if (fE2 * f10 > f11) {
                                break;
                            }
                            this.f17477g -= fE2;
                            gVar = this.f17482l;
                            i10 = gVar.f16174b - 1;
                            gVar.f16174b = i10;
                            if (Math.abs(rectFB.bottom - this.f17474c.f17463b) < 1.0f) {
                                bVarH2 = this.f17472a.h(this.f17482l.f16173a);
                                if (bVarH2 == null) {
                                    f16 = this.f17472a.f14692s;
                                } else {
                                    f16 = bVarH2.f14670f;
                                }
                                if (f16 * f10 > f12) {
                                    break;
                                }
                                this.f17478h -= f16;
                                gVar2 = this.f17482l;
                                i11 = gVar2.f16173a - 1;
                                gVar2.f16173a = i11;
                                u2.a aVar3 = u2.a.f16410b;
                                n2.d dVar3 = this.f17472a;
                                rectFB = aVar3.b(this, dVar3.d, dVar3.f14678e);
                                if (Math.abs(rectFB.left - this.f17473b.f17466b) < 1.0f || rectFB.right < this.f17476f.right) {
                                    f14 = rectFB.right;
                                    if (f14 != this.f17473b.f17466b || Math.abs(f14 - rectFB.left) >= 1.0f) {
                                        z12 = false;
                                    } else {
                                        this.f17482l.f16174b--;
                                    }
                                    if (Math.abs(rectFB.top - this.f17474c.f17463b) < 1.0f || rectFB.bottom < this.f17476f.bottom) {
                                        f15 = rectFB.bottom;
                                        if (f15 == this.f17474c.f17463b && f15 < rectFB.top) {
                                            this.f17482l.f16173a--;
                                        }
                                        if (z12) {
                                            return;
                                        }
                                    }
                                    z12 = true;
                                    if (z12) {
                                        return;
                                    }
                                }
                                z12 = true;
                                if (Math.abs(rectFB.top - this.f17474c.f17463b) < 1.0f) {
                                    f15 = rectFB.bottom;
                                    if (f15 == this.f17474c.f17463b) {
                                    }
                                } else {
                                    f15 = rectFB.bottom;
                                    if (f15 == this.f17474c.f17463b) {
                                    }
                                }
                                if (z12) {
                                    return;
                                }
                            } else {
                                if (rectFB.bottom > bottomBarHeight) {
                                    bVarH = this.f17472a.h(this.f17482l.f16173a);
                                    if (bVarH == null) {
                                        f13 = this.f17472a.f14692s;
                                    } else {
                                        f13 = bVarH.f14670f;
                                    }
                                    if (f13 * f10 > f12) {
                                        break;
                                    }
                                    this.f17478h += f13;
                                    gVar2 = this.f17482l;
                                    i11 = gVar2.f16173a + 1;
                                    gVar2.f16173a = i11;
                                }
                                u2.a aVar4 = u2.a.f16410b;
                                n2.d dVar4 = this.f17472a;
                                rectFB = aVar4.b(this, dVar4.d, dVar4.f14678e);
                                if (Math.abs(rectFB.left - this.f17473b.f17466b) < 1.0f) {
                                    f14 = rectFB.right;
                                    if (f14 != this.f17473b.f17466b) {
                                    }
                                    z12 = false;
                                } else {
                                    f14 = rectFB.right;
                                    if (f14 != this.f17473b.f17466b) {
                                    }
                                    z12 = false;
                                }
                                if (Math.abs(rectFB.top - this.f17474c.f17463b) < 1.0f) {
                                    f15 = rectFB.bottom;
                                    if (f15 == this.f17474c.f17463b) {
                                    }
                                } else {
                                    f15 = rectFB.bottom;
                                    if (f15 == this.f17474c.f17463b) {
                                    }
                                }
                                if (z12) {
                                    return;
                                }
                            }
                        } else if (rectFB.right > this.f17476f.right) {
                            fE = this.f17472a.e(this.f17482l.f16174b);
                            if (fE * f10 > f11) {
                                break;
                            }
                            this.f17477g += fE;
                            gVar = this.f17482l;
                            i10 = gVar.f16174b + 1;
                            gVar.f16174b = i10;
                            if (Math.abs(rectFB.bottom - this.f17474c.f17463b) < 1.0f) {
                                bVarH2 = this.f17472a.h(this.f17482l.f16173a);
                                if (bVarH2 == null) {
                                    f16 = this.f17472a.f14692s;
                                } else {
                                    f16 = bVarH2.f14670f;
                                }
                                if (f16 * f10 > f12) {
                                    break;
                                    break;
                                }
                                this.f17478h -= f16;
                                gVar2 = this.f17482l;
                                i11 = gVar2.f16173a - 1;
                                gVar2.f16173a = i11;
                                u2.a aVar5 = u2.a.f16410b;
                                n2.d dVar5 = this.f17472a;
                                rectFB = aVar5.b(this, dVar5.d, dVar5.f14678e);
                                if (Math.abs(rectFB.left - this.f17473b.f17466b) < 1.0f) {
                                    f14 = rectFB.right;
                                    if (f14 != this.f17473b.f17466b) {
                                    }
                                    z12 = false;
                                } else {
                                    f14 = rectFB.right;
                                    if (f14 != this.f17473b.f17466b) {
                                    }
                                    z12 = false;
                                }
                                if (Math.abs(rectFB.top - this.f17474c.f17463b) < 1.0f) {
                                    f15 = rectFB.bottom;
                                    if (f15 == this.f17474c.f17463b) {
                                    }
                                } else {
                                    f15 = rectFB.bottom;
                                    if (f15 == this.f17474c.f17463b) {
                                    }
                                }
                                if (z12) {
                                    return;
                                }
                            } else {
                                if (rectFB.bottom > bottomBarHeight) {
                                    bVarH = this.f17472a.h(this.f17482l.f16173a);
                                    if (bVarH == null) {
                                        f13 = this.f17472a.f14692s;
                                    } else {
                                        f13 = bVarH.f14670f;
                                    }
                                    if (f13 * f10 > f12) {
                                        break;
                                        break;
                                    }
                                    this.f17478h += f13;
                                    gVar2 = this.f17482l;
                                    i11 = gVar2.f16173a + 1;
                                    gVar2.f16173a = i11;
                                }
                                u2.a aVar6 = u2.a.f16410b;
                                n2.d dVar6 = this.f17472a;
                                rectFB = aVar6.b(this, dVar6.d, dVar6.f14678e);
                                if (Math.abs(rectFB.left - this.f17473b.f17466b) < 1.0f) {
                                    f14 = rectFB.right;
                                    if (f14 != this.f17473b.f17466b) {
                                    }
                                    z12 = false;
                                } else {
                                    f14 = rectFB.right;
                                    if (f14 != this.f17473b.f17466b) {
                                    }
                                    z12 = false;
                                }
                                if (Math.abs(rectFB.top - this.f17474c.f17463b) < 1.0f) {
                                    f15 = rectFB.bottom;
                                    if (f15 == this.f17474c.f17463b) {
                                    }
                                } else {
                                    f15 = rectFB.bottom;
                                    if (f15 == this.f17474c.f17463b) {
                                    }
                                }
                                if (z12) {
                                    return;
                                }
                            }
                        } else if (Math.abs(rectFB.bottom - this.f17474c.f17463b) < 1.0f) {
                            bVarH2 = this.f17472a.h(this.f17482l.f16173a);
                            if (bVarH2 == null) {
                                f16 = this.f17472a.f14692s;
                            } else {
                                f16 = bVarH2.f14670f;
                            }
                            if (f16 * f10 > f12) {
                                break;
                                break;
                            }
                            this.f17478h -= f16;
                            gVar2 = this.f17482l;
                            i11 = gVar2.f16173a - 1;
                            gVar2.f16173a = i11;
                            u2.a aVar7 = u2.a.f16410b;
                            n2.d dVar7 = this.f17472a;
                            rectFB = aVar7.b(this, dVar7.d, dVar7.f14678e);
                            if (Math.abs(rectFB.left - this.f17473b.f17466b) < 1.0f) {
                                f14 = rectFB.right;
                                if (f14 != this.f17473b.f17466b) {
                                }
                                z12 = false;
                            } else {
                                f14 = rectFB.right;
                                if (f14 != this.f17473b.f17466b) {
                                }
                                z12 = false;
                            }
                            if (Math.abs(rectFB.top - this.f17474c.f17463b) < 1.0f) {
                                f15 = rectFB.bottom;
                                if (f15 == this.f17474c.f17463b) {
                                }
                            } else {
                                f15 = rectFB.bottom;
                                if (f15 == this.f17474c.f17463b) {
                                }
                            }
                            if (z12) {
                                return;
                            }
                        } else {
                            if (rectFB.bottom > bottomBarHeight) {
                                bVarH = this.f17472a.h(this.f17482l.f16173a);
                                if (bVarH == null) {
                                    f13 = this.f17472a.f14692s;
                                } else {
                                    f13 = bVarH.f14670f;
                                }
                                if (f13 * f10 > f12) {
                                    break;
                                    break;
                                }
                                this.f17478h += f13;
                                gVar2 = this.f17482l;
                                i11 = gVar2.f16173a + 1;
                                gVar2.f16173a = i11;
                            }
                            u2.a aVar8 = u2.a.f16410b;
                            n2.d dVar8 = this.f17472a;
                            rectFB = aVar8.b(this, dVar8.d, dVar8.f14678e);
                            if (Math.abs(rectFB.left - this.f17473b.f17466b) < 1.0f) {
                                f14 = rectFB.right;
                                if (f14 != this.f17473b.f17466b) {
                                }
                                z12 = false;
                            } else {
                                f14 = rectFB.right;
                                if (f14 != this.f17473b.f17466b) {
                                }
                                z12 = false;
                            }
                            if (Math.abs(rectFB.top - this.f17474c.f17463b) < 1.0f) {
                                f15 = rectFB.bottom;
                                if (f15 == this.f17474c.f17463b) {
                                }
                            } else {
                                f15 = rectFB.bottom;
                                if (f15 == this.f17474c.f17463b) {
                                }
                            }
                            if (z12) {
                                return;
                            }
                        }
                    }
                } else if (s10 != 1) {
                    u2.a aVar9 = u2.a.f16410b;
                    int i14 = dVar.d + 1;
                    float fRound = Math.round(this.f17482l.f16178g);
                    aVar9.getClass();
                    fJ = u2.a.j(this, i14, fRound);
                    while (true) {
                        f17 = bottomBarHeight;
                        if (fJ <= f17 || Math.abs(fJ - f17) <= 1.0f) {
                            break;
                        }
                        n2.b bVarH3 = this.f17472a.h(this.f17482l.f16173a);
                        f18 = bVarH3 == null ? this.f17472a.f14692s : bVarH3.f14670f;
                        if (f18 * f10 > f12) {
                            break;
                        }
                        this.f17478h += f18;
                        t2.g gVar3 = this.f17482l;
                        gVar3.f16173a++;
                        u2.a aVar10 = u2.a.f16410b;
                        int i15 = this.f17472a.d + 1;
                        float fRound2 = Math.round(gVar3.f16178g);
                        aVar10.getClass();
                        fJ = u2.a.j(this, i15, fRound2);
                    }
                } else if (s10 != 2) {
                    u2.a aVar11 = u2.a.f16410b;
                    int i16 = dVar.f14678e + 1;
                    float fRound3 = Math.round(this.f17482l.f16179h);
                    aVar11.getClass();
                    fH = u2.a.h(this, i16, fRound3);
                    while (true) {
                        f19 = this.f17476f.right;
                        if (fH <= f19 || Math.abs(fH - f19) <= 1.0f) {
                            break;
                        }
                        fE3 = this.f17472a.e(this.f17482l.f16174b);
                        if (fE3 * f10 > f11) {
                            break;
                        }
                        this.f17477g += fE3;
                        t2.g gVar4 = this.f17482l;
                        gVar4.f16174b++;
                        u2.a aVar12 = u2.a.f16410b;
                        int i17 = this.f17472a.f14678e + 1;
                        float fRound4 = Math.round(gVar4.f16179h);
                        aVar12.getClass();
                        fH = u2.a.h(this, i17, fRound4);
                    }
                }
                n2.d dVar9 = this.f17472a;
                int i18 = (int) this.f17477g;
                int i19 = (int) this.f17478h;
                dVar9.f14681h = i18;
                dVar9.f14682i = i19;
            }
        }
        bottomBarHeight = 0;
        this.f17475e = f10;
        this.f17472a.f14685l = f10;
        this.f17473b.a(f10);
        c cVar2 = this.f17474c;
        cVar2.getClass();
        cVar2.f17463b = Math.round(30.0f * f10);
        if (z11) {
            f11 = rect.right - this.f17473b.f17466b;
            f12 = bottomBarHeight - this.f17474c.f17463b;
            dVar = this.f17472a;
            s10 = dVar.f14684k;
            if (s10 != 0) {
                rectFB = u2.a.f16410b.b(this, dVar.d, dVar.f14678e);
                while (true) {
                    if (Math.abs(rectFB.right - this.f17473b.f17466b) < 1.0f) {
                        if (Math.abs(rectFB.right - this.f17473b.f17466b) < 1.0f) {
                            fE2 = this.f17472a.e(this.f17482l.f16174b);
                            if (fE2 * f10 > f11) {
                                break;
                                break;
                            }
                            this.f17477g -= fE2;
                            gVar = this.f17482l;
                            i10 = gVar.f16174b - 1;
                            gVar.f16174b = i10;
                            if (Math.abs(rectFB.bottom - this.f17474c.f17463b) < 1.0f) {
                                bVarH2 = this.f17472a.h(this.f17482l.f16173a);
                                if (bVarH2 == null) {
                                    f16 = this.f17472a.f14692s;
                                } else {
                                    f16 = bVarH2.f14670f;
                                }
                                if (f16 * f10 > f12) {
                                    break;
                                    break;
                                }
                                this.f17478h -= f16;
                                gVar2 = this.f17482l;
                                i11 = gVar2.f16173a - 1;
                                gVar2.f16173a = i11;
                                u2.a aVar13 = u2.a.f16410b;
                                n2.d dVar10 = this.f17472a;
                                rectFB = aVar13.b(this, dVar10.d, dVar10.f14678e);
                                if (Math.abs(rectFB.left - this.f17473b.f17466b) < 1.0f) {
                                    f14 = rectFB.right;
                                    if (f14 != this.f17473b.f17466b) {
                                    }
                                    z12 = false;
                                } else {
                                    f14 = rectFB.right;
                                    if (f14 != this.f17473b.f17466b) {
                                    }
                                    z12 = false;
                                }
                                if (Math.abs(rectFB.top - this.f17474c.f17463b) < 1.0f) {
                                    f15 = rectFB.bottom;
                                    if (f15 == this.f17474c.f17463b) {
                                    }
                                } else {
                                    f15 = rectFB.bottom;
                                    if (f15 == this.f17474c.f17463b) {
                                    }
                                }
                                if (z12) {
                                    return;
                                }
                            } else {
                                if (rectFB.bottom > bottomBarHeight) {
                                    bVarH = this.f17472a.h(this.f17482l.f16173a);
                                    if (bVarH == null) {
                                        f13 = this.f17472a.f14692s;
                                    } else {
                                        f13 = bVarH.f14670f;
                                    }
                                    if (f13 * f10 > f12) {
                                        break;
                                        break;
                                    }
                                    this.f17478h += f13;
                                    gVar2 = this.f17482l;
                                    i11 = gVar2.f16173a + 1;
                                    gVar2.f16173a = i11;
                                }
                                u2.a aVar14 = u2.a.f16410b;
                                n2.d dVar11 = this.f17472a;
                                rectFB = aVar14.b(this, dVar11.d, dVar11.f14678e);
                                if (Math.abs(rectFB.left - this.f17473b.f17466b) < 1.0f) {
                                    f14 = rectFB.right;
                                    if (f14 != this.f17473b.f17466b) {
                                    }
                                    z12 = false;
                                } else {
                                    f14 = rectFB.right;
                                    if (f14 != this.f17473b.f17466b) {
                                    }
                                    z12 = false;
                                }
                                if (Math.abs(rectFB.top - this.f17474c.f17463b) < 1.0f) {
                                    f15 = rectFB.bottom;
                                    if (f15 == this.f17474c.f17463b) {
                                    }
                                } else {
                                    f15 = rectFB.bottom;
                                    if (f15 == this.f17474c.f17463b) {
                                    }
                                }
                                if (z12) {
                                    return;
                                }
                            }
                        } else if (rectFB.right > this.f17476f.right) {
                            fE = this.f17472a.e(this.f17482l.f16174b);
                            if (fE * f10 > f11) {
                                break;
                                break;
                            }
                            this.f17477g += fE;
                            gVar = this.f17482l;
                            i10 = gVar.f16174b + 1;
                            gVar.f16174b = i10;
                            if (Math.abs(rectFB.bottom - this.f17474c.f17463b) < 1.0f) {
                                bVarH2 = this.f17472a.h(this.f17482l.f16173a);
                                if (bVarH2 == null) {
                                    f16 = this.f17472a.f14692s;
                                } else {
                                    f16 = bVarH2.f14670f;
                                }
                                if (f16 * f10 > f12) {
                                    break;
                                    break;
                                }
                                this.f17478h -= f16;
                                gVar2 = this.f17482l;
                                i11 = gVar2.f16173a - 1;
                                gVar2.f16173a = i11;
                                u2.a aVar15 = u2.a.f16410b;
                                n2.d dVar12 = this.f17472a;
                                rectFB = aVar15.b(this, dVar12.d, dVar12.f14678e);
                                if (Math.abs(rectFB.left - this.f17473b.f17466b) < 1.0f) {
                                    f14 = rectFB.right;
                                    if (f14 != this.f17473b.f17466b) {
                                    }
                                    z12 = false;
                                } else {
                                    f14 = rectFB.right;
                                    if (f14 != this.f17473b.f17466b) {
                                    }
                                    z12 = false;
                                }
                                if (Math.abs(rectFB.top - this.f17474c.f17463b) < 1.0f) {
                                    f15 = rectFB.bottom;
                                    if (f15 == this.f17474c.f17463b) {
                                    }
                                } else {
                                    f15 = rectFB.bottom;
                                    if (f15 == this.f17474c.f17463b) {
                                    }
                                }
                                if (z12) {
                                    return;
                                }
                            } else {
                                if (rectFB.bottom > bottomBarHeight) {
                                    bVarH = this.f17472a.h(this.f17482l.f16173a);
                                    if (bVarH == null) {
                                        f13 = this.f17472a.f14692s;
                                    } else {
                                        f13 = bVarH.f14670f;
                                    }
                                    if (f13 * f10 > f12) {
                                        break;
                                        break;
                                    }
                                    this.f17478h += f13;
                                    gVar2 = this.f17482l;
                                    i11 = gVar2.f16173a + 1;
                                    gVar2.f16173a = i11;
                                }
                                u2.a aVar16 = u2.a.f16410b;
                                n2.d dVar13 = this.f17472a;
                                rectFB = aVar16.b(this, dVar13.d, dVar13.f14678e);
                                if (Math.abs(rectFB.left - this.f17473b.f17466b) < 1.0f) {
                                    f14 = rectFB.right;
                                    if (f14 != this.f17473b.f17466b) {
                                    }
                                    z12 = false;
                                } else {
                                    f14 = rectFB.right;
                                    if (f14 != this.f17473b.f17466b) {
                                    }
                                    z12 = false;
                                }
                                if (Math.abs(rectFB.top - this.f17474c.f17463b) < 1.0f) {
                                    f15 = rectFB.bottom;
                                    if (f15 == this.f17474c.f17463b) {
                                    }
                                } else {
                                    f15 = rectFB.bottom;
                                    if (f15 == this.f17474c.f17463b) {
                                    }
                                }
                                if (z12) {
                                    return;
                                }
                            }
                        } else if (Math.abs(rectFB.bottom - this.f17474c.f17463b) < 1.0f) {
                            bVarH2 = this.f17472a.h(this.f17482l.f16173a);
                            if (bVarH2 == null) {
                                f16 = this.f17472a.f14692s;
                            } else {
                                f16 = bVarH2.f14670f;
                            }
                            if (f16 * f10 > f12) {
                                break;
                                break;
                            }
                            this.f17478h -= f16;
                            gVar2 = this.f17482l;
                            i11 = gVar2.f16173a - 1;
                            gVar2.f16173a = i11;
                            u2.a aVar17 = u2.a.f16410b;
                            n2.d dVar14 = this.f17472a;
                            rectFB = aVar17.b(this, dVar14.d, dVar14.f14678e);
                            if (Math.abs(rectFB.left - this.f17473b.f17466b) < 1.0f) {
                                f14 = rectFB.right;
                                if (f14 != this.f17473b.f17466b) {
                                }
                                z12 = false;
                            } else {
                                f14 = rectFB.right;
                                if (f14 != this.f17473b.f17466b) {
                                }
                                z12 = false;
                            }
                            if (Math.abs(rectFB.top - this.f17474c.f17463b) < 1.0f) {
                                f15 = rectFB.bottom;
                                if (f15 == this.f17474c.f17463b) {
                                }
                            } else {
                                f15 = rectFB.bottom;
                                if (f15 == this.f17474c.f17463b) {
                                }
                            }
                            if (z12) {
                                return;
                            }
                        } else {
                            if (rectFB.bottom > bottomBarHeight) {
                                bVarH = this.f17472a.h(this.f17482l.f16173a);
                                if (bVarH == null) {
                                    f13 = this.f17472a.f14692s;
                                } else {
                                    f13 = bVarH.f14670f;
                                }
                                if (f13 * f10 > f12) {
                                    break;
                                    break;
                                }
                                this.f17478h += f13;
                                gVar2 = this.f17482l;
                                i11 = gVar2.f16173a + 1;
                                gVar2.f16173a = i11;
                            }
                            u2.a aVar18 = u2.a.f16410b;
                            n2.d dVar15 = this.f17472a;
                            rectFB = aVar18.b(this, dVar15.d, dVar15.f14678e);
                            if (Math.abs(rectFB.left - this.f17473b.f17466b) < 1.0f) {
                                f14 = rectFB.right;
                                if (f14 != this.f17473b.f17466b) {
                                }
                                z12 = false;
                            } else {
                                f14 = rectFB.right;
                                if (f14 != this.f17473b.f17466b) {
                                }
                                z12 = false;
                            }
                            if (Math.abs(rectFB.top - this.f17474c.f17463b) < 1.0f) {
                                f15 = rectFB.bottom;
                                if (f15 == this.f17474c.f17463b) {
                                }
                            } else {
                                f15 = rectFB.bottom;
                                if (f15 == this.f17474c.f17463b) {
                                }
                            }
                            if (z12) {
                                return;
                            }
                        }
                    } else if (Math.abs(rectFB.right - this.f17473b.f17466b) < 1.0f) {
                        fE2 = this.f17472a.e(this.f17482l.f16174b);
                        if (fE2 * f10 > f11) {
                            break;
                            break;
                        }
                        this.f17477g -= fE2;
                        gVar = this.f17482l;
                        i10 = gVar.f16174b - 1;
                        gVar.f16174b = i10;
                        if (Math.abs(rectFB.bottom - this.f17474c.f17463b) < 1.0f) {
                            bVarH2 = this.f17472a.h(this.f17482l.f16173a);
                            if (bVarH2 == null) {
                                f16 = this.f17472a.f14692s;
                            } else {
                                f16 = bVarH2.f14670f;
                            }
                            if (f16 * f10 > f12) {
                                break;
                                break;
                            }
                            this.f17478h -= f16;
                            gVar2 = this.f17482l;
                            i11 = gVar2.f16173a - 1;
                            gVar2.f16173a = i11;
                            u2.a aVar19 = u2.a.f16410b;
                            n2.d dVar16 = this.f17472a;
                            rectFB = aVar19.b(this, dVar16.d, dVar16.f14678e);
                            if (Math.abs(rectFB.left - this.f17473b.f17466b) < 1.0f) {
                                f14 = rectFB.right;
                                if (f14 != this.f17473b.f17466b) {
                                }
                                z12 = false;
                            } else {
                                f14 = rectFB.right;
                                if (f14 != this.f17473b.f17466b) {
                                }
                                z12 = false;
                            }
                            if (Math.abs(rectFB.top - this.f17474c.f17463b) < 1.0f) {
                                f15 = rectFB.bottom;
                                if (f15 == this.f17474c.f17463b) {
                                }
                            } else {
                                f15 = rectFB.bottom;
                                if (f15 == this.f17474c.f17463b) {
                                }
                            }
                            if (z12) {
                                return;
                            }
                        } else {
                            if (rectFB.bottom > bottomBarHeight) {
                                bVarH = this.f17472a.h(this.f17482l.f16173a);
                                if (bVarH == null) {
                                    f13 = this.f17472a.f14692s;
                                } else {
                                    f13 = bVarH.f14670f;
                                }
                                if (f13 * f10 > f12) {
                                    break;
                                    break;
                                }
                                this.f17478h += f13;
                                gVar2 = this.f17482l;
                                i11 = gVar2.f16173a + 1;
                                gVar2.f16173a = i11;
                            }
                            u2.a aVar110 = u2.a.f16410b;
                            n2.d dVar17 = this.f17472a;
                            rectFB = aVar110.b(this, dVar17.d, dVar17.f14678e);
                            if (Math.abs(rectFB.left - this.f17473b.f17466b) < 1.0f) {
                                f14 = rectFB.right;
                                if (f14 != this.f17473b.f17466b) {
                                }
                                z12 = false;
                            } else {
                                f14 = rectFB.right;
                                if (f14 != this.f17473b.f17466b) {
                                }
                                z12 = false;
                            }
                            if (Math.abs(rectFB.top - this.f17474c.f17463b) < 1.0f) {
                                f15 = rectFB.bottom;
                                if (f15 == this.f17474c.f17463b) {
                                }
                            } else {
                                f15 = rectFB.bottom;
                                if (f15 == this.f17474c.f17463b) {
                                }
                            }
                            if (z12) {
                                return;
                            }
                        }
                    } else if (rectFB.right > this.f17476f.right) {
                        fE = this.f17472a.e(this.f17482l.f16174b);
                        if (fE * f10 > f11) {
                            break;
                            break;
                        }
                        this.f17477g += fE;
                        gVar = this.f17482l;
                        i10 = gVar.f16174b + 1;
                        gVar.f16174b = i10;
                        if (Math.abs(rectFB.bottom - this.f17474c.f17463b) < 1.0f) {
                            bVarH2 = this.f17472a.h(this.f17482l.f16173a);
                            if (bVarH2 == null) {
                                f16 = this.f17472a.f14692s;
                            } else {
                                f16 = bVarH2.f14670f;
                            }
                            if (f16 * f10 > f12) {
                                break;
                                break;
                            }
                            this.f17478h -= f16;
                            gVar2 = this.f17482l;
                            i11 = gVar2.f16173a - 1;
                            gVar2.f16173a = i11;
                            u2.a aVar111 = u2.a.f16410b;
                            n2.d dVar18 = this.f17472a;
                            rectFB = aVar111.b(this, dVar18.d, dVar18.f14678e);
                            if (Math.abs(rectFB.left - this.f17473b.f17466b) < 1.0f) {
                                f14 = rectFB.right;
                                if (f14 != this.f17473b.f17466b) {
                                }
                                z12 = false;
                            } else {
                                f14 = rectFB.right;
                                if (f14 != this.f17473b.f17466b) {
                                }
                                z12 = false;
                            }
                            if (Math.abs(rectFB.top - this.f17474c.f17463b) < 1.0f) {
                                f15 = rectFB.bottom;
                                if (f15 == this.f17474c.f17463b) {
                                }
                            } else {
                                f15 = rectFB.bottom;
                                if (f15 == this.f17474c.f17463b) {
                                }
                            }
                            if (z12) {
                                return;
                            }
                        } else {
                            if (rectFB.bottom > bottomBarHeight) {
                                bVarH = this.f17472a.h(this.f17482l.f16173a);
                                if (bVarH == null) {
                                    f13 = this.f17472a.f14692s;
                                } else {
                                    f13 = bVarH.f14670f;
                                }
                                if (f13 * f10 > f12) {
                                    break;
                                    break;
                                }
                                this.f17478h += f13;
                                gVar2 = this.f17482l;
                                i11 = gVar2.f16173a + 1;
                                gVar2.f16173a = i11;
                            }
                            u2.a aVar112 = u2.a.f16410b;
                            n2.d dVar19 = this.f17472a;
                            rectFB = aVar112.b(this, dVar19.d, dVar19.f14678e);
                            if (Math.abs(rectFB.left - this.f17473b.f17466b) < 1.0f) {
                                f14 = rectFB.right;
                                if (f14 != this.f17473b.f17466b) {
                                }
                                z12 = false;
                            } else {
                                f14 = rectFB.right;
                                if (f14 != this.f17473b.f17466b) {
                                }
                                z12 = false;
                            }
                            if (Math.abs(rectFB.top - this.f17474c.f17463b) < 1.0f) {
                                f15 = rectFB.bottom;
                                if (f15 == this.f17474c.f17463b) {
                                }
                            } else {
                                f15 = rectFB.bottom;
                                if (f15 == this.f17474c.f17463b) {
                                }
                            }
                            if (z12) {
                                return;
                            }
                        }
                    } else if (Math.abs(rectFB.bottom - this.f17474c.f17463b) < 1.0f) {
                        bVarH2 = this.f17472a.h(this.f17482l.f16173a);
                        if (bVarH2 == null) {
                            f16 = this.f17472a.f14692s;
                        } else {
                            f16 = bVarH2.f14670f;
                        }
                        if (f16 * f10 > f12) {
                            break;
                            break;
                        }
                        this.f17478h -= f16;
                        gVar2 = this.f17482l;
                        i11 = gVar2.f16173a - 1;
                        gVar2.f16173a = i11;
                        u2.a aVar113 = u2.a.f16410b;
                        n2.d dVar110 = this.f17472a;
                        rectFB = aVar113.b(this, dVar110.d, dVar110.f14678e);
                        if (Math.abs(rectFB.left - this.f17473b.f17466b) < 1.0f) {
                            f14 = rectFB.right;
                            if (f14 != this.f17473b.f17466b) {
                            }
                            z12 = false;
                        } else {
                            f14 = rectFB.right;
                            if (f14 != this.f17473b.f17466b) {
                            }
                            z12 = false;
                        }
                        if (Math.abs(rectFB.top - this.f17474c.f17463b) < 1.0f) {
                            f15 = rectFB.bottom;
                            if (f15 == this.f17474c.f17463b) {
                            }
                        } else {
                            f15 = rectFB.bottom;
                            if (f15 == this.f17474c.f17463b) {
                            }
                        }
                        if (z12) {
                            return;
                        }
                    } else {
                        if (rectFB.bottom > bottomBarHeight) {
                            bVarH = this.f17472a.h(this.f17482l.f16173a);
                            if (bVarH == null) {
                                f13 = this.f17472a.f14692s;
                            } else {
                                f13 = bVarH.f14670f;
                            }
                            if (f13 * f10 > f12) {
                                break;
                                break;
                            }
                            this.f17478h += f13;
                            gVar2 = this.f17482l;
                            i11 = gVar2.f16173a + 1;
                            gVar2.f16173a = i11;
                        }
                        u2.a aVar114 = u2.a.f16410b;
                        n2.d dVar111 = this.f17472a;
                        rectFB = aVar114.b(this, dVar111.d, dVar111.f14678e);
                        if (Math.abs(rectFB.left - this.f17473b.f17466b) < 1.0f) {
                            f14 = rectFB.right;
                            if (f14 != this.f17473b.f17466b) {
                            }
                            z12 = false;
                        } else {
                            f14 = rectFB.right;
                            if (f14 != this.f17473b.f17466b) {
                            }
                            z12 = false;
                        }
                        if (Math.abs(rectFB.top - this.f17474c.f17463b) < 1.0f) {
                            f15 = rectFB.bottom;
                            if (f15 == this.f17474c.f17463b) {
                            }
                        } else {
                            f15 = rectFB.bottom;
                            if (f15 == this.f17474c.f17463b) {
                            }
                        }
                        if (z12) {
                            return;
                        }
                    }
                }
            } else if (s10 != 1) {
                u2.a aVar20 = u2.a.f16410b;
                int i110 = dVar.d + 1;
                float fRound5 = Math.round(this.f17482l.f16178g);
                aVar20.getClass();
                fJ = u2.a.j(this, i110, fRound5);
                while (true) {
                    f17 = bottomBarHeight;
                    if (fJ <= f17) {
                        break;
                    }
                    break;
                    break;
                    this.f17478h += f18;
                    t2.g gVar5 = this.f17482l;
                    gVar5.f16173a++;
                    u2.a aVar115 = u2.a.f16410b;
                    int i111 = this.f17472a.d + 1;
                    float fRound6 = Math.round(gVar5.f16178g);
                    aVar115.getClass();
                    fJ = u2.a.j(this, i111, fRound6);
                }
            } else if (s10 != 2) {
                u2.a aVar116 = u2.a.f16410b;
                int i112 = dVar.f14678e + 1;
                float fRound7 = Math.round(this.f17482l.f16179h);
                aVar116.getClass();
                fH = u2.a.h(this, i112, fRound7);
                while (true) {
                    f19 = this.f17476f.right;
                    if (fH <= f19) {
                        break;
                    }
                    break;
                    break;
                    this.f17477g += fE3;
                    t2.g gVar6 = this.f17482l;
                    gVar6.f16174b++;
                    u2.a aVar117 = u2.a.f16410b;
                    int i113 = this.f17472a.f14678e + 1;
                    float fRound8 = Math.round(gVar6.f16179h);
                    aVar117.getClass();
                    fH = u2.a.h(this, i113, fRound8);
                }
            }
            n2.d dVar20 = this.f17472a;
            int i114 = (int) this.f17477g;
            int i115 = (int) this.f17478h;
            dVar20.f14681h = i114;
            dVar20.f14682i = i115;
        }
    }
}
