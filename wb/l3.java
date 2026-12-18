package wb;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class l3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k3 f18119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f18121c;
    public final byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f18122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f18123f;

    public /* synthetic */ l3(String str, k3 k3Var, int i10, IOException iOException, byte[] bArr, Map map) {
        com.google.android.gms.common.internal.l.h(k3Var);
        this.f18119a = k3Var;
        this.f18120b = i10;
        this.f18121c = iOException;
        this.d = bArr;
        this.f18122e = str;
        this.f18123f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18119a.a(this.f18122e, this.f18120b, this.f18121c, this.d, this.f18123f);
    }
}
