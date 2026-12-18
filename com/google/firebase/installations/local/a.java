package com.google.firebase.installations.local;

import alldocumentreader.office.viewer.filereader.utils.d;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PersistedInstallation.RegistrationStatus f8499c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f8501f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f8502g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f8503h;

    /* JADX INFO: renamed from: com.google.firebase.installations.local.a$a, reason: collision with other inner class name */
    public static final class C0090a extends b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f8504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public PersistedInstallation.RegistrationStatus f8505b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f8506c;
        public String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Long f8507e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Long f8508f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f8509g;

        public C0090a() {
        }

        public C0090a(b bVar) {
            this.f8504a = bVar.c();
            this.f8505b = bVar.f();
            this.f8506c = bVar.a();
            this.d = bVar.e();
            this.f8507e = Long.valueOf(bVar.b());
            this.f8508f = Long.valueOf(bVar.g());
            this.f8509g = bVar.d();
        }

        public final a a() {
            String strH = this.f8505b == null ? " registrationStatus" : "";
            if (this.f8507e == null) {
                strH = strH.concat(" expiresInSecs");
            }
            if (this.f8508f == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " tokenCreationEpochInSecs");
            }
            if (strH.isEmpty()) {
                return new a(this.f8504a, this.f8505b, this.f8506c, this.d, this.f8507e.longValue(), this.f8508f.longValue(), this.f8509g);
            }
            throw new IllegalStateException("Missing required properties:".concat(strH));
        }

        public final C0090a b(PersistedInstallation.RegistrationStatus registrationStatus) {
            if (registrationStatus == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f8505b = registrationStatus;
            return this;
        }
    }

    public a(String str, PersistedInstallation.RegistrationStatus registrationStatus, String str2, String str3, long j10, long j11, String str4) {
        this.f8498b = str;
        this.f8499c = registrationStatus;
        this.d = str2;
        this.f8500e = str3;
        this.f8501f = j10;
        this.f8502g = j11;
        this.f8503h = str4;
    }

    @Override // com.google.firebase.installations.local.b
    public final String a() {
        return this.d;
    }

    @Override // com.google.firebase.installations.local.b
    public final long b() {
        return this.f8501f;
    }

    @Override // com.google.firebase.installations.local.b
    public final String c() {
        return this.f8498b;
    }

    @Override // com.google.firebase.installations.local.b
    public final String d() {
        return this.f8503h;
    }

    @Override // com.google.firebase.installations.local.b
    public final String e() {
        return this.f8500e;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        String str3 = this.f8498b;
        if (str3 != null ? str3.equals(bVar.c()) : bVar.c() == null) {
            if (this.f8499c.equals(bVar.f()) && ((str = this.d) != null ? str.equals(bVar.a()) : bVar.a() == null) && ((str2 = this.f8500e) != null ? str2.equals(bVar.e()) : bVar.e() == null) && this.f8501f == bVar.b() && this.f8502g == bVar.g()) {
                String str4 = this.f8503h;
                String strD = bVar.d();
                if (str4 == null) {
                    if (strD == null) {
                        return true;
                    }
                } else if (str4.equals(strD)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.installations.local.b
    public final PersistedInstallation.RegistrationStatus f() {
        return this.f8499c;
    }

    @Override // com.google.firebase.installations.local.b
    public final long g() {
        return this.f8502g;
    }

    public final C0090a h() {
        return new C0090a(this);
    }

    public final int hashCode() {
        String str = this.f8498b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f8499c.hashCode()) * 1000003;
        String str2 = this.d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f8500e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j10 = this.f8501f;
        int i10 = (iHashCode3 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f8502g;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        String str4 = this.f8503h;
        return (str4 != null ? str4.hashCode() : 0) ^ i11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb2.append(this.f8498b);
        sb2.append(", registrationStatus=");
        sb2.append(this.f8499c);
        sb2.append(", authToken=");
        sb2.append(this.d);
        sb2.append(", refreshToken=");
        sb2.append(this.f8500e);
        sb2.append(", expiresInSecs=");
        sb2.append(this.f8501f);
        sb2.append(", tokenCreationEpochInSecs=");
        sb2.append(this.f8502g);
        sb2.append(", fisError=");
        return d.e(sb2, this.f8503h, "}");
    }
}
