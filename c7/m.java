package c7;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class m implements a7.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final w7.g<Class<?>, byte[]> f5041j = new w7.g<>(50);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d7.b f5042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a7.b f5043c;
    public final a7.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Class<?> f5046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a7.e f5047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a7.h<?> f5048i;

    public m(d7.b bVar, a7.b bVar2, a7.b bVar3, int i10, int i11, a7.h<?> hVar, Class<?> cls, a7.e eVar) {
        this.f5042b = bVar;
        this.f5043c = bVar2;
        this.d = bVar3;
        this.f5044e = i10;
        this.f5045f = i11;
        this.f5048i = hVar;
        this.f5046g = cls;
        this.f5047h = eVar;
    }

    @Override // a7.b
    public final void b(MessageDigest messageDigest) {
        d7.b bVar = this.f5042b;
        byte[] bArr = (byte[]) bVar.d();
        ByteBuffer.wrap(bArr).putInt(this.f5044e).putInt(this.f5045f).array();
        this.d.b(messageDigest);
        this.f5043c.b(messageDigest);
        messageDigest.update(bArr);
        a7.h<?> hVar = this.f5048i;
        if (hVar != null) {
            hVar.b(messageDigest);
        }
        this.f5047h.b(messageDigest);
        w7.g<Class<?>, byte[]> gVar = f5041j;
        Class<?> cls = this.f5046g;
        byte[] bArrA = gVar.a(cls);
        if (bArrA == null) {
            bArrA = cls.getName().getBytes(a7.b.f167a);
            gVar.d(cls, bArrA);
        }
        messageDigest.update(bArrA);
        bVar.put(bArr);
    }

    @Override // a7.b
    public final boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f5045f == mVar.f5045f && this.f5044e == mVar.f5044e && w7.j.a(this.f5048i, mVar.f5048i) && this.f5046g.equals(mVar.f5046g) && this.f5043c.equals(mVar.f5043c) && this.d.equals(mVar.d) && this.f5047h.equals(mVar.f5047h);
    }

    @Override // a7.b
    public final int hashCode() {
        int iHashCode = ((((this.d.hashCode() + (this.f5043c.hashCode() * 31)) * 31) + this.f5044e) * 31) + this.f5045f;
        a7.h<?> hVar = this.f5048i;
        if (hVar != null) {
            iHashCode = (iHashCode * 31) + hVar.hashCode();
        }
        return this.f5047h.hashCode() + ((this.f5046g.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f5043c + ", signature=" + this.d + ", width=" + this.f5044e + ", height=" + this.f5045f + ", decodedResourceClass=" + this.f5046g + ", transformation='" + this.f5048i + "', options=" + this.f5047h + '}';
    }
}
