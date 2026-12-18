package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.exoplayer2.thirdparty.extractor.ts.TsPayloadReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Va, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1008Va implements InterfaceC0542Cj {
    public static String[] A05 = {"ZoOhGYHP8SNfCMTpI8hB8esJvCxQNk4a", "iCY0vtQk2BMTn8YKksXnllwhxYcEMWPa", "FRJmrfeKqiG8dvU06WzW6", "wyGcQq4l", "", "l2", "ODNaIWitniiqKmZchEPotBtPtmPon6SS", "r1S7VBlY5d2QYAsiLWImTDUS2fBhu4wR"};
    public final int A00;
    public final /* synthetic */ VZ A04;
    public final C0654Hb A03 = new C0654Hb(new byte[5]);
    public final SparseArray<InterfaceC0548Cq> A01 = new SparseArray<>();
    public final SparseIntArray A02 = new SparseIntArray();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0542Cj
    public final void A4B(C0655Hc c0655Hc) {
        C0667Ho c0667Ho;
        InterfaceC0548Cq interfaceC0548CqA4S;
        if (c0655Hc.A0E() != 2) {
            return;
        }
        if (this.A04.A05 == 1 || this.A04.A05 == 2 || this.A04.A01 == 1) {
            c0667Ho = (C0667Ho) this.A04.A0B.get(0);
        } else {
            c0667Ho = new C0667Ho(((C0667Ho) this.A04.A0B.get(0)).A03());
            this.A04.A0B.add(c0667Ho);
        }
        c0655Hc.A0Z(2);
        int iA0I = c0655Hc.A0I();
        int i10 = 5;
        c0655Hc.A0Z(5);
        c0655Hc.A0a(this.A03, 2);
        int i11 = 4;
        this.A03.A08(4);
        int i12 = 12;
        c0655Hc.A0Z(this.A03.A04(12));
        int i13 = 21;
        if (this.A04.A05 == 2 && this.A04.A03 == null) {
            C0545Cn c0545Cn = new C0545Cn(21, null, null, new byte[0]);
            VZ vz = this.A04;
            vz.A03 = vz.A09.A4S(21, c0545Cn);
            this.A04.A03.A8X(c0667Ho, this.A04.A02, new C0547Cp(iA0I, 21, 8192));
        }
        this.A01.clear();
        this.A02.clear();
        int iA04 = c0655Hc.A04();
        while (iA04 > 0) {
            c0655Hc.A0a(this.A03, i10);
            int iA05 = this.A03.A04(8);
            this.A03.A08(3);
            int iA06 = this.A03.A04(13);
            this.A03.A08(i11);
            int iA07 = this.A03.A04(i12);
            C0545Cn c0545CnA00 = A00(c0655Hc, iA07);
            if (iA05 == 6) {
                iA05 = c0545CnA00.A00;
            }
            iA04 -= iA07 + 5;
            int i14 = this.A04.A05 == 2 ? iA05 : iA06;
            if (!this.A04.A07.get(i14)) {
                if (this.A04.A05 == 2 && iA05 == i13) {
                    VZ vz2 = this.A04;
                    String[] strArr = A05;
                    if (strArr[2].length() == strArr[3].length()) {
                        throw new RuntimeException();
                    }
                    A05[0] = "McoDKrxcl9g055s4tJZatQwjzcY0TxoH";
                    interfaceC0548CqA4S = vz2.A03;
                } else {
                    interfaceC0548CqA4S = this.A04.A09.A4S(iA05, c0545CnA00);
                }
                if (this.A04.A05 != 2 || iA06 < this.A02.get(i14, 8192)) {
                    this.A02.put(i14, iA06);
                    this.A01.put(i14, interfaceC0548CqA4S);
                }
            }
            i10 = 5;
            i11 = 4;
            i12 = 12;
            i13 = 21;
        }
        int size = this.A02.size();
        for (int i15 = 0; i15 < size; i15++) {
            int iKeyAt = this.A02.keyAt(i15);
            this.A04.A07.put(iKeyAt, true);
            InterfaceC0548Cq interfaceC0548CqValueAt = this.A01.valueAt(i15);
            if (interfaceC0548CqValueAt != null) {
                VZ vz3 = this.A04;
                String[] strArr2 = A05;
                if (strArr2[5].length() == strArr2[4].length()) {
                    throw new RuntimeException();
                }
                A05[0] = "prZScD3eoAfWT6wNb9RUJeZXyBQ1ma5M";
                if (interfaceC0548CqValueAt != vz3.A03) {
                    interfaceC0548CqValueAt.A8X(c0667Ho, this.A04.A02, new C0547Cp(iA0I, iKeyAt, 8192));
                }
                this.A04.A06.put(this.A02.valueAt(i15), interfaceC0548CqValueAt);
            }
        }
        if (this.A04.A05 == 2) {
            if (this.A04.A04) {
                return;
            }
            this.A04.A02.A5G();
            this.A04.A01 = 0;
            this.A04.A04 = true;
            return;
        }
        this.A04.A06.remove(this.A00);
        VZ vz4 = this.A04;
        vz4.A01 = vz4.A05 != 1 ? this.A04.A01 - 1 : 0;
        if (this.A04.A01 == 0) {
            this.A04.A02.A5G();
            this.A04.A04 = true;
        }
    }

    public C1008Va(VZ vz, int i10) {
        this.A04 = vz;
        this.A00 = i10;
    }

    private C0545Cn A00(C0655Hc c0655Hc, int i10) {
        int iA06 = c0655Hc.A06();
        int i11 = iA06 + i10;
        int descriptorLength = -1;
        String strTrim = null;
        List<TsPayloadReader.DvbSubtitleInfo> dvbSubtitleInfos = null;
        while (c0655Hc.A06() < i11) {
            int descriptorsStartPosition = c0655Hc.A0E();
            int iA07 = c0655Hc.A06() + c0655Hc.A0E();
            if (descriptorsStartPosition == 5) {
                long jA0M = c0655Hc.A0M();
                if (jA0M != VZ.A0F) {
                    long j10 = VZ.A0G;
                    if (A05[0].charAt(13) == 108) {
                        throw new RuntimeException();
                    }
                    String[] strArr = A05;
                    strArr[5] = "OX";
                    strArr[4] = "";
                    if (jA0M == j10) {
                        descriptorLength = ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS;
                    } else if (jA0M == VZ.A0H) {
                        descriptorLength = 36;
                    }
                } else {
                    descriptorLength = 129;
                }
            } else if (descriptorsStartPosition == 106) {
                descriptorLength = 129;
            } else if (descriptorsStartPosition == 122) {
                descriptorLength = ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS;
            } else if (descriptorsStartPosition == 123) {
                descriptorLength = ShapeTypes.FLOW_CHART_MULTIDOCUMENT;
            } else if (descriptorsStartPosition == 10) {
                strTrim = c0655Hc.A0S(3).trim();
            } else if (descriptorsStartPosition == 89) {
                descriptorLength = 89;
                dvbSubtitleInfos = new ArrayList<>();
                while (c0655Hc.A06() < iA07) {
                    String language = c0655Hc.A0S(3).trim();
                    int streamType = c0655Hc.A0E();
                    byte[] bArr = new byte[4];
                    c0655Hc.A0c(bArr, 0, 4);
                    dvbSubtitleInfos.add(new C0544Cm(language, streamType, bArr));
                }
            }
            c0655Hc.A0Z(iA07 - c0655Hc.A06());
        }
        c0655Hc.A0Y(i11);
        return new C0545Cn(descriptorLength, strTrim, dvbSubtitleInfos, Arrays.copyOfRange(c0655Hc.A00, iA06, i11));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0542Cj
    public final void A8X(C0667Ho c0667Ho, BX bx, C0547Cp c0547Cp) {
    }
}
