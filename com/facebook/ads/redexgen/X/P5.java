package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.AdSettings;
import com.facebook.ads.RewardData;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class P5 {
    public static byte[] A05;
    public static String[] A06 = {"4IoXmskrHF1p6dXqKQn3apqXXvi8", "1tZtBqJSVjxeNtOdqegUYYfHC8", "yIG7nuwjW", "6uVpGgk4XMyp6iT3bnZwHJmMch5uofQt", "GVQj", "RdXauxF0SpMDtL", "yOCZ", "m5Wr6psr3K5zQ"};
    public Executor A00 = LQ.A06;
    public final C1059Xc A01;
    public final InterfaceC0759Lj A02;
    public final MC A03;

    @Nullable
    public final String A04;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 42);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        byte[] bArr = {99, 114, 114, 107, 102, 104, 116, 116, 112, 115, 58, Field.GLOSSARY, Field.GLOSSARY, 119, 119, 119, Field.DDEAUTO, Field.PAGEREF, 115, Field.DDEAUTO, 102, 97, 99, 101, 98, 111, 111, 107, Field.DDEAUTO, 99, 111, 109, Field.GLOSSARY, 97, 117, 100, 105, 101, 110, 99, 101, Field.SHAPE, 110, 101, 116, 119, 111, 114, 107, Field.GLOSSARY, 115, 101, 114, 118, 101, 114, Field.SHAPE, 115, 105, 100, 101, Field.SHAPE, 114, 101, 119, 97, 114, 100, 76, 80, 80, Field.ADVANCE, Field.CONTROL, 30, 11, 11, Field.FORMDROPDOWN, Field.FORMDROPDOWN, Field.FORMDROPDOWN, 10, Field.SECTIONPAGES, Field.FILESIZE, Field.FORMCHECKBOX, Field.SECTION, Field.FORMTEXT, Field.MERGESEQ, Field.MERGESEQ, Field.AUTOTEXT, 10, Field.FORMCHECKBOX, Field.MERGESEQ, Field.TOA, 11, Field.FILESIZE, Field.ADDIN, 64, 77, Field.SECTION, 74, Field.FORMCHECKBOX, Field.SECTION, 123, 74, Field.SECTION, 80, Field.FORMDROPDOWN, Field.MERGESEQ, 86, Field.AUTOTEXT, 11, Field.CONTROL, Field.SECTION, 86, 82, Field.SECTION, 86, 123, Field.CONTROL, 77, 64, Field.SECTION, 123, 86, Field.SECTION, Field.FORMDROPDOWN, Field.FILESIZE, 86, 64, Field.INCLUDEPICTURE, 80, 120, 124, 97, 108, 97, 100, 120, 117};
        String[] strArr = A06;
        if (strArr[4].length() != strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[0] = "UxdDTxCBISRzTQMngmIIdhyBS5kV";
        strArr2[5] = "aUHRRDOUc27Pb9";
        A05 = bArr;
    }

    static {
        A04();
    }

    public P5(C1059Xc c1059Xc, MC mc, @Nullable String str, InterfaceC0759Lj interfaceC0759Lj) {
        this.A01 = c1059Xc;
        this.A03 = mc;
        this.A04 = str;
        this.A02 = interfaceC0759Lj;
    }

    @Nullable
    public static String A03(@Nullable RewardData rewardData, String str, String str2) {
        String urlPrefix;
        if (rewardData != null) {
            String serverSideProxyURL = AdSettings.getUrlPrefix();
            if (serverSideProxyURL == null || serverSideProxyURL.isEmpty()) {
                urlPrefix = A02(68, 60, 14);
            } else {
                String urlPrefix2 = A02(5, 63, 42);
                urlPrefix = String.format(Locale.US, urlPrefix2, serverSideProxyURL);
            }
            Uri uriA00 = KT.A00(urlPrefix);
            Uri.Builder uriBuilder = new Uri.Builder();
            String urlPrefix3 = uriA00.getScheme();
            uriBuilder.scheme(urlPrefix3);
            String urlPrefix4 = uriA00.getAuthority();
            uriBuilder.authority(urlPrefix4);
            String urlPrefix5 = uriA00.getPath();
            uriBuilder.path(urlPrefix5);
            String urlPrefix6 = uriA00.getQuery();
            uriBuilder.query(urlPrefix6);
            String urlPrefix7 = uriA00.getFragment();
            uriBuilder.fragment(urlPrefix7);
            String userID = rewardData.getUserID();
            String urlPrefix8 = A02(ShapeTypes.FLOW_CHART_INPUT_OUTPUT, 4, 59);
            uriBuilder.appendQueryParameter(urlPrefix8, userID);
            String currency = rewardData.getCurrency();
            String urlPrefix9 = A02(128, 2, 25);
            uriBuilder.appendQueryParameter(urlPrefix9, currency);
            String urlPrefix10 = A02(ShapeTypes.DOUBLE_WAVE, 4, 34);
            uriBuilder.appendQueryParameter(urlPrefix10, str);
            String urlPrefix11 = A02(0, 5, 40);
            uriBuilder.appendQueryParameter(urlPrefix11, str2);
            String urlPrefix12 = uriBuilder.build().toString();
            return urlPrefix12;
        }
        return null;
    }

    public final void A05() {
        if (!TextUtils.isEmpty(this.A04)) {
            AsyncTaskC0879Qa asyncTaskC0879Qa = new AsyncTaskC0879Qa(this.A01, new HashMap());
            asyncTaskC0879Qa.A07(new RI(this));
            asyncTaskC0879Qa.executeOnExecutor(this.A00, this.A04);
        }
    }
}
