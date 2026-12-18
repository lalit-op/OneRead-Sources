package com.facebook.ads.redexgen.X;

import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.AdSettings;
import com.facebook.ads.AdSize;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ZU implements Jc {
    public static byte[] A0E;
    public static String[] A0F = {"Um", "5O6Pi5UhekEiJBNtL2", "ByBiFstlzS", "VNZICTTmM6bBZ", "I3ykA2cHAONkN", "xnUs6VMzToWHuFoC", "Qkjm3fg24P6DD7pmZ7L4neN1zLjqdukp", "LFB8Dcv49A6aPeUL"};

    @Nullable
    public InterfaceC02911s A00;
    public C8A A01;

    @Nullable
    public String A02;
    public boolean A03;
    public final int A04;
    public final Handler A05;

    @Nullable
    public final AdSize A06;
    public final C02650s A07;
    public final C1059Xc A08;
    public final InterfaceC0677Ia A09;
    public final JF A0A;
    public final C0705Jd A0B;
    public final Runnable A0C;
    public final String A0D;

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A0F[2].length() != 10) {
                throw new RuntimeException();
            }
            A0F[1] = "uoxYJqIRleds8fPMMv";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 87);
            i13++;
        }
    }

    public static void A05() {
        byte[] bArr = {64, Field.SECTION, -14, Field.SECTIONPAGES, Field.USERADDRESS, Field.MACROBUTTON, Field.AUTONUMLGL, Field.IMPORT, Field.BARCODE, Field.IMPORT, 64, Field.FORMTEXT, -14, 59, 64, -14, Field.INCLUDETEXT, Field.IMPORT, Field.FILESIZE, Field.SECTIONPAGES, Field.SECTION, 64, Field.FILESIZE, Field.IMPORT};
        if (A0F[0].length() != 2) {
            throw new RuntimeException();
        }
        A0F[1] = "dKV76OJFyRmVPWeRzZ";
        A0E = bArr;
    }

    static {
        A05();
        LN.A02();
    }

    public ZU(C1059Xc c1059Xc, String str, JF jf2, @Nullable AdSize adSize, int i10) {
        this.A08 = c1059Xc;
        this.A0D = str;
        this.A0A = jf2;
        this.A06 = adSize;
        this.A04 = i10;
        this.A0B = new C0705Jd(this.A08);
        this.A0B.A0P(this);
        this.A07 = new C02650s();
        this.A03 = true;
        this.A05 = new Handler();
        this.A0C = new C0587Ei(this);
        this.A09 = c1059Xc.A09();
        DynamicLoaderFactory.makeLoader(this.A08).getInitApi().onAdLoadInvoked(this.A08);
    }

    private List<C1139a7> A04() {
        C8A c8a = this.A01;
        ArrayList arrayList = new ArrayList(c8a.A02());
        for (AnonymousClass88 anonymousClass88A04 = c8a.A04(); anonymousClass88A04 != null; anonymousClass88A04 = c8a.A04()) {
            InterfaceC02600n interfaceC02600nA00 = this.A07.A00(this.A08, AdPlacementType.NATIVE);
            if (interfaceC02600nA00 != null && interfaceC02600nA00.A7L() == AdPlacementType.NATIVE) {
                C1139a7 nativeAdapter = (C1139a7) interfaceC02600nA00;
                nativeAdapter.A0L(this.A08, new C0588Ej(this, arrayList, nativeAdapter), this.A09, new C02891q(anonymousClass88A04.A04(), c8a.A05(), this.A0D, c8a.A05().A0C()), C0971Tp.A0K());
            }
        }
        return arrayList;
    }

    public final void A06() {
        this.A03 = false;
        this.A05.removeCallbacks(this.A0C);
    }

    public final void A07() {
        try {
            JK jk = new JK(this.A08, null, null, null);
            C1059Xc c1059Xc = this.A08;
            String str = this.A0D;
            AdSize adSize = this.A06;
            this.A0B.A0O(new C0703Ja(c1059Xc, str, adSize != null ? new C0747Kx(adSize.getWidth(), this.A06.getHeight()) : null, this.A0A, null, this.A04, AdSettings.isTestMode(this.A08), AdSettings.isMixedAudience(), jk, L3.A01(IK.A0I(this.A08)), this.A02, null));
        } catch (JB e4) {
            AAv(JA.A02(e4));
        }
    }

    public final void A08(InterfaceC02911s interfaceC02911s) {
        this.A00 = interfaceC02911s;
    }

    public final void A09(String str) {
        this.A02 = str;
    }

    public final boolean A0A() {
        C8A c8a = this.A01;
        return c8a == null || c8a.A0C();
    }

    @Override // com.facebook.ads.redexgen.X.Jc
    public final void AAv(JA ja2) {
        if (this.A03) {
            this.A05.postDelayed(this.A0C, 1800000L);
        }
        InterfaceC02911s interfaceC02911s = this.A00;
        if (A0F[2].length() != 10) {
            throw new RuntimeException();
        }
        A0F[2] = "yGn7NPCZVX";
        if (interfaceC02911s != null) {
            interfaceC02911s.AAv(ja2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.Jc
    public final void ACh(C0959Tc c0959Tc) {
        C8A c8aA00 = c0959Tc.A00();
        if (c8aA00 != null) {
            if (this.A03) {
                long jA0A = c8aA00.A05().A0A();
                if (jA0A == 0) {
                    jA0A = 1800000;
                }
                this.A05.postDelayed(this.A0C, jA0A);
            }
            this.A01 = c8aA00;
            List<C1139a7> listA04 = A04();
            if (this.A00 != null) {
                if (listA04.isEmpty()) {
                    this.A00.AAv(JA.A01(AdErrorType.NO_FILL, A03(0, 0, 68)));
                    return;
                } else {
                    this.A00.ABq(listA04);
                    return;
                }
            }
            return;
        }
        throw new IllegalStateException(A03(0, 24, ShapeTypes.RIBBON_2));
    }
}
