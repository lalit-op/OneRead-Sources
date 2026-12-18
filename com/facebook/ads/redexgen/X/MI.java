package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.facebook.ads.NativeAdLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class MI {
    public static String[] A00 = {"Mh7OQPY25mJ4xZdJdnJU4lIWxnSb2W80", "uMvQGqYS2R9kLiwAhxbB5gyg9uPLoFmG", "JD8RnvPxGeaTxsc34jN0O6vhnDfoaLvm", "v", "yiVoJ6", "bh6EDcFJy1WMlrC6ew5uNV", "HsXTYL", "k"};
    public static final int A01 = (int) (Kk.A02 * 200.0f);
    public static final int A03 = (int) (Kk.A02 * 200.0f);
    public static final int A02 = (int) (Kk.A02 * 50.0f);

    public static AnonymousClass10 A00(@Nullable NativeAdLayout nativeAdLayout) {
        if (nativeAdLayout == null) {
            return AnonymousClass10.A05;
        }
        if (A03(nativeAdLayout)) {
            return AnonymousClass10.A06;
        }
        return AnonymousClass10.A04;
    }

    @Nullable
    public static MH A01(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, String str, @Nullable NativeAdLayout nativeAdLayout) {
        if (nativeAdLayout == null) {
            return null;
        }
        int h10 = nativeAdLayout.getWidth();
        int w10 = nativeAdLayout.getHeight();
        int i10 = A01;
        if (h10 >= i10 && w10 >= i10) {
            return new C0949Ss(c1059Xc, interfaceC0677Ia, str);
        }
        if (h10 < A03 || w10 < A02) {
            return null;
        }
        return new C0950St(c1059Xc, interfaceC0677Ia, str);
    }

    public static MH A02(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, String str, C1V c1v, InterfaceC0760Lk interfaceC0760Lk, InterfaceC0759Lj interfaceC0759Lj) {
        return new C0951Su(c1059Xc, interfaceC0677Ia, str, c1v, interfaceC0760Lk, interfaceC0759Lj);
    }

    public static boolean A03(NativeAdLayout nativeAdLayout) {
        int h10 = nativeAdLayout.getWidth();
        int height = nativeAdLayout.getHeight();
        int w10 = A01;
        if (h10 < w10 || height < w10) {
            if (h10 >= A03) {
                int i10 = A02;
                if (A00[5].length() != 22) {
                    throw new RuntimeException();
                }
                A00[5] = "hhrIY4o6fKEkU42z4UVpb3";
                if (height < i10) {
                }
            }
            return true;
        }
        return false;
    }
}
