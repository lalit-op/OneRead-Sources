package com.facebook.ads.redexgen.X;

import android.os.ConditionVariable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.TreeSet;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class UQ implements InterfaceC0650Gx {
    public static boolean A06;
    public static byte[] A07;
    public static String[] A08 = {"PZs3vIZtp1syVhF", "iN5G7Jyo65HiG11v5U3JAI3rcjEJu9Fh", "jWadhCo9gqYR1xuZ5eOebDdRLwIuwzoe", "5aVgPmkb9WO9SFxkSTOlcah0CKuDVehn", "Qok3N", "7mg38N8lomez8u4EtBpwlNJo", "Crj8XVI7aaG6XCZYe", "vguL8XPuWTEOQDWRTomV5"};
    public static final HashSet<File> A09;
    public long A00;
    public boolean A01;
    public final US A02;
    public final H5 A03;
    public final File A04;
    public final HashMap<String, ArrayList<InterfaceC0649Gw>> A05;

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 90);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        String[] strArr = A08;
        if (strArr[1].charAt(16) != strArr[2].charAt(16)) {
            throw new RuntimeException();
        }
        A08[3] = "N0vjWbyGqBS98Run3kOI6tTmnpu8bGoB";
        A07 = new byte[]{Field.INCLUDEPICTURE, 108, 109, 118, 106, 103, 112, 34, Field.ADDIN, 107, 111, 114, 110, 103, Field.SECTION, 99, 97, 106, 103, 34, 107, 108, 113, 118, 99, 108, 97, 103, 34, 119, 113, 103, 113, 34, 118, 106, 103, 34, 100, 109, 110, 102, 103, 112, 56, 34, 48, 10, 14, 19, 15, 6, 32, 2, 0, 11, 6, 121, Field.INCLUDEPICTURE, Field.FORMCHECKBOX, Field.LISTNUM, Field.FORMTEXT, Field.AUTOTEXT, 105, Field.MERGESEQ, Field.TOA, Field.SECTIONPAGES, Field.AUTOTEXT, 4, Field.INCLUDEPICTURE, Field.INCLUDETEXT, Field.INCLUDEPICTURE, Field.GREETINGLINE, Field.INCLUDEPICTURE, Field.MERGESEQ, Field.FORMTEXT, Field.INCLUDEPICTURE, 80, Field.AUTOTEXT, 2, 3, 96, Field.FORMCHECKBOX, Field.BIDIOUTLINE, Field.SECTION, Field.LISTNUM, Field.ADDRESSBLOCK, Field.ADVANCE, 19, Field.LISTNUM, Field.ADDRESSBLOCK, Field.CONTROL, 86, Field.MERGESEQ, 19, Field.DOCPROPERTY, Field.LISTNUM, Field.SHAPE, 86, 19, Field.DOCPROPERTY, 82, Field.LISTNUM, Field.SHAPE, 86, Field.CONTROL, 20, 22, 20, 31, 18, 19, Field.DATA, 20, 24, 25, 3, 18, 25, 3, Field.DATA, 30, 25, 19, 18, 15, Field.AUTOTEXTLIST, 18, 15, 30};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0650Gx
    public final synchronized void A47(File file) throws C0648Gv {
        HD.A04(!this.A01);
        UP upA00 = UP.A00(file, this.A03);
        HD.A04(upA00 != null);
        H4 h4A09 = this.A03.A09(upA00.A04);
        HD.A01(h4A09);
        HD.A04(h4A09.A0D());
        if (file.exists()) {
            if (file.length() == 0) {
                file.delete();
                return;
            }
            long jA00 = H8.A00(h4A09.A05());
            if (jA00 != -1) {
                HD.A04(upA00.A02 + upA00.A01 <= jA00);
            }
            A0A(upA00);
            this.A03.A0G();
            notifyAll();
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0650Gx
    @NonNull
    public final synchronized NavigableSet<H1> A60(String str) {
        H4 h4A09;
        HD.A04(!this.A01);
        h4A09 = this.A03.A09(str);
        return (h4A09 == null || h4A09.A0C()) ? new TreeSet() : new TreeSet((Collection) h4A09.A08());
    }

    static {
        A06();
        A09 = new HashSet<>();
    }

    public UQ(File file, US us) {
        this(file, us, null, false);
    }

    public UQ(File file, US us, H5 h10) {
        if (A0D(file)) {
            this.A04 = file;
            this.A02 = us;
            this.A03 = h10;
            this.A05 = new HashMap<>();
            ConditionVariable conditionVariable = new ConditionVariable();
            new HA(this, A03(57, 24, ShapeTypes.BORDER_CALLOUT_2), conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException(A03(0, 46, 88) + file);
    }

    public UQ(File file, US us, byte[] bArr, boolean z10) {
        this(file, us, new H5(file, bArr, z10));
    }

    private UP A00(String str, long j10) throws C0648Gv {
        UP span;
        H4 h4A09 = this.A03.A09(str);
        if (h4A09 == null) {
            UP upA02 = UP.A02(str, j10);
            if (A08[7].length() == 15) {
                throw new RuntimeException();
            }
            A08[3] = "R7TEvDOiyk4OKBf9PsOT39P5pIR22NMD";
            return upA02;
        }
        while (true) {
            span = h4A09.A06(j10);
            if (!span.A05 || span.A03.exists()) {
                break;
            }
            A05();
        }
        return span;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0650Gx
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final synchronized UP AFP(String str, long j10) throws InterruptedException, C0648Gv {
        UP span;
        while (true) {
            span = AFQ(str, j10);
            if (span == null) {
                wait();
            }
        }
        return span;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0650Gx
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final synchronized UP AFQ(String str, long j10) throws C0648Gv {
        HD.A04(!this.A01);
        UP upA00 = A00(str, j10);
        if (upA00.A05) {
            UP cacheSpan = this.A03.A09(str).A07(upA00);
            A0C(upA00, cacheSpan);
            return cacheSpan;
        }
        H4 h4A0A = this.A03.A0A(str);
        if (!h4A0A.A0D()) {
            h4A0A.A0B(true);
            return upA00;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04() {
        if (!this.A04.exists()) {
            this.A04.mkdirs();
            return;
        }
        this.A03.A0E();
        File[] fileArrListFiles = this.A04.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (!file.getName().equals(A03(106, 24, 45))) {
                UP upA00 = file.length() > 0 ? UP.A00(file, this.A03) : null;
                if (upA00 != null) {
                    A0A(upA00);
                } else {
                    file.delete();
                }
            }
        }
        this.A03.A0F();
        try {
            this.A03.A0G();
        } catch (C0648Gv e4) {
            Log.e(A03(46, 11, 57), A03(81, 25, 105), e4);
        }
    }

    private void A05() throws C0648Gv {
        ArrayList arrayList = new ArrayList();
        Iterator<H4> it = this.A03.A0D().iterator();
        while (it.hasNext()) {
            for (UP up : it.next().A08()) {
                if (!up.A03.exists()) {
                    arrayList.add(up);
                }
            }
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            A08((H1) arrayList.get(i10), false);
        }
        this.A03.A0F();
        this.A03.A0G();
    }

    private void A07(H1 h10) {
        ArrayList<InterfaceC0649Gw> arrayList = this.A05.get(h10.A04);
        if (arrayList != null) {
            for (int i10 = arrayList.size() - 1; i10 >= 0; i10--) {
                arrayList.get(i10).ACd(this, h10);
            }
        }
        this.A02.ACd(this, h10);
    }

    private void A08(H1 h10, boolean z10) throws C0648Gv {
        H4 h4A09 = this.A03.A09(h10.A04);
        if (h4A09 == null || !h4A09.A0E(h10)) {
            return;
        }
        this.A00 -= h10.A01;
        if (z10) {
            try {
                this.A03.A0H(h4A09.A03);
                this.A03.A0G();
            } finally {
                A07(h10);
            }
        }
    }

    private void A0A(UP up) {
        this.A03.A0A(up.A04).A09(up);
        this.A00 += up.A01;
        A0B(up);
    }

    private void A0B(UP up) {
        ArrayList<InterfaceC0649Gw> arrayList = this.A05.get(up.A04);
        if (arrayList != null) {
            for (int i10 = arrayList.size() - 1; i10 >= 0; i10--) {
                arrayList.get(i10).ACc(this, up);
            }
        }
        this.A02.ACc(this, up);
    }

    private void A0C(UP up, H1 h10) {
        ArrayList<InterfaceC0649Gw> arrayList = this.A05.get(up.A04);
        if (arrayList != null) {
            int size = arrayList.size();
            String[] strArr = A08;
            if (strArr[1].charAt(16) != strArr[2].charAt(16)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[0] = "YjLi8Ea68WiaTq3";
            strArr2[4] = "ACi8R";
            for (int i10 = size - 1; i10 >= 0; i10--) {
                arrayList.get(i10).ACe(this, up, h10);
            }
        }
        this.A02.ACe(this, up, h10);
    }

    public static synchronized boolean A0D(File file) {
        if (A06) {
            return true;
        }
        return A09.add(file.getAbsoluteFile());
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0650Gx
    public final synchronized void A3Q(String str, H9 h10) throws C0648Gv {
        HD.A04(!this.A01);
        this.A03.A0I(str, h10);
        this.A03.A0G();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0650Gx
    public final synchronized long A5y() {
        HD.A04(!this.A01);
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0650Gx
    public final synchronized long A5z(String str, long j10, long j11) {
        H4 cachedContent;
        HD.A04(!this.A01);
        cachedContent = this.A03.A09(str);
        return cachedContent != null ? cachedContent.A04(j10, j11) : -j11;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0650Gx
    public final synchronized long A6E(String str) {
        return H8.A00(A6F(str));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0650Gx
    public final synchronized H7 A6F(String str) {
        HD.A04(!this.A01);
        return this.A03.A0B(str);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0650Gx
    public final synchronized void AE8(H1 h10) {
        HD.A04(!this.A01);
        H4 h4A09 = this.A03.A09(h10.A04);
        HD.A01(h4A09);
        HD.A04(h4A09.A0D());
        h4A09.A0B(false);
        this.A03.A0H(h4A09.A03);
        notifyAll();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0650Gx
    public final synchronized void AEF(H1 h10) throws C0648Gv {
        HD.A04(!this.A01);
        A08(h10, true);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0650Gx
    public final synchronized void AEs(String str, long j10) throws C0648Gv {
        H9 mutations = new H9();
        H8.A05(mutations, j10);
        A3Q(str, mutations);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0650Gx
    public final synchronized File AFN(String str, long j10, long j11) throws C0648Gv {
        H4 h4A09;
        HD.A04(!this.A01);
        h4A09 = this.A03.A09(str);
        HD.A01(h4A09);
        HD.A04(h4A09.A0D());
        if (!this.A04.exists()) {
            this.A04.mkdirs();
            A05();
        }
        this.A02.ACf(this, str, j10, j11);
        return UP.A04(this.A04, h4A09.A02, j10, System.currentTimeMillis());
    }
}
