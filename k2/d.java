package k2;

import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Scroller;
import androidx.appcompat.widget.wps.ss.control.Spreadsheet;
import androidx.appcompat.widget.wps.system.g;
import androidx.appcompat.widget.wps.system.l;
import java.util.ArrayList;
import java.util.Timer;
import x2.c.a;

/* JADX INFO: loaded from: classes.dex */
public final class d extends x2.b implements l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f13209p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13210q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f13211r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Spreadsheet f13212s;
    public t2.d t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public t2.d f13213u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f13214v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f13215w;
    public x2.c x;

    public d(Spreadsheet spreadsheet, g gVar) {
        super(spreadsheet.getContext(), gVar);
        this.f13212s = spreadsheet;
        this.x = new x2.c(this);
        x1.b.f18682h = Boolean.FALSE;
    }

    @Override // androidx.appcompat.widget.wps.system.l
    public final void a() {
        x2.c cVar = this.x;
        if (cVar.f18697a) {
            cVar.f18698b.cancel();
            cVar.f18698b.purge();
            cVar.f18697a = false;
        }
        this.f18692k.h(536870922, null);
    }

    @Override // x2.b
    public final void c() {
        boolean z10;
        super.c();
        if (this.f18695n.computeScrollOffset()) {
            this.f18683a = true;
            int currX = this.f18695n.getCurrX();
            int currY = this.f18695n.getCurrY();
            if (currX == this.f13210q && this.f13211r == currY) {
                this.f18695n.abortAnimation();
                Spreadsheet spreadsheet = this.f13212s;
                spreadsheet.f2738c = true;
                spreadsheet.postInvalidate();
                return;
            }
            w2.g sheetView = this.f13212s.getSheetView();
            int i10 = this.f13210q;
            if (currX == i10 || this.f13211r != 0) {
                z10 = false;
            } else if (Math.abs(currX - i10) > 2) {
                z10 = true;
            } else {
                this.f13210q = currX;
                z10 = false;
            }
            int i11 = this.f13211r;
            if (currY != i11 && this.f13210q == 0) {
                if (Math.abs(i11 - currY) > 2) {
                    z10 = true;
                } else {
                    this.f13211r = currY;
                }
            }
            if (z10) {
                this.f13215w = true;
                sheetView.f17473b.a(sheetView.f17475e);
                sheetView.l(Math.round(currX - this.f13210q), Math.round(currY - this.f13211r));
            }
            Spreadsheet spreadsheet2 = this.f13212s;
            spreadsheet2.f2738c = true;
            spreadsheet2.postInvalidate();
            this.f13210q = currX;
            this.f13211r = currY;
        }
    }

    @Override // x2.b
    public final void d(int i10, int i11) {
        Scroller scroller;
        int i12;
        int i13;
        int iRound;
        int i14;
        int iRound2;
        int i15;
        float f10 = this.f13212s.getSheetView().f17475e;
        int iRound3 = Math.round(this.f13212s.getSheetView().f17477g * f10);
        int iRound4 = Math.round(this.f13212s.getSheetView().f17478h * f10);
        this.f13211r = 0;
        this.f13210q = 0;
        if (Math.abs(i11) > Math.abs(i10)) {
            this.f13211r = iRound4;
            scroller = this.f18695n;
            i15 = 0;
            i13 = 0;
            iRound = 0;
            i14 = 0;
            w2.g sheetView = this.f13212s.getSheetView();
            iRound2 = Math.round(sheetView.f17472a.f14680g * sheetView.f17475e);
            i12 = i11;
        } else {
            this.f13210q = iRound3;
            scroller = this.f18695n;
            i12 = 0;
            i13 = 0;
            w2.g sheetView2 = this.f13212s.getSheetView();
            iRound = Math.round(sheetView2.f17472a.f14679f * sheetView2.f17475e);
            i14 = 0;
            iRound2 = 0;
            i15 = i10;
        }
        scroller.fling(iRound3, iRound4, i15, i12, i13, iRound, i14, iRound2);
        Spreadsheet spreadsheet = this.f13212s;
        spreadsheet.f2738c = true;
        spreadsheet.postInvalidate();
    }

    public final void g() {
        this.f18692k = null;
        this.f18693l = null;
        this.f18694m = null;
        this.f18696o = null;
        Scroller scroller = this.f18695n;
        if (scroller != null && !scroller.isFinished()) {
            this.f18695n.abortAnimation();
        }
        this.f18695n = null;
        this.f13212s = null;
        if (this.t != null) {
            this.t = null;
        }
        if (this.f13213u != null) {
            this.f13213u = null;
        }
        x2.c cVar = this.x;
        if (cVar != null) {
            if (cVar.f18697a) {
                cVar.f18698b.cancel();
                cVar.f18698b.purge();
                cVar.f18697a = false;
            }
            cVar.f18698b = null;
            cVar.f18699c = null;
            this.x = null;
        }
    }

    @Override // x2.b, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        return false;
    }

    @Override // x2.b, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        super.onLongPress(motionEvent);
        this.f13209p = true;
        float x = motionEvent.getX();
        float y7 = motionEvent.getY();
        this.f13211r = Math.round(y7);
        this.f13210q = Math.round(x);
        w2.g sheetView = this.f13212s.getSheetView();
        float f10 = sheetView.f17473b.f17466b;
        if (f10 > x && sheetView.f17474c.f17463b < y7) {
            float y10 = motionEvent.getY();
            w2.g sheetView2 = this.f13212s.getSheetView();
            float f11 = sheetView2.f17474c.f17463b;
            int i10 = sheetView2.f17482l.f16173a;
            int iRound = Math.round(f11);
            Rect rect = new Rect();
            rect.bottom = iRound;
            rect.top = iRound;
            int i11 = sheetView2.f17472a.f14675a.f14706l ? 65536 : 1048576;
            while (f11 <= y10 && i10 <= i11) {
                n2.b bVarH = sheetView2.f17472a.h(i10);
                if (bVarH == null || !bVarH.d()) {
                    float fRound = Math.round((bVarH == null ? sheetView2.f17472a.f14692s : bVarH.f14670f) * sheetView2.f17475e);
                    t2.g gVar = sheetView2.f17482l;
                    if (i10 == gVar.f16173a && !gVar.f16176e) {
                        fRound = Math.round(gVar.f16178g * ((double) sheetView2.f17475e));
                    }
                    rect.top = rect.bottom;
                    rect.bottom = Math.round(f11);
                    int iRound2 = Math.round(f11);
                    f11 += fRound;
                    i10++;
                    iRound = iRound2;
                } else {
                    i10++;
                }
            }
            if (this.t == null) {
                this.t = new t2.d();
            }
            t2.d dVar = this.t;
            dVar.f16162a = (short) 1;
            if (y10 > (iRound + f11) / 2.0f) {
                dVar.f16163b = i10 - 1;
                rect.top = rect.bottom;
                rect.bottom = Math.round(f11);
            } else {
                int i12 = i10 - 2;
                dVar.f16163b = i12 >= 0 ? i12 : 0;
            }
            this.t.d = rect;
        } else if (f10 < x && sheetView.f17474c.f17463b > y7) {
            float x6 = motionEvent.getX();
            w2.g sheetView3 = this.f13212s.getSheetView();
            float f12 = sheetView3.f17473b.f17466b;
            int i13 = sheetView3.f17482l.f16174b;
            int iRound3 = Math.round(f12);
            Rect rect2 = new Rect();
            int iRound4 = Math.round(f12);
            rect2.right = iRound4;
            rect2.left = iRound4;
            int i14 = sheetView3.f17472a.f14675a.f14706l ? 256 : 16384;
            while (f12 <= x6 && i13 <= i14) {
                if (sheetView3.f17472a.l(i13)) {
                    i13++;
                } else {
                    float fRound2 = Math.round(sheetView3.f17472a.e(i13) * sheetView3.f17475e);
                    t2.g gVar2 = sheetView3.f17482l;
                    if (i13 == gVar2.f16174b && !gVar2.f16177f) {
                        fRound2 = Math.round(gVar2.f16179h * ((double) sheetView3.f17475e));
                    }
                    rect2.left = rect2.right;
                    rect2.right = Math.round(f12);
                    int iRound5 = Math.round(f12);
                    f12 += fRound2;
                    i13++;
                    iRound3 = iRound5;
                }
            }
            if (this.t == null) {
                this.t = new t2.d();
            }
            t2.d dVar2 = this.t;
            dVar2.f16162a = (short) 2;
            if (x6 > (iRound3 + f12) / 2.0f) {
                dVar2.f16164c = i13 - 1;
                rect2.left = rect2.right;
                rect2.right = Math.round(f12);
            } else {
                int i15 = i13 - 2;
                dVar2.f16164c = i15 >= 0 ? i15 : 0;
            }
            this.t.d = rect2;
        }
        t2.d dVar3 = this.t;
        if (dVar3 != null) {
            this.f13213u = new t2.d(dVar3.f16162a, new Rect(dVar3.d), dVar3.f16163b, dVar3.f16164c);
            this.f13212s.getSheetView().f17486p = this.f13213u;
            this.f13212s.getSheetView().f17485o = true;
            Spreadsheet spreadsheet = this.f13212s;
            spreadsheet.f2738c = true;
            spreadsheet.postInvalidate();
        }
    }

    @Override // x2.b, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        boolean z10;
        super.onScroll(motionEvent, motionEvent2, f10, f11);
        w2.g sheetView = this.f13212s.getSheetView();
        if (Math.abs(f10) > 2.0f) {
            z10 = true;
        } else {
            z10 = false;
            f10 = 0.0f;
        }
        if (Math.abs(f11) > 2.0f) {
            z10 = true;
        } else {
            f11 = 0.0f;
        }
        if (z10) {
            this.f18684b = true;
            this.f13215w = true;
            sheetView.f17473b.a(sheetView.f17475e);
            sheetView.l(Math.round(f10), Math.round(f11));
            Spreadsheet spreadsheet = this.f13212s;
            spreadsheet.f2738c = true;
            spreadsheet.postInvalidate();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0284  */
    /* JADX WARN: Code duplicated, block: B:122:0x028d  */
    /* JADX WARN: Code duplicated, block: B:125:0x0293  */
    /* JADX WARN: Code duplicated, block: B:127:0x0299  */
    /* JADX WARN: Code duplicated, block: B:129:0x029f  */
    /* JADX WARN: Code duplicated, block: B:188:0x0412  */
    /* JADX WARN: Code duplicated, block: B:215:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:217:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:267:0x0216 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x0210 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x02c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x02be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:85:0x01db  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:91:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f1  */
    @Override // x2.b, android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Spreadsheet spreadsheet;
        float x;
        float f10;
        boolean z10;
        boolean z11;
        n2.b bVarH;
        int i10;
        n2.b bVarH2;
        int i11;
        n2.a aVarE;
        ArrayList arrayList;
        q2.a aVar;
        int i12;
        n2.b bVarH3;
        t2.d dVar;
        short s10;
        int i13;
        int iMax;
        n2.a aVarE2;
        q2.a aVar2;
        Log.d("onTouch", "SSEventManage");
        if (this.f13212s == null) {
            return false;
        }
        super.onTouch(view, motionEvent);
        int action = motionEvent.getAction();
        if (motionEvent.getPointerCount() == 2) {
            this.f13215w = true;
            this.f13214v = false;
            if (this.f13213u != null) {
                this.f13212s.getSheetView().f17485o = false;
                this.t = null;
                this.f13213u = null;
            }
            return true;
        }
        if (action != 0) {
            if (action == 1) {
                if (this.f13214v) {
                    this.f13214v = false;
                    if (this.f13215w) {
                        this.f13215w = false;
                        if (this.t != null) {
                            n2.d dVar2 = this.f13212s.getSheetView().f17472a;
                            t2.d dVar3 = this.t;
                            short s11 = dVar3.f16162a;
                            if (s11 != 1) {
                                if (s11 != 2) {
                                    z10 = false;
                                } else {
                                    t2.d dVar4 = this.f13213u;
                                    Rect rect = dVar4.d;
                                    int i14 = rect.right - rect.left;
                                    Rect rect2 = dVar3.d;
                                    float f11 = i14 - (rect2.right - rect2.left);
                                    short s12 = dVar4.f16162a;
                                    int i15 = (s12 == 2 || s12 == 3) ? dVar4.f16164c : -1;
                                    while (dVar2.l(i15)) {
                                        i15--;
                                    }
                                    int iRound = Math.round((f11 / this.f13212s.getSheetView().f17475e) + dVar2.e(i15));
                                    if (dVar2.f14690q != null) {
                                        int i16 = 0;
                                        while (true) {
                                            if (i16 < dVar2.f14690q.size()) {
                                                int i17 = i16 + 1;
                                                q2.a aVar3 = (q2.a) dVar2.f14690q.get(i16);
                                                int i18 = aVar3.f15382a;
                                                if (i18 != i15 || aVar3.f15383b != i15) {
                                                    if (i18 == i15) {
                                                        aVar2 = new q2.a(i15 + 1, aVar3.f15383b, aVar3.f15384c, aVar3.f15385e, aVar3.d);
                                                        aVar3.f15384c = iRound;
                                                        aVar3.f15383b = i15;
                                                    } else {
                                                        int i19 = aVar3.f15383b;
                                                        if (i19 == i15) {
                                                            aVar2 = new q2.a(i18, i15 - 1, aVar3.f15384c, aVar3.f15385e, aVar3.d);
                                                            aVar3.f15384c = iRound;
                                                            aVar3.f15382a = i15;
                                                        } else if (i18 >= i15 || i19 <= i15) {
                                                            i16 = i17;
                                                        } else {
                                                            float f12 = aVar3.f15384c;
                                                            int i20 = aVar3.f15385e;
                                                            boolean z12 = aVar3.d;
                                                            q2.a aVar4 = new q2.a(i18, i15 - 1, f12, i20, z12);
                                                            q2.a aVar5 = new q2.a(i15 + 1, i19, f12, i20, z12);
                                                            aVar3.f15382a = i15;
                                                            aVar3.f15383b = i15;
                                                            aVar3.f15384c = iRound;
                                                            dVar2.f14690q.add(aVar4);
                                                            aVar2 = aVar5;
                                                        }
                                                    }
                                                    dVar2.f14690q.add(aVar2);
                                                    break;
                                                }
                                                aVar3.f15384c = iRound;
                                                break;
                                            }
                                            arrayList = dVar2.f14690q;
                                            aVar = new q2.a(i15, i15, iRound, 0, false);
                                        }
                                        i12 = dVar2.f14676b;
                                        while (i12 <= dVar2.f14677c) {
                                            int i21 = i12 + 1;
                                            bVarH3 = dVar2.h(i12);
                                            if (bVarH3 == null) {
                                                int i22 = bVarH3.f14667b;
                                                dVar = this.t;
                                                s10 = dVar.f16162a;
                                                if (s10 != 2 || s10 == 3) {
                                                    i13 = dVar.f16164c;
                                                } else {
                                                    i13 = -1;
                                                }
                                                for (iMax = Math.max(i22, i13); iMax <= bVarH3.f14668c; iMax++) {
                                                    aVarE2 = bVarH3.e(iMax, true);
                                                    if (aVarE2 == null) {
                                                        if (aVarE2.g() >= 0) {
                                                            l2.a aVarG = dVar2.g(aVarE2.g());
                                                            aVarE2 = dVar2.h(aVarG.f13709a).e(aVarG.f13710b, true);
                                                        }
                                                        aVarE2.f14665g.f15381b.remove((short) 4);
                                                    }
                                                }
                                                bVarH3.f(false);
                                            }
                                            i12 = i21;
                                        }
                                    } else {
                                        arrayList = new ArrayList();
                                        dVar2.f14690q = arrayList;
                                        aVar = new q2.a(i15, i15, iRound, 0, false);
                                    }
                                    arrayList.add(aVar);
                                    i12 = dVar2.f14676b;
                                    while (i12 <= dVar2.f14677c) {
                                        int i23 = i12 + 1;
                                        bVarH3 = dVar2.h(i12);
                                        if (bVarH3 == null) {
                                            int i24 = bVarH3.f14667b;
                                            dVar = this.t;
                                            s10 = dVar.f16162a;
                                            if (s10 != 2) {
                                                i13 = dVar.f16164c;
                                            } else {
                                                i13 = dVar.f16164c;
                                            }
                                            while (iMax <= bVarH3.f14668c) {
                                                aVarE2 = bVarH3.e(iMax, true);
                                                if (aVarE2 == null) {
                                                    if (aVarE2.g() >= 0) {
                                                        l2.a aVarG2 = dVar2.g(aVarE2.g());
                                                        aVarE2 = dVar2.h(aVarG2.f13709a).e(aVarG2.f13710b, true);
                                                    }
                                                    aVarE2.f14665g.f15381b.remove((short) 4);
                                                }
                                            }
                                            bVarH3.f(false);
                                        }
                                        i12 = i23;
                                    }
                                }
                                w2.g sheetView = this.f13212s.getSheetView();
                                sheetView.f17482l.a(sheetView.f17472a, Math.round(sheetView.f17477g), Math.round(sheetView.f17478h));
                                this.f13212s.getSheetView().f17485o = false;
                                this.t = null;
                                this.f13213u = null;
                            } else {
                                t2.d dVar5 = this.f13213u;
                                short s13 = dVar5.f16162a;
                                int i25 = (s13 == 1 || s13 == 3) ? dVar5.f16163b : -1;
                                if (dVar2.h(i25) == null) {
                                    bVarH = new n2.b(0);
                                } else {
                                    while (dVar2.h(i25) != null && dVar2.h(i25).d()) {
                                        i25--;
                                    }
                                    bVarH = dVar2.h(i25);
                                    if (bVarH == null) {
                                        bVarH = new n2.b(0);
                                    }
                                    Rect rect3 = this.f13213u.d;
                                    float f13 = rect3.bottom - rect3.top;
                                    Rect rect4 = this.t.d;
                                    bVarH.f14670f = Math.round(((f13 - (rect4.bottom - rect4.top)) / this.f13212s.getSheetView().f17475e) + bVarH.f14670f);
                                    i10 = bVarH.d;
                                    while (i10 <= dVar2.f14677c) {
                                        int i26 = i10 + 1;
                                        bVarH2 = dVar2.h(i10);
                                        if (bVarH2 == null) {
                                            for (i11 = bVarH2.f14667b; i11 <= bVarH2.f14668c; i11++) {
                                                aVarE = bVarH2.e(i11, true);
                                                if (aVarE == null) {
                                                    if (aVarE.g() >= 0) {
                                                        l2.a aVarG3 = dVar2.g(aVarE.g());
                                                        aVarE = dVar2.h(aVarG3.f13709a).e(aVarG3.f13710b, true);
                                                    }
                                                    aVarE.f14665g.f15381b.remove((short) 4);
                                                }
                                            }
                                            bVarH2.f(false);
                                        }
                                        i10 = i26;
                                    }
                                }
                                bVarH.d = i25;
                                bVarH.f14666a = dVar2;
                                dVar2.a(bVarH);
                                Rect rect5 = this.f13213u.d;
                                float f14 = rect5.bottom - rect5.top;
                                Rect rect6 = this.t.d;
                                bVarH.f14670f = Math.round(((f14 - (rect6.bottom - rect6.top)) / this.f13212s.getSheetView().f17475e) + bVarH.f14670f);
                                i10 = bVarH.d;
                                while (i10 <= dVar2.f14677c) {
                                    int i27 = i10 + 1;
                                    bVarH2 = dVar2.h(i10);
                                    if (bVarH2 == null) {
                                        while (i11 <= bVarH2.f14668c) {
                                            aVarE = bVarH2.e(i11, true);
                                            if (aVarE == null) {
                                                if (aVarE.g() >= 0) {
                                                    l2.a aVarG4 = dVar2.g(aVarE.g());
                                                    aVarE = dVar2.h(aVarG4.f13709a).e(aVarG4.f13710b, true);
                                                }
                                                aVarE.f14665g.f15381b.remove((short) 4);
                                            }
                                        }
                                        bVarH2.f(false);
                                    }
                                    i10 = i27;
                                }
                            }
                            z10 = true;
                            w2.g sheetView2 = this.f13212s.getSheetView();
                            sheetView2.f17482l.a(sheetView2.f17472a, Math.round(sheetView2.f17477g), Math.round(sheetView2.f17478h));
                            this.f13212s.getSheetView().f17485o = false;
                            this.t = null;
                            this.f13213u = null;
                        } else {
                            z10 = false;
                        }
                    } else if (this.f13209p) {
                        x = motionEvent.getX();
                        float y7 = motionEvent.getY();
                        x1.b.f18682h = Boolean.TRUE;
                        w2.g sheetView3 = this.f13212s.getSheetView();
                        f10 = sheetView3.f17473b.f17466b;
                        if (f10 > x) {
                            if (f10 < x) {
                            }
                            z10 = false;
                        } else {
                            if (f10 < x) {
                            }
                            z10 = false;
                        }
                        this.f13212s.getControl().h(536870919, null);
                    } else {
                        float x6 = motionEvent.getX();
                        float y10 = motionEvent.getY();
                        x1.b.f18682h = Boolean.FALSE;
                        if (this.f13212s.getSheetView().f17474c.f17463b > y10 || this.f13212s.getSheetView().f17473b.f17466b > x6) {
                            z11 = false;
                        } else {
                            w2.g sheetView4 = this.f13212s.getSheetView();
                            float f15 = sheetView4.f17473b.f17466b;
                            float f16 = sheetView4.f17474c.f17463b;
                            t2.g gVar = sheetView4.f17482l;
                            int i28 = gVar.f16173a;
                            int i29 = gVar.f16174b;
                            int i30 = sheetView4.f17472a.f14675a.f14706l ? 65536 : 1048576;
                            while (f16 <= y10 && i28 <= i30) {
                                n2.b bVarH4 = sheetView4.f17472a.h(i28);
                                if (bVarH4 == null || !bVarH4.d()) {
                                    float fRound = Math.round((bVarH4 == null ? sheetView4.f17472a.f14692s : bVarH4.f14670f) * sheetView4.f17475e);
                                    t2.g gVar2 = sheetView4.f17482l;
                                    if (i28 == gVar2.f16173a && !gVar2.f16176e) {
                                        fRound = Math.round(gVar2.f16178g * ((double) sheetView4.f17475e));
                                    }
                                    f16 += fRound;
                                } else {
                                    y10 = y10;
                                }
                                i28++;
                                y10 = y10;
                            }
                            int i31 = sheetView4.f17472a.f14675a.f14706l ? 256 : 16384;
                            while (f15 <= x6 && i29 <= i31) {
                                if (!sheetView4.f17472a.l(i29)) {
                                    float fRound2 = Math.round(sheetView4.f17472a.e(i29) * sheetView4.f17475e);
                                    t2.g gVar3 = sheetView4.f17482l;
                                    if (i29 == gVar3.f16174b && !gVar3.f16177f) {
                                        fRound2 = Math.round(gVar3.f16179h * ((double) sheetView4.f17475e));
                                    }
                                    f15 += fRound2;
                                }
                                i29++;
                            }
                            this.f13212s.getSheetView().f17472a.f14684k = (short) 0;
                            this.f13212s.getSheetView().m(i28 - 1, i29 - 1);
                            this.f13212s.getControl().h(536870920, null);
                            this.f13212s.getControl().h(536870919, null);
                            Spreadsheet spreadsheet2 = this.f13212s;
                            spreadsheet2.f2738c = true;
                            spreadsheet2.postInvalidate();
                            z11 = true;
                        }
                        if (z11) {
                            z10 = true;
                        } else {
                            x = motionEvent.getX();
                            float y11 = motionEvent.getY();
                            x1.b.f18682h = Boolean.TRUE;
                            w2.g sheetView5 = this.f13212s.getSheetView();
                            f10 = sheetView5.f17473b.f17466b;
                            if (f10 > x || sheetView5.f17474c.f17463b >= y11) {
                                if (f10 < x || sheetView5.f17474c.f17463b <= y11) {
                                    z10 = false;
                                } else {
                                    n2.d dVar6 = sheetView5.f17472a;
                                    dVar6.f14684k = (short) 2;
                                    float x10 = motionEvent.getX();
                                    w2.g sheetView6 = this.f13212s.getSheetView();
                                    float f17 = sheetView6.f17473b.f17466b;
                                    int i32 = sheetView6.f17482l.f16174b;
                                    int i33 = sheetView6.f17472a.f14675a.f14706l ? 256 : 16384;
                                    while (f17 <= x10 && i32 <= i33) {
                                        if (!sheetView6.f17472a.l(i32)) {
                                            float fRound3 = Math.round(sheetView6.f17472a.e(i32) * sheetView6.f17475e);
                                            t2.g gVar4 = sheetView6.f17482l;
                                            if (i32 == gVar4.f16174b && !gVar4.f16177f) {
                                                fRound3 = Math.round(gVar4.f16179h * ((double) sheetView6.f17475e));
                                            }
                                            f17 += fRound3;
                                        }
                                        i32++;
                                    }
                                    dVar6.f14678e = i32 - 1;
                                    dVar6.c();
                                }
                                this.f13212s.getControl().h(536870919, null);
                            } else {
                                n2.d dVar7 = sheetView5.f17472a;
                                dVar7.f14684k = (short) 1;
                                float y12 = motionEvent.getY();
                                w2.g sheetView7 = this.f13212s.getSheetView();
                                float f18 = sheetView7.f17474c.f17463b;
                                int i34 = sheetView7.f17482l.f16173a;
                                int i35 = sheetView7.f17472a.f14675a.f14706l ? 65536 : 1048576;
                                while (f18 <= y12 && i34 <= i35) {
                                    n2.b bVarH5 = sheetView7.f17472a.h(i34);
                                    if (bVarH5 == null || !bVarH5.d()) {
                                        float fRound4 = Math.round((bVarH5 == null ? sheetView7.f17472a.f14692s : bVarH5.f14670f) * sheetView7.f17475e);
                                        t2.g gVar5 = sheetView7.f17482l;
                                        if (i34 == gVar5.f16173a && !gVar5.f16176e) {
                                            fRound4 = Math.round(gVar5.f16178g * ((double) sheetView7.f17475e));
                                        }
                                        f18 += fRound4;
                                    }
                                    i34++;
                                }
                                dVar7.d = i34 - 1;
                                dVar7.c();
                            }
                            z10 = true;
                            this.f13212s.getControl().h(536870919, null);
                        }
                    }
                    this.f13209p = false;
                    if (z10) {
                        x2.c cVar = this.x;
                        boolean z13 = cVar.f18697a;
                        if (z13) {
                            if (z13) {
                                cVar.f18698b.cancel();
                                cVar.f18698b.purge();
                                cVar.f18697a = false;
                            }
                            if (!cVar.f18697a) {
                                Timer timer = new Timer();
                                cVar.f18698b = timer;
                                timer.schedule(cVar.new a(), 1000);
                                cVar.f18697a = true;
                            }
                        } else if (!z13) {
                            Timer timer2 = new Timer();
                            cVar.f18698b = timer2;
                            timer2.schedule(cVar.new a(), 1000);
                            cVar.f18697a = true;
                        }
                    }
                }
                this.f13215w = false;
                this.f13214v = false;
                spreadsheet = this.f13212s;
            } else if (action == 2) {
                if (this.f13213u != null) {
                    this.f13215w = true;
                    float x11 = motionEvent.getX();
                    float y13 = motionEvent.getY();
                    t2.d dVar8 = this.f13213u;
                    short s14 = dVar8.f16162a;
                    if (s14 == 1) {
                        Rect rect7 = dVar8.d;
                        int iRound2 = Math.round((y13 - this.f13211r) + this.t.d.bottom);
                        rect7.bottom = iRound2;
                        int i36 = rect7.top + 10;
                        if (iRound2 <= i36) {
                            rect7.bottom = i36;
                        }
                    } else if (s14 == 2) {
                        Rect rect8 = dVar8.d;
                        int iRound3 = Math.round((x11 - this.f13210q) + this.t.d.right);
                        rect8.right = iRound3;
                        int i37 = rect8.left + 10;
                        if (iRound3 <= i37) {
                            rect8.right = i37;
                        }
                    }
                    this.f13212s.getSheetView().f17486p = this.f13213u;
                }
                spreadsheet = this.f13212s;
                spreadsheet.f2738c = true;
            }
            spreadsheet.postInvalidate();
        } else {
            this.f13214v = true;
        }
        return false;
    }
}
