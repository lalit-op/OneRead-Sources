package a7;

import android.text.TextUtils;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class d<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f169e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b<T> f171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f172c;
    public volatile byte[] d;

    public class a implements b<Object> {
        @Override // a7.d.b
        public final void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }

    public interface b<T> {
        void a(byte[] bArr, T t, MessageDigest messageDigest);
    }

    public d(String str, T t, b<T> bVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.f172c = str;
        this.f170a = t;
        this.f171b = bVar;
    }

    public static d a(Object obj, String str) {
        return new d(str, obj, f169e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f172c.equals(((d) obj).f172c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f172c.hashCode();
    }

    public final String toString() {
        return alldocumentreader.office.viewer.filereader.utils.d.e(new StringBuilder("Option{key='"), this.f172c, "'}");
    }
}
