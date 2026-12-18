package com.google.firebase.installations.remote;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends TokenResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TokenResult.ResponseCode f8519c;

    public static final class a extends TokenResult.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Long f8520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public TokenResult.ResponseCode f8521b;

        public final b a() {
            String str = this.f8520a == null ? " tokenExpirationTimestamp" : "";
            if (str.isEmpty()) {
                return new b(null, this.f8520a.longValue(), this.f8521b);
            }
            throw new IllegalStateException("Missing required properties:".concat(str));
        }
    }

    public b(String str, long j10, TokenResult.ResponseCode responseCode) {
        this.f8517a = str;
        this.f8518b = j10;
        this.f8519c = responseCode;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    public final TokenResult.ResponseCode a() {
        return this.f8519c;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    public final String b() {
        return this.f8517a;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    public final long c() {
        return this.f8518b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TokenResult)) {
            return false;
        }
        TokenResult tokenResult = (TokenResult) obj;
        String str = this.f8517a;
        if (str != null ? str.equals(tokenResult.b()) : tokenResult.b() == null) {
            if (this.f8518b == tokenResult.c()) {
                TokenResult.ResponseCode responseCode = this.f8519c;
                TokenResult.ResponseCode responseCodeA = tokenResult.a();
                if (responseCode == null) {
                    if (responseCodeA == null) {
                        return true;
                    }
                } else if (responseCode.equals(responseCodeA)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f8517a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j10 = this.f8518b;
        int i10 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003;
        TokenResult.ResponseCode responseCode = this.f8519c;
        return (responseCode != null ? responseCode.hashCode() : 0) ^ i10;
    }

    public final String toString() {
        return "TokenResult{token=" + this.f8517a + ", tokenExpirationTimestamp=" + this.f8518b + ", responseCode=" + this.f8519c + "}";
    }
}
