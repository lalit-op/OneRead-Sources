package na;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14859f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14860g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14861h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14862i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f14863j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f14864k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14865l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f14866m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f14868o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f14869p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f14870q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f14871r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14855a = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14856b = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14857c = Integer.MIN_VALUE;
    public int d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f14867n = new ArrayList();

    public final void a(View view, int i10, int i11, int i12, int i13) {
        b bVar = (b) view.getLayoutParams();
        this.f14855a = Math.min(this.f14855a, (view.getLeft() - bVar.getMarginLeft()) - i10);
        this.f14856b = Math.min(this.f14856b, (view.getTop() - bVar.getMarginTop()) - i11);
        this.f14857c = Math.max(this.f14857c, bVar.getMarginRight() + view.getRight() + i12);
        this.d = Math.max(this.d, bVar.getMarginBottom() + view.getBottom() + i13);
    }
}
