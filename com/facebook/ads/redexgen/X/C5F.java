package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.Window;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.internal.api.AudienceNetworkActivityApi;
import com.facebook.ads.internal.context.Repairable;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderImpl;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5F, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C5F implements AudienceNetworkActivityApi, Repairable {
    public static byte[] A0O;
    public static String[] A0P = {"6hyfNvrTK6t0uOk4ZUiKTcly4lO9QIT3", "Cx5XWQG9gTlQcsVl0OO6K9WlulTSTZ", "4fLDdlgMQ2q", "AM05mUF2qaDkDYU3MyDNTK", "rN7iVf06fBiMXo1UDWoI2bEJDxOmVmjv", "9bqAz3M9pAQkcUJXzFdGLS", "1D1uNCEUmAwDpqE", "h0QQnxfLOYpp7kAK6sPhgGYv8wQTA65G"};
    public int A00;
    public int A02;
    public long A03;
    public long A04;
    public Intent A05;
    public RelativeLayout A06;
    public EnumC0711Jj A07;

    @Nullable
    public InterfaceC0760Lk A08;
    public MH A09;
    public N8 A0A;

    @Nullable
    public C0848Ov A0B;
    public String A0C;
    public String A0D;

    @Nullable
    public String A0E;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public final AudienceNetworkActivity A0K;
    public final AudienceNetworkActivityApi A0L;
    public final C1059Xc A0M;
    public final List<C5D> A0N = new ArrayList();
    public int A01 = -1;
    public boolean A0F = false;

    public static String A04(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0O, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 111);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0O = new byte[]{-3, Field.ASK, Field.FORMCHECKBOX, Field.INCLUDETEXT, Field.CONTROL, Field.TOA, -36, -11, -24, -23, -13, -20, -89, -5, -10, -89, -16, -11, -19, -20, -7, -89, -3, -16, -20, -2, -37, 0, -9, -20, -89, -19, -7, -10, -12, -89, -16, -11, -5, -20, -11, -5, -89, -10, -7, -89, -6, -24, -3, -20, -21, -48, -11, -6, -5, -24, -11, -22, -20, -38, -5, -24, -5, -20, -12, 1, -14, -12, -10, 7, -4, 9, -4, 7, 12, -44, -35, -38, -42, -33, -27, -59, -32, -36, -42, -33, 1, 13, 11, -52, 4, -1, 1, 3, 0, 13, 13, 9, -52, -1, 2, 17, -52, -1, 2, 16, 3, 14, 13, 16, 18, 7, 12, 5, -52, -28, -25, -20, -25, -15, -26, -3, -33, -30, -3, -16, -29, -18, -19, -16, -14, -25, -20, -27, -3, -28, -22, -19, -11, -32, -20, -22, -85, -29, -34, -32, -30, -33, -20, -20, -24, -85, -34, -31, -16, -85, -26, -21, -15, -30, -17, -16, -15, -26, -15, -26, -34, -23, -85, -34, -32, -15, -26, -13, -26, -15, -10, -36, -31, -30, -16, -15, -17, -20, -10, -30, -31, 15, Field.NUMWORDS, 25, -38, 18, 13, 15, 17, 14, Field.NUMWORDS, Field.NUMWORDS, 23, -38, 13, 16, 31, -38, 21, 26, 32, 17, 30, 31, 32, 21, 32, 21, 13, 24, -38, 16, 21, 31, 25, 21, 31, 31, 17, 16, -23, -11, -13, -76, -20, -25, -23, -21, -24, -11, -11, -15, -76, -25, -22, -7, -76, -17, -12, -6, -21, -8, -7, -6, -17, -6, -17, -25, -14, -76, -22, -17, -7, -10, -14, -25, -1, -21, -22, 16, Field.NUMCHARS, 26, -37, 19, 14, 16, 18, 15, Field.NUMCHARS, Field.NUMCHARS, 24, -37, 14, 17, 32, -37, 22, Field.NUMWORDS, 33, 18, 31, 32, 33, 22, 33, 22, 14, 25, -37, 18, 31, 31, Field.NUMCHARS, 31, Field.AUTONUM, Field.SECTIONPAGES, 64, 1, Field.SYMBOL, Field.AUTONUMOUT, Field.AUTONUM, 56, Field.AUTONUMLGL, Field.SECTIONPAGES, Field.SECTIONPAGES, Field.USERADDRESS, 1, Field.AUTONUMOUT, Field.IMPORT, Field.FORMTEXT, 1, 60, Field.SECTION, Field.FORMCHECKBOX, 56, Field.FILESIZE, Field.FORMTEXT, Field.FORMCHECKBOX, 60, Field.FORMCHECKBOX, 60, Field.AUTONUMOUT, Field.BARCODE, 1, Field.SYMBOL, 60, Field.SECTION, 60, Field.FORMTEXT, 59, Field.GOTOBUTTON, Field.AUTONUMOUT, Field.AUTONUM, Field.FORMCHECKBOX, 60, Field.TOA, 60, Field.FORMCHECKBOX, 76, Field.MERGESEQ, Field.CONTROL, Field.DOCPROPERTY, 22, 78, Field.TOA, Field.MERGESEQ, 77, 74, Field.CONTROL, Field.CONTROL, Field.FORMDROPDOWN, 22, Field.TOA, 76, Field.HTMLCONTROL, 22, Field.ADDIN, 86, Field.BIDIOUTLINE, 77, Field.LISTNUM, Field.HTMLCONTROL, Field.BIDIOUTLINE, Field.ADDIN, Field.BIDIOUTLINE, Field.ADDIN, Field.TOA, Field.ADVANCE, 22, Field.ADDIN, Field.DOCPROPERTY, Field.HYPERLINK, Field.LISTNUM, 77, Field.HTMLCONTROL, Field.HTMLCONTROL, Field.ADDIN, Field.CONTROL, 86, 22, Field.ADVANCE, Field.CONTROL, Field.AUTOTEXT, Field.AUTOTEXT, 77, 76, 42, 59, 42, Field.MACROBUTTON, Field.SYMBOL, Field.INCLUDETEXT, Field.SYMBOL, Field.FORMTEXT, 60, Field.MERGESEQ, 59, Field.SYMBOL, Field.NOTEREF, 61, 15, 7, 6, 11, 3, 22, 11, 17, 16, -26, 3, 22, 3, -7, -11, -22, -20, -18, -10, -18, -9, -3, -46, -19, Field.CONTROL, 86, Field.AUTOTEXTLIST, Field.HTMLCONTROL, Field.AUTOTEXTLIST, Field.NOTEREF, 80, Field.HTMLCONTROL, 76, 78, Field.SECTION, 64, Field.SECTION, Field.SECTIONPAGES, Field.FILESIZE, 74, Field.SECTION, 64, 43, 78, Field.FILESIZE, Field.SECTION, 74, 80, 61, 80, Field.FILESIZE, Field.MERGESEQ, 74, Field.FILLIN, Field.SECTION, Field.DOCPROPERTY, -8, -21, -9, -5, -21, -7, -6, -38, -17, -13, -21, 44, 36, 34, 41, -6, 31, Field.DDE, 30, 43, 12, 30, Field.NUMCHARS, Field.DATA, Field.FILLIN, 29, 44, -12, -17, -33, -17, -14, -23, -27, -18, -12, -31, -12, -23, -17, -18, Field.SYMBOL, Field.GOTOBUTTON, Field.DDE, Field.AUTONUMLGL, Field.SYMBOL, 41, 13, Field.DATA, Field.LISTNUM, 77, Field.TOA, Field.HTMLCONTROL, 56, Field.ADDRESSBLOCK, Field.ADVANCE, Field.TOA};
    }

    static {
        A07();
    }

    public C5F(AudienceNetworkActivity audienceNetworkActivity, AudienceNetworkActivityApi audienceNetworkActivityApi) {
        this.A0K = audienceNetworkActivity;
        this.A0L = audienceNetworkActivityApi;
        this.A0M = C5M.A01(audienceNetworkActivity);
        this.A0M.A0H(this);
    }

    @Nullable
    private InterfaceC0760Lk A01(Intent intent) {
        C5C c5c = new C5C(this, intent, this.A0M.A09(), this.A0M, null);
        if (this.A07 == null) {
            return null;
        }
        switch (this.A07) {
            case A07:
                return c5c.A0E(this.A06);
            case A0C:
                InterfaceC0760Lk interfaceC0760LkA0C = c5c.A0C();
                if (A0P[6].length() != 15) {
                    throw new RuntimeException();
                }
                A0P[2] = "9AjKOltSNiH";
                return interfaceC0760LkA0C;
            case A0E:
                return c5c.A0B();
            case A0D:
                return c5c.A0D();
            case A02:
                return c5c.A02();
            case A0B:
                return c5c.A0A();
            case A09:
                return c5c.A08();
            case A08:
                InterfaceC0760Lk interfaceC0760LkA07 = c5c.A07();
                if (A0P[1].length() != 0) {
                    A0P[1] = "wwrXZHO6We2";
                    return interfaceC0760LkA07;
                }
                A0P[1] = "bd05r2lrBXgQHiU8zhW56DndFWzJq";
                return interfaceC0760LkA07;
            case A0A:
                return c5c.A09();
            case A05:
                InterfaceC0760Lk interfaceC0760LkA06 = c5c.A06();
                if (A0P[2].length() == 25) {
                    throw new RuntimeException();
                }
                A0P[7] = "st3v0TpfdqXoPWlO02nQcse4uCAIapoF";
                return interfaceC0760LkA06;
            case A04:
                return c5c.A04();
            case A06:
                InterfaceC0760Lk interfaceC0760LkA05 = c5c.A05();
                if (A0P[7].charAt(27) == 'B') {
                    throw new RuntimeException();
                }
                A0P[1] = "x";
                return interfaceC0760LkA05;
            case A03:
                return c5c.A03();
            default:
                return null;
        }
    }

    private void A05() {
        String str = this.A0E;
        if (str != null) {
            this.A0B = C0847Ou.A01(this.A0M, str);
            if (this.A0B != null) {
                this.A06.addView(this.A0B, new RelativeLayout.LayoutParams(-1, -1));
            }
        }
    }

    private void A06() {
        if (!this.A0I) {
            if (A0G()) {
                A0D(PN.A03.A02());
            } else {
                A0D(A04(ShapeTypes.FLOW_CHART_TERMINATOR, 48, 14));
            }
            this.A0I = true;
        }
    }

    private void A08(Intent intent) {
        if (IK.A10(this.A0K)) {
            EnumC0711Jj enumC0711Jj = this.A07;
            EnumC0711Jj enumC0711Jj2 = EnumC0711Jj.A02;
            if (A0P[2].length() == 25) {
                throw new RuntimeException();
            }
            A0P[1] = "ROWUzhbvPevH2";
            if (enumC0711Jj != enumC0711Jj2 && Build.VERSION.SDK_INT >= 18) {
                this.A0A = new N8();
                this.A0A.A0C(intent.getStringExtra(A04(419, 11, 26)));
                N8 n10 = this.A0A;
                String placementId = this.A0K.getPackageName();
                n10.A0B(placementId);
                String placementId2 = A04(462, 11, 23);
                long longExtra = intent.getLongExtra(placementId2, 0L);
                if (longExtra != 0) {
                    this.A0A.A09(longExtra);
                }
                TextView textView = new TextView(this.A0K);
                String placementId3 = A04(1, 5, ShapeTypes.ACCENT_BORDER_CALLOUT_2);
                textView.setText(placementId3);
                textView.setTextColor(-1);
                LL.A0M(textView, Color.argb(160, 0, 0, 0));
                textView.setPadding(5, 5, 5, 5);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(12, -1);
                layoutParams.addRule(11, -1);
                textView.setLayoutParams(layoutParams);
                C5E c5e = new C5E(this);
                textView.setOnLongClickListener(c5e);
                this.A06.setOnLongClickListener(c5e);
                this.A06.getOverlay().add(this.A0A);
            }
        }
    }

    private void A09(Intent intent, @Nullable Bundle bundle) {
        String strA04 = A04(511, 8, ShapeTypes.WEDGE_RECT_CALLOUT);
        String strA05 = A04(503, 8, 85);
        String strA06 = A04(438, 24, 109);
        if (bundle != null) {
            Bundle bundleA02 = KG.A02(bundle, DynamicLoaderImpl.class.getClassLoader());
            this.A01 = bundleA02.getInt(strA06, -1);
            this.A0C = bundleA02.getString(strA05);
            this.A07 = (EnumC0711Jj) bundleA02.getSerializable(strA04);
            return;
        }
        this.A01 = intent.getIntExtra(strA06, -1);
        this.A0C = intent.getStringExtra(strA05);
        this.A07 = (EnumC0711Jj) intent.getSerializableExtra(strA04);
        this.A02 = intent.getIntExtra(A04(473, 16, 74), 0) * 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    public void A0D(String str) {
        if (A04(345, 47, ShapeTypes.CLOUD).equals(str) || PN.A0A.A02().equals(str)) {
            this.A0H = true;
        }
        if (!A04(265, 35, 62).equals(str)) {
            String strA02 = PN.A09.A02();
            if (A0P[6].length() != 15) {
                throw new RuntimeException();
            }
            String[] strArr = A0P;
            strArr[5] = "BsUqgJlN3izr4734FAkiK4";
            strArr[3] = "DZ4pb9dksBh2p0w2isnwDh";
            if (strA02.equals(str)) {
                this.A0G = true;
            }
        } else {
            this.A0G = true;
        }
        if (A04(86, 53, 47).equals(str)) {
            finish(9);
        } else if (A04(300, 45, 100).equals(str)) {
            finish(10);
        } else {
            A0F(str, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0E(String str, C1V c1v) {
        if (this.A08 == null) {
            return;
        }
        if (this.A09 == null) {
            C1059Xc c1059Xc = this.A0M;
            this.A09 = MI.A02(c1059Xc, c1059Xc.A09(), str, c1v, this.A08, new YL(this));
            this.A09.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        }
        LL.A0J(this.A09);
        LL.A0T(this.A06);
        this.A06.addView(this.A09);
        this.A09.A0K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0F(String str, @Nullable C8T c8t) {
        Intent intent = new Intent(str + A04(0, 1, 84) + this.A0C);
        if (c8t != null) {
            intent.putExtra(A04(392, 5, 86), c8t);
        }
        C2Z.A00(this.A0K).A07(intent);
    }

    private boolean A0G() {
        return this.A07 == EnumC0711Jj.A0E || this.A07 == EnumC0711Jj.A0D || this.A07 == EnumC0711Jj.A06;
    }

    public final AudienceNetworkActivity A0H() {
        return this.A0K;
    }

    public final C1059Xc A0I() {
        return this.A0M;
    }

    @VisibleForTesting
    public final void A0J() {
        if (A0G()) {
            A0D(PN.A09.A02());
        } else {
            A0D(A04(265, 35, 62));
        }
    }

    public final void A0K(C5D c5d) {
        this.A0N.add(c5d);
    }

    public final void A0L(C5D c5d) {
        this.A0N.remove(c5d);
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void dump(String str, @Nullable FileDescriptor fileDescriptor, PrintWriter printWriter, @Nullable String[] strArr) {
        KN customDumpsysWriter = KO.A00();
        if (customDumpsysWriter != null) {
            boolean zOverrideDumpsys = customDumpsysWriter.overrideDumpsys(str, fileDescriptor, printWriter, strArr);
            if (A0P[2].length() == 25) {
                throw new RuntimeException();
            }
            A0P[6] = "QxWYw7ht1er43uY";
            if (zOverrideDumpsys) {
                return;
            }
        }
        this.A0L.dump(str, fileDescriptor, printWriter, strArr);
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void finish(int i10) {
        this.A0M.A0E().A2R(String.valueOf(A0H().hashCode()), i10);
        if (this.A0K.isFinishing()) {
            return;
        }
        if (IK.A1O(this.A0M) && !this.A0H && !this.A0G) {
            this.A0M.A0E().A9u();
            A0J();
        }
        if (A0G() && !this.A0F) {
            A0D(PN.A05.A02());
        } else {
            A0D(A04(ShapeTypes.CHART_PLUS, 39, 61));
        }
        A06();
        this.A0L.finish(i10);
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onActivityResult(int i10, int i11, Intent intent) {
        InterfaceC0760Lk interfaceC0760Lk = this.A08;
        if (interfaceC0760Lk != null && interfaceC0760Lk.onActivityResult(i10, i11, intent)) {
            return;
        }
        C0947Sq.A09(i10, i11, intent);
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onBackPressed() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = this.A03;
        long currentTime = jCurrentTimeMillis - this.A04;
        this.A03 = j10 + currentTime;
        this.A04 = jCurrentTimeMillis;
        if (this.A03 > this.A02) {
            boolean shouldIntercept = false;
            Iterator<C5D> it = this.A0N.iterator();
            while (it.hasNext()) {
                if (it.next().A8b()) {
                    shouldIntercept = true;
                }
            }
            if (!shouldIntercept) {
                this.A0L.onBackPressed();
            }
        }
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onConfigurationChanged(Configuration configuration) {
        if (this.A00 != configuration.orientation) {
            HashMap map = new HashMap();
            int i10 = configuration.orientation;
            String strA04 = A04(489, 14, 17);
            if (i10 == 1) {
                map.put(strA04, A04(430, 8, ShapeTypes.CLOUD_CALLOUT));
            } else {
                map.put(strA04, A04(397, 9, 105));
            }
            EnumC0684Ih enumC0684Ih = EnumC0684Ih.A0K;
            InterfaceC0760Lk interfaceC0760Lk = this.A08;
            C0685Ii.A02(enumC0684Ih, map, interfaceC0760Lk == null ? A04(0, 0, 50) : interfaceC0760Lk.getCurrentClientToken(), this.A0M.A09());
            this.A00 = configuration.orientation;
        }
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onCreate(@Nullable Bundle bundle) {
        LN.A02();
        if (IK.A1e(this.A0K)) {
            Window window = this.A0K.getWindow();
            String[] strArr = A0P;
            if (strArr[0].charAt(26) != strArr[4].charAt(26)) {
                throw new RuntimeException();
            }
            A0P[6] = "7njofUp2AYjKONZ";
            window.setFlags(16777216, 16777216);
        }
        Intent intent = KG.A01(this.A0K.getIntent(), DynamicLoaderImpl.class.getClassLoader());
        this.A05 = intent;
        Intent intent2 = this.A05;
        C1059Xc c1059XcA03 = KG.A03(intent2);
        if (c1059XcA03 != null) {
            C1059Xc startAdContext = this.A0M;
            startAdContext.A0F(c1059XcA03.A0E());
            C1059Xc startAdContext2 = this.A0M;
            startAdContext2.A0C(c1059XcA03.A0B());
        }
        this.A0M.A0E().A2S(String.valueOf(A0H().hashCode()));
        this.A0K.requestWindowFeature(1);
        this.A0K.getWindow().setFlags(1024, 1024);
        this.A06 = new RelativeLayout(this.A0K);
        LL.A0M(this.A06, 0);
        this.A0K.setContentView(this.A06, new RelativeLayout.LayoutParams(-1, -1));
        Intent intent3 = this.A05;
        A09(intent3, bundle);
        Intent intent4 = this.A05;
        this.A08 = A01(intent4);
        InterfaceC0760Lk interfaceC0760Lk = this.A08;
        if (interfaceC0760Lk == null) {
            this.A0M.A07().A9C(A04(64, 11, 36), C04347s.A0A, new C04357t(A04(6, 58, 24)));
            A0J();
            finish(7);
            return;
        }
        Intent intent5 = this.A05;
        interfaceC0760Lk.A92(intent5, bundle, this);
        A0D(A04(226, 39, 23));
        this.A04 = System.currentTimeMillis();
        this.A0E = this.A05.getStringExtra(A04(406, 13, 51));
        A05();
        Intent intent6 = this.A05;
        A08(intent6);
        this.A00 = this.A0K.getResources().getConfiguration().orientation;
        String strA04 = A04(75, 11, 2);
        if (bundle != null) {
            this.A0D = bundle.getString(strA04);
        } else {
            Intent intent7 = this.A05;
            this.A0D = intent7.getStringExtra(strA04);
        }
        if (IK.A1m(this.A0K) && this.A0K.getWindow() != null) {
            this.A0K.getWindow().addFlags(128);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0062  */
    /* JADX WARN: Code duplicated, block: B:17:0x006a  */
    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onDestroy() {
        this.A0M.A0E().A2T(String.valueOf(A0H().hashCode()));
        A06();
        RelativeLayout relativeLayout = this.A06;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        InterfaceC0760Lk interfaceC0760Lk = this.A08;
        if (interfaceC0760Lk != null) {
            interfaceC0760Lk.onDestroy();
            String[] strArr = A0P;
            if (strArr[0].charAt(26) != strArr[4].charAt(26)) {
                throw new RuntimeException();
            }
            A0P[1] = "BK5JyIukG";
            this.A08 = null;
        }
        N8 n10 = this.A0A;
        String[] strArr2 = A0P;
        if (strArr2[0].charAt(26) == strArr2[4].charAt(26)) {
            A0P[2] = "VoJV9dI9dal5KZ60JkB8i5Bpps";
            if (n10 != null) {
                if (IK.A10(this.A0K)) {
                    this.A0A.A07();
                }
            }
        } else if (n10 != null) {
            if (IK.A10(this.A0K)) {
                this.A0A.A07();
            }
        }
        MH mh2 = this.A09;
        if (A0P[2].length() != 25) {
            String[] strArr3 = A0P;
            strArr3[5] = "rHb3ILEFnyWtMYiOwcguj0";
            strArr3[3] = "XKBHK5KZoSEcfbvzOM5yLt";
            if (mh2 == null) {
                return;
            }
        } else if (mh2 == null) {
            return;
        }
        mh2.A0J();
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onPause() {
        this.A0M.A0E().A2U(String.valueOf(A0H().hashCode()));
        this.A03 += System.currentTimeMillis() - this.A04;
        InterfaceC0760Lk interfaceC0760Lk = this.A08;
        if (interfaceC0760Lk != null) {
            interfaceC0760Lk.ABw(false);
            if (!this.A0K.isFinishing()) {
                C0685Ii.A02(EnumC0684Ih.A0E, null, this.A08.getCurrentClientToken(), this.A0M.A09());
                this.A0J = true;
            }
        }
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onResume() {
        this.A0M.A0E().A2V(String.valueOf(A0H().hashCode()));
        this.A04 = System.currentTimeMillis();
        InterfaceC0760Lk interfaceC0760Lk = this.A08;
        if (interfaceC0760Lk != null) {
            interfaceC0760Lk.ACM(false);
            if (this.A0J) {
                C0685Ii.A02(EnumC0684Ih.A0F, null, this.A08.getCurrentClientToken(), this.A0M.A09());
            }
        }
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onSaveInstanceState(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        InterfaceC0760Lk interfaceC0760Lk = this.A08;
        if (interfaceC0760Lk != null) {
            interfaceC0760Lk.AEZ(bundle2);
        }
        bundle2.putInt(A04(438, 24, 109), this.A01);
        bundle2.putString(A04(503, 8, 85), this.A0C);
        bundle2.putString(A04(75, 11, 2), this.A0D);
        bundle2.putSerializable(A04(511, 8, ShapeTypes.WEDGE_RECT_CALLOUT), this.A07);
        KG.A08(bundle, bundle2);
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onStart() {
        this.A0M.A0E().A2W(String.valueOf(A0H().hashCode()));
        int i10 = this.A01;
        if (i10 != -1) {
            C0754Le.A02(this.A0K, i10, this.A0M);
        }
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final void onStop() {
        this.A0M.A0E().A2X(String.valueOf(A0H().hashCode()));
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkActivityApi
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.A0L.onTouchEvent(motionEvent);
    }

    @Override // com.facebook.ads.internal.context.Repairable
    public final void repair(Throwable th2) {
        A0J();
        finish(5);
    }
}
