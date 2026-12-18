package com.google.android.exoplayer2.drm;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import u8.x;

/* JADX INFO: loaded from: classes.dex */
public interface g {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f6069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f6070b;

        public a(String str, byte[] bArr) {
            this.f6069a = bArr;
            this.f6070b = str;
        }
    }

    public interface b {
    }

    public interface c {
        g b(UUID uuid);
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f6071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f6072b;

        public d(String str, byte[] bArr) {
            this.f6071a = bArr;
            this.f6072b = str;
        }
    }

    Map<String, String> a(byte[] bArr);

    d b();

    w8.b c(byte[] bArr);

    byte[] d();

    void e(byte[] bArr, byte[] bArr2);

    void f(byte[] bArr);

    byte[] g(byte[] bArr, byte[] bArr2);

    void h(byte[] bArr);

    void i(DefaultDrmSessionManager.b bVar);

    a j(byte[] bArr, List<com.google.android.exoplayer2.drm.b.C0058b> list, int i10, HashMap<String, String> map);

    int k();

    void l(byte[] bArr, x xVar);

    boolean m(String str, byte[] bArr);

    void release();
}
