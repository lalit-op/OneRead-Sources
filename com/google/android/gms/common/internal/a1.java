package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Uri f7245e = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7248c;
    public final boolean d;

    public a1(String str, int i10, String str2, boolean z10) {
        l.e(str);
        this.f7246a = str;
        l.e(str2);
        this.f7247b = str2;
        this.f7248c = i10;
        this.d = z10;
    }

    public final Intent a(Context context) {
        Bundle bundleCall;
        Intent intent = null;
        String str = this.f7246a;
        if (str == null) {
            return new Intent().setComponent(null);
        }
        if (this.d) {
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", str);
            try {
                bundleCall = context.getContentResolver().call(f7245e, "serviceIntentCall", (String) null, bundle);
            } catch (IllegalArgumentException e4) {
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e4.toString()));
                bundleCall = null;
            }
            intent = bundleCall != null ? (Intent) bundleCall.getParcelable("serviceResponseIntentKey") : null;
            if (intent == null) {
                Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(str)));
            }
        }
        return intent != null ? intent : new Intent(str).setPackage(this.f7247b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return k.a(this.f7246a, a1Var.f7246a) && k.a(this.f7247b, a1Var.f7247b) && k.a(null, null) && this.f7248c == a1Var.f7248c && this.d == a1Var.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7246a, this.f7247b, null, Integer.valueOf(this.f7248c), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        String str = this.f7246a;
        if (str != null) {
            return str;
        }
        l.h(null);
        throw null;
    }
}
