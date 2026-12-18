package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1093Yk implements InterfaceC03313h {
    public final /* synthetic */ EE A00;
    public final /* synthetic */ C03293f A01;

    public C1093Yk(EE ee2, C03293f c03293f) {
        this.A00 = ee2;
        this.A01 = c03293f;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03313h
    public final Object A4G(int i10) {
        C03273d compatInfo = this.A01.A00(i10);
        if (compatInfo == null) {
            return null;
        }
        return compatInfo.A0M();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03313h
    public final List<Object> A5Q(String str, int i10) {
        List<C03273d> listA03 = this.A01.A03(str, i10);
        if (listA03 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int infoCount = listA03.size();
        for (int i11 = 0; i11 < infoCount; i11++) {
            arrayList.add(listA03.get(i11).A0M());
        }
        return arrayList;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03313h
    public final boolean ADR(int i10, int i11, Bundle bundle) {
        return this.A01.A04(i10, i11, bundle);
    }
}
