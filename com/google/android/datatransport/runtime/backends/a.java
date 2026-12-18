package com.google.android.datatransport.runtime.backends;

/* JADX INFO: loaded from: classes.dex */
public final class a extends BackendResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BackendResponse.Status f5775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5776b;

    public a(BackendResponse.Status status, long j10) {
        if (status == null) {
            throw new NullPointerException("Null status");
        }
        this.f5775a = status;
        this.f5776b = j10;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    public final long a() {
        return this.f5776b;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    public final BackendResponse.Status b() {
        return this.f5775a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BackendResponse)) {
            return false;
        }
        BackendResponse backendResponse = (BackendResponse) obj;
        return this.f5775a.equals(backendResponse.b()) && this.f5776b == backendResponse.a();
    }

    public final int hashCode() {
        int iHashCode = (this.f5775a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f5776b;
        return iHashCode ^ ((int) ((j10 >>> 32) ^ j10));
    }

    public final String toString() {
        return "BackendResponse{status=" + this.f5775a + ", nextRequestWaitMillis=" + this.f5776b + "}";
    }
}
