package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5m, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C03865m {
    public static byte[] A07;
    public static String[] A08 = {"QC6ROF3GbFPL6U2BchtfuOIlWA", "mAXyphBg0ZoA2", "nmk1i7vNQUMlLTVPnMJLcVhB6M", "xf2dPS9SncVtV17kxTxgHOfrSuJpis3", "Y24xgR3", "pU5dMF2zEzzc2yzou8JPWDE5BQxzeO1x", "dnQEZ1usH0f6s5VsA3sVBX2XHmBfQenJ", "5qnsTvKOcggfe9NlhRnI8aAzom1PIzJ"};
    public final Handler A00;
    public final InterfaceC03855l A01;
    public final C6M A02;
    public final String A03;
    public final String A04;
    public final JSONObject A05;
    public final boolean A06;

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 52);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A07 = new byte[]{Field.NOTEREF, Field.LISTNUM, Field.LISTNUM, 76, Field.ADDRESSBLOCK, Field.LISTNUM, 78, Field.SECTION, Field.INCLUDETEXT, 77, 105, 109, 97, 103, 101, 0, 31, 18, 19, 25};
    }

    static {
        A07();
    }

    public C03865m(C6M c6m, JSONObject jSONObject, String str, String str2, boolean z10, InterfaceC03855l interfaceC03855l) {
        this.A02 = c6m;
        this.A05 = jSONObject;
        this.A03 = str;
        this.A04 = str2;
        this.A06 = z10 && A0A(this.A05);
        this.A01 = interfaceC03855l;
        this.A00 = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09(boolean z10, C03845k c03845k) {
        String strA03 = A03(6, 4, 28);
        String strA04 = A03(15, 5, 66);
        String strA05 = A03(10, 5, 52);
        if (z10) {
            boolean zEquals = strA05.equals(c03845k.A02);
            if (A08[6].charAt(22) == 'q') {
                throw new RuntimeException();
            }
            String[] strArr = A08;
            strArr[3] = "Ngd5gA2SMQ4Pqx2mjoy1oHjbJUKCicI";
            strArr[7] = "LorLYeRbgteEMpgZiQ82pTGbH7n24yI";
            if (zEquals) {
                this.A02.A0c(new C6K(c03845k.A03, -1, -1, this.A04, this.A03));
                return;
            } else if (strA04.equals(c03845k.A02)) {
                this.A02.A0Z(new C6I(c03845k.A03, this.A04, this.A03));
                return;
            } else {
                if (!strA03.equals(c03845k.A02)) {
                    return;
                }
                this.A02.A0Y(new C6I(c03845k.A03, this.A04, this.A03));
                return;
            }
        }
        if (strA05.equals(c03845k.A02)) {
            this.A02.A0b(new C6K(c03845k.A03, -1, -1, this.A04, this.A03));
        } else if (strA04.equals(c03845k.A02)) {
            this.A02.A0a(new C6I(c03845k.A03, this.A04, this.A03));
        } else {
            if (!strA03.equals(c03845k.A02)) {
                return;
            }
            this.A02.A0X(new C6I(c03845k.A03, this.A04, this.A03));
        }
    }

    public static boolean A0A(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.has(A03(0, 6, 29));
    }

    public final void A0B() {
        if (!this.A06) {
            this.A01.AAE();
        }
        LQ.A06.execute(new C1077Xu(this));
    }
}
