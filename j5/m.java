package j5;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class m extends h {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f12818z;
    public ArrayList<h> x = new ArrayList<>();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f12817y = true;
    public boolean A = false;
    public int B = 0;

    public class a extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f12819a;

        public a(h hVar) {
            this.f12819a = hVar;
        }

        @Override // j5.h.d
        public final void e(h hVar) {
            this.f12819a.y();
            hVar.v(this);
        }
    }

    public static class b extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m f12820a;

        public b(m mVar) {
            this.f12820a = mVar;
        }

        @Override // j5.k, j5.h.d
        public final void c() {
            m mVar = this.f12820a;
            if (mVar.A) {
                return;
            }
            mVar.F();
            mVar.A = true;
        }

        @Override // j5.h.d
        public final void e(h hVar) {
            m mVar = this.f12820a;
            int i10 = mVar.f12818z - 1;
            mVar.f12818z = i10;
            if (i10 == 0) {
                mVar.A = false;
                mVar.m();
            }
            hVar.v(this);
        }
    }

    @Override // j5.h
    public final void A(h.c cVar) {
        this.f12802s = cVar;
        this.B |= 8;
        int size = this.x.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.x.get(i10).A(cVar);
        }
    }

    @Override // j5.h
    public final void C(androidx.appcompat.widget.wps.system.b bVar) {
        super.C(bVar);
        this.B |= 4;
        if (this.x != null) {
            for (int i10 = 0; i10 < this.x.size(); i10++) {
                this.x.get(i10).C(bVar);
            }
        }
    }

    @Override // j5.h
    public final void D() {
        this.B |= 2;
        int size = this.x.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.x.get(i10).D();
        }
    }

    @Override // j5.h
    public final void E(long j10) {
        this.f12786b = j10;
    }

    @Override // j5.h
    public final String G(String str) {
        String strG = super.G(str);
        for (int i10 = 0; i10 < this.x.size(); i10++) {
            StringBuilder sbK = a.a.k(strG, "\n");
            sbK.append(this.x.get(i10).G(str + "  "));
            strG = sbK.toString();
        }
        return strG;
    }

    public final void H(h hVar) {
        this.x.add(hVar);
        hVar.f12792i = this;
        long j10 = this.f12787c;
        if (j10 >= 0) {
            hVar.z(j10);
        }
        if ((this.B & 1) != 0) {
            hVar.B(this.d);
        }
        if ((this.B & 2) != 0) {
            hVar.D();
        }
        if ((this.B & 4) != 0) {
            hVar.C(this.t);
        }
        if ((this.B & 8) != 0) {
            hVar.A(this.f12802s);
        }
    }

    @Override // j5.h
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public final void z(long j10) {
        ArrayList<h> arrayList;
        this.f12787c = j10;
        if (j10 < 0 || (arrayList = this.x) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.x.get(i10).z(j10);
        }
    }

    @Override // j5.h
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void B(TimeInterpolator timeInterpolator) {
        this.B |= 1;
        ArrayList<h> arrayList = this.x;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.x.get(i10).B(timeInterpolator);
            }
        }
        this.d = timeInterpolator;
    }

    public final void K(int i10) {
        if (i10 == 0) {
            this.f12817y = true;
        } else {
            if (i10 != 1) {
                throw new AndroidRuntimeException(alldocumentreader.office.viewer.filereader.utils.d.b("Invalid parameter for TransitionSet ordering: ", i10));
            }
            this.f12817y = false;
        }
    }

    @Override // j5.h
    public final void a(h.d dVar) {
        super.a(dVar);
    }

    @Override // j5.h
    public final void b(View view) {
        for (int i10 = 0; i10 < this.x.size(); i10++) {
            this.x.get(i10).b(view);
        }
        this.f12789f.add(view);
    }

    @Override // j5.h
    public final void d(o oVar) {
        View view = oVar.f12825b;
        if (s(view)) {
            for (h hVar : this.x) {
                if (hVar.s(view)) {
                    hVar.d(oVar);
                    oVar.f12826c.add(hVar);
                }
            }
        }
    }

    @Override // j5.h
    public final void f(o oVar) {
        int size = this.x.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.x.get(i10).f(oVar);
        }
    }

    @Override // j5.h
    public final void g(o oVar) {
        View view = oVar.f12825b;
        if (s(view)) {
            for (h hVar : this.x) {
                if (hVar.s(view)) {
                    hVar.g(oVar);
                    oVar.f12826c.add(hVar);
                }
            }
        }
    }

    @Override // j5.h
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final h clone() {
        m mVar = (m) super.clone();
        mVar.x = new ArrayList<>();
        int size = this.x.size();
        for (int i10 = 0; i10 < size; i10++) {
            h hVarClone = this.x.get(i10).clone();
            mVar.x.add(hVarClone);
            hVarClone.f12792i = mVar;
        }
        return mVar;
    }

    @Override // j5.h
    public final void l(ViewGroup viewGroup, w5.g gVar, w5.g gVar2, ArrayList<o> arrayList, ArrayList<o> arrayList2) {
        long j10 = this.f12786b;
        int size = this.x.size();
        for (int i10 = 0; i10 < size; i10++) {
            h hVar = this.x.get(i10);
            if (j10 > 0 && (this.f12817y || i10 == 0)) {
                long j11 = hVar.f12786b;
                if (j11 > 0) {
                    hVar.E(j11 + j10);
                } else {
                    hVar.E(j10);
                }
            }
            hVar.l(viewGroup, gVar, gVar2, arrayList, arrayList2);
        }
    }

    @Override // j5.h
    public final void u(View view) {
        super.u(view);
        int size = this.x.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.x.get(i10).u(view);
        }
    }

    @Override // j5.h
    public final void v(h.d dVar) {
        super.v(dVar);
    }

    @Override // j5.h
    public final void w(View view) {
        for (int i10 = 0; i10 < this.x.size(); i10++) {
            this.x.get(i10).w(view);
        }
        this.f12789f.remove(view);
    }

    @Override // j5.h
    public final void x(ViewGroup viewGroup) {
        super.x(viewGroup);
        int size = this.x.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.x.get(i10).x(viewGroup);
        }
    }

    @Override // j5.h
    public final void y() {
        if (this.x.isEmpty()) {
            F();
            m();
            return;
        }
        b bVar = new b(this);
        Iterator<h> it = this.x.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        this.f12818z = this.x.size();
        if (this.f12817y) {
            Iterator<h> it2 = this.x.iterator();
            while (it2.hasNext()) {
                it2.next().y();
            }
            return;
        }
        for (int i10 = 1; i10 < this.x.size(); i10++) {
            this.x.get(i10 - 1).a(new a(this.x.get(i10)));
        }
        h hVar = this.x.get(0);
        if (hVar != null) {
            hVar.y();
        }
    }
}
