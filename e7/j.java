package e7;

import a.m;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w7.g<a7.b, String> f10722a = new w7.g<>(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x7.a.c f10723b = x7.a.a(10, new a());

    public class a implements x7.a.b<b> {
        @Override // x7.a.b
        public final b a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e4) {
                throw new RuntimeException(e4);
            }
        }
    }

    public static final class b implements x7.a.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MessageDigest f10724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final x7.d.a f10725b = new x7.d.a();

        public b(MessageDigest messageDigest) {
            this.f10724a = messageDigest;
        }

        @Override // x7.a.d
        public final x7.d.a e() {
            return this.f10725b;
        }
    }

    public final String a(a7.b bVar) {
        String str;
        Object objB = this.f10723b.b();
        m.q(objB);
        b bVar2 = (b) objB;
        try {
            bVar.b(bVar2.f10724a);
            byte[] bArrDigest = bVar2.f10724a.digest();
            char[] cArr = w7.j.f17577b;
            synchronized (cArr) {
                for (int i10 = 0; i10 < bArrDigest.length; i10++) {
                    int i11 = bArrDigest[i10] & 255;
                    int i12 = i10 * 2;
                    char[] cArr2 = w7.j.f17576a;
                    cArr[i12] = cArr2[i11 >>> 4];
                    cArr[i12 + 1] = cArr2[i11 & 15];
                }
                str = new String(cArr);
            }
            this.f10723b.a(bVar2);
            return str;
        } catch (Throwable th2) {
            this.f10723b.a(bVar2);
            throw th2;
        }
    }

    public final String b(a7.b bVar) {
        String strA;
        synchronized (this.f10722a) {
            strA = this.f10722a.a(bVar);
        }
        if (strA == null) {
            strA = a(bVar);
        }
        synchronized (this.f10722a) {
            this.f10722a.d(bVar, strA);
        }
        return strA;
    }
}
