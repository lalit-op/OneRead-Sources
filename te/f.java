package te;

import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f16318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f16319b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f16320a = 60;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f16321b = ConfigFetchHandler.f8529i;

        public final void a(long j10) {
            if (j10 >= 0) {
                this.f16321b = j10;
                return;
            }
            throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + j10 + " is an invalid argument");
        }
    }

    public f(a aVar) {
        this.f16318a = aVar.f16320a;
        this.f16319b = aVar.f16321b;
    }
}
