package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.AdError;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZS implements AnonymousClass14 {
    public static byte[] A02;
    public static String[] A03 = {"gOGPE1XGqnroAJihU7XGAfTAdWa21jWC", "Kcs30m2Uc1eFMAQARd2pOhOOSRswugkg", "xkwB", "vFLx4ryI8nKhSFQKGVnAMH5qObxMihWN", "NnwKyO2XMzRH0BXfVduboZ9DAJ5a5svW", "U3uRLxNZuwH", "U9y6Wp3Jad2LD1", "sOAhAPVwmiqriGnbgM61Uai8lTIQh97W"};
    public final /* synthetic */ C0580Eb A00;
    public final /* synthetic */ Runnable A01;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 97);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{Field.DOCPROPERTY, Field.FORMDROPDOWN, 82, 4, Field.FORMDROPDOWN, Field.CONTROL, Field.ADVANCE, Field.DOCPROPERTY, 112, Field.FORMCHECKBOX, Field.DOCPROPERTY, Field.INCLUDEPICTURE, 80, Field.FORMTEXT, Field.FORMCHECKBOX, Field.FORMTEXT, 2, 116, Field.MERGESEQ, Field.FORMTEXT, Field.FORMCHECKBOX, 77, 2, Field.MERGESEQ, Field.AUTOTEXT, 82, 80, Field.FORMCHECKBOX, Field.ADDIN, Field.ADDIN, Field.MERGESEQ, 77, 76, 2, Field.INCLUDETEXT, Field.MERGESEQ, 80, Field.FORMCHECKBOX, Field.FORMTEXT, Field.FORMTEXT, Field.FORMCHECKBOX, 123, 76, Field.GREETINGLINE, Field.NOTEREF, Field.HTMLCONTROL, 77, 76, 77, 127, 64, 77, 76, Field.FORMTEXT, 104, 77, 101, Field.FORMTEXT, 78, 78, 64, Field.FORMCHECKBOX, 78, 96, Field.INCLUDETEXT, Field.AUTOTEXTLIST, Field.HTMLCONTROL, 76, Field.LISTNUM, Field.LISTNUM, 64, Field.FORMTEXT, Field.FORMCHECKBOX};
    }

    static {
        A01();
    }

    public ZS(C0580Eb c0580Eb, Runnable runnable) {
        this.A00 = c0580Eb;
        this.A01 = runnable;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass14
    public final void ACN(AbstractC1128Zw abstractC1128Zw) {
        this.A00.A06.A06();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass14
    public final void ACO(AbstractC1128Zw abstractC1128Zw) {
        this.A00.A06.A07();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass14
    public final void ACP(AbstractC1128Zw abstractC1128Zw) {
        this.A00.A06.A0C();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass14
    public final void ACQ(AbstractC1128Zw abstractC1128Zw) {
        this.A00.A0E().removeCallbacks(this.A01);
        C0580Eb c0580Eb = this.A00;
        c0580Eb.A01 = abstractC1128Zw;
        c0580Eb.A0H();
        this.A00.A06.A0F(abstractC1128Zw);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass14
    public final void ACR(AbstractC1128Zw abstractC1128Zw) {
        JO.A05(A00(39, 34, 72), A00(8, 31, 67), A00(0, 8, 7));
        this.A00.A06.A0D();
        this.A00.A0K();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass14
    public final void ACS(AbstractC1128Zw abstractC1128Zw) {
        this.A00.A06.A08();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass14
    public final void ACT(AbstractC1128Zw abstractC1128Zw, AdError adError) {
        this.A00.A0E().removeCallbacks(this.A01);
        this.A00.A0B.A0E().A4c(adError.getErrorCode(), adError.getErrorMessage());
        if (AdError.AD_PRESENTATION_ERROR.equals(adError) && IK.A1P(this.A00.A0B)) {
            this.A00.A06.A0G(JA.A00(AdErrorType.AD_PRESENTATION_ERROR));
        } else {
            AdError adError2 = AdError.NO_FILL;
            if (A03[2].length() != 4) {
                throw new RuntimeException();
            }
            A03[2] = "s57s";
            if (adError2.equals(adError)) {
                this.A00.A06.A0G(JA.A00(AdErrorType.NO_FILL));
            } else {
                this.A00.A06.A0G(JA.A00(AdErrorType.INTERNAL_ERROR));
            }
        }
        this.A00.A0M(abstractC1128Zw);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass14
    public final void onRewardedVideoActivityDestroyed() {
        this.A00.A06.A09();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass14
    public final void onRewardedVideoClosed() {
        this.A00.A06.A0A();
    }
}
