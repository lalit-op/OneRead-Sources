package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8R, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8R {
    public static String A00;
    public static byte[] A01;
    public static String[] A02 = {"Qr1EFu0kx1tI01867m6ODqfSZ9SwtWDI", "3TYgkAWbIjP9kMvunjr7VwfmqgOZ7ZQ4", "kyx9q1x7DLL5BxK3faNs604Sw4dxbCMr", "cJW9lkVABx2P1Kp63XktrUnlRFV2zQAL", "nhxLXaLaMxGTsXNVJcvnwyCHZZV2RS3H", "y9xLyKazRl3zNBUnfIZmAOMjGK0AXhl4", "DTEqb4TbXnNBCaxA5atVnYK0pSb9DMUi", "fZvghiN"};
    public static final AtomicBoolean A03;
    public static final AtomicReference<String> A04;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 19);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A01 = new byte[]{76, Field.IMPORT, 42, Field.DDEAUTO, Field.DDE, 34, Field.INCLUDEPICTURE, Field.DDE, 25, 8, 5, 9, 2, 15, 9, 34, 9, 24, Field.NUMWORDS, 3, 30, 7, 42, 3, 30, Field.DDE, 2, 8, 30, 3, 5, 8, Field.CONTROL, 42, Field.DDEAUTO, Field.BARCODE, 34, Field.INCLUDEPICTURE, Field.FORMCHECKBOX, Field.CONTROL, 42, Field.DDEAUTO, Field.DDE, 58, Field.INCLUDEPICTURE, Field.ADDIN, 44, Field.DATA, Field.DATA, 60, Field.FILESIZE, 101, 24, Field.NUMCHARS, 18, 29, 113, 30, 99, 103, 118, 115, 10, 32, 36, Field.FILLIN, 36, Field.TOA, 16, 20, 0, 5, 121, Field.GREETINGLINE, Field.FORMCHECKBOX, Field.ADDIN, 64, Field.HTMLCONTROL, Field.SECTIONPAGES, Field.SECTIONPAGES, 20, Field.GLOSSARY, 42, Field.GLOSSARY, Field.DDEAUTO, Field.AUTONUM, Field.GLOSSARY, 1, 24, 20, 22, Field.DOCPROPERTY, 29, 26, 24, 30, 25, 20, 20, 16, Field.DOCPROPERTY, 26, 31, 8, Field.DOCPROPERTY, 18, 21, 15, 30, 9, 21, 26, 23, Field.DOCPROPERTY, 14, 26, Field.AUTONUMLGL, Field.IMPORT, 60, Field.IMPORT, 32, 59, Field.EQ, Field.EQ, Field.DDE, Field.DDE, 41, 119, 56, Field.USERADDRESS, 60, Field.IMPORT, Field.DDE, Field.ASK, 32, Field.AUTONUM, 33, 12, Field.GOTOBUTTON, Field.AUTONUMOUT, Field.AUTONUM, 61, Field.FILLIN, 60, 58, 44, 59, 22, Field.DATA, Field.DDEAUTO, 44, Field.FILLIN, 61, 22, Field.PAGEREF, Field.DATA, 58, 61, 22, 59, 44, Field.GLOSSARY, 59, 44, 58, 33, 48, 34, Field.PAGEREF, 24, Field.EQ, Field.DDEAUTO, 34, 48};
    }

    static {
        A08();
        A00 = A00(80, 7, 82);
        A03 = new AtomicBoolean();
        A04 = new AtomicReference<>();
    }

    @TargetApi(17)
    @VisibleForTesting
    public static String A01(C7N c7n) {
        return WebSettings.getDefaultUserAgent(c7n);
    }

    @Nullable
    @SuppressLint({"CatchGeneralException"})
    public static String A02(final C7N c7n) {
        FutureTask futureTask = new FutureTask(new Callable<String>() { // from class: com.facebook.ads.redexgen.X.8Q
            /* JADX INFO: Access modifiers changed from: private */
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final String call() {
                String browserUserAgent = (String) C8R.A04.get();
                if (browserUserAgent != null) {
                    return browserUserAgent;
                }
                WebView webView = new WebView(c7n.getApplicationContext());
                webView.setWebViewClient(new WebViewClient() { // from class: com.facebook.ads.redexgen.X.8P
                    @Override // android.webkit.WebViewClient
                    @RequiresApi(api = 26)
                    public final boolean onRenderProcessGone(WebView webView2, RenderProcessGoneDetail renderProcessGoneDetail) {
                        N0.A02(C04347s.A2g);
                        return true;
                    }
                });
                String userAgentString = webView.getSettings().getUserAgentString();
                webView.destroy();
                if (userAgentString != null) {
                    C8R.A04.set(userAgentString);
                }
                return userAgentString;
            }
        });
        for (int i10 = 0; i10 < 3; i10++) {
            LF.A00(futureTask);
            try {
                return (String) futureTask.get();
            } catch (Throwable th2) {
                A09(c7n, th2);
                SystemClock.sleep(500L);
            }
        }
        return null;
    }

    public static String A03(C7N c7n, AnonymousClass82 anonymousClass82) {
        String strA07 = anonymousClass82.A07();
        if (TextUtils.isEmpty(strA07)) {
            boolean andSet = A03.getAndSet(true);
            String[] strArr = A02;
            if (strArr[4].charAt(26) != strArr[3].charAt(26)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[1] = "SlGltdwaGCQXXY2U2bjZ1NfeES9SOW6r";
            strArr2[0] = "AnJMWH4pc3dV3Xqon1tLsffrk7nZCcYt";
            if (!andSet) {
                InterfaceC04337r interfaceC04337rA07 = c7n.A07();
                int i10 = C04347s.A1Z;
                String bundle = A00(73, 7, 29);
                C04357t c04357t = new C04357t(bundle);
                String bundle2 = A00(ShapeTypes.ACCENT_BORDER_CALLOUT_3, 7, 65);
                interfaceC04337rA07.A9C(bundle2, i10, c04357t);
            }
        }
        return strA07;
    }

    @Nullable
    @SuppressLint({"CatchGeneralException"})
    public static String A04(C7N c7n, boolean z10) {
        if (c7n == null) {
            return A00;
        }
        if (z10) {
            return System.getProperty(A00(ShapeTypes.RIBBON_2, 10, 74));
        }
        String str = A04.get();
        if (str != null) {
            return str;
        }
        long spUserAgentRefresh = IJ.A01(c7n);
        String strA00 = A00(ShapeTypes.FLOW_CHART_CONNECTOR, 23, 90);
        String strA01 = A00(ShapeTypes.FLOW_CHART_DECISION, 10, 64);
        String strA02 = A00(88, 28, 104);
        if (spUserAgentRefresh > 0) {
            String browserUserAgent = ProcessUtils.getProcessSpecificName(strA02, c7n);
            SharedPreferences sharedPreferences = c7n.getSharedPreferences(browserUserAgent, 0);
            String string = sharedPreferences.getString(strA01, null);
            long j10 = sharedPreferences.getLong(strA00, 0L);
            if (!TextUtils.isEmpty(string) && System.currentTimeMillis() - j10 < spUserAgentRefresh) {
                A04.set(string);
                return string;
            }
        }
        String strA03 = null;
        if (Build.VERSION.SDK_INT >= 17) {
            try {
                strA03 = A01(c7n);
                A04.set(strA03);
            } catch (Throwable th2) {
                A09(c7n, th2);
            }
        }
        if (strA03 == null) {
            strA03 = A02(c7n);
        }
        if (strA03 == null) {
            return A00;
        }
        String[] strArr = A02;
        String str2 = strArr[4];
        String browserUserAgent2 = strArr[3];
        if (str2.charAt(26) != browserUserAgent2.charAt(26)) {
            throw new RuntimeException();
        }
        A02[7] = "Kvz6zSF";
        if (spUserAgentRefresh > 0) {
            SharedPreferences sharedPreferences2 = c7n.getSharedPreferences(ProcessUtils.getProcessSpecificName(strA02, c7n), 0);
            sharedPreferences2.edit().putString(strA01, A04.get()).apply();
            sharedPreferences2.edit().putLong(strA00, System.currentTimeMillis()).apply();
        }
        return strA03;
    }

    public static String A05(AnonymousClass82 anonymousClass82, C7N c7n) {
        if (IJ.A04(c7n)) {
            return A00(63, 5, ShapeTypes.WEDGE_RECT_CALLOUT) + A03(c7n, anonymousClass82) + A00(39, 6, ShapeTypes.VERTICAL_SCROLL) + anonymousClass82.A06() + A00(45, 6, ShapeTypes.CLOUD) + anonymousClass82.A04() + A00(38, 1, 111);
        }
        return A00(0, 0, 40);
    }

    public static String A06(AnonymousClass82 anonymousClass82, C7N c7n, boolean z10) {
        return A04(c7n, z10) + A00(0, 38, ShapeTypes.VERTICAL_SCROLL) + c7n.A04().A7z() + A00(57, 6, 54) + AnonymousClass82.A03 + A00(38, 1, 111) + A05(anonymousClass82, c7n) + A00(68, 5, 69) + c7n.A04().A80() + A00(51, 6, 77) + Locale.getDefault().toString() + A00(87, 1, 79);
    }

    public static void A09(C7N c7n, Throwable th2) {
        c7n.A07().A9C(A00(ShapeTypes.ACTION_BUTTON_BACK_PREVIOUS, 8, 84), C04347s.A2f, new C04357t(th2));
    }
}
