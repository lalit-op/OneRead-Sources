package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class XT extends K1 {
    public static byte[] A05;
    public final /* synthetic */ int A00;
    public final /* synthetic */ C7N A01;
    public final /* synthetic */ InterfaceC04277l A02;
    public final /* synthetic */ C04357t A03;
    public final /* synthetic */ String A04;

    static {
        A02();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 120);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A05 = new byte[]{-37, -3, 30, Field.NUMWORDS, Field.DDEAUTO, 32, -39, Field.NUMCHARS, 43, 26, 44, 33, -39, Field.NUMWORDS, 30, Field.NUMCHARS, 26, Field.DDEAUTO, 44, 30, -39, 44, -2, Field.FILLIN, Field.GLOSSARY, 34, 43, Field.DATA, Field.FILLIN, Field.ASK, 30, Field.FILLIN, Field.DDE, -3, 26, Field.DDE, 26, 9, 43, Field.DATA, Field.GLOSSARY, 34, 29, 30, 43, -39, Field.FILLIN, Field.DATA, Field.DDE, -39, 34, Field.FILLIN, Field.QUOTE, 30, Field.NUMCHARS, Field.DDE, 30, 29, -46, -24, -19, -22, -97, -24, -14, -97, -19, -12, -21, -21, -96, 30, 33, 33, Field.ASK, Field.EQ, Field.ASK, 44, 43, 30, 41, Field.NUMCHARS, Field.ASK, 43, Field.QUOTE, 44, Field.DDE, Field.SECTIONPAGES, Field.DDE, Field.AUTONUMLGL, 56, Field.DDE, Field.DDEAUTO, 56, Field.EQ, 43, 48, Field.AUTONUMLGL, Field.BARCODE, Field.IMPORT, 43, Field.BARCODE, 60, Field.DDE, Field.GLOSSARY, Field.EQ, Field.USERADDRESS, 60, Field.USERADDRESS, Field.INCLUDEPICTURE, 64, 104, Field.HTMLCONTROL, Field.AUTOTEXTLIST, 101, 104, Field.LISTNUM, Field.DOCPROPERTY, Field.LISTNUM, Field.CONTROL, 106, Field.CONTROL, Field.HYPERLINK, Field.CONTROL, 105, Field.HTMLCONTROL, -18, -31, -19, -15, -31, -17, -16, -37, -27, -32, 44, Field.DDEAUTO, Field.NUMWORDS, Field.DDE, Field.GOTOBUTTON, 41, 30, Field.EQ, Field.MACROBUTTON, 32, Field.GOTOBUTTON, Field.IMPORT, Field.DDEAUTO, Field.QUOTE, 29, 33, Field.DDE, 34, Field.QUOTE};
    }

    public XT(C7N c7n, String str, int i10, C04357t c04357t, InterfaceC04277l interfaceC04277l) {
        this.A01 = c7n;
        this.A04 = str;
        this.A00 = i10;
        this.A03 = c04357t;
        this.A02 = interfaceC04277l;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00b3 A[Catch: all -> 0x0171, TryCatch #0 {all -> 0x0171, blocks: (B:2:0x0000, B:5:0x000f, B:7:0x003e, B:8:0x0044, B:10:0x004c, B:11:0x0056, B:13:0x007f, B:14:0x0090, B:16:0x00a1, B:21:0x00cc, B:23:0x00d4, B:25:0x00da, B:26:0x00e6, B:28:0x00f2, B:40:0x015f, B:18:0x00b3, B:20:0x00bf, B:29:0x00f8, B:31:0x00fc, B:32:0x0104, B:34:0x0108, B:35:0x0122, B:36:0x012e, B:38:0x0136, B:39:0x0140), top: B:44:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x00bf A[Catch: all -> 0x0171, TryCatch #0 {all -> 0x0171, blocks: (B:2:0x0000, B:5:0x000f, B:7:0x003e, B:8:0x0044, B:10:0x004c, B:11:0x0056, B:13:0x007f, B:14:0x0090, B:16:0x00a1, B:21:0x00cc, B:23:0x00d4, B:25:0x00da, B:26:0x00e6, B:28:0x00f2, B:40:0x015f, B:18:0x00b3, B:20:0x00bf, B:29:0x00f8, B:31:0x00fc, B:32:0x0104, B:34:0x0108, B:35:0x0122, B:36:0x012e, B:38:0x0136, B:39:0x0140), top: B:44:0x0000 }] */
    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        String strA03;
        Map<String, String> mapA4W;
        String strA6x;
        try {
            if (C04287m.A0J(this.A01, this.A04, this.A00, this.A03)) {
                return;
            }
            C0688Il.A08(this.A01, EnumC0680Id.A0A.toString() + A00(0, 1, 41) + this.A04);
            Throwable cause = this.A03.getCause();
            if (cause != null) {
                strA03 = L3.A03(this.A01, cause);
            } else if (IM.A0R(this.A01)) {
                C7N c7n = this.A01;
                Throwable deLogExceptionCause = this.A03;
                strA03 = L3.A03(c7n, deLogExceptionCause);
            } else {
                strA03 = A00(0, 0, 106) + this.A03.getMessage();
            }
            if (IM.A0V(this.A01)) {
                mapA4W = this.A01.A03().A4W();
            } else if (this.A02 != null) {
                mapA4W = this.A02.A6e();
            } else if (C04287m.A02) {
                String message = A00(1, 57, 65);
                Throwable deLogExceptionCause2 = new RuntimeException(message, this.A03);
                C04287m.A0F(deLogExceptionCause2);
                mapA4W = new HashMap<>();
            } else {
                mapA4W = this.A01.A03().A4W();
            }
            String strA00 = A00(ShapeTypes.FLOW_CHART_INTERNAL_STORAGE, 7, 65);
            String stackTrace = this.A04;
            mapA4W.put(strA00, stackTrace);
            String strA01 = A00(ShapeTypes.FLOW_CHART_CONNECTOR, 12, 70);
            String stackTrace2 = String.valueOf(this.A00);
            mapA4W.put(strA01, stackTrace2);
            JSONObject jSONObjectA02 = this.A03.A02();
            if (jSONObjectA02 != null) {
                String strA02 = A00(71, 15, 69);
                String stackTrace3 = jSONObjectA02.toString();
                mapA4W.put(strA02, stackTrace3);
            }
            String strA04 = A00(106, 5, 99);
            String stackTrace4 = this.A04;
            if (!strA04.equals(stackTrace4)) {
                String strA05 = A00(111, 15, ShapeTypes.LEFT_RIGHT_RIBBON);
                String stackTrace5 = this.A04;
                if (strA05.equals(stackTrace5)) {
                    strA6x = this.A01.A03().A6x();
                    if (strA6x != null) {
                        String stackTrace6 = A00(86, 20, 84);
                        mapA4W.put(stackTrace6, strA6x);
                    }
                }
            } else {
                strA6x = this.A01.A03().A6x();
                if (strA6x != null) {
                    String stackTrace7 = A00(86, 20, 84);
                    mapA4W.put(stackTrace7, strA6x);
                }
            }
            String strA0B = this.A01.A0B();
            if (strA0B != null && !TextUtils.isEmpty(strA0B)) {
                String stackTrace8 = A00(ShapeTypes.LEFT_RIGHT_RIBBON, 10, 4);
                mapA4W.put(stackTrace8, strA0B);
            }
            C7k c7k = (C7k) C04287m.A0A.get();
            if (c7k != null) {
                c7k.AG7(strA03, mapA4W, this.A01);
            } else {
                Throwable deLogExceptionCause3 = new RuntimeException(A00(58, 13, 7));
                C04287m.A0F(deLogExceptionCause3);
            }
        } catch (Throwable t) {
            C04287m.A0F(t);
        }
    }
}
