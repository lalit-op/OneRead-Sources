package com.google.android.exoplayer2.drm;

import java.io.IOException;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public interface DrmSession {

    public static class DrmSessionException extends IOException {
        public final int errorCode;

        public DrmSessionException(Throwable th2, int i10) {
            super(th2);
            this.errorCode = i10;
        }
    }

    DrmSessionException a();

    void b(c.a aVar);

    void c(c.a aVar);

    UUID d();

    boolean e();

    boolean f(String str);

    w8.b g();

    int getState();
}
