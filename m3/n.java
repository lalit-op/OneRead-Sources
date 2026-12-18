package m3;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.DataFormatRecord;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.util.Hashtable;
import java.util.Iterator;
import w1.t;

/* JADX INFO: loaded from: classes.dex */
public final class n extends f {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public j2.f f14330v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public w1.p f14331w;
    public final Rect x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f14332y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Hashtable f14333z;

    public n() {
        this.x = new Rect();
    }

    public n(i2.g gVar, i2.g gVar2, w1.e eVar) {
        super(gVar, gVar2);
        this.x = new Rect();
        this.f14331w = (w1.p) eVar;
        this.f14333z = new Hashtable();
    }

    @Override // m3.f, j2.a, j2.e
    public final long C(int i10, int i11, boolean z10) {
        return this.f12667j;
    }

    @Override // m3.f
    public final int G(j2.c cVar, j2.f fVar, int i10, int i11) {
        int i12;
        Paint paint;
        int i13;
        short s10;
        this.f14330v = fVar;
        this.f14332y = cVar.f12686a == 1 || !((s10 = this.f14331w.f17448y) == 3 || s10 == 6);
        w1.p pVar = this.f14331w;
        pVar.getClass();
        if (pVar instanceof t) {
            this.f14332y = false;
        } else {
            long j10 = (this.f12667j + 1) & (-1152921504606846976L);
            if (j10 == 1152921504606846976L || j10 == 2305843009213693952L) {
                this.f14332y = true;
            }
        }
        Rectangle bounds = this.f14331w.getBounds();
        if (this.f14332y) {
            i12 = bounds.width;
            int i14 = bounds.height;
            this.d = i12;
            this.f12662e = i14;
        } else {
            w1.p pVar2 = this.f14331w;
            pVar2.getClass();
            if (pVar2 instanceof t) {
                t tVar = (t) this.f14331w;
                Paint paint2 = new Paint();
                this.f14301q = paint2;
                paint2.setAntiAlias(true);
                b1.c.b(this.f14301q);
                String str = tVar.D;
                if (str != null && str.length() > 0) {
                    int length = str.length();
                    int i15 = (fVar.f12687a - fVar.f12690e) - fVar.f12691f;
                    boolean z10 = tVar.E;
                    Rect rect = this.x;
                    if (z10) {
                        i13 = i15 / length;
                        this.f14301q.setTextSize(i13);
                        this.f14301q.getTextBounds(str, 0, length, rect);
                        if (rect.width() < i15) {
                            int i16 = i13;
                            while (rect.width() < i15) {
                                int i17 = i16 + 1;
                                this.f14301q.setTextSize(i17);
                                this.f14301q.getTextBounds(str, 0, length, rect);
                                int i18 = i16;
                                i16 = i17;
                                i13 = i18;
                            }
                        } else if (rect.width() > i15) {
                            int i19 = i13;
                            while (rect.width() > i15) {
                                int i20 = i19 - 1;
                                this.f14301q.setTextSize(i20);
                                this.f14301q.getTextBounds(str, 0, length, rect);
                                int i21 = i19;
                                i19 = i20;
                                i13 = i21;
                            }
                        }
                        tVar.F = i13;
                        paint = this.f14301q;
                    } else {
                        paint = this.f14301q;
                        i13 = tVar.F;
                    }
                    paint.setTextSize(i13);
                    this.f14301q.setColor(tVar.G);
                    this.f14301q.setAlpha(Math.round(tVar.K * 255.0f));
                    this.f14301q.getTextBounds(str, 0, length, rect);
                    this.f12660b = (fVar.f12687a - rect.width()) / 2;
                    this.f12661c = (fVar.f12688b - rect.height()) / 2;
                }
            } else {
                a0.a.I(this, this.f14331w, fVar);
            }
            i12 = 0;
        }
        this.f12668k = this.f12667j + 1;
        if (!(((i11 >>> 0) & 1) == 1) && i12 > i10) {
            return 1;
        }
        w1.p pVar3 = this.f14331w;
        O(pVar3, pVar3.B);
        return 0;
    }

    @Override // m3.f
    public final int H() {
        if (this.f14332y) {
            return (int) this.f14331w.getBounds().getHeight();
        }
        return 0;
    }

    @Override // m3.f
    public final float K() {
        if (this.f14332y) {
            return this.f14331w.getBounds().width;
        }
        return 0.0f;
    }

    public final synchronized void M(int i10, int i11, float f10, Canvas canvas) {
        int i12;
        s sVar;
        try {
            try {
                int i13 = ((int) (this.f12660b * f10)) + i10;
                int i14 = ((int) (this.f12661c * f10)) + i11;
                Rectangle bounds = this.f14331w.getBounds();
                w1.p pVar = this.f14331w;
                pVar.getClass();
                if (pVar instanceof t) {
                    String str = ((t) this.f14331w).D;
                    if (str != null && str.length() > 0) {
                        canvas.save();
                        float textSize = this.f14301q.getTextSize();
                        this.f14301q.setTextSize(((t) this.f14331w).F * f10);
                        float f11 = this.f14331w.f17403g;
                        j2.f fVar = this.f14330v;
                        int i15 = fVar.f12687a;
                        int i16 = fVar.f12690e;
                        int i17 = (i15 - i16) - fVar.f12691f;
                        int i18 = fVar.f12688b;
                        int i19 = fVar.f12689c;
                        canvas.translate((((i17 / 2.0f) + i16) * f10) + i10, (((((i18 - i19) - fVar.d) / 2.0f) + i19) * f10) + i11);
                        canvas.rotate(f11, 0.0f, 0.0f);
                        canvas.drawText(str, ((-this.x.width()) * f10) / 2.0f, 0.0f, this.f14301q);
                        this.f14301q.setTextSize(textSize);
                        canvas.restore();
                        return;
                    }
                } else {
                    this.x.set(i13, i14, (int) ((bounds.width * f10) + i13), (int) ((bounds.height * f10) + i14));
                    w1.p pVar2 = this.f14331w;
                    if (pVar2.B != null) {
                        c1.a aVar = c1.a.f4819c;
                        androidx.appcompat.widget.wps.system.g control = getControl();
                        int iJ = J();
                        w1.p pVar3 = this.f14331w;
                        Rect rect = this.x;
                        aVar.getClass();
                        c1.a.a(canvas, control, iJ, pVar3, rect, f10);
                        N(canvas, this.f14331w.B, this.x, f10);
                    } else if (pVar2.getType() == 2) {
                        c1.a aVar2 = c1.a.f4819c;
                        androidx.appcompat.widget.wps.system.g control2 = getControl();
                        int iJ2 = J();
                        w1.p pVar4 = this.f14331w;
                        Rect rect2 = this.x;
                        aVar2.getClass();
                        c1.a.a(canvas, control2, iJ2, pVar4, rect2, f10);
                    } else if (this.f14331w.getType() == 5) {
                        c3.a aVar3 = ((w1.q) this.f14331w).C;
                        aVar3.l(f10);
                        androidx.appcompat.widget.wps.system.g control3 = getControl();
                        Rect rect3 = this.x;
                        aVar3.a(canvas, control3, rect3.left, rect3.top, rect3.width(), this.x.height(), b1.c.f4683c.a());
                    }
                }
                if (this.f14333z.size() > 0 && (i12 = this.f14331w.f17449z) >= 0 && (sVar = (s) this.f14333z.get(Integer.valueOf(i12))) != null) {
                    canvas.save();
                    canvas.rotate(this.f14331w.f17403g, this.x.exactCenterX(), this.x.exactCenterY());
                    sVar.s(i13, i14, f10, canvas);
                    canvas.restore();
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void N(Canvas canvas, w1.f fVar, Rect rect, float f10) {
        w1.g[] gVarArrO;
        int i10;
        int i11;
        Rect rect2;
        Rect rect3;
        s sVar;
        if (fVar == null || (gVarArrO = fVar.o()) == null) {
            return;
        }
        Rect rect4 = new Rect();
        int length = gVarArrO.length;
        int i12 = 0;
        while (i12 < length) {
            w1.g gVar = gVarArrO[i12];
            if (gVar.getType() == 7) {
                N(canvas, (w1.f) gVar, rect, f10);
            } else {
                if (gVar.getType() == 0) {
                    rect4.setEmpty();
                    Rectangle bounds = gVar.getBounds();
                    int i13 = rect.left + ((int) (bounds.x * f10));
                    rect4.left = i13;
                    int i14 = rect.top + ((int) (bounds.f2535y * f10));
                    rect4.top = i14;
                    rect4.right = (int) ((bounds.width * f10) + i13);
                    rect4.bottom = (int) ((bounds.height * f10) + i14);
                    if (gVar instanceof w1.s) {
                        gVar = ((w1.s) gVar).C;
                    }
                    if (gVar != null) {
                        w1.i iVar = (w1.i) gVar;
                        b1.a.d(canvas, getControl(), J(), iVar, rect, f10);
                        i10 = i12;
                        i11 = length;
                        rect2 = rect4;
                        u1.c.f16393c.e(canvas, getControl(), J(), iVar.n(getControl()), rect4.left, rect4.top, f10, gVar.getBounds().width * f10, gVar.getBounds().height * f10, iVar.f17420l);
                    }
                } else {
                    i10 = i12;
                    i11 = length;
                    rect2 = rect4;
                    if (gVar.getType() == 2) {
                        rect2.setEmpty();
                        Rectangle bounds2 = gVar.getBounds();
                        int i15 = rect.left + ((int) (bounds2.x * f10));
                        rect3 = rect2;
                        rect3.left = i15;
                        int i16 = rect.top + ((int) (bounds2.f2535y * f10));
                        rect3.top = i16;
                        rect3.right = (int) ((bounds2.width * f10) + i15);
                        rect3.bottom = (int) ((bounds2.height * f10) + i16);
                        c1.a.f4819c.getClass();
                        c1.a.a(canvas, getControl(), J(), (w1.e) gVar, rect3, f10);
                        int i17 = ((w1.p) gVar).f17449z;
                        if (i17 >= 0 && (sVar = (s) this.f14333z.get(Integer.valueOf(i17))) != null) {
                            sVar.s(rect3.left, rect3.top, f10, canvas);
                        }
                    }
                    i12 = i10 + 1;
                    rect4 = rect3;
                    length = i11;
                }
                rect3 = rect2;
                i12 = i10 + 1;
                rect4 = rect3;
                length = i11;
            }
            i10 = i12;
            i11 = length;
            rect2 = rect4;
            rect3 = rect2;
            i12 = i10 + 1;
            rect4 = rect3;
            length = i11;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void O(w1.p pVar, w1.r rVar) {
        i2.g gVarD;
        j2.a aVarY;
        int i10;
        s sVar;
        boolean z10;
        l lVar;
        Object obj;
        if (rVar != null) {
            w1.g[] gVarArrO = rVar.o();
            if (gVarArrO != null) {
                for (w1.g gVar : gVarArrO) {
                    if (gVar.getType() == 7) {
                        O(null, (w1.r) gVar);
                    } else if (gVar instanceof w1.p) {
                        w1.p pVar2 = (w1.p) gVar;
                        O(pVar2, pVar2.B);
                    }
                }
                return;
            }
            return;
        }
        if (pVar.f17449z >= 0) {
            g2.d dVarK = k();
            i2.f document = getDocument();
            int i11 = pVar.f17449z;
            s sVar2 = new s(dVarK, document, i11);
            sVar2.f14355p = pVar.A;
            l3.e eVar = (l3.e) sVar2.f14356q;
            eVar.getClass();
            try {
                i2.d dVar = eVar.f13713b[5];
                gVarD = dVar != null ? dVar.d(i11) : null;
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            i2.a aVar = (i2.a) gVarD;
            a.m.I(sVar2.f14357r, aVar.f12266c);
            i2.b bVar = (i2.b) ((i2.a) sVar2.f14356q.j()).f12266c;
            int iB = bVar.b((short) 8192, true);
            if (iB == Integer.MIN_VALUE) {
                iB = 1000;
            }
            int iB2 = bVar.b((short) 8194, true);
            if (iB2 == Integer.MIN_VALUE) {
                iB2 = 1800;
            }
            int i12 = iB - iB2;
            int iB3 = bVar.b((short) 8195, true);
            int i13 = (int) ((i12 - (iB3 != Integer.MIN_VALUE ? iB3 : 1800)) * x1.a.f18672h);
            o oVar = s.f14354w;
            oVar.a();
            j2.f fVar = sVar2.f14357r;
            int i14 = fVar.f12690e;
            int i15 = fVar.f12689c;
            sVar2.f12663f = i15;
            sVar2.f12665h = i14;
            int iMax = Math.max(5, ((sVar2.f14355p ? fVar.f12687a : i13) - i14) - fVar.f12691f);
            boolean z11 = !sVar2.f14355p || sVar2.f14357r.f12693h == 1;
            int i16 = (((z11 ? 1 : -2) >>> 3) | 1) << 3;
            int i17 = z11 ? i16 | 1 : (~i16) & 1;
            long j10 = aVar.f12265b;
            long j11 = aVar.f12264a;
            if (sVar2.f14356q.f(j10) == 0) {
                sVar = sVar2;
            } else {
                i2.g gVarI = sVar2.f14356q.i(j11);
                if (a.m.Z(((i2.a) gVarI).f12266c, (short) 4107)) {
                    gVarI = ((l3.e) sVar2.f14356q).n(j11);
                    aVarY = a.m.y(sVar2.getControl(), gVarI, null, 9);
                } else {
                    aVarY = a.m.y(sVar2.getControl(), gVarI, null, 5);
                }
                l lVar2 = (l) aVarY;
                sVar2.D(lVar2);
                lVar2.f12667j = j11;
                s sVar3 = sVar2;
                lVar2.f12668k = ((i2.a) gVarI).f12265b;
                int i18 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                l lVar3 = lVar2;
                long j12 = j11;
                int iQ = 0;
                int i19 = 0;
                int i20 = i15;
                while (true) {
                    if (i18 <= 0 || j12 >= j10 || iQ == 1) {
                        i10 = i13;
                        sVar = sVar3;
                        z10 = true;
                        break;
                    }
                    lVar3.f12660b = i14;
                    lVar3.f12661c = i20;
                    if (lVar3.getType() == 9) {
                        s sVar4 = sVar3;
                        i10 = i13;
                        z10 = true;
                        lVar = lVar3;
                        iQ = s.f14354w.f(sVar3.getControl(), sVar4.f14356q, sVar4, sVar4.t, sVar4.f14357r, sVar4.f14358s, (p) lVar3, j12, iMax, i18, i17, false);
                        sVar = sVar4;
                    } else {
                        i10 = i13;
                        lVar = lVar3;
                        s sVar5 = sVar3;
                        z10 = true;
                        oVar.a();
                        sVar = sVar5;
                        a.m.J(sVar5.getControl(), sVar.f14358s, ((i2.a) gVarI).f12266c);
                        iQ = rb.a.Q(sVar.getControl(), sVar.f14356q, sVar.t, sVar.f14357r, sVar.f14358s, lVar, j12, iMax, i18, i17);
                    }
                    l lVar4 = lVar;
                    int iA = lVar4.a(z10 ? (byte) 1 : (byte) 0);
                    i20 += iA;
                    long j13 = lVar4.f12668k;
                    i18 -= iA;
                    i19 += iA;
                    sVar.f14360v = Math.max(sVar.f14360v, lVar4.a((byte) 0));
                    if (i18 <= 0 || j13 >= j10) {
                        obj = null;
                    } else {
                        gVarI = sVar.f14356q.i(j13);
                        if (gVarI == null) {
                            break;
                        }
                        if (((i2.b) ((i2.a) gVarI).f12266c).b((short) 4107, z10) != Integer.MIN_VALUE) {
                            gVarI = ((l3.e) sVar.f14356q).n(j13);
                            obj = null;
                            lVar4 = (l) a.m.y(sVar.getControl(), gVarI, null, 9);
                        } else {
                            obj = null;
                            lVar4 = (l) a.m.y(sVar.getControl(), gVarI, null, 5);
                        }
                        lVar4.f12667j = j13;
                        sVar.D(lVar4);
                    }
                    i13 = i10;
                    sVar3 = sVar;
                    j12 = j13;
                    j10 = j10;
                    i14 = i14;
                    lVar3 = lVar4;
                }
                if (!sVar.f14355p) {
                    int i21 = sVar.f14360v;
                    for (j2.e eVarL = sVar.f12670m; eVarL != null; eVarL = eVarL.l()) {
                        j2.g gVar2 = sVar.f14358s;
                        int iB4 = ((i2.b) ((i2.a) eVarL.getElement()).f12266c).b(DataFormatRecord.sid, z10);
                        if (iB4 == Integer.MIN_VALUE) {
                            iB4 = 0;
                        }
                        gVar2.f12704h = (byte) iB4;
                        for (j2.e eVarX = eVarL.x(); eVarX != null; eVarX = eVarX.l()) {
                            if (eVarX.getType() == 6) {
                                ((g) eVarX).G(sVar.f14357r, sVar.f14358s, ((l) eVarL).f14329p, i21, 0, false);
                            }
                        }
                    }
                }
                int i22 = sVar.f14360v;
                j2.f fVar2 = sVar.f14357r;
                int i23 = (fVar2.f12688b - fVar2.f12689c) - fVar2.d;
                byte b10 = fVar2.f12692g;
                int i24 = b10 != z10 ? b10 != 2 ? 0 : i23 - i19 : (i23 - i19) / 2;
                if (i24 >= 0) {
                    sVar.f12661c = i24;
                    sVar.f12663f = i24;
                    if (fVar2.f12693h == z10) {
                        int i25 = (((fVar2.f12687a - fVar2.f12690e) - fVar2.f12691f) - i22) / 2;
                        for (j2.e eVarL2 = sVar.f12670m; eVarL2 != null; eVarL2 = eVarL2.l()) {
                            j2.g gVar3 = sVar.f14358s;
                            int iB5 = ((i2.b) ((i2.a) eVarL2.getElement()).f12266c).b(DataFormatRecord.sid, z10);
                            if (iB5 == Integer.MIN_VALUE) {
                                iB5 = 0;
                            }
                            gVar3.f12704h = (byte) iB5;
                            for (j2.e eVarX2 = eVarL2.x(); eVarX2 != null && eVarX2.getType() == 6; eVarX2 = eVarX2.l()) {
                                ((g) eVarX2).G(sVar.f14357r, sVar.f14358s, ((l) eVarL2).f14329p, i22, 0, false);
                                eVarX2.y(eVarX2.getX() + i25);
                            }
                        }
                    }
                }
                if (!sVar.f14355p) {
                    sVar.f14357r.f12687a = i10;
                }
            }
            sVar.f12669l = this;
            this.f14333z.put(Integer.valueOf(pVar.f17449z), sVar);
            if (pVar.A) {
                return;
            }
            Rectangle bounds = pVar.getBounds();
            int i26 = sVar.f14360v;
            j2.f fVar3 = sVar.f14357r;
            bounds.width = i26 + fVar3.f12690e + fVar3.f12691f;
        }
    }

    @Override // m3.f, j2.a, j2.e
    public final void dispose() {
        super.dispose();
        Hashtable hashtable = this.f14333z;
        if (hashtable != null) {
            Iterator it = hashtable.keySet().iterator();
            while (it.hasNext()) {
                s sVar = (s) this.f14333z.get((Integer) it.next());
                if (sVar != null) {
                    sVar.dispose();
                }
            }
            this.f14333z.clear();
            this.f14333z = null;
        }
        this.f14331w = null;
    }

    @Override // m3.f, j2.e
    public final short getType() {
        return (short) 13;
    }

    @Override // m3.f, j2.a, j2.e
    public final synchronized void s(int i10, int i11, float f10, Canvas canvas) {
        int i12;
        s sVar;
        if (this.f14332y) {
            int i13 = ((int) (this.f12660b * f10)) + i10;
            int i14 = ((int) (this.f12661c * f10)) + i11;
            Rectangle bounds = this.f14331w.getBounds();
            this.x.set(i13, i14, (int) ((bounds.width * f10) + i13), (int) ((bounds.height * f10) + i14));
            w1.p pVar = this.f14331w;
            w1.r rVar = pVar.B;
            if (rVar != null) {
                N(canvas, rVar, this.x, f10);
            } else if (pVar.getType() == 2) {
                c1.a aVar = c1.a.f4819c;
                androidx.appcompat.widget.wps.system.g control = getControl();
                int iJ = J();
                w1.p pVar2 = this.f14331w;
                Rect rect = this.x;
                aVar.getClass();
                c1.a.a(canvas, control, iJ, pVar2, rect, f10);
            } else if (this.f14331w.getType() == 5) {
                c3.a aVar2 = ((w1.q) this.f14331w).C;
                aVar2.l(f10);
                androidx.appcompat.widget.wps.system.g control2 = getControl();
                Rect rect2 = this.x;
                aVar2.a(canvas, control2, rect2.left, rect2.top, rect2.width(), this.x.height(), b1.c.f4683c.a());
            }
            if (this.f14333z.size() > 0 && (i12 = this.f14331w.f17449z) >= 0 && (sVar = (s) this.f14333z.get(Integer.valueOf(i12))) != null) {
                canvas.save();
                canvas.rotate(this.f14331w.f17403g, this.x.exactCenterX(), this.x.exactCenterY());
                sVar.s(i13, i14, f10, canvas);
                canvas.restore();
            }
        }
    }

    @Override // m3.f, j2.a, j2.e
    public final Rectangle z(long j10, Rectangle rectangle, boolean z10) {
        rectangle.x += this.f12660b;
        rectangle.f2535y += this.f12661c;
        return rectangle;
    }
}
