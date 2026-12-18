package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0u, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C02670u {

    @Nullable
    public static C02670u A08;
    public static byte[] A09;
    public static String[] A0A = {"TOlR5WIHpQxnCrBDCJGIvboS5c1GP2eb", "1A072KPTjzB", "BhIKZU0mEosMUOfZes2VT64q11XJ2Uhn", "3eQHzZddeWPmYl0bNsvnb2WjxREMTE8a", "x", "3ukMDhdDleVgfGP2GHVzNRiRwZbG92ZS", "tXOxwX9vQ8QECIpzr41AiGeD6LbiHgO3", "feL0RS1gsJrC9VyxtC"};
    public static final String A0B;
    public boolean A01;
    public final C7N A03;
    public final String A04;
    public final Executor A07;
    public final CountDownLatch A05 = new CountDownLatch(1);
    public final CountDownLatch A06 = new CountDownLatch(1);
    public final C02660t A02 = new C02660t();

    @Nullable
    public String A00 = null;

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 69);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        byte[] bArr = {114, 115, 97, 10, 31, Field.SECTION, Field.INCLUDETEXT, Field.FORMDROPDOWN, 99, Field.SECTION, 80, 80, Field.TOA, 78, Field.FORMCHECKBOX, 105, 78, Field.FORMTEXT, Field.AUTOTEXT, 14, Field.ADVANCE, Field.HYPERLINK, Field.ADVANCE, 1, 3, 18, 18, 7, 6, Field.QUOTE, 6, 17, 76, 22, 26, 22, Field.PAGEREF, Field.EQ, Field.ASK, Field.GOTOBUTTON, Field.AUTONUM, Field.ASK, Field.DDE, 32, 58, Field.NUMCHARS, 32, 34, Field.MACROBUTTON, Field.MACROBUTTON, 42, Field.DDE, 36};
        if (A0A[0].charAt(25) == 's') {
            throw new RuntimeException();
        }
        A0A[6] = "ekiMbk44dvQ4iEpOly1MsU0Tkyq5eij5";
        A09 = bArr;
    }

    static {
        A09();
        A0B = C02670u.class.getSimpleName();
    }

    @VisibleForTesting
    public C02670u(C7N c7n, boolean z10, Executor executor, String str) {
        this.A03 = c7n.A01();
        this.A04 = str;
        this.A07 = executor;
        if (z10) {
            A0A();
        }
    }

    public static synchronized C02670u A01(C7N c7n) {
        if (A08 == null) {
            A08 = new C02670u(c7n, true, LQ.A06, A03(0, 0, 103));
        }
        return A08;
    }

    private String A04(String str) {
        String strA03 = A03(0, 0, 103);
        try {
            synchronized (this) {
                File file = new File(this.A03.getFilesDir(), str);
                if (file.exists() && file.length() > 0) {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    byte[] data = new byte[(int) file.length()];
                    fileInputStream.read(data);
                    fileInputStream.close();
                    String fileContent = new String(data, A03(0, 5, 98));
                    strA03 = fileContent;
                }
            }
        } catch (FileNotFoundException e4) {
            InterfaceC04337r interfaceC04337rA07 = this.A03.A07();
            int i10 = C04347s.A17;
            C04357t c04357t = new C04357t(e4);
            String fileContent2 = A03(36, 17, 6);
            interfaceC04337rA07.A9C(fileContent2, i10, c04357t);
        } catch (IOException e10) {
            InterfaceC04337r interfaceC04337rA08 = this.A03.A07();
            int i11 = C04347s.A19;
            C04357t c04357t2 = new C04357t(e10);
            String fileContent3 = A03(36, 17, 6);
            interfaceC04337rA08.A9C(fileContent3, i11, c04357t2);
        }
        return strA03;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07() {
        String strA03 = A03(36, 17, 6);
        try {
            this.A02.A08(A04(this.A04 + A03(23, 13, 39)));
            this.A02.A0A(A04(A03(5, 18, 101)));
        } catch (C04357t e4) {
            A0M();
            this.A03.A07().A9C(strA03, C04347s.A18, e4);
        } catch (JSONException e10) {
            A0M();
            this.A03.A07().A9C(strA03, C04347s.A1A, new C04357t(e10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A08() {
        String adsFrequencyCappingDataList;
        synchronized (this.A02) {
            adsFrequencyCappingDataList = this.A02.A05().toString();
        }
        A0G(A0K(), adsFrequencyCappingDataList);
    }

    @VisibleForTesting
    private final void A0A() {
        this.A07.execute(new C1151aJ(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void A0E(C1P c1p, String str, boolean z10) {
        c1p.A07(z10);
        if (c1p.A08() || c1p.A09()) {
            this.A02.A07(str);
        } else {
            this.A02.A09(str);
        }
    }

    private void A0F(String str) {
        File file = new File(this.A03.getFilesDir(), str);
        if (file.exists()) {
            file.delete();
        }
    }

    private final synchronized void A0G(String str, String str2) {
        A0H(this.A04 + A03(23, 13, 39), str.getBytes());
        A0H(A03(5, 18, 101), str2.getBytes());
    }

    private void A0H(String str, byte[] bArr) {
        try {
            synchronized (this) {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(this.A03.getFilesDir(), str));
                    fileOutputStream.write(bArr);
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (FileNotFoundException e4) {
            this.A03.A07().A9C(A03(36, 17, 6), C04347s.A17, new C04357t(e4));
        } catch (IOException e10) {
            this.A03.A07().A9C(A03(36, 17, 6), C04347s.A19, new C04357t(e10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0J(String str) {
        boolean z10 = false;
        try {
            synchronized (this.A02) {
                z10 = this.A02.A05().get(str) instanceof C1P;
            }
        } catch (JSONException e4) {
            this.A03.A07().A9C(A03(36, 17, 6), C04347s.A1A, new C04357t(e4));
        }
        return z10;
    }

    public final String A0K() {
        return this.A02.A04();
    }

    public final void A0L() {
        if (!this.A01 || this.A00 == null) {
            return;
        }
        this.A07.execute(new C1148aG(this, this.A00));
    }

    public final synchronized void A0M() {
        A0F(this.A04 + A03(5, 18, 101));
        A0F(this.A04 + A03(23, 13, 39));
    }

    public final void A0N(String str) {
        if (!this.A01) {
            return;
        }
        this.A00 = str;
        this.A07.execute(new C1149aH(this, str));
    }

    public final void A0O(JSONObject jSONObject) {
        this.A01 = IK.A12(this.A03);
        if (!this.A01) {
            return;
        }
        this.A07.execute(new C1150aI(this, jSONObject));
    }
}
