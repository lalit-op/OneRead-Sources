package androidx.fragment.app;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f3821a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x f3822b = new x();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b0 f3823c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Fragment f3824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f3825b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.fragment.app.a f3826c;
        public Fragment d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f3827e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public androidx.fragment.app.a f3828f;
    }

    static {
        b0 b0Var;
        try {
            b0Var = (b0) j5.f.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            b0Var = null;
        }
        f3823c = b0Var;
    }

    public static void a(ArrayList<View> arrayList, t3.b<String, View> bVar, Collection<String> collection) {
        int i10 = bVar.f16212c;
        while (true) {
            i10--;
            if (i10 < 0) {
                return;
            }
            View viewL = bVar.l(i10);
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            if (collection.contains(n4.n.h.k(viewL))) {
                arrayList.add(viewL);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0074  */
    /* JADX WARN: Code duplicated, block: B:60:0x0076  */
    /* JADX WARN: Code duplicated, block: B:62:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x007d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0080  */
    /* JADX WARN: Code duplicated, block: B:68:0x0088  */
    /* JADX WARN: Code duplicated, block: B:69:0x008a  */
    public static void b(androidx.fragment.app.a aVar, q.a aVar2, SparseArray<a> sparseArray, boolean z10, boolean z11) {
        int i10;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        View view;
        boolean z16;
        Fragment fragment = aVar2.f3791b;
        if (fragment == null || (i10 = fragment.f3651v) == 0) {
            return;
        }
        int i11 = z10 ? f3821a[aVar2.f3790a] : aVar2.f3790a;
        boolean z17 = false;
        if (i11 == 1) {
            if (z11) {
                z12 = fragment.I;
            } else if (!fragment.f3640j || fragment.x) {
                z12 = false;
            } else {
                z12 = true;
            }
            z13 = true;
            z17 = z12;
            z14 = false;
            z15 = false;
        } else if (i11 == 3) {
            boolean z18 = fragment.f3640j;
            if (z11 ? !z18 || fragment.x : z18 || (view = fragment.D) == null || view.getVisibility() != 0 || fragment.K < 0.0f) {
                z16 = false;
            } else {
                z16 = true;
            }
            z15 = z16;
            z14 = true;
            z13 = false;
        } else if (i11 != 4) {
            if (i11 != 5) {
                if (i11 != 6) {
                    if (i11 != 7) {
                        z12 = false;
                        z13 = false;
                    } else {
                        if (z11) {
                            z12 = fragment.I;
                        } else {
                            if (fragment.f3640j) {
                            }
                            z12 = false;
                        }
                        z13 = true;
                    }
                }
                boolean z19 = fragment.f3640j;
                if (z11) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                z15 = z16;
                z14 = true;
                z13 = false;
            } else {
                if (!z11) {
                    z12 = fragment.x;
                } else if (fragment.J && !fragment.x && fragment.f3640j) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = true;
            }
            z17 = z12;
            z14 = false;
            z15 = false;
        } else {
            if (!z11 ? !(!fragment.f3640j || fragment.x) : fragment.J && fragment.f3640j && fragment.x) {
                z16 = false;
            } else {
                z16 = true;
            }
            z15 = z16;
            z14 = true;
            z13 = false;
        }
        a aVar3 = sparseArray.get(i10);
        if (z17) {
            if (aVar3 == null) {
                a aVar4 = new a();
                sparseArray.put(i10, aVar4);
                aVar3 = aVar4;
            }
            aVar3.f3824a = fragment;
            aVar3.f3825b = z10;
            aVar3.f3826c = aVar;
        }
        a aVar5 = aVar3;
        if (!z11 && z13) {
            if (aVar5 != null && aVar5.d == fragment) {
                aVar5.d = null;
            }
            if (fragment.f3632a < 1) {
                j jVar = aVar.f3669q;
                if (jVar.f3719o >= 1 && !aVar.f3789p) {
                    jVar.T(fragment);
                    jVar.X(fragment, 1, 0, 0, false);
                }
            }
        }
        if (z15 && (aVar5 == null || aVar5.d == null)) {
            if (aVar5 == null) {
                a aVar6 = new a();
                sparseArray.put(i10, aVar6);
                aVar5 = aVar6;
            }
            aVar5.d = fragment;
            aVar5.f3827e = z10;
            aVar5.f3828f = aVar;
        }
        if (z11 || !z14 || aVar5 == null || aVar5.f3824a != fragment) {
            return;
        }
        aVar5.f3824a = null;
    }

    public static t3.b<String, View> c(b0 b0Var, t3.b<String, String> bVar, Object obj, a aVar) {
        View view = aVar.f3824a.D;
        if (bVar.isEmpty() || obj == null || view == null) {
            bVar.clear();
            return null;
        }
        t3.b<String, View> bVar2 = new t3.b<>();
        b0Var.getClass();
        b0.h(view, bVar2);
        androidx.fragment.app.a aVar2 = aVar.f3826c;
        ArrayList<String> arrayList = aVar.f3825b ? aVar2.f3787n : aVar2.f3788o;
        if (arrayList != null) {
            t3.g.k(arrayList, bVar2);
            t3.g.k(bVar.values(), bVar2);
        }
        int i10 = bVar.f16212c;
        while (true) {
            i10--;
            if (i10 < 0) {
                return bVar2;
            }
            if (!bVar2.containsKey(bVar.l(i10))) {
                bVar.j(i10);
            }
        }
    }

    public static t3.b d(t3.b bVar, Object obj, a aVar) {
        if (bVar.isEmpty() || obj == null) {
            bVar.clear();
            return null;
        }
        Fragment fragment = aVar.d;
        t3.b bVar2 = new t3.b();
        b0.h(fragment.o0(), bVar2);
        androidx.fragment.app.a aVar2 = aVar.f3828f;
        t3.g.k(aVar.f3827e ? aVar2.f3788o : aVar2.f3787n, bVar2);
        t3.g.k(bVar2.keySet(), bVar);
        return bVar2;
    }

    public static b0 e(Fragment fragment, Fragment fragment2) {
        boolean z10;
        Object obj;
        Object obj2;
        Object obj3;
        ArrayList arrayList = new ArrayList();
        if (fragment != null) {
            Fragment.a aVar = fragment.H;
            if (aVar == null || (obj2 = aVar.f3661g) == Fragment.Y) {
                obj2 = null;
            }
            if (obj2 != null) {
                arrayList.add(obj2);
            }
            Fragment.a aVar2 = fragment.H;
            if (aVar2 == null || (obj3 = aVar2.f3663i) == Fragment.Y) {
                obj3 = null;
            }
            if (obj3 != null) {
                arrayList.add(obj3);
            }
        }
        if (fragment2 != null) {
            Fragment.a aVar3 = fragment2.H;
            if (aVar3 == null || (obj = aVar3.f3662h) == Fragment.Y) {
                obj = null;
            }
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        boolean z11 = true;
        x xVar = f3822b;
        if (xVar != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    z10 = true;
                    break;
                }
                if (!xVar.e(arrayList.get(i10))) {
                    z10 = false;
                    break;
                }
                i10++;
            }
            if (z10) {
                return xVar;
            }
        }
        b0 b0Var = f3823c;
        if (b0Var != null) {
            int size2 = arrayList.size();
            for (int i11 = 0; i11 < size2; i11++) {
                if (!b0Var.e(arrayList.get(i11))) {
                    z11 = false;
                    break;
                }
            }
            if (z11) {
                return b0Var;
            }
        }
        if (xVar == null && b0Var == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    public static ArrayList<View> f(b0 b0Var, Object obj, Fragment fragment, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View view2 = fragment.D;
        if (view2 != null) {
            b0Var.getClass();
            b0.f(arrayList2, view2);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        b0Var.b(obj, arrayList2);
        return arrayList2;
    }

    public static View g(t3.b<String, View> bVar, a aVar, Object obj, boolean z10) {
        ArrayList<String> arrayList;
        androidx.fragment.app.a aVar2 = aVar.f3826c;
        if (obj == null || bVar == null || (arrayList = aVar2.f3787n) == null || arrayList.isEmpty()) {
            return null;
        }
        return bVar.getOrDefault((z10 ? aVar2.f3787n : aVar2.f3788o).get(0), null);
    }

    public static void h(b0 b0Var, Object obj, Object obj2, t3.b<String, View> bVar, boolean z10, androidx.fragment.app.a aVar) {
        ArrayList<String> arrayList = aVar.f3787n;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        View orDefault = bVar.getOrDefault((z10 ? aVar.f3788o : aVar.f3787n).get(0), null);
        b0Var.p(orDefault, obj);
        if (obj2 != null) {
            b0Var.p(orDefault, obj2);
        }
    }

    public static void i(ArrayList<View> arrayList, int i10) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).setVisibility(i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0232  */
    /* JADX WARN: Code duplicated, block: B:124:0x0248  */
    /* JADX WARN: Code duplicated, block: B:125:0x024a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:133:0x026f  */
    /* JADX WARN: Code duplicated, block: B:136:0x027c A[LOOP:6: B:135:0x027a->B:136:0x027c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:139:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:141:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:142:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:144:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:147:0x02ec A[LOOP:8: B:143:0x02d6->B:147:0x02ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:210:0x0424  */
    /* JADX WARN: Code duplicated, block: B:245:0x02e2 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static void j(j jVar, ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i10, int i11, boolean z10) {
        SparseArray sparseArray;
        int i12;
        Fragment fragment;
        Fragment fragment2;
        b0 b0VarE;
        Object obj;
        Object objG;
        Fragment.a aVar;
        Object obj2;
        Object objG2;
        Fragment.a aVar2;
        ArrayList<View> arrayList3;
        ArrayList<View> arrayList4;
        Object obj3;
        Object obj4;
        Object obj5;
        Object objT;
        Fragment.a aVar3;
        Fragment fragment3;
        ArrayList<View> arrayList5;
        boolean z11;
        Fragment fragment4;
        Rect rect;
        Fragment fragment5;
        Fragment fragment6;
        b0 b0VarE2;
        Object obj6;
        Object objG3;
        Fragment.a aVar4;
        Object obj7;
        Object objG4;
        Fragment.a aVar5;
        Fragment fragment7;
        Object obj8;
        ArrayList<View> arrayListF;
        ArrayList<View> arrayListF2;
        Object objK;
        ArrayList arrayList6;
        int size;
        int i13;
        int size2;
        ArrayList arrayList7;
        int i14;
        View view;
        String strK;
        t3.b bVar;
        String str;
        int i15;
        Object obj9;
        Object objT2;
        Fragment.a aVar6;
        View view2;
        Rect rect2;
        j jVar2 = jVar;
        ArrayList<androidx.fragment.app.a> arrayList8 = arrayList;
        ArrayList<Boolean> arrayList9 = arrayList2;
        int i16 = i11;
        boolean z12 = z10;
        if (jVar2.f3719o < 1) {
            return;
        }
        SparseArray sparseArray2 = new SparseArray();
        for (int i17 = i10; i17 < i16; i17++) {
            androidx.fragment.app.a aVar7 = arrayList8.get(i17);
            if (!arrayList9.get(i17).booleanValue()) {
                int size3 = aVar7.f3775a.size();
                for (int i18 = 0; i18 < size3; i18++) {
                    b(aVar7, aVar7.f3775a.get(i18), sparseArray2, false, z12);
                }
            } else if (aVar7.f3669q.f3721q.D()) {
                ArrayList<q.a> arrayList10 = aVar7.f3775a;
                for (int size4 = arrayList10.size() - 1; size4 >= 0; size4--) {
                    b(aVar7, arrayList10.get(size4), sparseArray2, true, z12);
                }
            }
        }
        if (sparseArray2.size() != 0) {
            View view3 = new View(jVar2.f3720p.f3704b);
            int size5 = sparseArray2.size();
            int i19 = 0;
            while (i19 < size5) {
                int iKeyAt = sparseArray2.keyAt(i19);
                t3.b bVar2 = new t3.b();
                int i20 = i16 - 1;
                while (i20 >= i10) {
                    androidx.fragment.app.a aVar8 = arrayList8.get(i20);
                    if (aVar8.k(iKeyAt)) {
                        boolean zBooleanValue = arrayList9.get(i20).booleanValue();
                        ArrayList<String> arrayList11 = aVar8.f3787n;
                        if (arrayList11 != null) {
                            int size6 = arrayList11.size();
                            ArrayList<String> arrayList12 = aVar8.f3787n;
                            ArrayList<String> arrayList13 = aVar8.f3788o;
                            if (!zBooleanValue) {
                                arrayList13 = arrayList12;
                                arrayList12 = arrayList13;
                            }
                            int i21 = 0;
                            while (i21 < size6) {
                                String str2 = arrayList13.get(i21);
                                String str3 = arrayList12.get(i21);
                                int i22 = size6;
                                String str4 = (String) bVar2.remove(str3);
                                if (str4 != null) {
                                    bVar2.put(str2, str4);
                                } else {
                                    bVar2.put(str2, str3);
                                }
                                i21++;
                                size6 = i22;
                            }
                        }
                    }
                    i20--;
                    arrayList8 = arrayList;
                    arrayList9 = arrayList2;
                }
                a aVar9 = (a) sparseArray2.valueAt(i19);
                if (z12) {
                    ViewGroup viewGroup = jVar2.f3721q.D() ? (ViewGroup) jVar2.f3721q.A(iKeyAt) : null;
                    if (viewGroup == null || (b0VarE2 = e((fragment6 = aVar9.d), (fragment5 = aVar9.f3824a))) == null) {
                        sparseArray = sparseArray2;
                        i12 = i19;
                        size5 = size5;
                    } else {
                        boolean z13 = aVar9.f3825b;
                        boolean z14 = aVar9.f3827e;
                        ArrayList<View> arrayList14 = new ArrayList<>();
                        ArrayList<View> arrayList15 = new ArrayList<>();
                        if (fragment5 == null) {
                            sparseArray = sparseArray2;
                            objG3 = null;
                        } else {
                            if (!z13 || (aVar4 = fragment5.H) == null) {
                                sparseArray = sparseArray2;
                            } else {
                                obj6 = aVar4.f3662h;
                                sparseArray = sparseArray2;
                                if (obj6 == Fragment.Y) {
                                }
                                objG3 = b0VarE2.g(obj6);
                            }
                            obj6 = null;
                            objG3 = b0VarE2.g(obj6);
                        }
                        if (fragment6 == null) {
                            objG4 = null;
                        } else {
                            if (!z14 || (aVar5 = fragment6.H) == null || (obj7 = aVar5.f3661g) == Fragment.Y) {
                                obj7 = null;
                            }
                            objG4 = b0VarE2.g(obj7);
                        }
                        Fragment fragment8 = aVar9.f3824a;
                        Fragment fragment9 = aVar9.d;
                        i12 = i19;
                        if (fragment8 != null) {
                            fragment8.o0().setVisibility(0);
                        }
                        if (fragment8 == null || fragment9 == null) {
                            fragment7 = fragment5;
                        } else {
                            boolean z15 = aVar9.f3825b;
                            if (bVar2.isEmpty()) {
                                objT2 = null;
                            } else {
                                if (!z15 || (aVar6 = fragment9.H) == null || (obj9 = aVar6.f3663i) == Fragment.Y) {
                                    obj9 = null;
                                }
                                objT2 = b0VarE2.t(b0VarE2.g(obj9));
                            }
                            t3.b bVarD = d(bVar2, objT2, aVar9);
                            fragment7 = fragment5;
                            t3.b<String, View> bVarC = c(b0VarE2, bVar2, objT2, aVar9);
                            if (bVar2.isEmpty()) {
                                if (bVarD != null) {
                                    bVarD.clear();
                                }
                                if (bVarC != null) {
                                    bVarC.clear();
                                }
                                obj8 = null;
                            } else {
                                a(arrayList15, bVarD, bVar2.keySet());
                                a(arrayList14, bVarC, bVar2.values());
                                obj8 = objT2;
                            }
                            if (objG3 != null || objG4 != null || obj8 != null) {
                                if (obj8 != null) {
                                    arrayList14.add(view3);
                                    b0VarE2.r(obj8, view3, arrayList15);
                                    h(b0VarE2, obj8, objG4, bVarD, aVar9.f3827e, aVar9.f3828f);
                                    Rect rect3 = new Rect();
                                    View viewG = g(bVarC, aVar9, objG3, z15);
                                    if (viewG != null) {
                                        b0VarE2.q(objG3, rect3);
                                    }
                                    view2 = viewG;
                                    rect2 = rect3;
                                } else {
                                    view2 = null;
                                    rect2 = null;
                                }
                                n4.k.a(viewGroup, new t(fragment8, fragment9, z15, bVarC, view2, b0VarE2, rect2));
                            }
                            if (objG3 == null || obj8 != null || objG4 != null) {
                                arrayListF = f(b0VarE2, objG4, fragment6, arrayList15, view3);
                                arrayListF2 = f(b0VarE2, objG3, fragment7, arrayList14, view3);
                                i(arrayListF2, 4);
                                objK = b0VarE2.k(objG4, objG3, obj8);
                                if (objK != null) {
                                    if (fragment6 == null && objG4 != null && fragment6.f3640j && fragment6.x && fragment6.J) {
                                        fragment6.v().f3664j = true;
                                        b0VarE2.n(objG4, fragment6.D, arrayListF);
                                        n4.k.a(fragment6.C, new r(arrayListF));
                                    }
                                    arrayList6 = new ArrayList();
                                    size = arrayList14.size();
                                    for (i13 = 0; i13 < size; i13++) {
                                        View view4 = arrayList14.get(i13);
                                        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
                                        arrayList6.add(n4.n.h.k(view4));
                                        n4.n.h.v(view4, null);
                                    }
                                    b0VarE2.o(objK, objG3, arrayListF2, objG4, arrayListF, obj8, arrayList14);
                                    b0VarE2.c(viewGroup, objK);
                                    size2 = arrayList14.size();
                                    arrayList7 = new ArrayList();
                                    i14 = 0;
                                    while (i14 < size2) {
                                        view = arrayList15.get(i14);
                                        WeakHashMap<View, n4.s> weakHashMap2 = n4.n.f14736a;
                                        strK = n4.n.h.k(view);
                                        arrayList7.add(strK);
                                        if (strK == null) {
                                            bVar = bVar2;
                                        } else {
                                            n4.n.h.v(view, null);
                                            bVar = bVar2;
                                            str = (String) bVar.getOrDefault(strK, null);
                                            for (i15 = 0; i15 < size2; i15++) {
                                                if (str.equals(arrayList6.get(i15))) {
                                                    n4.n.h.v(arrayList14.get(i15), strK);
                                                    break;
                                                }
                                            }
                                        }
                                        i14++;
                                        bVar2 = bVar;
                                    }
                                    n4.k.a(viewGroup, new y(size2, arrayList14, arrayList6, arrayList15, arrayList7));
                                    i(arrayListF2, 0);
                                    b0VarE2.s(obj8, arrayList15, arrayList14);
                                }
                            }
                        }
                        bVar2 = bVar2;
                        obj8 = null;
                        if (objG3 == null) {
                            arrayListF = f(b0VarE2, objG4, fragment6, arrayList15, view3);
                            arrayListF2 = f(b0VarE2, objG3, fragment7, arrayList14, view3);
                            i(arrayListF2, 4);
                            objK = b0VarE2.k(objG4, objG3, obj8);
                            if (objK != null) {
                                if (fragment6 == null) {
                                }
                                arrayList6 = new ArrayList();
                                size = arrayList14.size();
                                while (i13 < size) {
                                    View view5 = arrayList14.get(i13);
                                    WeakHashMap<View, n4.s> weakHashMap3 = n4.n.f14736a;
                                    arrayList6.add(n4.n.h.k(view5));
                                    n4.n.h.v(view5, null);
                                }
                                b0VarE2.o(objK, objG3, arrayListF2, objG4, arrayListF, obj8, arrayList14);
                                b0VarE2.c(viewGroup, objK);
                                size2 = arrayList14.size();
                                arrayList7 = new ArrayList();
                                i14 = 0;
                                while (i14 < size2) {
                                    view = arrayList15.get(i14);
                                    WeakHashMap<View, n4.s> weakHashMap4 = n4.n.f14736a;
                                    strK = n4.n.h.k(view);
                                    arrayList7.add(strK);
                                    if (strK == null) {
                                        bVar = bVar2;
                                    } else {
                                        n4.n.h.v(view, null);
                                        bVar = bVar2;
                                        str = (String) bVar.getOrDefault(strK, null);
                                        while (i15 < size2) {
                                            if (str.equals(arrayList6.get(i15))) {
                                                n4.n.h.v(arrayList14.get(i15), strK);
                                                break;
                                                break;
                                            }
                                        }
                                    }
                                    i14++;
                                    bVar2 = bVar;
                                }
                                n4.k.a(viewGroup, new y(size2, arrayList14, arrayList6, arrayList15, arrayList7));
                                i(arrayListF2, 0);
                                b0VarE2.s(obj8, arrayList15, arrayList14);
                            }
                        } else {
                            arrayListF = f(b0VarE2, objG4, fragment6, arrayList15, view3);
                            arrayListF2 = f(b0VarE2, objG3, fragment7, arrayList14, view3);
                            i(arrayListF2, 4);
                            objK = b0VarE2.k(objG4, objG3, obj8);
                            if (objK != null) {
                                if (fragment6 == null) {
                                }
                                arrayList6 = new ArrayList();
                                size = arrayList14.size();
                                while (i13 < size) {
                                    View view6 = arrayList14.get(i13);
                                    WeakHashMap<View, n4.s> weakHashMap5 = n4.n.f14736a;
                                    arrayList6.add(n4.n.h.k(view6));
                                    n4.n.h.v(view6, null);
                                }
                                b0VarE2.o(objK, objG3, arrayListF2, objG4, arrayListF, obj8, arrayList14);
                                b0VarE2.c(viewGroup, objK);
                                size2 = arrayList14.size();
                                arrayList7 = new ArrayList();
                                i14 = 0;
                                while (i14 < size2) {
                                    view = arrayList15.get(i14);
                                    WeakHashMap<View, n4.s> weakHashMap6 = n4.n.f14736a;
                                    strK = n4.n.h.k(view);
                                    arrayList7.add(strK);
                                    if (strK == null) {
                                        bVar = bVar2;
                                    } else {
                                        n4.n.h.v(view, null);
                                        bVar = bVar2;
                                        str = (String) bVar.getOrDefault(strK, null);
                                        while (i15 < size2) {
                                            if (str.equals(arrayList6.get(i15))) {
                                                n4.n.h.v(arrayList14.get(i15), strK);
                                                break;
                                                break;
                                            }
                                        }
                                    }
                                    i14++;
                                    bVar2 = bVar;
                                }
                                n4.k.a(viewGroup, new y(size2, arrayList14, arrayList6, arrayList15, arrayList7));
                                i(arrayListF2, 0);
                                b0VarE2.s(obj8, arrayList15, arrayList14);
                            }
                        }
                    }
                } else {
                    sparseArray = sparseArray2;
                    i12 = i19;
                    size5 = size5;
                    ViewGroup viewGroup2 = jVar2.f3721q.D() ? (ViewGroup) jVar2.f3721q.A(iKeyAt) : null;
                    if (viewGroup2 != null && (b0VarE = e((fragment2 = aVar9.d), (fragment = aVar9.f3824a))) != null) {
                        boolean z16 = aVar9.f3825b;
                        boolean z17 = aVar9.f3827e;
                        if (fragment == null) {
                            objG = null;
                        } else {
                            if (!z16 || (aVar = fragment.H) == null || (obj = aVar.f3662h) == Fragment.Y) {
                                obj = null;
                            }
                            objG = b0VarE.g(obj);
                        }
                        if (fragment2 == null) {
                            objG2 = null;
                        } else {
                            if (!z17 || (aVar2 = fragment2.H) == null || (obj2 = aVar2.f3661g) == Fragment.Y) {
                                obj2 = null;
                            }
                            objG2 = b0VarE.g(obj2);
                        }
                        ArrayList<View> arrayList16 = new ArrayList<>();
                        ArrayList<View> arrayList17 = new ArrayList<>();
                        Fragment fragment10 = aVar9.f3824a;
                        Fragment fragment11 = aVar9.d;
                        if (fragment10 == null || fragment11 == null) {
                            arrayList3 = arrayList17;
                            arrayList4 = arrayList16;
                            obj3 = null;
                            obj4 = null;
                        } else {
                            boolean z18 = aVar9.f3825b;
                            if (bVar2.isEmpty()) {
                                objT = null;
                            } else {
                                if (!z18 || (aVar3 = fragment11.H) == null || (obj5 = aVar3.f3663i) == Fragment.Y) {
                                    obj5 = null;
                                }
                                objT = b0VarE.t(b0VarE.g(obj5));
                            }
                            t3.b bVarD2 = d(bVar2, objT, aVar9);
                            if (bVar2.isEmpty()) {
                                objT = null;
                            } else {
                                arrayList16.addAll(bVarD2.values());
                            }
                            if (objG == null && objG2 == null && objT == null) {
                                arrayList3 = arrayList17;
                                arrayList4 = arrayList16;
                                obj3 = null;
                                obj4 = null;
                            } else {
                                if (objT != null) {
                                    rect = new Rect();
                                    b0VarE.r(objT, view3, arrayList16);
                                    fragment3 = fragment10;
                                    arrayList5 = arrayList17;
                                    z11 = z18;
                                    fragment4 = fragment11;
                                    h(b0VarE, objT, objG2, bVarD2, aVar9.f3827e, aVar9.f3828f);
                                    if (objG != null) {
                                        b0VarE.q(objG, rect);
                                    }
                                } else {
                                    fragment3 = fragment10;
                                    arrayList5 = arrayList17;
                                    z11 = z18;
                                    fragment4 = fragment11;
                                    rect = null;
                                }
                                arrayList3 = arrayList5;
                                arrayList4 = arrayList16;
                                obj3 = null;
                                n4.k.a(viewGroup2, new u(b0VarE, bVar2, objT, aVar9, arrayList3, view3, fragment3, fragment4, z11, arrayList4, objG, rect));
                                obj4 = objT;
                            }
                        }
                        if (objG != null || obj4 != null || objG2 != null) {
                            ArrayList<View> arrayListF3 = f(b0VarE, objG2, fragment2, arrayList4, view3);
                            if (arrayListF3 == null || arrayListF3.isEmpty()) {
                                objG2 = obj3;
                            }
                            b0VarE.a(view3, objG);
                            Object objK2 = b0VarE.k(objG2, objG, obj4);
                            if (objK2 != null) {
                                ArrayList<View> arrayList18 = new ArrayList<>();
                                b0VarE.o(objK2, objG, arrayList18, objG2, arrayListF3, obj4, arrayList3);
                                n4.k.a(viewGroup2, new s(objG, b0VarE, view3, fragment, arrayList3, arrayList18, arrayListF3, objG2));
                                ArrayList<View> arrayList19 = arrayList3;
                                n4.k.a(viewGroup2, new z(arrayList19, bVar2));
                                b0VarE.c(viewGroup2, objK2);
                                n4.k.a(viewGroup2, new a0(arrayList19, bVar2));
                            }
                        }
                    }
                    i19 = i12 + 1;
                    arrayList8 = arrayList;
                    arrayList9 = arrayList2;
                    i16 = i11;
                    z12 = z10;
                    size5 = size5;
                    sparseArray2 = sparseArray;
                    jVar2 = jVar;
                }
                size5 = size5;
                i19 = i12 + 1;
                arrayList8 = arrayList;
                arrayList9 = arrayList2;
                i16 = i11;
                z12 = z10;
                size5 = size5;
                sparseArray2 = sparseArray;
                jVar2 = jVar;
            }
        }
    }
}
