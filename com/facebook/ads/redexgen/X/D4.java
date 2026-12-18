package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.Pair;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import androidx.appcompat.widget.wps.fc.hpsf.Variant;
import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: assets/audience_network.dex */
@SuppressLint({"InlinedApi"})
@TargetApi(16)
public final class D4 {
    public static int A00;
    public static byte[] A01;
    public static String[] A02 = {"BAY", "ymxL57jYYv0jjQRcHQbZ4WAbO", "V4mYndI5uaXc7arEQ3TceizUtwuJpZsP", "bZ", "bvLsrur7DOWvoKolroRaEPylJxsC8CBw", "pPHP1LRPBsm50pfT1", "f9saOCuwOfCGSEN51CDIZYerwD3UjJFW", "NB4ZEOXNx"};
    public static final SparseIntArray A03;
    public static final SparseIntArray A04;
    public static final C0551Ct A05;
    public static final HashMap<D1, List<C0551Ct>> A06;
    public static final Map<String, Integer> A07;
    public static final Pattern A08;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static int A00() throws D2 {
        if (A00 == -1) {
            int iMax = 0;
            C0551Ct c0551CtA06 = A06(A07(1006, 9, 38), false);
            if (c0551CtA06 != null) {
                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : c0551CtA06.A0J()) {
                    iMax = Math.max(A01(codecProfileLevel.level), iMax);
                }
                iMax = Math.max(iMax, C0671Hs.A02 >= 21 ? 345600 : 172800);
            }
            A00 = iMax;
        }
        return A00;
    }

    public static String A07(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 109);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d6 A[Catch: Exception -> 0x0147, TRY_ENTER, TryCatch #1 {Exception -> 0x0147, blocks: (B:6:0x0022, B:8:0x002a, B:11:0x0036, B:39:0x00c6, B:42:0x00d6, B:44:0x00dc, B:48:0x010d, B:49:0x0143, B:45:0x0104, B:46:0x0108), top: B:58:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x010d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static ArrayList<C0551Ct> A08(D1 d10, D3 d11, String str) throws D2 {
        int i10;
        String strA07;
        try {
            ArrayList<C0551Ct> arrayList = new ArrayList<>();
            String str2 = d10.A00;
            int iA6C = d11.A6C();
            boolean zAEa = d11.AEa();
            for (int i11 = 0; i11 < iA6C; i11++) {
                MediaCodecInfo mediaCodecInfoA6D = d11.A6D(i11);
                String name = mediaCodecInfoA6D.getName();
                try {
                    if (A0C(mediaCodecInfoA6D, name, zAEa, str)) {
                        for (String str3 : mediaCodecInfoA6D.getSupportedTypes()) {
                            if (str3.equalsIgnoreCase(str2)) {
                                try {
                                    MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoA6D.getCapabilitiesForType(str3);
                                    boolean zA8u = d11.A8u(str2, capabilitiesForType);
                                    boolean zA0D = A0D(name);
                                    if (zAEa) {
                                        try {
                                            boolean z10 = d10.A01;
                                            if (A02[7].length() == 9) {
                                                String[] strArr = A02;
                                                strArr[3] = "CD";
                                                strArr[0] = "ZBY";
                                                if (z10 != zA8u) {
                                                    if (!zAEa) {
                                                        try {
                                                            if (!d10.A01) {
                                                                try {
                                                                    arrayList.add(C0551Ct.A02(name, str2, capabilitiesForType, zA0D, false));
                                                                } catch (Exception e4) {
                                                                    e = e4;
                                                                    i10 = C0671Hs.A02;
                                                                    strA07 = A07(425, 14, 38);
                                                                    if (i10 <= 23) {
                                                                    }
                                                                    Log.e(strA07, A07(ShapeTypes.ACTION_BUTTON_END, 22, 9) + name + A07(0, 2, 58) + str3 + A07(33, 1, 97));
                                                                    throw e;
                                                                }
                                                            }
                                                        } catch (Exception e10) {
                                                            e = e10;
                                                            String[] strArr2 = A02;
                                                            if (strArr2[3].length() == strArr2[0].length()) {
                                                                throw new RuntimeException();
                                                            }
                                                            A02[5] = "MyzIrPx41nvhJUnfD";
                                                            i10 = C0671Hs.A02;
                                                            strA07 = A07(425, 14, 38);
                                                            if (i10 <= 23 || arrayList.isEmpty()) {
                                                                Log.e(strA07, A07(ShapeTypes.ACTION_BUTTON_END, 22, 9) + name + A07(0, 2, 58) + str3 + A07(33, 1, 97));
                                                                throw e;
                                                            }
                                                            Log.e(strA07, A07(780, 15, ShapeTypes.ACCENT_BORDER_CALLOUT_2) + name + A07(2, 31, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT));
                                                        }
                                                    }
                                                    if (!zAEa && zA8u) {
                                                        arrayList.add(C0551Ct.A02(name + A07(46, 7, 0), str2, capabilitiesForType, zA0D, true));
                                                        return arrayList;
                                                    }
                                                } else {
                                                    arrayList.add(C0551Ct.A02(name, str2, capabilitiesForType, zA0D, false));
                                                }
                                            }
                                            throw new RuntimeException();
                                        } catch (Exception e11) {
                                            e = e11;
                                            i10 = C0671Hs.A02;
                                            strA07 = A07(425, 14, 38);
                                            if (i10 <= 23) {
                                            }
                                            Log.e(strA07, A07(ShapeTypes.ACTION_BUTTON_END, 22, 9) + name + A07(0, 2, 58) + str3 + A07(33, 1, 97));
                                            throw e;
                                        }
                                    }
                                    if (!zAEa) {
                                        if (!d10.A01) {
                                            arrayList.add(C0551Ct.A02(name, str2, capabilitiesForType, zA0D, false));
                                        }
                                    }
                                    if (!zAEa) {
                                        continue;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                }
                            }
                        }
                    }
                } catch (Exception e13) {
                    e = e13;
                    throw new D2(e);
                }
            }
            return arrayList;
        } catch (Exception e14) {
            e = e14;
        }
    }

    public static void A0A() {
        if (A02[4].charAt(9) != 'O') {
            throw new RuntimeException();
        }
        A02[1] = "WfhNiOeVQzQSnYcncz46tqnXb";
        A01 = new byte[]{-57, -49, 3, 11, Field.TOA, Field.INCLUDETEXT, 76, Field.AUTOTEXT, Field.NOTEREF, Field.FORMCHECKBOX, 3, Field.CONTROL, 82, 3, Field.ADVANCE, Field.HYPERLINK, Field.NOTEREF, Field.DOCPROPERTY, Field.BIDIOUTLINE, 3, Field.FORMTEXT, Field.INCLUDETEXT, Field.FORMDROPDOWN, Field.INCLUDETEXT, Field.FILESIZE, 76, Field.AUTOTEXT, 76, Field.CONTROL, 76, Field.NOTEREF, 86, 12, -9, -92, -106, -73, -23, -23, -21, -29, -33, -28, -35, -80, -106, -101, -32, -46, -48, -30, -33, -46, -1, -28, 30, 26, 30, 61, Field.DDE, 13, 13, 15, 16, Field.EQ, Field.GLOSSARY, 59, 48, Field.EQ, Field.USERADDRESS, -29, -47, -43, -48, -44, 10, -8, -4, -9, -4, -44, -62, -57, -63, -59, -31, -49, -44, -50, -45, -73, -86, -86, -92, -90, -65, -78, -78, -84, -81, -13, -26, -26, -32, -26, -72, -85, -85, -90, -85, -61, -55, -48, -63, -63, -61, -60, -27, -29, -17, -28, -27, -14, -45, -39, -32, -47, -35, -30, -34, -46, -44, -11, -13, -1, -12, -11, 2, 43, Field.EQ, 56, Field.AUTONUMLGL, 56, Field.NUMWORDS, 44, 77, Field.MERGESEQ, Field.CONTROL, 76, 77, Field.LISTNUM, -36, -30, -23, -17, 8, 11, -5, 2, 12, -35, -2, -4, 8, -3, -2, 11, -68, -41, -33, -30, -37, -38, -106, -22, -27, -106, -25, -21, -37, -24, -17, -106, -39, -27, -38, -37, -39, -106, -67, -90, -89, -91, Field.EQ, 26, Field.NUMWORDS, Field.NUMCHARS, 25, 2, 6, 1, 48, 25, 29, Field.NUMWORDS, -31, -54, -50, -49, -64, -87, -80, -88, -60, -83, -76, -81, 18, -5, 2, 0, -3, -24, -27, -5, -23, -29, 44, 26, 23, -75, -90, -99, 18, 3, -3, 19, 24, -20, 10, 17, 18, 21, 12, 17, 10, -61, 16, 4, 15, 9, 18, 21, 16, 8, 7, -61, -28, -7, -26, -61, 6, 18, 7, 8, 6, -61, 22, 23, 21, 12, 17, 10, -35, -61, -18, 12, 19, 20, 23, 14, 19, 12, -59, 18, 6, 17, 11, 20, 23, 18, 10, 9, -59, -19, -22, -5, -24, -59, 8, 20, 9, 10, 8, -59, 24, 25, 23, 14, 19, 12, -33, -59, 8, -19, -18, -20, -35, -62, -61, -60, -17, -44, -40, -45, 6, -21, -17, -19, 3, -24, -20, -19, -61, -88, -81, -89, -5, -32, -25, -30, -50, -77, -70, -72, 5, -20, -23, -20, -45, -42, 8, -6, -28, -34, -62, -84, -87, Field.NUMCHARS, 9, 0, -1, -20, -26, 32, Field.QUOTE, 6, 23, 56, Field.AUTONUM, Field.SECTIONPAGES, Field.IMPORT, 56, Field.FILESIZE, 10, 34, 33, Field.ASK, 30, 0, 44, 33, 34, 32, 9, Field.ASK, 48, Field.EQ, -35, -2, 13, 6, -35, 33, Field.ASK, 33, 43, -28, Field.EQ, -35, 41, Field.ASK, 48, Field.EQ, -35, 48, 34, 32, Field.GOTOBUTTON, Field.GLOSSARY, 34, -35, 33, 34, 32, 44, 33, 34, Field.GLOSSARY, -35, Field.QUOTE, 44, Field.GLOSSARY, -9, -35, -32, -8, -9, -4, -12, -42, 2, -9, -8, -10, -24, 7, -4, -1, -58, -35, -16, -19, -21, -104, -87, -88, 48, Field.PAGEREF, Field.MACROBUTTON, 48, 42, Field.PAGEREF, 14, Field.SYMBOL, Field.AUTONUM, 20, 6, 4, 15, -27, -4, Field.GLOSSARY, 48, Field.PAGEREF, Field.ASK, 42, -27, -8, -8, -6, -27, -5, Field.NUMCHARS, 26, Field.ASK, Field.NUMWORDS, Field.NUMCHARS, 41, 1, -1, 10, -32, -9, 42, 43, 32, 33, Field.PAGEREF, -32, -13, 8, -11, -32, -10, 23, 21, 33, 22, 23, 36, 12, 10, 21, -21, 2, Field.AUTONUMLGL, Field.AUTONUM, 43, 44, 48, -21, -2, 19, 0, -21, 1, 34, 32, 44, 33, 34, Field.GLOSSARY, -21, 48, 34, 32, Field.GOTOBUTTON, Field.GLOSSARY, 34, -54, -56, -45, -87, -56, -49, -58, -87, -68, -48, -65, -60, -54, -87, -65, -64, -66, -54, -65, -64, -51, -87, -68, -68, -66, 8, 6, 17, -25, 6, 13, 4, -25, -6, 14, -3, 2, 8, -25, -3, -2, -4, 8, -3, -2, 11, -25, -3, 12, 9, -6, -4, -20, 43, 41, Field.AUTONUMOUT, 10, 41, 48, Field.FILLIN, 10, 29, Field.EQ, 32, Field.PAGEREF, 43, 10, 32, 33, 31, 43, 32, 33, Field.DDEAUTO, 10, Field.DDEAUTO, 29, Field.MACROBUTTON, -38, -40, -29, -71, -34, -48, -50, -71, -40, -37, -66, -71, -49, -16, -18, -6, -17, -16, -3, -15, -17, -6, -48, -11, -25, -27, -48, 3, 3, 5, -48, 6, 7, 5, -62, -64, -53, -95, -58, -72, -74, -95, -23, -29, -85, -95, -41, -40, -42, -7, -9, 2, -40, 17, 25, 25, 17, 22, 15, -40, Field.NUMCHARS, 11, 33, -40, 14, 15, 13, 25, 14, 15, Field.NUMCHARS, 11, 9, 20, -22, Field.DDE, 31, 43, 41, -22, 29, Field.EQ, 32, Field.PAGEREF, 43, -22, 32, 33, 31, 43, 32, 33, Field.DDEAUTO, -22, 29, 29, 31, 14, 12, 23, -19, 48, 34, Field.DDEAUTO, 44, -19, 32, Field.AUTONUMOUT, Field.QUOTE, Field.DATA, Field.DDEAUTO, -19, Field.QUOTE, 36, 34, Field.DDEAUTO, Field.QUOTE, 36, Field.EQ, -19, 44, Field.GLOSSARY, -14, 24, 22, 33, -9, 58, 44, 56, Field.AUTONUM, -9, Field.BARCODE, Field.GOTOBUTTON, Field.DDE, Field.DDEAUTO, 56, -9, Field.DDE, Field.DDEAUTO, 44, 56, Field.DDE, Field.DDEAUTO, 59, -9, Field.BARCODE, Field.SYMBOL, 1, Field.BARCODE, Field.GLOSSARY, 25, Field.NUMCHARS, 32, Field.MACROBUTTON, -32, -48, -70, -67, -62, -44, Field.EQ, 33, Field.AUTONUMOUT, 17, 15, 56, Field.AUTONUMOUT, 18, 21, 23, 42, Field.MACROBUTTON, Field.MERGESEQ, Field.TOA, 80, 80, Field.TOA, 78, Field.FORMCHECKBOX, 0, Field.INCLUDEPICTURE, Field.AUTOTEXT, Field.INCLUDETEXT, Field.FILESIZE, Field.INCLUDEPICTURE, 0, -23, 2, -1, 2, 3, 11, 2, -76, -43, -22, -41, -76, 0, -7, 10, -7, 0, -50, -76, 44, Field.FILESIZE, Field.SECTIONPAGES, Field.FILESIZE, Field.FORMTEXT, 78, Field.FILESIZE, -9, 24, Field.DDE, 26, -9, Field.FORMCHECKBOX, Field.TOA, Field.FORMTEXT, 61, 64, Field.INCLUDEPICTURE, 60, 17, -9, 12, Field.PAGEREF, 34, Field.PAGEREF, Field.ASK, Field.DDEAUTO, Field.PAGEREF, -41, -1, -4, 13, -6, -41, Field.QUOTE, Field.NUMCHARS, Field.DDE, Field.NUMCHARS, Field.QUOTE, -41, 42, 43, 41, 32, Field.PAGEREF, 30, -15, -41, Field.GOTOBUTTON, Field.MERGESEQ, Field.NOTEREF, Field.MERGESEQ, 76, Field.ADVANCE, Field.MERGESEQ, -3, Field.PAGEREF, 34, Field.MACROBUTTON, 32, -3, 77, Field.AUTOTEXT, 76, Field.INCLUDEPICTURE, Field.FORMTEXT, Field.TOA, Field.SECTIONPAGES, -3, 80, Field.ADDIN, Field.AUTOTEXT, Field.FORMTEXT, Field.MERGESEQ, Field.INCLUDETEXT, 23, -3, -7, 10, 2, 16, 14, 10, 30, -16, -34, -36, -60, -65, -88, -36, -28, -85, -87, -92, Field.USERADDRESS, 20, 13, 25, Field.DDE, Field.NUMCHARS, 33, Field.FILLIN, -25, 29, 25, Field.NUMWORDS, -21, 0, 20, 3, 8, 14, -50, 4, 0, 2, -46, -52, 9, 14, 2, -25, -4, -23, -73, Field.SECTIONPAGES, Field.CONTROL, Field.INCLUDETEXT, 19, Field.TOA, 23, 4, 12, 24, 21, 42, Field.DATA, Field.DATA, -18, -21, -4, -73, -9, 5, -14, -64, 17, 13, 19, Field.NUMWORDS, 12, -8, -20, -3, -12, -7, -16, -9, -1, -16, -20, -1, -1, 12, 14, 11, 16, 11, 17, -20, -38, -26, -20, -18, -25, -32, -29, -47, -34, -28, -33, -29, -6, -20, -7, 
        -7, -24, -11, -10, -3, -71, 9, -4, -9, -8, 2, -62, -12, 9, -10, 43, 30, 33, 33, 26, 42, 29, 32, 32, 25, 23, -26, Field.AUTONUMLGL, Field.DATA, 43, 43, 36, Field.GLOSSARY, 43, Field.AUTONUMOUT, Field.GOTOBUTTON, 2, -19, -10, -12, -4, -19, 96, Field.MERGESEQ, Field.HYPERLINK, Field.DOCPROPERTY, 76, 82, Field.LISTNUM, Field.MERGESEQ, 2, -19, -6, -9, -12, -4, -19};
    }

    static {
        A0A();
        A05 = C0551Ct.A01(A07(657, 22, 61));
        A08 = Pattern.compile(A07(899, 10, 19));
        A06 = new HashMap<>();
        A00 = -1;
        A04 = new SparseIntArray();
        A04.put(66, 1);
        A04.put(77, 2);
        A04.put(88, 4);
        A04.put(100, 8);
        A03 = new SparseIntArray();
        A03.put(10, 1);
        A03.put(11, 4);
        A03.put(12, 8);
        A03.put(13, 16);
        A03.put(20, 32);
        A03.put(21, 64);
        A03.put(22, 128);
        A03.put(30, 256);
        A03.put(31, 512);
        A03.put(32, 1024);
        A03.put(40, 2048);
        A03.put(41, 4096);
        A03.put(42, 8192);
        A03.put(50, 16384);
        A03.put(51, Variant.VT_RESERVED);
        A03.put(52, 65536);
        A07 = new HashMap();
        A07.put(A07(345, 3, 76), 1);
        A07.put(A07(352, 3, 65), 4);
        A07.put(A07(355, 3, 9), 16);
        A07.put(A07(358, 3, 99), 64);
        A07.put(A07(361, 3, 70), 256);
        A07.put(A07(313, 4, 79), 1024);
        A07.put(A07(317, 4, 36), 4096);
        A07.put(A07(321, 4, 54), 16384);
        A07.put(A07(325, 4, 77), 65536);
        A07.put(A07(329, 4, 74), 262144);
        A07.put(A07(333, 4, 10), 1048576);
        A07.put(A07(337, 4, 66), 4194304);
        A07.put(A07(341, 4, 21), 16777216);
        A07.put(A07(221, 3, 72), 2);
        A07.put(A07(224, 3, 70), 8);
        A07.put(A07(227, 3, ShapeTypes.WEDGE_ELLIPSE_CALLOUT), 32);
        A07.put(A07(230, 3, 0), 128);
        A07.put(A07(UnknownRecord.BITMAP_00E9, 3, 93), 512);
        A07.put(A07(189, 4, 8), 2048);
        A07.put(A07(193, 4, ShapeTypes.ELLIPSE_RIBBON), 8192);
        A07.put(A07(197, 4, 100), Integer.valueOf(Variant.VT_RESERVED));
        A07.put(A07(201, 4, ShapeTypes.RIBBON_2), 131072);
        A07.put(A07(205, 4, 44), 524288);
        A07.put(A07(209, 4, 11), 2097152);
        A07.put(A07(213, 4, 15), 8388608);
        A07.put(A07(217, 4, 93), 33554432);
    }

    public static int A01(int i10) {
        if (i10 == 1 || i10 == 2) {
            return 25344;
        }
        switch (i10) {
            case 8:
                return 101376;
            case 16:
                return 101376;
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
                return 414720;
            case 256:
                return 414720;
            case 512:
                return 921600;
            case 1024:
                return 1310720;
            case 2048:
                return 2097152;
            case 4096:
                return 2097152;
            case 8192:
                return 2228224;
            case 16384:
                return 5652480;
            case Variant.VT_RESERVED /* 32768 */:
                return 9437184;
            case 65536:
                return 9437184;
            default:
                return -1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    public static Pair<Integer, Integer> A02(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split(A07(897, 2, 85));
        byte b10 = 0;
        String str2 = strArrSplit[0];
        switch (str2.hashCode()) {
            case 3006243:
                if (!str2.equals(A07(Constants.CP_GBK, 4, 25))) {
                    b10 = -1;
                } else {
                    b10 = 2;
                }
                break;
            case 3006244:
                if (!str2.equals(A07(940, 4, ShapeTypes.ACCENT_BORDER_CALLOUT_3))) {
                    b10 = -1;
                } else {
                    b10 = 3;
                }
                break;
            case 3199032:
                if (!str2.equals(A07(953, 4, 25))) {
                    b10 = -1;
                }
                break;
            case 3214780:
                if (!str2.equals(A07(957, 4, 34))) {
                    b10 = -1;
                } else {
                    b10 = 1;
                }
                break;
            default:
                b10 = -1;
                break;
        }
        if (b10 == 0 || b10 == 1) {
            return A04(str, strArrSplit);
        }
        if (b10 != 2 && b10 != 3) {
            return null;
        }
        return A03(str, strArrSplit);
    }

    public static Pair<Integer, Integer> A03(String str, String[] strArr) {
        Integer numValueOf;
        Integer numValueOf2;
        int length = strArr.length;
        String strA07 = A07(238, 37, 54);
        String strA08 = A07(425, 14, 38);
        if (length < 2) {
            Log.w(strA08, strA07 + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                numValueOf = Integer.valueOf(Integer.parseInt(strArr[1].substring(0, 2), 16));
                numValueOf2 = Integer.valueOf(Integer.parseInt(strArr[1].substring(4), 16));
            } else if (strArr.length >= 3) {
                numValueOf = Integer.valueOf(Integer.parseInt(strArr[1]));
                numValueOf2 = Integer.valueOf(Integer.parseInt(strArr[2]));
            } else {
                Log.w(strA08, strA07 + str);
                return null;
            }
            int profile = A04.get(numValueOf.intValue(), -1);
            if (profile == -1) {
                Log.w(strA08, A07(814, 21, 106) + numValueOf);
                return null;
            }
            int i10 = A03.get(numValueOf2.intValue(), -1);
            if (i10 == -1) {
                Log.w(strA08, A07(795, 19, 39) + numValueOf2);
                return null;
            }
            Integer numValueOf3 = Integer.valueOf(profile);
            Integer levelInteger = Integer.valueOf(i10);
            return new Pair<>(numValueOf3, levelInteger);
        } catch (NumberFormatException unused) {
            Log.w(strA08, strA07 + str);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a5, code lost:
    
        if (r6 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a7, code lost:
    
        android.util.Log.w(r4, A07(835, 27, 74) + r3.group(1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00c7, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00d1, code lost:
    
        if (r6 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ee, code lost:
    
        return new android.util.Pair<>(java.lang.Integer.valueOf(r7), r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair<java.lang.Integer, java.lang.Integer> A04(java.lang.String r9, java.lang.String[] r10) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.D4.A04(java.lang.String, java.lang.String[]):android.util.Pair");
    }

    public static C0551Ct A05() {
        return A05;
    }

    @Nullable
    public static C0551Ct A06(String str, boolean z10) throws D2 {
        List<C0551Ct> listA09 = A09(str, z10);
        if (listA09.isEmpty()) {
            return null;
        }
        return listA09.get(0);
    }

    public static synchronized List<C0551Ct> A09(String str, boolean z10) throws D2 {
        D1 d10 = new D1(str, z10);
        List<C0551Ct> list = A06.get(d10);
        if (list != null) {
            return list;
        }
        D3 vt = C0671Hs.A02 >= 21 ? new VT(z10) : new VU();
        ArrayList<C0551Ct> arrayListA08 = A08(d10, vt, str);
        if (z10 && arrayListA08.isEmpty() && 21 <= C0671Hs.A02 && C0671Hs.A02 <= 23) {
            vt = new VU();
            arrayListA08 = A08(d10, vt, str);
            if (!arrayListA08.isEmpty()) {
                Log.w(A07(425, 14, 38), A07(374, 51, 80) + str + A07(34, 12, 9) + arrayListA08.get(0).A02);
            }
        }
        if (A07(922, 14, 50).equals(str)) {
            arrayListA08.addAll(A08(new D1(A07(912, 10, 75), d10.A01), vt, str));
        }
        A0B(arrayListA08);
        List<C0551Ct> listUnmodifiableList = Collections.unmodifiableList(arrayListA08);
        A06.put(d10, listUnmodifiableList);
        return listUnmodifiableList;
    }

    public static void A0B(List<C0551Ct> list) {
        if (C0671Hs.A02 < 26 && list.size() > 1) {
            if (A07(583, 25, 111).equals(list.get(0).A02)) {
                for (int i10 = 1; i10 < list.size(); i10++) {
                    C0551Ct c0551Ct = list.get(i10);
                    if (A07(657, 22, 61).equals(c0551Ct.A02)) {
                        list.remove(i10);
                        list.add(0, c0551Ct);
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:116:0x0329  */
    /* JADX WARN: Code duplicated, block: B:122:0x034e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0393  */
    /* JADX WARN: Code duplicated, block: B:132:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:134:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:136:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:153:0x0426  */
    /* JADX WARN: Code duplicated, block: B:24:0x0087  */
    /* JADX WARN: Code duplicated, block: B:26:0x0097  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:45:0x010f  */
    /* JADX WARN: Code duplicated, block: B:47:0x012b  */
    /* JADX WARN: Code duplicated, block: B:52:0x013f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0148  */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02c1, code lost:
    
        if (A07(85, 5, 49).equals(com.facebook.ads.redexgen.X.C0671Hs.A03) != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x03d6, code lost:
    
        if (A07(769, 5, androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes.BORDER_CALLOUT_3).equals(com.facebook.ads.redexgen.X.C0671Hs.A03) != false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a5, code lost:
    
        if (A07(364, 10, 102).equals(r8) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0157, code lost:
    
        if (com.facebook.ads.redexgen.X.C0671Hs.A03.startsWith(A07(236, 2, 94)) != false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x023a, code lost:
    
        if (A07(774, 6, androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes.CLOUD_CALLOUT).equals(com.facebook.ads.redexgen.X.C0671Hs.A03) != false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean A0C(android.media.MediaCodecInfo r7, java.lang.String r8, boolean r9, java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 1216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.D4.A0C(android.media.MediaCodecInfo, java.lang.String, boolean, java.lang.String):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002a  */
    public static boolean A0D(String str) {
        if (C0671Hs.A02 <= 22) {
            if (A07(447, 10, ShapeTypes.ACCENT_BORDER_CALLOUT_3).equals(C0671Hs.A06)) {
                if (!A07(479, 22, 69).equals(str)) {
                }
                return true;
            }
            if (A07(439, 8, 11).equals(C0671Hs.A06)) {
                if (!A07(479, 22, 69).equals(str) || A07(501, 29, 80).equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
