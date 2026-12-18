package com.google.firebase.storage;

import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements Comparable<g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f8598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f8599b;

    public g(Uri uri, b bVar) {
        com.google.android.gms.common.internal.l.a("storageUri cannot be null", uri != null);
        com.google.android.gms.common.internal.l.a("FirebaseApp cannot be null", bVar != null);
        this.f8598a = uri;
        this.f8599b = bVar;
    }

    public final ve.e a() {
        this.f8599b.getClass();
        return new ve.e(this.f8598a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(g gVar) {
        return this.f8598a.compareTo(gVar.f8598a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return ((g) obj).toString().equals(toString());
        }
        return false;
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("gs://");
        Uri uri = this.f8598a;
        sb2.append(uri.getAuthority());
        sb2.append(uri.getEncodedPath());
        return sb2.toString();
    }
}
