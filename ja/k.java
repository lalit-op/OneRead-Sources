package ja;

import java.util.Arrays;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class k implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13060c;
    public int d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f13058a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13059b = 65536;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13061e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a[] f13062f = new a[100];

    public final synchronized void a(int i10) {
        boolean z10 = i10 < this.f13060c;
        this.f13060c = i10;
        if (z10) {
            b();
        }
    }

    public final synchronized void b() {
        int i10 = this.f13060c;
        int i11 = this.f13059b;
        int i12 = z.f13456a;
        int iMax = Math.max(0, (((i10 + i11) - 1) / i11) - this.d);
        int i13 = this.f13061e;
        if (iMax >= i13) {
            return;
        }
        Arrays.fill(this.f13062f, iMax, i13, (Object) null);
        this.f13061e = iMax;
    }
}
