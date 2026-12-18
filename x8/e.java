package x8;

import java.util.UUID;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class e implements w8.b {
    public static final boolean d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f18735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f18736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18737c;

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    static {
        boolean z10;
        if ("Amazon".equals(z.f13458c)) {
            String str = z.d;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        d = z10;
    }

    public e(UUID uuid, byte[] bArr, boolean z10) {
        this.f18735a = uuid;
        this.f18736b = bArr;
        this.f18737c = z10;
    }
}
