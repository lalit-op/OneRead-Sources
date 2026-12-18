package com.iab.omid.library.corpmailru.b;

import android.view.View;
import com.iab.omid.library.corpmailru.adsession.FriendlyObstructionPurpose;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.corpmailru.e.a f8675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f8677c;
    private final String d;

    public c(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f8675a = new com.iab.omid.library.corpmailru.e.a(view);
        this.f8676b = view.getClass().getCanonicalName();
        this.f8677c = friendlyObstructionPurpose;
        this.d = str;
    }

    public com.iab.omid.library.corpmailru.e.a a() {
        return this.f8675a;
    }

    public String b() {
        return this.f8676b;
    }

    public FriendlyObstructionPurpose c() {
        return this.f8677c;
    }

    public String d() {
        return this.d;
    }
}
