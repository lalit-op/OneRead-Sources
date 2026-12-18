package com.google.firebase.crashlytics.ndk;

import java.io.File;
import yd.b0;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements td.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f8467a;

    public g(f fVar) {
        this.f8467a = fVar;
    }

    @Override // td.d
    public final File a() {
        return this.f8467a.d;
    }

    @Override // td.d
    public final File b() {
        return this.f8467a.f8459f;
    }

    @Override // td.d
    public final File c() {
        return this.f8467a.f8458e;
    }

    @Override // td.d
    public final b0.a d() {
        f.b bVar = this.f8467a.f8455a;
        if (bVar != null) {
            return bVar.f8466b;
        }
        return null;
    }

    @Override // td.d
    public final File e() {
        return this.f8467a.f8455a.f8465a;
    }

    @Override // td.d
    public final File f() {
        return this.f8467a.f8457c;
    }

    @Override // td.d
    public final File g() {
        return this.f8467a.f8456b;
    }
}
