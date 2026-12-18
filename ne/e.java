package ne;

import com.google.firebase.installations.local.PersistedInstallation;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f14882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zb.h<g> f14883b;

    public e(j jVar, zb.h<g> hVar) {
        this.f14882a = jVar;
        this.f14883b = hVar;
    }

    @Override // ne.i
    public final boolean a(com.google.firebase.installations.local.a aVar) {
        if (!(aVar.f() == PersistedInstallation.RegistrationStatus.REGISTERED) || this.f14882a.a(aVar)) {
            return false;
        }
        String str = aVar.d;
        if (str == null) {
            throw new NullPointerException("Null token");
        }
        Long lValueOf = Long.valueOf(aVar.f8501f);
        Long lValueOf2 = Long.valueOf(aVar.f8502g);
        String strConcat = lValueOf == null ? "".concat(" tokenExpirationTimestamp") : "";
        if (lValueOf2 == null) {
            strConcat = androidx.appcompat.widget.wps.fc.codec.a.h(strConcat, " tokenCreationTimestamp");
        }
        if (!strConcat.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(strConcat));
        }
        this.f14883b.b(new a(str, lValueOf.longValue(), lValueOf2.longValue()));
        return true;
    }

    @Override // ne.i
    public final boolean b(Exception exc) {
        this.f14883b.c(exc);
        return true;
    }
}
