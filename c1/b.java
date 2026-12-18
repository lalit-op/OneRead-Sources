package c1;

import android.graphics.Path;
import r1.c;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Path f4820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p1.b f4821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4822c;
    public c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4823e;

    public b() {
        this.f4820a = new Path();
        this.f4821b = null;
    }

    public b(b bVar) {
        this.f4820a = new Path(bVar.f4820a);
        this.f4821b = bVar.f4821b;
        this.f4822c = bVar.f4822c;
        this.d = bVar.d;
        this.f4823e = bVar.f4823e;
    }

    public final void a(c cVar) {
        this.d = cVar;
        this.f4822c = cVar != null;
    }
}
