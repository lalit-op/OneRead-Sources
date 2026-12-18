package lb;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class t extends s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f13941c;

    public t(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f13941c = bArr;
    }

    @Override // lb.s
    public final byte[] I() {
        return this.f13941c;
    }
}
