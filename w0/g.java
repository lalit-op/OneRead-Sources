package w0;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;
import n4.s;
import n4.t;
import n4.u;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Interpolator f17390c;
    public t d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17391e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f17389b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f17392f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<s> f17388a = new ArrayList<>();

    public class a extends u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f17393a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f17394b = 0;

        public a() {
        }

        @Override // n4.t
        public final void a() {
            int i10 = this.f17394b + 1;
            this.f17394b = i10;
            g gVar = g.this;
            if (i10 == gVar.f17388a.size()) {
                t tVar = gVar.d;
                if (tVar != null) {
                    tVar.a();
                }
                this.f17394b = 0;
                this.f17393a = false;
                gVar.f17391e = false;
            }
        }

        @Override // n4.u, n4.t
        public final void c() {
            if (this.f17393a) {
                return;
            }
            this.f17393a = true;
            t tVar = g.this.d;
            if (tVar != null) {
                tVar.c();
            }
        }
    }

    public final void a() {
        if (this.f17391e) {
            Iterator<s> it = this.f17388a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.f17391e = false;
        }
    }

    public final void b() {
        View view;
        if (this.f17391e) {
            return;
        }
        for (s sVar : this.f17388a) {
            long j10 = this.f17389b;
            if (j10 >= 0) {
                sVar.c(j10);
            }
            Interpolator interpolator = this.f17390c;
            if (interpolator != null && (view = sVar.f14751a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.d != null) {
                sVar.d(this.f17392f);
            }
            View view2 = sVar.f14751a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f17391e = true;
    }
}
