package ne;

import com.google.firebase.installations.local.PersistedInstallation;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zb.h<String> f14884a;

    public f(zb.h<String> hVar) {
        this.f14884a = hVar;
    }

    @Override // ne.i
    public final boolean a(com.google.firebase.installations.local.a aVar) {
        if (!(aVar.f() == PersistedInstallation.RegistrationStatus.UNREGISTERED)) {
            if (!(aVar.f() == PersistedInstallation.RegistrationStatus.REGISTERED)) {
                if (!(aVar.f() == PersistedInstallation.RegistrationStatus.REGISTER_ERROR)) {
                    return false;
                }
            }
        }
        this.f14884a.d(aVar.f8498b);
        return true;
    }

    @Override // ne.i
    public final boolean b(Exception exc) {
        return false;
    }
}
