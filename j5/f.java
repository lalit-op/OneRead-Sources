package j5;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.b0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public class f extends b0 {

    public class a implements h.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f12774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f12775b;

        public a(View view, ArrayList arrayList) {
            this.f12774a = view;
            this.f12775b = arrayList;
        }

        @Override // j5.h.d
        public final void a() {
        }

        @Override // j5.h.d
        public final void b() {
        }

        @Override // j5.h.d
        public final void c() {
        }

        @Override // j5.h.d
        public final void d() {
        }

        @Override // j5.h.d
        public final void e(h hVar) {
            hVar.v(this);
            this.f12774a.setVisibility(8);
            ArrayList arrayList = this.f12775b;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) arrayList.get(i10)).setVisibility(0);
            }
        }
    }

    public class b extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f12776a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f12777b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f12778c;
        public final /* synthetic */ ArrayList d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Object f12779e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ ArrayList f12780f;

        public b(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f12776a = obj;
            this.f12777b = arrayList;
            this.f12778c = obj2;
            this.d = arrayList2;
            this.f12779e = obj3;
            this.f12780f = arrayList3;
        }

        @Override // j5.k, j5.h.d
        public final void c() {
            f fVar = f.this;
            Object obj = this.f12776a;
            if (obj != null) {
                fVar.m(obj, this.f12777b, null);
            }
            Object obj2 = this.f12778c;
            if (obj2 != null) {
                fVar.m(obj2, this.d, null);
            }
            Object obj3 = this.f12779e;
            if (obj3 != null) {
                fVar.m(obj3, this.f12780f, null);
            }
        }

        @Override // j5.h.d
        public final void e(h hVar) {
            hVar.v(this);
        }
    }

    public class c extends h.c {
    }

    @Override // androidx.fragment.app.b0
    public final void a(View view, Object obj) {
        if (obj != null) {
            ((h) obj).b(view);
        }
    }

    @Override // androidx.fragment.app.b0
    public final void b(Object obj, ArrayList<View> arrayList) {
        h hVar = (h) obj;
        if (hVar == null) {
            return;
        }
        int i10 = 0;
        if (hVar instanceof m) {
            m mVar = (m) hVar;
            int size = mVar.x.size();
            while (i10 < size) {
                b((i10 < 0 || i10 >= mVar.x.size()) ? null : mVar.x.get(i10), arrayList);
                i10++;
            }
            return;
        }
        if (((b0.j(hVar.f12788e) && b0.j(null) && b0.j(null)) ? false : true) || !b0.j(hVar.f12789f)) {
            return;
        }
        int size2 = arrayList.size();
        while (i10 < size2) {
            hVar.b(arrayList.get(i10));
            i10++;
        }
    }

    @Override // androidx.fragment.app.b0
    public final void c(ViewGroup viewGroup, Object obj) {
        l.a(viewGroup, (h) obj);
    }

    @Override // androidx.fragment.app.b0
    public final boolean e(Object obj) {
        return obj instanceof h;
    }

    @Override // androidx.fragment.app.b0
    public final Object g(Object obj) {
        if (obj != null) {
            return ((h) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.b0
    public final Object k(Object obj, Object obj2, Object obj3) {
        m mVar = new m();
        if (obj != null) {
            mVar.H((h) obj);
        }
        if (obj2 != null) {
            mVar.H((h) obj2);
        }
        if (obj3 != null) {
            mVar.H((h) obj3);
        }
        return mVar;
    }

    @Override // androidx.fragment.app.b0
    public final void l(View view, Object obj) {
        if (obj != null) {
            ((h) obj).w(view);
        }
    }

    @Override // androidx.fragment.app.b0
    public final void m(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        h hVar = (h) obj;
        int i10 = 0;
        if (hVar instanceof m) {
            m mVar = (m) hVar;
            int size = mVar.x.size();
            while (i10 < size) {
                m((i10 < 0 || i10 >= mVar.x.size()) ? null : mVar.x.get(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if ((b0.j(hVar.f12788e) && b0.j(null) && b0.j(null)) ? false : true) {
            return;
        }
        ArrayList<View> arrayList3 = hVar.f12789f;
        if (arrayList3.size() != arrayList.size() || !arrayList3.containsAll(arrayList)) {
            return;
        }
        int size2 = arrayList2 == null ? 0 : arrayList2.size();
        while (i10 < size2) {
            hVar.b(arrayList2.get(i10));
            i10++;
        }
        int size3 = arrayList.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                return;
            } else {
                hVar.w(arrayList.get(size3));
            }
        }
    }

    @Override // androidx.fragment.app.b0
    public final void n(Object obj, View view, ArrayList<View> arrayList) {
        ((h) obj).a(new a(view, arrayList));
    }

    @Override // androidx.fragment.app.b0
    public final void o(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((h) obj).a(new b(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.b0
    public final void p(View view, Object obj) {
        if (view != null) {
            b0.i(view, new Rect());
            ((h) obj).A(new e());
        }
    }

    @Override // androidx.fragment.app.b0
    public final void q(Object obj, Rect rect) {
        if (obj != null) {
            ((h) obj).A(new c());
        }
    }

    @Override // androidx.fragment.app.b0
    public final void r(Object obj, View view, ArrayList<View> arrayList) {
        m mVar = (m) obj;
        ArrayList<View> arrayList2 = mVar.f12789f;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            b0.d(arrayList.get(i10), arrayList2);
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(mVar, arrayList);
    }

    @Override // androidx.fragment.app.b0
    public final void s(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        m mVar = (m) obj;
        if (mVar != null) {
            ArrayList<View> arrayList3 = mVar.f12789f;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            m(mVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.b0
    public final Object t(Object obj) {
        if (obj == null) {
            return null;
        }
        m mVar = new m();
        mVar.H((h) obj);
        return mVar;
    }
}
