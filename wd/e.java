package wd;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f18556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18558c;

    public e(String str, byte[] bArr, String str2) {
        this.f18557b = str;
        this.f18558c = str2;
        this.f18556a = bArr;
    }

    @Override // wd.h0
    public final String a() {
        return this.f18558c;
    }

    @Override // wd.h0
    public final yd.g b() {
        byte[] byteArray;
        byte[] bArr = this.f18556a;
        if (bArr == null || bArr.length == 0) {
            byteArray = null;
        } else {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        gZIPOutputStream.write(bArr);
                        gZIPOutputStream.finish();
                        byteArray = byteArrayOutputStream.toByteArray();
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            } catch (IOException unused) {
                byteArray = null;
            }
        }
        if (byteArray == null) {
            return null;
        }
        String str = this.f18557b;
        if (str != null) {
            return new yd.g(str, byteArray);
        }
        throw new NullPointerException("Null filename");
    }

    @Override // wd.h0
    public final InputStream e() {
        byte[] bArr = this.f18556a;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        return new ByteArrayInputStream(bArr);
    }
}
