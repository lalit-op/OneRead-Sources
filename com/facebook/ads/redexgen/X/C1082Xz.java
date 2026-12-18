package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.NativeAdBase;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1082Xz implements InterfaceC02911s {
    public static byte[] A03;
    public C5W A00;
    public C1059Xc A01;
    public final NativeAdBase.MediaCacheFlag A02;

    static {
        A03();
    }

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 87);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{59, Field.AUTONUMOUT, 33, 60, Field.QUOTE, 48, 100, 127, 122, 127, 126, 102, 127};
    }

    public C1082Xz(C5W c5w, C1059Xc c1059Xc, NativeAdBase.MediaCacheFlag mediaCacheFlag) {
        this.A00 = c5w;
        this.A01 = c1059Xc;
        this.A02 = mediaCacheFlag;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02911s
    public final void AAv(JA ja2) {
        C0719Js.A00(new Y2(this, ja2));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02911s
    public final void ABq(List<C1139a7> list) {
        C6M manager = new C6M(this.A01);
        String firstRequestId = A02(6, 7, 70);
        for (C1139a7 c1139a7 : list) {
            if (A02(6, 7, 70).equals(firstRequestId)) {
                firstRequestId = c1139a7.A0G();
            }
            if (this.A02.equals(NativeAdBase.MediaCacheFlag.ALL)) {
                if (c1139a7.A0E().A0G() != null) {
                    manager.A0b(new C6K(c1139a7.A0E().A0G().getUrl(), c1139a7.A0E().A0G().getHeight(), c1139a7.A0E().A0G().getWidth(), c1139a7.A0G(), A02(0, 6, 2)));
                }
                if (c1139a7.A0E().A0F() != null) {
                    manager.A0b(new C6K(c1139a7.A0E().A0F().getUrl(), c1139a7.A0E().A0F().getHeight(), c1139a7.A0E().A0F().getWidth(), c1139a7.A0G(), A02(0, 6, 2)));
                }
                if (!TextUtils.isEmpty(c1139a7.A0E().A0d())) {
                    manager.A0a(new C6I(c1139a7.A0E().A0d(), c1139a7.A0G(), A02(0, 6, 2), c1139a7.A0E().A0A()));
                }
            }
        }
        manager.A0W(new Y0(this, list), new C6F(firstRequestId, A02(0, 6, 2)));
    }
}
