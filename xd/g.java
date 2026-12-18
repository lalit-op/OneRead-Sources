package xd;

import android.util.Log;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Locale;
import xd.f.b;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements xd.a {
    public static final Charset d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f18793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18794b = 65536;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f18795c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f18796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f18797b;

        public a(byte[] bArr, int i10) {
            this.f18796a = bArr;
            this.f18797b = i10;
        }
    }

    public g(File file) {
        this.f18793a = file;
    }

    @Override // xd.a
    public final void a() {
        CommonUtils.a(this.f18795c, "There was a problem closing the Crashlytics log file.");
        this.f18795c = null;
    }

    @Override // xd.a
    public final String b() {
        byte[] bArrC = c();
        if (bArrC != null) {
            return new String(bArrC, d);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    @Override // xd.a
    public final byte[] c() {
        a aVar;
        if (this.f18793a.exists()) {
            f();
            f fVar = this.f18795c;
            if (fVar == null) {
                aVar = null;
            } else {
                int[] iArr = {0};
                byte[] bArr = new byte[fVar.I()];
                try {
                    f fVar2 = this.f18795c;
                    synchronized (fVar2) {
                        try {
                            int iJ = fVar2.d.f18788a;
                            for (int i10 = 0; i10 < fVar2.f18784c; i10++) {
                                f.a aVarQ = fVar2.q(iJ);
                                f.b bVar = fVar2.new b(aVarQ);
                                int i11 = aVarQ.f18789b;
                                try {
                                    bVar.read(bArr, iArr[0], i11);
                                    iArr[0] = iArr[0] + i11;
                                    bVar.close();
                                    iJ = fVar2.J(aVarQ.f18788a + 4 + aVarQ.f18789b);
                                } catch (Throwable th2) {
                                    bVar.close();
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                } catch (IOException e4) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e4);
                }
                aVar = new a(bArr, iArr[0]);
            }
        } else {
            aVar = null;
        }
        if (aVar == null) {
            return null;
        }
        int i12 = aVar.f18797b;
        byte[] bArr2 = new byte[i12];
        System.arraycopy(aVar.f18796a, 0, bArr2, 0, i12);
        return bArr2;
    }

    @Override // xd.a
    public final void d() {
        a();
        this.f18793a.delete();
    }

    @Override // xd.a
    public final void e(long j10, String str) {
        f();
        int i10 = this.f18794b;
        if (this.f18795c == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            int i11 = i10 / 4;
            if (str.length() > i11) {
                str = "..." + str.substring(str.length() - i11);
            }
            this.f18795c.a(String.format(Locale.US, "%d %s%n", Long.valueOf(j10), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(d));
            while (!this.f18795c.m() && this.f18795c.I() > i10) {
                this.f18795c.u();
            }
        } catch (IOException e4) {
            Log.e("FirebaseCrashlytics", "There was a problem writing to the Crashlytics log.", e4);
        }
    }

    public final void f() {
        File file = this.f18793a;
        if (this.f18795c == null) {
            try {
                this.f18795c = new f(file);
            } catch (IOException e4) {
                Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e4);
            }
        }
    }
}
