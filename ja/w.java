package ja;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class w implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f13128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f13129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Uri f13130c;

    public w(h hVar) {
        hVar.getClass();
        this.f13128a = hVar;
        this.f13130c = Uri.EMPTY;
        Collections.emptyMap();
    }

    @Override // ja.h
    public final void b(x xVar) {
        xVar.getClass();
        this.f13128a.b(xVar);
    }

    @Override // ja.h
    public final void close() {
        this.f13128a.close();
    }

    @Override // ja.h
    public final Map<String, List<String>> h() {
        return this.f13128a.h();
    }

    @Override // ja.h
    public final Uri l() {
        return this.f13128a.l();
    }

    @Override // ja.h
    public final long m(j jVar) {
        this.f13130c = jVar.f13049a;
        Collections.emptyMap();
        long jM = this.f13128a.m(jVar);
        Uri uriL = l();
        uriL.getClass();
        this.f13130c = uriL;
        h();
        return jM;
    }

    @Override // ja.f
    public final int read(byte[] bArr, int i10, int i11) {
        int i12 = this.f13128a.read(bArr, i10, i11);
        if (i12 != -1) {
            this.f13129b += (long) i12;
        }
        return i12;
    }
}
