package wd;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class e0 implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f18559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18561c;

    public e0(String str, String str2, File file) {
        this.f18560b = str;
        this.f18561c = str2;
        this.f18559a = file;
    }

    @Override // wd.h0
    public final String a() {
        return this.f18561c;
    }

    @Override // wd.h0
    public final yd.g b() {
        byte[] byteArray;
        byte[] bArr = new byte[8192];
        try {
            InputStream inputStreamE = e();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    if (inputStreamE == null) {
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                        if (inputStreamE != null) {
                            inputStreamE.close();
                        }
                        byteArray = null;
                    } else {
                        while (true) {
                            try {
                                int i10 = inputStreamE.read(bArr);
                                if (i10 <= 0) {
                                    break;
                                }
                                gZIPOutputStream.write(bArr, 0, i10);
                            } catch (Throwable th2) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                }
                                throw th2;
                            }
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th4) {
                                th.addSuppressed(th4);
                            }
                            throw th;
                        }
                        gZIPOutputStream.finish();
                        byteArray = byteArrayOutputStream.toByteArray();
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                        inputStreamE.close();
                    }
                    if (byteArray == null) {
                        return null;
                    }
                    String str = this.f18560b;
                    if (str != null) {
                        return new yd.g(str, byteArray);
                    }
                    throw new NullPointerException("Null filename");
                } catch (Throwable th5) {
                    byteArrayOutputStream.close();
                    throw th5;
                }
            } catch (Throwable th6) {
                if (inputStreamE != null) {
                    try {
                        inputStreamE.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                }
                throw th6;
            }
        } catch (IOException unused) {
        }
    }

    @Override // wd.h0
    public final InputStream e() {
        File file = this.f18559a;
        if (file.exists() && file.isFile()) {
            try {
                return new FileInputStream(file);
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }
}
