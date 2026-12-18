package j5;

import alldocumentreader.office.viewer.filereader.R;
import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j5.a f12810a = new j5.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal<WeakReference<t3.b<ViewGroup, ArrayList<h>>>> f12811b = new ThreadLocal<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList<ViewGroup> f12812c = new ArrayList<>();

    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h f12813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ViewGroup f12814b;

        /* JADX INFO: renamed from: j5.l$a$a, reason: collision with other inner class name */
        public class C0138a extends k {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ t3.b f12815a;

            public C0138a(t3.b bVar) {
                this.f12815a = bVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // j5.h.d
            public final void e(h hVar) {
                ((ArrayList) this.f12815a.getOrDefault(a.this.f12814b, null)).remove(hVar);
                hVar.v(this);
            }
        }

        public a(ViewGroup viewGroup, h hVar) {
            this.f12813a = hVar;
            this.f12814b = viewGroup;
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0210  */
        /* JADX WARN: Code duplicated, block: B:104:0x021e  */
        /* JADX WARN: Code duplicated, block: B:108:0x023c  */
        /* JADX WARN: Code duplicated, block: B:140:0x02ab  */
        /* JADX WARN: Code duplicated, block: B:145:0x01e9 A[EDGE_INSN: B:145:0x01e9->B:92:0x01e9 BREAK  A[LOOP:1: B:19:0x0087->B:91:0x01df], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:14:0x004e  */
        /* JADX WARN: Code duplicated, block: B:17:0x0058 A[LOOP:0: B:15:0x0052->B:17:0x0058, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:183:0x0208 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:186:0x0229 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:21:0x008c  */
        /* JADX WARN: Code duplicated, block: B:23:0x0090  */
        /* JADX WARN: Code duplicated, block: B:25:0x0093  */
        /* JADX WARN: Code duplicated, block: B:27:0x0096  */
        /* JADX WARN: Code duplicated, block: B:30:0x009c  */
        /* JADX WARN: Code duplicated, block: B:32:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:47:0x00f9  */
        /* JADX WARN: Code duplicated, block: B:49:0x0103  */
        /* JADX WARN: Code duplicated, block: B:51:0x0113  */
        /* JADX WARN: Code duplicated, block: B:64:0x0157  */
        /* JADX WARN: Code duplicated, block: B:66:0x0165  */
        /* JADX WARN: Code duplicated, block: B:79:0x01a9  */
        /* JADX WARN: Code duplicated, block: B:82:0x01b0  */
        /* JADX WARN: Code duplicated, block: B:95:0x01ef  */
        /* JADX WARN: Code duplicated, block: B:97:0x01fd  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ArrayList arrayList;
            h hVar;
            w5.g gVar;
            w5.g gVar2;
            t3.b bVar;
            t3.b bVar2;
            int i10;
            int[] iArr;
            h hVar2;
            int i11;
            int i12;
            t3.b<Animator, h.b> bVarO;
            int i13;
            Animator animatorH;
            h.b orDefault;
            View view;
            o oVar;
            o oVar2;
            int i14;
            h hVar3;
            int i15;
            View view2;
            o oVar3;
            t3.b bVar3;
            int i16;
            int i17;
            View view3;
            View view4;
            SparseArray sparseArray;
            int size;
            int i18;
            View view5;
            View view6;
            t3.e eVar;
            int iG;
            int i19;
            View view7;
            h hVar4;
            Iterator it;
            ViewGroup viewGroup = this.f12814b;
            viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
            viewGroup.removeOnAttachStateChangeListener(this);
            int i20 = 1;
            if (!l.f12812c.remove(viewGroup)) {
                return true;
            }
            t3.b<ViewGroup, ArrayList<h>> bVarB = l.b();
            Long l10 = null;
            ArrayList<h> orDefault2 = bVarB.getOrDefault(viewGroup, null);
            if (orDefault2 != null) {
                arrayList = orDefault2.size() > 0 ? new ArrayList(orDefault2) : null;
                hVar = this.f12813a;
                orDefault2.add(hVar);
                hVar.a(new C0138a(bVarB));
                hVar.h(viewGroup, false);
                if (arrayList != null) {
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((h) it.next()).x(viewGroup);
                    }
                }
                hVar.f12794k = new ArrayList<>();
                hVar.f12795l = new ArrayList<>();
                gVar = hVar.f12790g;
                gVar2 = hVar.f12791h;
                bVar = new t3.b((t3.b) gVar.f17521a);
                bVar2 = new t3.b((t3.b) gVar2.f17521a);
                i10 = 0;
                while (true) {
                    iArr = hVar.f12793j;
                    if (i10 < iArr.length) {
                        break;
                    }
                    i14 = iArr[i10];
                    if (i14 != i20) {
                        hVar3 = hVar;
                        i15 = bVar.f16212c;
                        while (true) {
                            i15--;
                            if (i15 >= 0) {
                                view2 = (View) bVar.h(i15);
                                if (view2 == null && hVar3.s(view2) && (oVar3 = (o) bVar2.remove(view2)) != null && hVar3.s(oVar3.f12825b)) {
                                    hVar3.f12794k.add((o) bVar.j(i15));
                                    hVar3.f12795l.add(oVar3);
                                }
                            }
                        }
                    } else if (i14 != 2) {
                        hVar3 = hVar;
                        bVar3 = (t3.b) gVar.d;
                        t3.b bVar4 = (t3.b) gVar2.d;
                        i16 = bVar3.f16212c;
                        for (i17 = 0; i17 < i16; i17++) {
                            view3 = (View) bVar3.l(i17);
                            if (view3 == null && hVar3.s(view3) && (view4 = (View) bVar4.getOrDefault(bVar3.h(i17), null)) != null && hVar3.s(view4)) {
                                o oVar4 = (o) bVar.getOrDefault(view3, null);
                                o oVar5 = (o) bVar2.getOrDefault(view4, null);
                                if (oVar4 != null && oVar5 != null) {
                                    hVar3.f12794k.add(oVar4);
                                    hVar3.f12795l.add(oVar5);
                                    bVar.remove(view3);
                                    bVar2.remove(view4);
                                }
                            }
                        }
                    } else if (i14 != 3) {
                        if (i14 == 4) {
                            eVar = (t3.e) gVar.f17523c;
                            t3.e eVar2 = (t3.e) gVar2.f17523c;
                            iG = eVar.g();
                            i19 = 0;
                            while (i19 < iG) {
                                view7 = (View) eVar.h(i19);
                                if (view7 == null && hVar.s(view7)) {
                                    if (eVar.f16191a) {
                                        eVar.d();
                                    }
                                    View view8 = (View) eVar2.e(eVar.f16192b[i19], l10);
                                    hVar4 = hVar;
                                    if (view8 != null && hVar4.s(view8)) {
                                        o oVar6 = (o) bVar.getOrDefault(view7, l10);
                                        o oVar7 = (o) bVar2.getOrDefault(view8, l10);
                                        if (oVar6 != null && oVar7 != null) {
                                            hVar4.f12794k.add(oVar6);
                                            hVar4.f12795l.add(oVar7);
                                            bVar.remove(view7);
                                            bVar2.remove(view8);
                                        }
                                    }
                                } else {
                                    hVar4 = hVar;
                                }
                                i19++;
                                hVar = hVar4;
                                l10 = null;
                            }
                        }
                        hVar3 = hVar;
                    } else {
                        hVar3 = hVar;
                        sparseArray = (SparseArray) gVar.f17522b;
                        SparseArray sparseArray2 = (SparseArray) gVar2.f17522b;
                        size = sparseArray.size();
                        for (i18 = 0; i18 < size; i18++) {
                            view5 = (View) sparseArray.valueAt(i18);
                            if (view5 == null && hVar3.s(view5) && (view6 = (View) sparseArray2.get(sparseArray.keyAt(i18))) != null && hVar3.s(view6)) {
                                o oVar8 = (o) bVar.getOrDefault(view5, null);
                                o oVar9 = (o) bVar2.getOrDefault(view6, null);
                                if (oVar8 != null && oVar9 != null) {
                                    hVar3.f12794k.add(oVar8);
                                    hVar3.f12795l.add(oVar9);
                                    bVar.remove(view5);
                                    bVar2.remove(view6);
                                }
                            }
                        }
                    }
                    i10++;
                    hVar = hVar3;
                    l10 = null;
                    i20 = 1;
                }
                hVar2 = hVar;
                for (i11 = 0; i11 < bVar.f16212c; i11++) {
                    oVar2 = (o) bVar.l(i11);
                    if (hVar2.s(oVar2.f12825b)) {
                        hVar2.f12794k.add(oVar2);
                        hVar2.f12795l.add(null);
                    }
                }
                for (i12 = 0; i12 < bVar2.f16212c; i12++) {
                    oVar = (o) bVar2.l(i12);
                    if (hVar2.s(oVar.f12825b)) {
                        hVar2.f12795l.add(oVar);
                        hVar2.f12794k.add(null);
                    }
                }
                bVarO = h.o();
                int i21 = bVarO.f16212c;
                s sVar = q.f12828a;
                WindowId windowId = viewGroup.getWindowId();
                for (i13 = i21 - 1; i13 >= 0; i13--) {
                    animatorH = bVarO.h(i13);
                    if (animatorH == null && (orDefault = bVarO.getOrDefault(animatorH, null)) != null && (view = orDefault.f12803a) != null) {
                        z zVar = orDefault.d;
                        if ((zVar instanceof y) && ((y) zVar).f12849a.equals(windowId)) {
                            o oVarQ = hVar2.q(view, true);
                            o oVarN = hVar2.n(view, true);
                            if (oVarQ == null && oVarN == null) {
                                oVarN = (o) ((t3.b) hVar2.f12791h.f17521a).getOrDefault(view, null);
                            }
                            if (!(oVarQ == null && oVarN == null) && orDefault.f12806e.r(orDefault.f12805c, oVarN)) {
                                if (animatorH.isRunning() || animatorH.isStarted()) {
                                    animatorH.cancel();
                                } else {
                                    bVarO.remove(animatorH);
                                }
                            }
                        }
                    }
                }
                hVar2.l(viewGroup, hVar2.f12790g, hVar2.f12791h, hVar2.f12794k, hVar2.f12795l);
                hVar2.y();
                return true;
            }
            orDefault2 = new ArrayList<>();
            bVarB.put(viewGroup, orDefault2);
            hVar = this.f12813a;
            orDefault2.add(hVar);
            hVar.a(new C0138a(bVarB));
            hVar.h(viewGroup, false);
            if (arrayList != null) {
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((h) it.next()).x(viewGroup);
                }
            }
            hVar.f12794k = new ArrayList<>();
            hVar.f12795l = new ArrayList<>();
            gVar = hVar.f12790g;
            gVar2 = hVar.f12791h;
            bVar = new t3.b((t3.b) gVar.f17521a);
            bVar2 = new t3.b((t3.b) gVar2.f17521a);
            i10 = 0;
            while (true) {
                iArr = hVar.f12793j;
                if (i10 < iArr.length) {
                    break;
                    break;
                }
                i14 = iArr[i10];
                if (i14 != i20) {
                    hVar3 = hVar;
                    i15 = bVar.f16212c;
                    while (true) {
                        i15--;
                        if (i15 >= 0) {
                            view2 = (View) bVar.h(i15);
                            if (view2 == null) {
                            }
                        }
                    }
                } else if (i14 != 2) {
                    hVar3 = hVar;
                    bVar3 = (t3.b) gVar.d;
                    t3.b bVar5 = (t3.b) gVar2.d;
                    i16 = bVar3.f16212c;
                    while (i17 < i16) {
                        view3 = (View) bVar3.l(i17);
                        if (view3 == null) {
                        }
                    }
                } else if (i14 != 3) {
                    if (i14 == 4) {
                        eVar = (t3.e) gVar.f17523c;
                        t3.e eVar3 = (t3.e) gVar2.f17523c;
                        iG = eVar.g();
                        i19 = 0;
                        while (i19 < iG) {
                            view7 = (View) eVar.h(i19);
                            if (view7 == null) {
                                hVar4 = hVar;
                            } else {
                                hVar4 = hVar;
                            }
                            i19++;
                            hVar = hVar4;
                            l10 = null;
                        }
                    }
                    hVar3 = hVar;
                } else {
                    hVar3 = hVar;
                    sparseArray = (SparseArray) gVar.f17522b;
                    SparseArray sparseArray3 = (SparseArray) gVar2.f17522b;
                    size = sparseArray.size();
                    while (i18 < size) {
                        view5 = (View) sparseArray.valueAt(i18);
                        if (view5 == null) {
                        }
                    }
                }
                i10++;
                hVar = hVar3;
                l10 = null;
                i20 = 1;
            }
            hVar2 = hVar;
            while (i11 < bVar.f16212c) {
                oVar2 = (o) bVar.l(i11);
                if (hVar2.s(oVar2.f12825b)) {
                    hVar2.f12794k.add(oVar2);
                    hVar2.f12795l.add(null);
                }
            }
            while (i12 < bVar2.f16212c) {
                oVar = (o) bVar2.l(i12);
                if (hVar2.s(oVar.f12825b)) {
                    hVar2.f12795l.add(oVar);
                    hVar2.f12794k.add(null);
                }
            }
            bVarO = h.o();
            int i22 = bVarO.f16212c;
            s sVar2 = q.f12828a;
            WindowId windowId2 = viewGroup.getWindowId();
            while (i13 >= 0) {
                animatorH = bVarO.h(i13);
                if (animatorH == null) {
                }
            }
            hVar2.l(viewGroup, hVar2.f12790g, hVar2.f12791h, hVar2.f12794k, hVar2.f12795l);
            hVar2.y();
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            ViewGroup viewGroup = this.f12814b;
            viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
            viewGroup.removeOnAttachStateChangeListener(this);
            l.f12812c.remove(viewGroup);
            ArrayList<h> orDefault = l.b().getOrDefault(viewGroup, null);
            if (orDefault != null && orDefault.size() > 0) {
                Iterator<h> it = orDefault.iterator();
                while (it.hasNext()) {
                    it.next().x(viewGroup);
                }
            }
            this.f12813a.i(true);
        }
    }

    public static void a(ViewGroup viewGroup, h hVar) {
        ArrayList<ViewGroup> arrayList = f12812c;
        if (arrayList.contains(viewGroup)) {
            return;
        }
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        if (n4.n.f.c(viewGroup)) {
            arrayList.add(viewGroup);
            if (hVar == null) {
                hVar = f12810a;
            }
            h hVarClone = hVar.clone();
            ArrayList<h> orDefault = b().getOrDefault(viewGroup, null);
            if (orDefault != null && orDefault.size() > 0) {
                Iterator<h> it = orDefault.iterator();
                while (it.hasNext()) {
                    it.next().u(viewGroup);
                }
            }
            if (hVarClone != null) {
                hVarClone.h(viewGroup, true);
            }
            if (((g) viewGroup.getTag(R.id.transition_current_scene)) != null) {
                throw null;
            }
            viewGroup.setTag(R.id.transition_current_scene, null);
            if (hVarClone != null) {
                a aVar = new a(viewGroup, hVarClone);
                viewGroup.addOnAttachStateChangeListener(aVar);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
            }
        }
    }

    public static t3.b<ViewGroup, ArrayList<h>> b() {
        t3.b<ViewGroup, ArrayList<h>> bVar;
        ThreadLocal<WeakReference<t3.b<ViewGroup, ArrayList<h>>>> threadLocal = f12811b;
        WeakReference<t3.b<ViewGroup, ArrayList<h>>> weakReference = threadLocal.get();
        if (weakReference != null && (bVar = weakReference.get()) != null) {
            return bVar;
        }
        t3.b<ViewGroup, ArrayList<h>> bVar2 = new t3.b<>();
        threadLocal.set(new WeakReference<>(bVar2));
        return bVar2;
    }
}
