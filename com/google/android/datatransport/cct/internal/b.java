package com.google.android.datatransport.cct.internal;

/* JADX INFO: loaded from: classes.dex */
public final class b extends ClientInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClientInfo.ClientType f5770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i8.a f5771b;

    public b(ClientInfo.ClientType clientType, i8.a aVar) {
        this.f5770a = clientType;
        this.f5771b = aVar;
    }

    @Override // com.google.android.datatransport.cct.internal.ClientInfo
    public final i8.a a() {
        return this.f5771b;
    }

    @Override // com.google.android.datatransport.cct.internal.ClientInfo
    public final ClientInfo.ClientType b() {
        return this.f5770a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientInfo)) {
            return false;
        }
        ClientInfo clientInfo = (ClientInfo) obj;
        ClientInfo.ClientType clientType = this.f5770a;
        if (clientType != null ? clientType.equals(clientInfo.b()) : clientInfo.b() == null) {
            i8.a aVar = this.f5771b;
            i8.a aVarA = clientInfo.a();
            if (aVar == null) {
                if (aVarA == null) {
                    return true;
                }
            } else if (aVar.equals(aVarA)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        ClientInfo.ClientType clientType = this.f5770a;
        int iHashCode = ((clientType == null ? 0 : clientType.hashCode()) ^ 1000003) * 1000003;
        i8.a aVar = this.f5771b;
        return (aVar != null ? aVar.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "ClientInfo{clientType=" + this.f5770a + ", androidClientInfo=" + this.f5771b + "}";
    }
}
