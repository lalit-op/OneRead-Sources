package lb;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class u extends s {
    public static final WeakReference d = new WeakReference(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference f13942c;

    public u(byte[] bArr) {
        super(bArr);
        this.f13942c = d;
    }

    @Override // lb.s
    public final byte[] I() {
        byte[] bArrJ;
        synchronized (this) {
            bArrJ = (byte[]) this.f13942c.get();
            if (bArrJ == null) {
                bArrJ = J();
                this.f13942c = new WeakReference(bArrJ);
            }
        }
        return bArrJ;
    }

    public abstract byte[] J();
}
