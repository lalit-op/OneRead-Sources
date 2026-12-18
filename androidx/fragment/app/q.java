package androidx.fragment.app;

import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3777c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3780g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3781h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f3782i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3783j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f3784k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3785l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f3786m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList<String> f3787n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList<String> f3788o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<a> f3775a = new ArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3789p = false;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Fragment f3791b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3792c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3793e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3794f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Lifecycle.State f3795g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Lifecycle.State f3796h;

        public a() {
        }

        public a(int i10, Fragment fragment) {
            this.f3790a = i10;
            this.f3791b = fragment;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f3795g = state;
            this.f3796h = state;
        }
    }

    public final void b(a aVar) {
        this.f3775a.add(aVar);
        aVar.f3792c = this.f3776b;
        aVar.d = this.f3777c;
        aVar.f3793e = this.d;
        aVar.f3794f = this.f3778e;
    }
}
