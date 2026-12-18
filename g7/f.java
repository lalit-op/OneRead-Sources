package g7;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class f implements a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f11493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final URL f11494c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f11495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public URL f11496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile byte[] f11497g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11498h;

    public f(String str) {
        i iVar = g.f11499a;
        this.f11494c = null;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.d = str;
        a.m.q(iVar);
        this.f11493b = iVar;
    }

    @Override // a7.b
    public final void b(MessageDigest messageDigest) {
        if (this.f11497g == null) {
            this.f11497g = c().getBytes(a7.b.f167a);
        }
        messageDigest.update(this.f11497g);
    }

    public final String c() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        URL url = this.f11494c;
        a.m.q(url);
        return url.toString();
    }

    public final URL d() {
        if (this.f11496f == null) {
            if (TextUtils.isEmpty(this.f11495e)) {
                String string = this.d;
                if (TextUtils.isEmpty(string)) {
                    URL url = this.f11494c;
                    a.m.q(url);
                    string = url.toString();
                }
                this.f11495e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
            }
            this.f11496f = new URL(this.f11495e);
        }
        return this.f11496f;
    }

    @Override // a7.b
    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return c().equals(fVar.c()) && this.f11493b.equals(fVar.f11493b);
    }

    @Override // a7.b
    public final int hashCode() {
        if (this.f11498h == 0) {
            int iHashCode = c().hashCode();
            this.f11498h = iHashCode;
            this.f11498h = this.f11493b.hashCode() + (iHashCode * 31);
        }
        return this.f11498h;
    }

    public final String toString() {
        return c();
    }

    public f(URL url) {
        i iVar = g.f11499a;
        a.m.q(url);
        this.f11494c = url;
        this.d = null;
        a.m.q(iVar);
        this.f11493b = iVar;
    }
}
