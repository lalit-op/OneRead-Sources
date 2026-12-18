package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Semaphore;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@SuppressLint({"BadMethodUse-java.lang.String.length"})
public final class C1168aa implements AnonymousClass00 {
    public static byte[] A09;
    public static String[] A0A = {"2hmAfzTadn", "1uDqsMr9wv4o5ZghfCOZg4FuDp7sllqp", "nT1KYDstdBBAZ5nN", "UVqk4rMzzgqbiyaJgpoGMOUy0jQCoEBq", "ewXxsmpHr", "rT44HeCpkJQ", "C3kiv90mrVS0BL1BSM5Dfu9lHf0n3Csl", "grgxNBq6hb"};
    public static final String A0B;
    public final int A00;
    public final int A01;
    public final AnonymousClass08 A02;
    public final C0L A04;
    public final C7N A05;
    public final boolean A08;
    public final Map<String, File> A06 = Collections.synchronizedMap(new HashMap());
    public final Map<String, Semaphore> A07 = new HashMap();
    public final C0A A03 = new C0A();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 22 out of bounds for length 22
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0101: INVOKE 
  (r9v1 ?? I:com.facebook.ads.redexgen.X.0L)
  (r10 I:java.lang.String)
  (r11 I:int)
  (r12 I:java.lang.String)
  (r13 I:java.lang.Long)
  (r14 I:java.lang.Long)
  (r15 I:com.facebook.ads.redexgen.X.06)
 INTERFACE call: com.facebook.ads.redexgen.X.0L.ADx(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.06):void A[MD:(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.06):void (m)], block:B:40:0x00f6 */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x011b: INVOKE 
  (r9v0 ?? I:com.facebook.ads.redexgen.X.0L)
  (r10 I:java.lang.String)
  (r11 I:int)
  (r12 I:java.lang.String)
  (r13 I:java.lang.Long)
  (r14 I:java.lang.Long)
  (r15 I:com.facebook.ads.redexgen.X.06)
 INTERFACE call: com.facebook.ads.redexgen.X.0L.ADx(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.06):void A[MD:(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.06):void (m)], block:B:46:0x0110 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0100: MOVE (r15 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:40:0x00f6 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x011a: MOVE (r15 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:46:0x0110 */
    @Nullable
    private File A02(AnonymousClass06 anonymousClass06, String str, String str2, int i10, AnonymousClass09 anonymousClass09) throws Throwable {
        AnonymousClass06 anonymousClass07;
        String strADx;
        AnonymousClass06 anonymousClass08;
        String strADx2;
        C1164aW c1164aW;
        String strA03 = A03(222, 22, 68);
        try {
            String str3 = str;
            long jCurrentTimeMillis = System.currentTimeMillis();
            File file = new File(A01(this.A05), str2);
            C1164aW c1164aW2 = new C1164aW(file, new FV(IK.A0M(this.A05)));
            if (c1164aW2.A09()) {
                if (this.A08) {
                    String str4 = A03(49, 22, 106) + c1164aW2.A00.getName();
                }
                this.A06.put(str3, file);
                c1164aW2.A06();
                this.A04.ADy(str3, true, anonymousClass06);
                return file;
            }
            if (this.A08) {
                String str5 = A03(71, 26, ShapeTypes.WEDGE_RECT_CALLOUT) + c1164aW2.A00.getName();
            }
            if (!anonymousClass09.A04()) {
                return null;
            }
            int i11 = 0;
            this.A04.ADy(str3, false, anonymousClass06);
            while (i11 < this.A00) {
                try {
                    str3 = str3;
                    c1164aW = c1164aW2;
                    try {
                        A05(this.A05, c1164aW2, str3, i10, i11, jCurrentTimeMillis);
                        int iA03 = c1164aW.A03();
                        c1164aW.A06();
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        anonymousClass09.A00().A4E(file, this.A04);
                        this.A06.put(str3, file);
                        this.A04.ADx(str3, 2112, null, Long.valueOf(iA03), Long.valueOf(jCurrentTimeMillis2), anonymousClass06);
                        return file;
                    } catch (C0H e4) {
                        e = e4;
                        if (i11 == this.A00 - 1) {
                            A06(c1164aW);
                            if (e instanceof C1165aX) {
                                throw ((C1165aX) e);
                            }
                            if (e instanceof C1162aU) {
                                throw ((C1162aU) e);
                            }
                        }
                        i11++;
                        c1164aW2 = c1164aW;
                    }
                } catch (C0H e10) {
                    e = e10;
                    c1164aW = c1164aW2;
                }
            }
            c1164aW = c1164aW2;
            int iA04 = c1164aW.A03();
            c1164aW.A06();
            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
            anonymousClass09.A00().A4E(file, this.A04);
            this.A06.put(str3, file);
            this.A04.ADx(str3, 2112, null, Long.valueOf(iA04), Long.valueOf(jCurrentTimeMillis3), anonymousClass06);
            return file;
        } catch (C1162aU e11) {
            this.A04.ADx(strADx2, 2113, e11.toString(), null, null, anonymousClass08);
            if (!this.A08) {
                return null;
            }
            Log.e(A0B, strA03, e11);
            return null;
        } catch (C1165aX e12) {
            this.A04.ADx(strADx, 2119, e12.toString(), null, null, anonymousClass07);
            if (!this.A08) {
                return null;
            }
            Log.e(A0B, strA03, e12);
            return null;
        }
    }

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            int i14 = bArrCopyOfRange[i13] - i12;
            String[] strArr = A0A;
            if (strArr[5].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0A;
            strArr2[5] = "m9U6X0moZlc";
            strArr2[7] = "IfCNkNm6kG";
            bArrCopyOfRange[i13] = (byte) (i14 - 76);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A09 = new byte[]{-105, -33, -40, -22, -105, -39, -36, -36, -27, -105, -32, -27, -21, -36, -23, -23, -20, -25, -21, -36, -37, -91, -63, -75, -5, -2, 1, -6, -75, -8, 1, -6, -10, 3, -6, -7, -49, -75, -125, 117, -106, -55, -55, -70, -62, -59, -55, -113, 117, -7, 23, 25, 30, 31, 36, 29, -42, Field.NUMCHARS, 31, 34, Field.NUMWORDS, -42, 25, Field.PAGEREF, Field.QUOTE, Field.ASK, 34, Field.NUMWORDS, 42, Field.NUMWORDS, -42, 4, 34, 36, 41, 42, Field.GLOSSARY, Field.DATA, -31, Field.FILLIN, 42, Field.DDE, Field.ASK, -31, Field.GLOSSARY, 48, Field.AUTONUMLGL, -31, 36, 48, Field.DDEAUTO, Field.EQ, Field.DDE, Field.ASK, Field.AUTONUMLGL, Field.ASK, -31, -91, -61, -59, -54, -53, -48, -55, -126, -47, -56, -126, -32, -2, 11, -60, 17, -67, 0, 9, 12, 16, 2, -67, 0, -2, 0, 5, 2, -67, 3, 6, 9, 2, -53, -80, -50, -37, -108, -31, -115, -33, -46, -50, -47, -115, -50, -32, -32, -46, -31, -32, -101, -69, -39, -26, -97, -20, -104, -22, -35, -39, -36, -104, -28, -35, -26, -33, -20, -32, -104, -25, -34, -104, -72, -39, -32, -39, -24, -35, -30, -37, -108, -41, -43, -41, -36, -39, -108, -38, -35, -32, -39, -108, -43, -38, -24, -39, -26, -108, -39, -20, -41, -39, -39, -40, -35, -30, -37, -108, -26, -39, -24, -26, -19, -108, -43, -24, -24, -39, -31, -28, -24, -25, -82, -108, -43, 2, 2, -1, 2, -80, -13, -15, -13, -8, -7, -2, -9, -80, 4, -8, -11, -80, -10, -7, -4, -11, -54, -9, -9, -12, -9, -91, -24, -15, -22, -26, -13, -18, -13, -20, -91, -21, -18, -15, -22, -72, -27, -27, -30, -27, -109, -42, -33, -30, -26, -36, -31, -38, -109, -26, -30, -24, -27, -42, -40, -72, -35, -46, -34, -36, -33, -37, -44, -29, -44, -113, -31, -44, -30, -33, -34, -35, -30, -44, -99, -65, -35, -28, -44, -39, -46, -117, -33, -38, -117, -35, -48, -52, -49, -117, -73, -70, -60, -51, -125, -68, -65, -62, -69, -125, -71, -73, -71, -66, -69, -18, 0, 0, -14, 1, -57, -68, -68, -68, 5, 8, 11, 4, -39, -50, -50, -50, 0, 13, 3, 17, 14, 8, 3, -2, 0, 18, 18, 4, 19, -50};
        String[] strArr = A0A;
        if (strArr[1].charAt(5) == strArr[3].charAt(5)) {
            throw new RuntimeException();
        }
        A0A[6] = "1YrvosXM8zHw8wsMUb3ulJ8Xgx5scBHO";
    }

    static {
        A04();
        A0B = C1168aa.class.getSimpleName();
    }

    public C1168aa(C7N c7n, AnonymousClass08 anonymousClass08, C0L c0l) {
        this.A05 = c7n;
        this.A08 = anonymousClass08.A02();
        this.A00 = anonymousClass08.A00();
        this.A04 = c0l;
        this.A01 = anonymousClass08.A01();
        this.A02 = anonymousClass08;
    }

    public static C0K A00(Context context, String str) throws C0H {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i10 = inputStreamOpen.read(bArr, 0, bArr.length);
                if (i10 != -1) {
                    byteArrayOutputStream.write(bArr, 0, i10);
                } else {
                    C0K source = new C1166aY(byteArrayOutputStream.toByteArray());
                    return source;
                }
            }
        } catch (IOException e4) {
            throw new C0H(A03(ShapeTypes.PLUS, 18, 33), e4);
        }
    }

    public static File A01(Context context) {
        return new File(context.getCacheDir(), A03(318, 15, 10));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x009c  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b6 A[Catch: all -> 0x0119, 0H -> 0x011b, TRY_ENTER, TryCatch #12 {0H -> 0x011b, blocks: (B:12:0x0079, B:36:0x00fe, B:42:0x0111, B:34:0x00f8, B:26:0x00b6, B:28:0x00be), top: B:103:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00be A[Catch: all -> 0x0119, 0H -> 0x011b, TryCatch #12 {0H -> 0x011b, blocks: (B:12:0x0079, B:36:0x00fe, B:42:0x0111, B:34:0x00f8, B:26:0x00b6, B:28:0x00be), top: B:103:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ea A[Catch: all -> 0x015b, 0H -> 0x015d, TRY_ENTER, TryCatch #10 {0H -> 0x015d, blocks: (B:9:0x0051, B:15:0x0085, B:40:0x010b, B:47:0x011d, B:37:0x0102, B:39:0x0108, B:31:0x00ea, B:32:0x00f1), top: B:107:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00f8 A[Catch: all -> 0x0119, 0H -> 0x011b, LOOP:0: B:32:0x00f1->B:34:0x00f8, LOOP_END, TRY_ENTER, TryCatch #12 {0H -> 0x011b, blocks: (B:12:0x0079, B:36:0x00fe, B:42:0x0111, B:34:0x00f8, B:26:0x00b6, B:28:0x00be), top: B:103:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00fe A[ADDED_TO_REGION, Catch: all -> 0x0119, 0H -> 0x011b, REMOVE, TRY_LEAVE, TryCatch #12 {0H -> 0x011b, blocks: (B:12:0x0079, B:36:0x00fe, B:42:0x0111, B:34:0x00f8, B:26:0x00b6, B:28:0x00be), top: B:103:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0102 A[Catch: all -> 0x015b, 0H -> 0x015d, TRY_ENTER, TryCatch #10 {0H -> 0x015d, blocks: (B:9:0x0051, B:15:0x0085, B:40:0x010b, B:47:0x011d, B:37:0x0102, B:39:0x0108, B:31:0x00ea, B:32:0x00f1), top: B:107:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0111 A[Catch: all -> 0x0119, 0H -> 0x011b, TRY_ENTER, TRY_LEAVE, TryCatch #12 {0H -> 0x011b, blocks: (B:12:0x0079, B:36:0x00fe, B:42:0x0111, B:34:0x00f8, B:26:0x00b6, B:28:0x00be), top: B:103:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:96:0x0166 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:28:0x00be, please report this as an issue */
    private void A05(Context context, C1164aW c1164aW, String str, int i10, int i11, long j10) throws Throwable {
        C0K c1163aV;
        int iA06;
        int sourceLength;
        int length;
        boolean z10;
        boolean zA07;
        byte[] bArr;
        int i12;
        int iA07;
        String strA03 = A03(263, 20, 39);
        String strA04 = A03(342, 22, 83);
        if (str.startsWith(strA04)) {
            String localUrl = str.substring(strA04.length());
            c1163aV = A00(context, localUrl);
        } else {
            String strA05 = A03(333, 9, 65);
            if (str.startsWith(strA05)) {
                String localUrl2 = str.substring(strA05.length());
                c1163aV = A00(context, localUrl2);
            } else {
                c1163aV = new C1163aV(str, i10);
            }
        }
        try {
            if (this.A08) {
                try {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(A03(303, 15, 31));
                    sb2.append(str);
                    sb2.append(A03(38, 11, 9));
                    try {
                        sb2.append(i11);
                        sb2.toString();
                        sourceLength = c1164aW.A03();
                        length = c1163aV.length();
                        if (A0A[2].length() != 16) {
                            throw new RuntimeException();
                        }
                        String[] strArr = A0A;
                        strArr[1] = "eTbeym3Ey2TfwhNFyBG6ZkfAKtzQxWab";
                        strArr[3] = "sd4JUTjhNLXLgefrlj4RQDt9w4Pjz5Uj";
                        if (length < 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            zA07 = A07(c1164aW);
                            if (this.A08) {
                                String str2 = A03(ShapeTypes.FLOW_CHART_SORT, 21, 44) + str + A03(22, 16, 73) + zA07;
                            }
                        }
                        try {
                            try {
                                if (!z10 || sourceLength < length) {
                                    c1163aV.ADG(sourceLength);
                                    bArr = new byte[8192];
                                    while (true) {
                                        i12 = c1163aV.read(bArr);
                                        if (i12 == -1) {
                                            break;
                                        } else {
                                            c1164aW.A08(bArr, i12);
                                        }
                                    }
                                    if (!z10 || c1164aW.A03() == length) {
                                        c1164aW.A07();
                                        iA07 = 0;
                                        if (c1163aV instanceof C1163aV) {
                                            iA07 = ((C1163aV) c1163aV).A06();
                                        }
                                        this.A05.A07().A9M(j10, System.currentTimeMillis() - j10, c1164aW.A03(), 0L, iA07, null);
                                        c1163aV.close();
                                        return;
                                    }
                                    throw new C1165aX(A03(283, 20, 35));
                                }
                                c1163aV.close();
                                return;
                            } catch (C0H | IllegalArgumentException e4) {
                                if (this.A08) {
                                    Log.e(A0B, strA03, e4);
                                    return;
                                }
                                return;
                            }
                            if (!z10) {
                                c1164aW.A07();
                            } else {
                                throw new C1165aX(A03(283, 20, 35));
                            }
                            iA07 = 0;
                            if (c1163aV instanceof C1163aV) {
                                iA07 = ((C1163aV) c1163aV).A06();
                            }
                            this.A05.A07().A9M(j10, System.currentTimeMillis() - j10, c1164aW.A03(), 0L, iA07, null);
                        } catch (C0H e10) {
                            e = e10;
                        }
                    } catch (C0H e11) {
                        e = e11;
                    }
                } catch (C0H e12) {
                    e = e12;
                }
                iA06 = 0;
                if (c1163aV instanceof C1163aV) {
                    iA06 = ((C1163aV) c1163aV).A06();
                }
                try {
                    this.A05.A07().A9M(j10, System.currentTimeMillis() - j10, 0L, 0L, iA06, null);
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                sourceLength = c1164aW.A03();
                length = c1163aV.length();
                if (A0A[2].length() != 16) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0A;
                strArr2[1] = "eTbeym3Ey2TfwhNFyBG6ZkfAKtzQxWab";
                strArr2[3] = "sd4JUTjhNLXLgefrlj4RQDt9w4Pjz5Uj";
                if (length < 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    zA07 = A07(c1164aW);
                    if (this.A08) {
                        String str3 = A03(ShapeTypes.FLOW_CHART_SORT, 21, 44) + str + A03(22, 16, 73) + zA07;
                    }
                }
                if (!z10) {
                    c1163aV.ADG(sourceLength);
                    bArr = new byte[8192];
                    while (true) {
                        i12 = c1163aV.read(bArr);
                        if (i12 == -1) {
                            break;
                        } else {
                            c1164aW.A08(bArr, i12);
                        }
                    }
                    if (!z10) {
                        c1164aW.A07();
                    } else {
                        throw new C1165aX(A03(283, 20, 35));
                    }
                    iA07 = 0;
                    if (c1163aV instanceof C1163aV) {
                        iA07 = ((C1163aV) c1163aV).A06();
                    }
                    this.A05.A07().A9M(j10, System.currentTimeMillis() - j10, c1164aW.A03(), 0L, iA07, null);
                    c1163aV.close();
                    return;
                }
                c1163aV.ADG(sourceLength);
                bArr = new byte[8192];
                while (true) {
                    i12 = c1163aV.read(bArr);
                    if (i12 == -1) {
                        break;
                    } else {
                        c1164aW.A08(bArr, i12);
                    }
                }
                if (!z10) {
                    c1164aW.A07();
                } else {
                    throw new C1165aX(A03(283, 20, 35));
                }
                iA07 = 0;
                if (c1163aV instanceof C1163aV) {
                    iA07 = ((C1163aV) c1163aV).A06();
                }
                this.A05.A07().A9M(j10, System.currentTimeMillis() - j10, c1164aW.A03(), 0L, iA07, null);
                c1163aV.close();
                return;
                if (!z10) {
                    c1164aW.A07();
                } else {
                    throw new C1165aX(A03(283, 20, 35));
                }
                iA07 = 0;
                if (c1163aV instanceof C1163aV) {
                    iA07 = ((C1163aV) c1163aV).A06();
                }
                this.A05.A07().A9M(j10, System.currentTimeMillis() - j10, c1164aW.A03(), 0L, iA07, null);
                c1163aV.close();
                return;
                iA06 = 0;
                if (c1163aV instanceof C1163aV) {
                    iA06 = ((C1163aV) c1163aV).A06();
                }
                this.A05.A07().A9M(j10, System.currentTimeMillis() - j10, 0L, 0L, iA06, null);
                throw e;
            }
        } catch (C0H e13) {
            e = e13;
        }
        try {
            c1163aV.close();
        } catch (C0H | IllegalArgumentException e14) {
            boolean z11 = this.A08;
            String[] strArr3 = A0A;
            if (strArr3[5].length() != strArr3[7].length()) {
                A0A[6] = "T9HhHUPHmRtDRYih6csTBmWckuigXZik";
                if (z11) {
                    Log.e(A0B, strA03, e14);
                }
            } else if (z11) {
                Log.e(A0B, strA03, e14);
            }
        }
        throw th;
    }

    @SuppressLint({"CatchGeneralException"})
    private void A06(C1164aW c1164aW) {
        try {
            File fileA04 = c1164aW.A04();
            if (fileA04.exists()) {
                c1164aW.A06();
                boolean zDelete = fileA04.delete();
                if (this.A08) {
                    Log.i(A0B, A03(ShapeTypes.ACTION_BUTTON_DOCUMENT, 52, 40) + zDelete);
                }
            }
        } catch (Exception e4) {
            if (this.A08) {
                Log.e(A0B, A03(108, 23, 81), e4);
            }
        }
    }

    private boolean A07(C1164aW c1164aW) {
        try {
            c1164aW.A05();
            return true;
        } catch (C1162aU e4) {
            boolean z10 = this.A08;
            if (A0A[6].charAt(7) == 'U') {
                throw new RuntimeException();
            }
            A0A[6] = "AEs2mSbxTVyMZvMH4XlDgcN9VznTkYzp";
            if (z10) {
                Log.e(A0B, A03(244, 19, 57), e4);
                return false;
            }
            return false;
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.09 != com.facebook.ads.cache.config.CacheRequestConfig<T> */
    public final <T> AnonymousClass02<T> A08(AnonymousClass06 anonymousClass06, AnonymousClass09<T> anonymousClass09) {
        Semaphore semaphore;
        if (anonymousClass09.A03()) {
            File file = this.A06.get(anonymousClass06.A09);
            if (file != null) {
                this.A04.ADy(anonymousClass06.A09, true, anonymousClass06);
                return anonymousClass09.A00().A3B(file, this.A04);
            }
            this.A04.ADy(anonymousClass06.A09, false, anonymousClass06);
            return new AnonymousClass02<>(false, null);
        }
        String str = anonymousClass06.A09;
        String str2 = anonymousClass06.A04;
        StringBuilder sb2 = new StringBuilder();
        String baseUrl = this.A03.A03(str);
        sb2.append(baseUrl);
        sb2.append(str2);
        String string = sb2.toString();
        synchronized (this.A07) {
            semaphore = this.A07.get(string);
            if (semaphore == null) {
                semaphore = new Semaphore(1);
                this.A07.put(string, semaphore);
            }
            try {
            } catch (Throwable th2) {
                semaphore.release();
                synchronized (this.A07) {
                    this.A07.remove(string);
                    throw th2;
                }
            }
        }
        try {
            semaphore.acquire();
            File fileA02 = A02(anonymousClass06, str, string, this.A01, anonymousClass09);
            if (fileA02 != null) {
                AnonymousClass02<T> anonymousClass02A3B = anonymousClass09.A00().A3B(fileA02, this.A04);
                semaphore.release();
                synchronized (this.A07) {
                    this.A07.remove(string);
                }
                return anonymousClass02A3B;
            }
            AnonymousClass02<T> anonymousClass02 = new AnonymousClass02<>(false, null);
            semaphore.release();
            synchronized (this.A07) {
                this.A07.remove(string);
            }
            return anonymousClass02;
        } catch (InterruptedException unused) {
            if (this.A08) {
                StringBuilder sb3 = new StringBuilder();
                String baseUrl2 = A03(97, 11, 22);
                sb3.append(baseUrl2);
                sb3.append(str);
                String baseUrl3 = A03(0, 22, 43);
                sb3.append(baseUrl3);
                sb3.toString();
            }
            AnonymousClass02<T> anonymousClass03 = new AnonymousClass02<>(false, null);
            semaphore.release();
            synchronized (this.A07) {
                this.A07.remove(string);
                return anonymousClass03;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass00
    public final AnonymousClass02<Bitmap> AEN(AnonymousClass06 anonymousClass06, boolean z10) {
        return A08(anonymousClass06, new AnonymousClass09(new C1171ad(anonymousClass06.A01, anonymousClass06.A00, this.A02.A04(), this.A02.A03(), z10)));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.09 != com.facebook.ads.cache.config.CacheRequestConfig<java.io.File> */
    @Override // com.facebook.ads.redexgen.X.AnonymousClass00
    @Nullable
    public final File AEO(AnonymousClass06 anonymousClass06) {
        AnonymousClass09 anonymousClass09 = new AnonymousClass09(new C1170ac());
        anonymousClass09.A01(true);
        anonymousClass09.A02(false);
        return (File) A08(anonymousClass06, anonymousClass09).A00();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass00
    @Nullable
    public final String AEP(AnonymousClass06 anonymousClass06) {
        return (String) A08(anonymousClass06, new AnonymousClass09(new C1169ab())).A00();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.09 != com.facebook.ads.cache.config.CacheRequestConfig<java.lang.String> */
    @Override // com.facebook.ads.redexgen.X.AnonymousClass00
    @Nullable
    public final String AEQ(AnonymousClass06 anonymousClass06) {
        AnonymousClass09 anonymousClass09 = new AnonymousClass09(new C1169ab());
        anonymousClass09.A01(true);
        anonymousClass09.A02(false);
        return (String) A08(anonymousClass06, anonymousClass09).A00();
    }
}
