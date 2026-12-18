package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.dto.AdCookieData;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8B, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8B {
    public static byte[] A0F;
    public static final AdPlacementType A0G;
    public static final String A0H;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public AdPlacementType A0B;
    public boolean A0D;
    public List<AdCookieData> A0C = null;
    public final long A0E = System.currentTimeMillis();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0056  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public C8B(Map<String, String> map) {
        byte b10;
        this.A01 = -1;
        this.A00 = -1;
        this.A0B = A0G;
        this.A03 = 1;
        this.A0A = 0;
        this.A04 = 0;
        this.A05 = 20;
        this.A08 = 0;
        this.A09 = 1000;
        this.A06 = Constants.CP_MAC_ROMAN;
        this.A07 = 200;
        this.A02 = 3600;
        this.A0D = false;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            switch (key.hashCode()) {
                case -1561601017:
                    if (key.equals(A01(105, 17, 70))) {
                        b10 = 4;
                    } else {
                        b10 = -1;
                    }
                    break;
                case -856794442:
                    if (key.equals(A01(199, 26, 64))) {
                        b10 = 10;
                    } else {
                        b10 = -1;
                    }
                    break;
                case -726276175:
                    if (key.equals(A01(ShapeTypes.RIBBON, 15, 35))) {
                        b10 = 11;
                    } else {
                        b10 = -1;
                    }
                    break;
                case -634541425:
                    if (key.equals(A01(9, 32, 87))) {
                        b10 = 5;
                    } else {
                        b10 = -1;
                    }
                    break;
                case -553208868:
                    if (key.equals(A01(0, 9, 102))) {
                        b10 = 6;
                    } else {
                        b10 = -1;
                    }
                    break;
                case 3575610:
                    if (key.equals(A01(ShapeTypes.FLOW_CHART_DOCUMENT, 4, 17))) {
                        b10 = 0;
                    } else {
                        b10 = -1;
                    }
                    break;
                case 700812481:
                    if (key.equals(A01(41, 26, 72))) {
                        b10 = 1;
                    } else {
                        b10 = -1;
                    }
                    break;
                case 858630459:
                    if (key.equals(A01(225, 24, 94))) {
                        b10 = 2;
                    } else {
                        b10 = -1;
                    }
                    break;
                case 986744879:
                    if (key.equals(A01(ShapeTypes.FLOW_CHART_MANUAL_INPUT, 27, 73))) {
                        b10 = 12;
                    } else {
                        b10 = -1;
                    }
                    break;
                case 1085444827:
                    if (key.equals(A01(98, 7, 62))) {
                        b10 = 3;
                    } else {
                        b10 = -1;
                    }
                    break;
                case 1183549815:
                    if (key.equals(A01(ShapeTypes.ACTION_BUTTON_BEGINNING, 31, 73))) {
                        b10 = 9;
                    } else {
                        b10 = -1;
                    }
                    break;
                case 1503616961:
                    if (key.equals(A01(67, 16, 3))) {
                        b10 = 8;
                    } else {
                        b10 = -1;
                    }
                    break;
                case 2002133996:
                    if (key.equals(A01(83, 15, 59))) {
                        b10 = 7;
                    } else {
                        b10 = -1;
                    }
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                    this.A0B = AdPlacementType.fromString(entry.getValue());
                    break;
                case 1:
                    this.A03 = Integer.parseInt(entry.getValue());
                    break;
                case 2:
                    this.A0A = Integer.parseInt(entry.getValue());
                    break;
                case 3:
                    this.A04 = Integer.parseInt(entry.getValue());
                    break;
                case 4:
                    this.A05 = Integer.parseInt(entry.getValue());
                    break;
                case 5:
                    this.A02 = Integer.parseInt(entry.getValue());
                    break;
                case 6:
                    this.A0D = Boolean.valueOf(entry.getValue()).booleanValue();
                    break;
                case 7:
                    this.A01 = Integer.parseInt(entry.getValue());
                    break;
                case 8:
                    this.A00 = Integer.parseInt(entry.getValue());
                    break;
                case 9:
                    this.A08 = Integer.parseInt(entry.getValue());
                    break;
                case 10:
                    this.A09 = Integer.parseInt(entry.getValue());
                    break;
                case 11:
                    this.A06 = Integer.parseInt(entry.getValue());
                    break;
                case 12:
                    try {
                        this.A07 = Integer.parseInt(entry.getValue());
                    } catch (NumberFormatException unused) {
                        this.A07 = 200;
                    }
                    break;
            }
        }
    }

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.ACCENT_BORDER_CALLOUT_1);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0F = new byte[]{119, 117, 119, 124, 113, 117, 118, 120, 113, 76, Field.MERGESEQ, Field.FORMDROPDOWN, Field.INCLUDETEXT, Field.TOA, 76, Field.SECTION, Field.INCLUDETEXT, Field.ADDIN, 76, 74, Field.MERGESEQ, 122, Field.SECTION, 80, Field.CONTROL, Field.INCLUDETEXT, Field.ADDIN, 76, 74, Field.MERGESEQ, 122, 76, Field.MERGESEQ, 122, 86, 64, Field.FORMTEXT, 74, Field.MERGESEQ, Field.SECTION, 86, Field.CONTROL, Field.FORMDROPDOWN, Field.ADVANCE, 101, 76, Field.FORMDROPDOWN, Field.SHAPE, 77, Field.HTMLCONTROL, Field.HYPERLINK, Field.FORMDROPDOWN, 86, Field.FORMDROPDOWN, 78, Field.INCLUDEPICTURE, 101, 74, Field.SHAPE, Field.NOTEREF, Field.AUTOTEXTLIST, Field.SHAPE, Field.ADVANCE, 78, Field.HTMLCONTROL, Field.ADDRESSBLOCK, Field.SHAPE, 1, 29, 16, 18, 20, Field.NUMCHARS, 20, 31, 5, Field.DDEAUTO, 25, 20, 24, 22, 25, 5, Field.SYMBOL, Field.PAGEREF, Field.DATA, 42, 44, 36, 44, Field.FILLIN, 61, 22, Field.USERADDRESS, 32, Field.DDE, 61, 33, Field.USERADDRESS, 41, 42, Field.USERADDRESS, 41, Field.BARCODE, 36, Field.FORMTEXT, Field.ADDIN, 82, Field.FORMTEXT, Field.ADDIN, Field.FORMCHECKBOX, Field.BIDIOUTLINE, 107, 64, Field.BIDIOUTLINE, Field.FORMTEXT, Field.ADDIN, Field.FORMCHECKBOX, Field.BIDIOUTLINE, Field.HTMLCONTROL, Field.HYPERLINK, 80, Field.QUOTE, Field.AUTONUMOUT, 32, 36, Field.AUTONUMOUT, 34, Field.PAGEREF, 14, Field.PAGEREF, 56, 60, Field.AUTONUMOUT, Field.USERADDRESS, 36, Field.PAGEREF, 23, 26, 19, 6, 77, 82, Field.SHAPE, Field.GREETINGLINE, Field.ADVANCE, 100, Field.AUTOTEXT, 82, 86, Field.GREETINGLINE, 100, Field.MERGESEQ, Field.ADVANCE, Field.CONTROL, Field.CONTROL, 82, Field.DOCPROPERTY, Field.BIDIOUTLINE, 100, 82, Field.DOCPROPERTY, Field.AUTOTEXT, Field.GREETINGLINE, Field.TOA, 77, Field.LISTNUM, Field.CONTROL, 77, 82, Field.GREETINGLINE, 76, Field.LISTNUM, Field.AUTOTEXTLIST, 82, Field.CONTROL, 82, Field.AUTOTEXT, Field.SECTIONPAGES, 100, Field.HYPERLINK, Field.FORMDROPDOWN, Field.GREETINGLINE, Field.HYPERLINK, 80, 100, 82, Field.DOCPROPERTY, 82, Field.AUTOTEXT, 82, Field.LISTNUM, Field.CONTROL, 100, Field.SHAPE, Field.GREETINGLINE, Field.CONTROL, Field.LISTNUM, Field.SECTIONPAGES, Field.INCLUDETEXT, Field.HTMLCONTROL, Field.CONTROL, Field.FILESIZE, Field.FORMDROPDOWN, 80, Field.HTMLCONTROL, Field.GREETINGLINE, Field.HTMLCONTROL, Field.FORMTEXT, Field.MERGESEQ, 109, Field.ADDIN, Field.LISTNUM, Field.CONTROL, Field.ADDIN, Field.AUTOTEXTLIST, 109, Field.HTMLCONTROL, Field.BIDIOUTLINE, Field.FORMTEXT, Field.CONTROL, 64, Field.INCLUDETEXT, Field.FORMDROPDOWN, Field.GREETINGLINE, Field.LISTNUM, Field.FILESIZE, Field.TOA, Field.HTMLCONTROL, 77, 78, Field.FILESIZE, 64, Field.FILESIZE, Field.HYPERLINK, Field.DOCPROPERTY, 115, Field.AUTOTEXT, Field.INCLUDETEXT, Field.TOA, Field.AUTOTEXT, Field.FORMCHECKBOX, 115, Field.HYPERLINK, Field.FILESIZE, Field.AUTOTEXT, Field.FORMCHECKBOX, Field.TOA, Field.GREETINGLINE};
    }

    static {
        A02();
        A0H = C8B.class.getSimpleName();
        A0G = AdPlacementType.UNKNOWN;
    }

    public static C8B A00(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Iterator<String> itKeys = jSONObject.keys();
        HashMap map = new HashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, String.valueOf(jSONObject.opt(next)));
        }
        return new C8B(map);
    }

    public final int A03() {
        return this.A02 * 1000;
    }

    public final int A04() {
        return this.A03;
    }

    public final int A05() {
        return this.A06;
    }

    public final int A06() {
        return this.A07;
    }

    public final int A07() {
        return this.A08;
    }

    public final int A08() {
        return this.A09;
    }

    public final int A09() {
        return this.A0A;
    }

    public final long A0A() {
        return this.A04 * 1000;
    }

    public final long A0B() {
        return this.A05 * 1000;
    }

    public final long A0C() {
        return this.A0E;
    }

    public final AdPlacementType A0D() {
        return this.A0B;
    }

    public final boolean A0E() {
        return this.A0D;
    }
}
