package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3f, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C03293f {
    public static final InterfaceC03283e A01;
    public final Object A00;

    static {
        if (Build.VERSION.SDK_INT >= 19) {
            A01 = new ED();
        } else if (Build.VERSION.SDK_INT >= 16) {
            A01 = new EE();
        } else {
            A01 = new C1091Yi();
        }
    }

    public C03293f() {
        this.A00 = A01.A9t(this);
    }

    public C03293f(Object obj) {
        this.A00 = obj;
    }

    @Nullable
    public final C03273d A00(int i10) {
        return null;
    }

    @Nullable
    public final C03273d A01(int i10) {
        return null;
    }

    public final Object A02() {
        return this.A00;
    }

    @Nullable
    public final List<C03273d> A03(String str, int i10) {
        return null;
    }

    public final boolean A04(int i10, int i11, Bundle bundle) {
        return false;
    }
}
