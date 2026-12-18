package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.hpsf.Variant;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7u, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C04367u {
    public static AtomicInteger A00;
    public static byte[] A01;
    public static String[] A02 = {"TEIgz1GSUxi0w6HxI", "WqDufwBE7AlvD41n6qdN4YbCXU2LtDad", "95AkSvnB6didgYS0", "q9Pm9O4XheyxpjJIaV85netzFUNpUTJ1", "laKi0sQOm1cRNFPmXQKezZzTFfBBOlTJ", "R9By8R7rHrFXxi8d0eZrOpOQKJFwFXXr", "DNKj97yZe49oXEmfRz7aINNiwqbkjDQZ", "HsAQREGxpVIGFVt11mTJ2r8ajNtMZb1h"};
    public static final Object A03;
    public static final String A04;
    public static final Map<String, Integer> A05;
    public static final Set<String> A06;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C04387w A01(String str, C7N c7n, Map<String, String> map) {
        C04387w c04387w = null;
        try {
            c04387w = new C04387w(c7n.A08().A01(), c7n.A08().A02(), new C04237g(str, map, true).A02());
            A0C(c04387w, c7n);
            return c04387w;
        } catch (Exception unused) {
            return c04387w;
        }
    }

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ ShapeTypes.ELLIPSE_RIBBON);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static JSONArray A04(C7N c7n, int i10) {
        InterfaceC04337r interfaceC04337rA07;
        JSONArray jSONArray = new JSONArray();
        synchronized (A03) {
            FileInputStream fileInputStreamOpenFileInput = null;
            InputStreamReader inputStreamReader = null;
            BufferedReader bufferedReader = null;
            try {
                try {
                    try {
                        if (new File(c7n.getFilesDir(), ProcessUtils.getProcessSpecificName(A02(281, 9, 51), c7n)).exists()) {
                            fileInputStreamOpenFileInput = c7n.openFileInput(ProcessUtils.getProcessSpecificName(A02(281, 9, 51), c7n));
                            inputStreamReader = new InputStreamReader(fileInputStreamOpenFileInput);
                            bufferedReader = new BufferedReader(inputStreamReader);
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null || i10 == 0) {
                                    break;
                                }
                                JSONObject jSONObject = new JSONObject(line);
                                if (!jSONObject.has(A02(260, 7, 27))) {
                                    jSONObject.put(A02(260, 7, 27), String.valueOf(0));
                                }
                                String string = jSONObject.getString(A02(343, 2, ShapeTypes.LEFT_RIGHT_RIBBON));
                                if (!A06.contains(string)) {
                                    int i11 = jSONObject.getInt(A02(260, 7, 27));
                                    if (A05.containsKey(string)) {
                                        jSONObject.put(A02(260, 7, 27), String.valueOf(A05.get(string)));
                                    } else {
                                        A0E(string, i11);
                                    }
                                    jSONArray.put(jSONObject);
                                    if (i10 > 0) {
                                        i10--;
                                    }
                                }
                            }
                        }
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e4) {
                                e = e4;
                                interfaceC04337rA07 = c7n.A07();
                                interfaceC04337rA07.A3S(e);
                            }
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (fileInputStreamOpenFileInput != null) {
                            fileInputStreamOpenFileInput.close();
                        }
                    } catch (IOException | JSONException e10) {
                        c7n.A07().A3S(e10);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e11) {
                                e = e11;
                                interfaceC04337rA07 = c7n.A07();
                                interfaceC04337rA07.A3S(e);
                            }
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (fileInputStreamOpenFileInput != null) {
                            fileInputStreamOpenFileInput.close();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (Throwable th3) {
                if (0 != 0) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e12) {
                        c7n.A07().A3S(e12);
                        throw th3;
                    }
                }
                if (0 != 0) {
                    inputStreamReader.close();
                }
                if (0 != 0) {
                    fileInputStreamOpenFileInput.close();
                }
                throw th3;
            }
        }
        return jSONArray;
    }

    public static void A06() {
        A01 = new byte[]{7, Field.SHAPE, Field.FORMDROPDOWN, Field.IMPORT, 1, Field.NUMCHARS, 3, 48, Field.NUMCHARS, 6, 29, 7, 22, 1, Field.TOA, Field.FORMDROPDOWN, Field.BARCODE, 29, 18, Field.HTMLCONTROL, 8, Field.BIDIOUTLINE, 24, 25, 16, 25, 8, 25, Field.BIDIOUTLINE, 24, 25, 30, 9, Field.NUMWORDS, Field.BIDIOUTLINE, 25, 10, 25, 18, 8, 15, Field.BIDIOUTLINE, 26, 21, 16, 25, 82, 14, 44, Field.QUOTE, 106, Field.SYMBOL, 109, 41, Field.DATA, 33, Field.DATA, Field.SYMBOL, Field.DATA, 109, 43, 36, 33, Field.DATA, 108, 119, 118, 113, 102, 116, 108, 99, 97, 118, 117, 42, 25, 10, 1, Field.NUMWORDS, 44, 0, 26, 1, Field.NUMWORDS, 41, Field.DDE, Field.DDEAUTO, 26, 11, 6, 10, 1, 12, 10, 33, 10, Field.NUMWORDS, 24, 0, 29, 4, 31, 58, 61, Field.DATA, 42, 111, 43, 42, Field.DDE, 58, Field.DATA, 111, 42, Field.SYMBOL, 42, 33, 59, 60, 111, 41, Field.ASK, Field.QUOTE, 42, 97, Field.FILESIZE, 9, Field.ASK, Field.QUOTE, 42, 111, 60, Field.ASK, Field.AUTONUMLGL, 42, 117, 111, 111, Field.CONTROL, Field.DOCPROPERTY, 76, 76, Field.AUTOTEXTLIST, Field.HYPERLINK, Field.NUMCHARS, Field.AUTOTEXTLIST, 74, Field.AUTOTEXTLIST, 82, Field.NOTEREF, Field.AUTOTEXT, 18, Field.DATA, 16, 18, 11, 11, 18, 21, Field.NUMCHARS, Field.HTMLCONTROL, 24, 20, 9, 9, 14, 11, 15, 30, 31, Field.HTMLCONTROL, 31, 30, 25, 14, Field.NUMCHARS, Field.HTMLCONTROL, 30, 13, 30, 21, 15, Field.HTMLCONTROL, 23, 18, 21, 30, Field.DOCPROPERTY, 98, Field.INCLUDETEXT, Field.AUTOTEXT, Field.SHAPE, Field.HYPERLINK, Field.ADDIN, 22, Field.SECTIONPAGES, Field.AUTOTEXTLIST, 22, Field.INCLUDEPICTURE, Field.FORMTEXT, 82, Field.CONTROL, Field.SECTIONPAGES, Field.FORMDROPDOWN, 22, Field.INCLUDEPICTURE, Field.HYPERLINK, Field.INCLUDETEXT, Field.FORMDROPDOWN, Field.DOCPROPERTY, Field.AUTOTEXTLIST, Field.INCLUDETEXT, 82, Field.FORMDROPDOWN, 82, 22, 82, Field.FORMDROPDOWN, Field.ADVANCE, Field.INCLUDEPICTURE, Field.ADDIN, 122, Field.AUTOTEXTLIST, Field.ADDIN, 115, 64, Field.FORMDROPDOWN, Field.HYPERLINK, Field.SECTIONPAGES, 24, 22, Field.CONTROL, 82, 82, Field.SHAPE, Field.HYPERLINK, Field.ADDIN, 22, Field.SECTIONPAGES, Field.AUTOTEXTLIST, 22, 121, Field.HYPERLINK, Field.ADDIN, Field.AUTOTEXTLIST, Field.SHAPE, Field.HYPERLINK, Field.ADDIN, 115, 64, Field.FORMDROPDOWN, Field.HYPERLINK, Field.SECTIONPAGES, 24, 58, 17, 0, 8, 21, 6, 19, 19, 2, 10, 23, 19, Field.HYPERLINK, Field.ADDRESSBLOCK, Field.NOTEREF, Field.ADDRESSBLOCK, 127, 126, Field.INCLUDETEXT, 119, 116, 124, 124, 114, 117, 124, 43, 42, Field.DDE, 58, Field.DATA, Field.QUOTE, 32, Field.DATA, 60, Field.HTMLCONTROL, Field.ADVANCE, Field.FORMDROPDOWN, Field.ADVANCE, 78, Field.DOCPROPERTY, Field.HYPERLINK, Field.AUTOTEXTLIST, 29, Field.HYPERLINK, Field.MERGESEQ, Field.HYPERLINK, Field.FORMDROPDOWN, Field.TOA, 29, 78, Field.DOCPROPERTY, 82, Field.NOTEREF, Field.ADDIN, Field.AUTOTEXTLIST, 29, Field.FORMDROPDOWN, 82, Field.TOA, 29, Field.SHAPE, Field.HYPERLINK, 29, Field.NOTEREF, 77, Field.AUTOTEXTLIST, Field.BIDIOUTLINE, Field.TOA, Field.HYPERLINK, Field.AUTOTEXTLIST, 29, Field.TOA, 82, 29, 114, Field.FORMDROPDOWN, Field.LISTNUM, 82, Field.ADVANCE, Field.FORMDROPDOWN, Field.LISTNUM, 120, Field.MERGESEQ, Field.HYPERLINK, Field.FORMDROPDOWN, Field.TOA, 19, 107, 102, 126, 104, 126, 126, 100, 98, 99, 82, 100, 105, Field.NOTEREF, Field.GREETINGLINE, Field.NOTEREF, Field.NOTEREF, 82, Field.ADVANCE, Field.DOCPROPERTY, 100, Field.AUTOTEXT, 82, 86, Field.GREETINGLINE, 105, 113, 115, 106, 106, 127, 126, Field.SHAPE, 108, 127, 116, 110, 105, 58, Field.FILLIN, 58, Field.EQ, Field.IMPORT, 32, Field.AUTONUM, 59, Field.GOTOBUTTON, Field.FILLIN, Field.MERGESEQ, 77, Field.LISTNUM, 76, Field.SECTION, Field.NOTEREF, Field.ADDRESSBLOCK, 103, Field.HTMLCONTROL, Field.CONTROL, Field.BIDIOUTLINE, Field.ADDRESSBLOCK, 119, 106, 110, 102, Field.DOCPROPERTY, Field.HYPERLINK, Field.ADDIN, Field.INCLUDETEXT};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static boolean A0G(C7N c7n) {
        JSONArray jSONArray = new JSONArray();
        synchronized (A03) {
            int i10 = 0;
            FileInputStream fileInputStreamOpenFileInput = null;
            InputStreamReader inputStreamReader = null;
            BufferedReader bufferedReader = null;
            FileOutputStream fileOutputStreamOpenFileOutput = null;
            try {
                try {
                    if (new File(c7n.getFilesDir(), ProcessUtils.getProcessSpecificName(A02(281, 9, 51), c7n)).exists()) {
                        fileInputStreamOpenFileInput = c7n.openFileInput(ProcessUtils.getProcessSpecificName(A02(281, 9, 51), c7n));
                        inputStreamReader = new InputStreamReader(fileInputStreamOpenFileInput);
                        bufferedReader = new BufferedReader(inputStreamReader);
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            JSONObject jSONObject = new JSONObject(line);
                            String string = jSONObject.getString(A02(343, 2, ShapeTypes.LEFT_RIGHT_RIBBON));
                            if (!A06.contains(string)) {
                                if (A05.containsKey(string)) {
                                    Integer num = A05.get(string);
                                    Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : 0);
                                    int iA02 = IM.A02(c7n);
                                    if (iA02 <= -1 || numValueOf.intValue() <= iA02 - 1) {
                                        jSONObject.put(A02(260, 7, 27), String.valueOf(numValueOf));
                                        jSONArray.put(jSONObject);
                                    } else {
                                        A0D(string);
                                        i10++;
                                    }
                                } else {
                                    jSONArray.put(jSONObject);
                                }
                            }
                        }
                        StringBuilder sb2 = new StringBuilder();
                        int length = jSONArray.length();
                        for (int i11 = 0; i11 < length; i11++) {
                            sb2.append(jSONArray.getJSONObject(i11).toString());
                            sb2.append('\n');
                        }
                        fileOutputStreamOpenFileOutput = c7n.openFileOutput(ProcessUtils.getProcessSpecificName(A02(281, 9, 51), c7n), 0);
                        fileOutputStreamOpenFileOutput.write(sb2.toString().getBytes());
                    }
                    A09(c7n, A00(c7n));
                    if (i10 > 0) {
                        c7n.A07().A9C(A02(271, 10, 103), C04347s.A2V, new C04357t(A02(ShapeTypes.FLOW_CHART_MULTIDOCUMENT, 15, 64), A02(367, 16, 102) + i10));
                    }
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e4) {
                            c7n.A07().A3S(e4);
                        }
                    }
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                    if (fileOutputStreamOpenFileOutput != null) {
                        fileOutputStreamOpenFileOutput.close();
                    }
                    A06.clear();
                    A05.clear();
                    return true;
                } catch (IOException | JSONException e10) {
                    c7n.A07().A3S(e10);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e11) {
                            c7n.A07().A3S(e11);
                            A06.clear();
                            A05.clear();
                            return false;
                        }
                    }
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                    if (fileOutputStreamOpenFileOutput != null) {
                        fileOutputStreamOpenFileOutput.close();
                    }
                    A06.clear();
                    A05.clear();
                    return false;
                }
            } catch (Throwable th2) {
                if (0 != 0) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e12) {
                        c7n.A07().A3S(e12);
                        A06.clear();
                        A05.clear();
                        throw th2;
                    }
                }
                if (0 != 0) {
                    inputStreamReader.close();
                }
                if (0 != 0) {
                    fileInputStreamOpenFileInput.close();
                }
                if (0 != 0) {
                    fileOutputStreamOpenFileOutput.close();
                }
                A06.clear();
                A05.clear();
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0220 A[Catch: IOException -> 0x0238, all -> 0x024b, TryCatch #0 {IOException -> 0x0238, blocks: (B:115:0x021b, B:117:0x0220, B:119:0x0225, B:121:0x022a, B:123:0x022f, B:125:0x0234), top: B:133:0x021b, outer: #10 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0225 A[Catch: IOException -> 0x0238, all -> 0x024b, TryCatch #0 {IOException -> 0x0238, blocks: (B:115:0x021b, B:117:0x0220, B:119:0x0225, B:121:0x022a, B:123:0x022f, B:125:0x0234), top: B:133:0x021b, outer: #10 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x022a A[Catch: IOException -> 0x0238, all -> 0x024b, TryCatch #0 {IOException -> 0x0238, blocks: (B:115:0x021b, B:117:0x0220, B:119:0x0225, B:121:0x022a, B:123:0x022f, B:125:0x0234), top: B:133:0x021b, outer: #10 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x022f A[Catch: IOException -> 0x0238, all -> 0x024b, TryCatch #0 {IOException -> 0x0238, blocks: (B:115:0x021b, B:117:0x0220, B:119:0x0225, B:121:0x022a, B:123:0x022f, B:125:0x0234), top: B:133:0x021b, outer: #10 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0234 A[Catch: IOException -> 0x0238, all -> 0x024b, TRY_LEAVE, TryCatch #0 {IOException -> 0x0238, blocks: (B:115:0x021b, B:117:0x0220, B:119:0x0225, B:121:0x022a, B:123:0x022f, B:125:0x0234), top: B:133:0x021b, outer: #10 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x021b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x010b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x005b A[SYNTHETIC] */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A0H(C7N c7n) {
        int iIntValue;
        synchronized (A03) {
            int i10 = 0;
            FileInputStream fileInputStreamOpenFileInput = null;
            InputStreamReader inputStreamReader = null;
            BufferedReader bufferedReader = null;
            FileOutputStream fileOutputStreamOpenFileOutput = null;
            FileInputStream fileInputStreamOpenFileInput2 = null;
            FileOutputStream fileOutputStreamOpenFileOutput2 = null;
            try {
                try {
                    String processSpecificName = ProcessUtils.getProcessSpecificName(A02(281, 9, 51), c7n);
                    File file = new File(c7n.getFilesDir(), processSpecificName);
                    String str = processSpecificName + A02(FunctionEval.FunctionID.EXTERNAL_FUNC, 5, 25);
                    A0A(c7n, str);
                    if (file.exists()) {
                        fileOutputStreamOpenFileOutput2 = c7n.openFileOutput(str, Variant.VT_RESERVED);
                        fileInputStreamOpenFileInput = c7n.openFileInput(processSpecificName);
                        try {
                            inputStreamReader = new InputStreamReader(fileInputStreamOpenFileInput);
                            try {
                                bufferedReader = new BufferedReader(inputStreamReader);
                                while (true) {
                                    try {
                                        String line = bufferedReader.readLine();
                                        if (line == null) {
                                            break;
                                        }
                                        try {
                                            JSONObject jSONObject = new JSONObject(line);
                                            String string = jSONObject.getString(A02(343, 2, ShapeTypes.LEFT_RIGHT_RIBBON));
                                            if (!A06.contains(string)) {
                                                if (A05.containsKey(string)) {
                                                    try {
                                                        Integer num = A05.get(string);
                                                        if (num != null) {
                                                            try {
                                                                iIntValue = num.intValue();
                                                            } catch (IOException e4) {
                                                                e = e4;
                                                            } catch (JSONException e10) {
                                                                e = e10;
                                                                if (c7n.A04().A8f()) {
                                                                    Log.e(A04, A02(153, 36, 7), e);
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                if (bufferedReader != null) {
                                                                    try {
                                                                        bufferedReader.close();
                                                                    } catch (IOException e11) {
                                                                        c7n.A07().A3S(e11);
                                                                        A06.clear();
                                                                        A05.clear();
                                                                        throw th;
                                                                    }
                                                                }
                                                                if (inputStreamReader != null) {
                                                                    inputStreamReader.close();
                                                                }
                                                                if (fileInputStreamOpenFileInput != null) {
                                                                    fileInputStreamOpenFileInput.close();
                                                                }
                                                                if (fileOutputStreamOpenFileOutput != null) {
                                                                    fileOutputStreamOpenFileOutput.close();
                                                                }
                                                                if (fileInputStreamOpenFileInput2 != null) {
                                                                    fileInputStreamOpenFileInput2.close();
                                                                }
                                                                if (fileOutputStreamOpenFileOutput2 != null) {
                                                                    fileOutputStreamOpenFileOutput2.close();
                                                                }
                                                                A06.clear();
                                                                A05.clear();
                                                                throw th;
                                                            }
                                                        } else {
                                                            iIntValue = 0;
                                                        }
                                                        Integer numValueOf = Integer.valueOf(iIntValue);
                                                        int iA02 = IM.A02(c7n);
                                                        if (iA02 > -1) {
                                                            try {
                                                                if (numValueOf.intValue() > iA02 - 1) {
                                                                    try {
                                                                        try {
                                                                            A0D(string);
                                                                            i10++;
                                                                        } catch (IOException e12) {
                                                                            e = e12;
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            if (bufferedReader != null) {
                                                                                bufferedReader.close();
                                                                            }
                                                                            if (inputStreamReader != null) {
                                                                                inputStreamReader.close();
                                                                            }
                                                                            if (fileInputStreamOpenFileInput != null) {
                                                                                fileInputStreamOpenFileInput.close();
                                                                            }
                                                                            if (fileOutputStreamOpenFileOutput != null) {
                                                                                fileOutputStreamOpenFileOutput.close();
                                                                            }
                                                                            if (fileInputStreamOpenFileInput2 != null) {
                                                                                fileInputStreamOpenFileInput2.close();
                                                                            }
                                                                            if (fileOutputStreamOpenFileOutput2 != null) {
                                                                                fileOutputStreamOpenFileOutput2.close();
                                                                            }
                                                                            A06.clear();
                                                                            A05.clear();
                                                                            throw th;
                                                                        }
                                                                    } catch (JSONException e13) {
                                                                        e = e13;
                                                                        if (c7n.A04().A8f()) {
                                                                            Log.e(A04, A02(153, 36, 7), e);
                                                                        }
                                                                    }
                                                                }
                                                            } catch (IOException e14) {
                                                                e = e14;
                                                            } catch (JSONException e15) {
                                                                e = e15;
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                if (bufferedReader != null) {
                                                                    bufferedReader.close();
                                                                }
                                                                if (inputStreamReader != null) {
                                                                    inputStreamReader.close();
                                                                }
                                                                if (fileInputStreamOpenFileInput != null) {
                                                                    fileInputStreamOpenFileInput.close();
                                                                }
                                                                if (fileOutputStreamOpenFileOutput != null) {
                                                                    fileOutputStreamOpenFileOutput.close();
                                                                }
                                                                if (fileInputStreamOpenFileInput2 != null) {
                                                                    fileInputStreamOpenFileInput2.close();
                                                                }
                                                                if (fileOutputStreamOpenFileOutput2 != null) {
                                                                    fileOutputStreamOpenFileOutput2.close();
                                                                }
                                                                A06.clear();
                                                                A05.clear();
                                                                throw th;
                                                            }
                                                        }
                                                        jSONObject.put(A02(260, 7, 27), String.valueOf(numValueOf));
                                                        fileOutputStreamOpenFileOutput2.write((jSONObject.toString() + '\n').getBytes());
                                                    } catch (IOException e16) {
                                                        e = e16;
                                                    } catch (JSONException e17) {
                                                        e = e17;
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                    }
                                                } else {
                                                    fileOutputStreamOpenFileOutput2.write((jSONObject.toString() + '\n').getBytes());
                                                }
                                            }
                                        } catch (JSONException e18) {
                                            e = e18;
                                        }
                                    } catch (IOException e19) {
                                        e = e19;
                                    } catch (Throwable th6) {
                                        th = th6;
                                    }
                                    c7n.A07().A3S(e);
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                        } catch (IOException e20) {
                                            c7n.A07().A3S(e20);
                                        }
                                    }
                                    if (inputStreamReader != null) {
                                        inputStreamReader.close();
                                    }
                                    if (fileInputStreamOpenFileInput != null) {
                                        fileInputStreamOpenFileInput.close();
                                    }
                                    if (fileOutputStreamOpenFileOutput != null) {
                                        fileOutputStreamOpenFileOutput.close();
                                    }
                                    if (fileInputStreamOpenFileInput2 != null) {
                                        fileInputStreamOpenFileInput2.close();
                                    }
                                    if (fileOutputStreamOpenFileOutput2 != null) {
                                        fileOutputStreamOpenFileOutput2.close();
                                    }
                                    A06.clear();
                                    A05.clear();
                                    return false;
                                }
                                fileInputStreamOpenFileInput2 = c7n.openFileInput(str);
                                fileOutputStreamOpenFileOutput = c7n.openFileOutput(processSpecificName, 0);
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i11 = fileInputStreamOpenFileInput2.read(bArr);
                                    if (i11 <= 0) {
                                        break;
                                    }
                                    fileOutputStreamOpenFileOutput.write(bArr, 0, i11);
                                }
                                fileInputStreamOpenFileInput2.close();
                                fileOutputStreamOpenFileOutput2.close();
                                A0A(c7n, str);
                            } catch (IOException e21) {
                                e = e21;
                            } catch (Throwable th7) {
                                th = th7;
                            }
                        } catch (IOException e22) {
                            e = e22;
                        } catch (Throwable th8) {
                            th = th8;
                        }
                    }
                    A09(c7n, A00(c7n));
                    if (i10 > 0) {
                        c7n.A07().A9C(A02(271, 10, 103), C04347s.A2V, new C04357t(A02(ShapeTypes.FLOW_CHART_MULTIDOCUMENT, 15, 64), A02(367, 16, 102) + i10));
                    }
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e23) {
                            c7n.A07().A3S(e23);
                        }
                    }
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                    if (fileOutputStreamOpenFileOutput != null) {
                        fileOutputStreamOpenFileOutput.close();
                    }
                    if (fileInputStreamOpenFileInput2 != null) {
                        fileInputStreamOpenFileInput2.close();
                    }
                    if (fileOutputStreamOpenFileOutput2 != null) {
                        fileOutputStreamOpenFileOutput2.close();
                    }
                    A06.clear();
                    A05.clear();
                    return true;
                } catch (Throwable th9) {
                    th = th9;
                }
            } catch (IOException e24) {
                e = e24;
            }
        }
    }

    static {
        A06();
        A04 = C04367u.class.getName();
        A03 = new Object();
        A06 = Collections.synchronizedSet(new HashSet());
        A05 = Collections.synchronizedMap(new HashMap());
        A00 = new AtomicInteger();
    }

    public static int A00(Context context) {
        return context.getSharedPreferences(ProcessUtils.getProcessSpecificName(A02(65, 10, 79), context), 0).getInt(A02(75, 10, 19), 0) - A06.size();
    }

    public static JSONArray A03(C7N c7n) {
        return A04(c7n, -1);
    }

    public static JSONObject A05(C04387w c04387w) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(A02(343, 2, ShapeTypes.LEFT_RIGHT_RIBBON), UUID.randomUUID().toString());
        jSONObject.put(A02(406, 4, 93), c04387w.A03());
        jSONObject.put(A02(402, 4, ShapeTypes.VERTICAL_SCROLL), LC.A02(c04387w.A01()));
        jSONObject.put(A02(355, 12, 71), LC.A02(c04387w.A00()));
        jSONObject.put(A02(345, 10, ShapeTypes.BORDER_CALLOUT_3), c04387w.A02());
        jSONObject.put(A02(267, 4, 64), c04387w.A04() != null ? new JSONObject(c04387w.A04()) : new JSONObject());
        jSONObject.put(A02(260, 7, 27), String.valueOf(0));
        return jSONObject;
    }

    public static void A07(Context context) {
        synchronized (A03) {
            File debugFile = new File(context.getFilesDir(), ProcessUtils.getProcessSpecificName(A02(281, 9, 51), context));
            if (debugFile.exists()) {
                debugFile.delete();
            }
            A09(context, 0);
            A06.clear();
            A05.clear();
        }
    }

    public static void A08(Context context) {
        A09(context, context.getSharedPreferences(ProcessUtils.getProcessSpecificName(A02(65, 10, 79), context), 0).getInt(A02(75, 10, 19), 0) + 1);
    }

    public static void A09(Context context, int i10) {
        int i11 = 0;
        SharedPreferences sharedPreferences = context.getSharedPreferences(ProcessUtils.getProcessSpecificName(A02(65, 10, 79), context), 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (i10 >= 0) {
            i11 = i10;
        }
        editorEdit.putInt(A02(75, 10, 19), i11).apply();
    }

    public static void A0A(C7N c7n, String str) {
        File file = new File(c7n.getFilesDir(), str);
        if (file.exists() && !file.delete()) {
            c7n.A07().A3S(new RuntimeException(A02(47, 18, 49)));
        }
    }

    public static void A0B(C1058Xb c1058Xb, String str) {
        Integer num = A05.get(str);
        if (num == null) {
            if (c1058Xb.A04().A8f()) {
                Log.e(A04, A02(189, 66, 74));
            }
            num = 0;
        } else {
            A05.remove(str);
        }
        Map<String, Integer> map = A05;
        Integer attempt = Integer.valueOf(num.intValue() + 1);
        map.put(str, attempt);
    }

    public static void A0C(C04387w c04387w, C7N c7n) {
        if (c04387w != null && c7n != null) {
            synchronized (A03) {
                try {
                    String processSpecificName = ProcessUtils.getProcessSpecificName(A02(281, 9, 51), c7n);
                    File file = new File(c7n.getFilesDir(), processSpecificName);
                    if (file.exists()) {
                        int iA07 = IM.A07(c7n);
                        long length = file.length();
                        if (iA07 > 0 && length > iA07) {
                            boolean zDelete = file.delete();
                            A09(c7n, 0);
                            A06.clear();
                            A05.clear();
                            if (zDelete) {
                                Map<String, String> mapA4W = c7n.A03().A4W();
                                mapA4W.put(A02(383, 7, 62), A02(271, 10, 103));
                                mapA4W.put(A02(390, 12, 68), String.valueOf(2401));
                                A01(A02(102, 36, 51) + length + A02(1, 15, 15) + A00.getAndIncrement(), c7n, mapA4W);
                                return;
                            }
                            Log.e(A02(85, 17, 19), A02(16, 31, 0));
                        }
                    }
                    JSONObject jSONObjectA05 = A05(c04387w);
                    FileOutputStream outputStream = c7n.openFileOutput(processSpecificName, Variant.VT_RESERVED);
                    outputStream.write((jSONObjectA05.toString() + A02(0, 1, ShapeTypes.BORDER_CALLOUT_3)).getBytes());
                    outputStream.close();
                    A08(c7n);
                } catch (Exception e4) {
                    c7n.A07().A3S(e4);
                }
            }
        }
    }

    public static void A0D(String str) {
        A05.remove(str);
        A06.add(str);
    }

    public static void A0E(String str, int i10) {
        if (!A06.contains(str)) {
            boolean zContainsKey = A05.containsKey(str);
            if (A02[7].charAt(23) == 'F') {
                throw new RuntimeException();
            }
            A02[6] = "rEqe91lv7lznGuMpeMm8YlOivWfc8wjs";
            if (zContainsKey) {
                A05.remove(str);
            }
            A05.put(str, Integer.valueOf(i10));
            return;
        }
        throw new RuntimeException(A02(290, 53, 65));
    }

    public static boolean A0F(C7N c7n) {
        if (IM.A0O(c7n)) {
            return A0H(c7n);
        }
        boolean zA0G = A0G(c7n);
        String[] strArr = A02;
        if (strArr[0].length() == strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[3] = "3ABJ1YchwKShiC4YrWnTlA0erUDCQvCN";
        strArr2[1] = "wuaZskSkctYpKQ1vHIoiu3NDqUJM9HRQ";
        return zA0G;
    }

    public static boolean A0I(String str) {
        return A06.contains(str) || A05.containsKey(str);
    }
}
