package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.AdError;
import com.facebook.ads.S2SRewardedVideoAdExtendedListener;
import com.google.android.exoplayer2.PlaybackException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Z8 extends AnonymousClass25 implements S2SRewardedVideoAdExtendedListener {
    public static byte[] A02;
    public final ZF A00;
    public final AnonymousClass24 A01;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 24);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{103, 96, 122, 113, 107, 124, 124, 97, 124, 113, 109, 97, 106, 107, 113, 101, 107, 119, 34, Field.PAGEREF, Field.BARCODE, Field.AUTONUMOUT, Field.SYMBOL, 61, Field.AUTONUMOUT, 61, 34, Field.GLOSSARY, Field.DDEAUTO, 36, Field.AUTONUMOUT, Field.GLOSSARY, Field.USERADDRESS, Field.SYMBOL, 42, Field.BARCODE, 34, 36, Field.PAGEREF, Field.AUTONUMOUT, 32, Field.DDEAUTO, Field.GOTOBUTTON, Field.USERADDRESS, 61, 60, Field.AUTONUMLGL, Field.DDE, 59, 60, 36, Field.MACROBUTTON, Field.USERADDRESS, 59, Field.AUTONUM, Field.MACROBUTTON, Field.ASK, 59, 61, 60, Field.DDE, Field.ASK, 59, Field.BARCODE, Field.IMPORT, Field.DDE, Field.SYMBOL, Field.IMPORT, 43, 74, 77, Field.MERGESEQ, Field.FORMTEXT, Field.BIDIOUTLINE, Field.MERGESEQ, Field.MERGESEQ, 86, Field.MERGESEQ, Field.FORMTEXT, Field.ADVANCE, Field.BIDIOUTLINE, 74, 74, Field.HYPERLINK, Field.GREETINGLINE, Field.BIDIOUTLINE, Field.FORMTEXT, 82, Field.BIDIOUTLINE, 64};
    }

    public Z8(String str, AnonymousClass27 anonymousClass27, ZF zf2, AnonymousClass24 anonymousClass24) {
        super(str, anonymousClass27);
        this.A00 = zf2;
        this.A01 = anonymousClass24;
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdClicked(com.facebook.ads.Ad ad2) {
        super.A00.ABk(2104, super.A01, null);
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdLoaded(com.facebook.ads.Ad ad2) {
        Bundle bundle = new Bundle();
        bundle.putLong(A00(43, 26, 106), this.A00.A0G());
        bundle.putInt(A00(18, 25, ShapeTypes.ACCENT_BORDER_CALLOUT_2), this.A01.A00);
        super.A00.ABk(AdError.BROKEN_MEDIA_ERROR_CODE, super.A01, bundle);
    }

    @Override // com.facebook.ads.AdListener
    public final void onError(com.facebook.ads.Ad ad2, AdError adError) {
        Bundle bundle = new Bundle();
        bundle.putString(A00(69, 21, 1), adError.getErrorMessage());
        bundle.putInt(A00(0, 18, 54), adError.getErrorCode());
        super.A00.ABk(2103, super.A01, bundle);
    }

    @Override // com.facebook.ads.AdListener
    public final void onLoggingImpression(com.facebook.ads.Ad ad2) {
        super.A00.ABk(2105, super.A01, null);
    }

    @Override // com.facebook.ads.S2SRewardedVideoAdListener
    public final void onRewardServerFailed() {
        super.A00.ABk(PlaybackException.ERROR_CODE_PARSING_MANIFEST_MALFORMED, super.A01, null);
    }

    @Override // com.facebook.ads.S2SRewardedVideoAdListener
    public final void onRewardServerSuccess() {
        super.A00.ABk(3001, super.A01, null);
    }

    @Override // com.facebook.ads.RewardedVideoAdExtendedListener
    public final void onRewardedVideoActivityDestroyed() {
        super.A00.ABk(2106, super.A01, null);
    }

    @Override // com.facebook.ads.RewardedVideoAdListener
    public final void onRewardedVideoClosed() {
        super.A00.ABk(2110, super.A01, null);
    }

    @Override // com.facebook.ads.RewardedVideoAdListener
    public final void onRewardedVideoCompleted() {
        super.A00.ABk(3000, super.A01, null);
    }
}
