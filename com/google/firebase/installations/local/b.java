package com.google.firebase.installations.local;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f8510a = 0;

    @AutoValue.Builder
    public static abstract class a {
    }

    static {
        com.google.firebase.installations.local.a.C0090a c0090a = new com.google.firebase.installations.local.a.C0090a();
        c0090a.f8508f = 0L;
        c0090a.b(PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION);
        c0090a.f8507e = 0L;
        c0090a.a();
    }

    public abstract String a();

    public abstract long b();

    public abstract String c();

    public abstract String d();

    public abstract String e();

    public abstract PersistedInstallation.RegistrationStatus f();

    public abstract long g();
}
