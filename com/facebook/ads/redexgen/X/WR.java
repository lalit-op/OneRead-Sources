package com.facebook.ads.redexgen.X;

import android.util.Pair;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WR extends AbstractC0524Bj {
    public static byte[] A03;
    public static String[] A04 = {"NGxGYCc4p5LcUzQMJWyw5DiDSRjOQe9F", "UCFVtk8FFiQwlTHXhlKlMorjx3xQRwUs", "gTYsvz0mqVjOzoMK", "3KonftsBU2Jf7i08alR6FL8DBvSTG56H", "D2cphfoCJeCyY12qt8LourkPjJ4neP20", "nKjfLlw2BnKut4cvipNa", "Z1RdCfwuszFRU44UcECPMtJ2BxVCI0wR", ""};
    public static final int[] A05;
    public int A00;
    public boolean A01;
    public boolean A02;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A04[6].charAt(5) != 'f') {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[0] = "nNsRewLEUEMjLhcIGLcqJY6DWywwxHcp";
            strArr[3] = "fafmuFk897DEXRggqTinAcDDyPNFBZka";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 126);
            i13++;
        }
    }

    public static void A01() {
        A03 = new byte[]{Field.FILLIN, Field.HTMLCONTROL, 74, Field.AUTOTEXT, Field.DOCPROPERTY, 6, 76, Field.DOCPROPERTY, Field.HYPERLINK, Field.FORMDROPDOWN, Field.FORMCHECKBOX, Field.LISTNUM, 6, Field.ADVANCE, Field.DOCPROPERTY, Field.LISTNUM, 6, Field.AUTOTEXTLIST, Field.HTMLCONTROL, 86, 86, Field.DOCPROPERTY, Field.HYPERLINK, Field.LISTNUM, Field.MERGESEQ, 74, 32, 6, 48, Field.INCLUDETEXT, Field.MACROBUTTON, 56, Field.USERADDRESS, -2, Field.AUTONUM, 6, 0, 0, -4, 48, 59, 48, Field.FORMTEXT, -33, -13, -30, -25, -19, -83, -27, -75, -81, -81, -85, -21, -22, -33, -11, -24, -4, -21, -16, -10, -74, -12, -9, -69, -24, -76, -13, -24, -5, -12, 41, 61, 44, Field.EQ, Field.IMPORT, -9, Field.AUTONUMLGL, 56, Field.DDE, Field.GLOSSARY};
    }

    static {
        A01();
        A05 = new int[]{5512, 11025, 22050, 44100};
    }

    public WR(InterfaceC0523Bh interfaceC0523Bh) {
        super(interfaceC0523Bh);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0524Bj
    public final void A0B(C0655Hc c0655Hc, long j10) throws C9Y {
        if (this.A00 == 2) {
            int iA04 = c0655Hc.A04();
            super.A00.AEX(c0655Hc, iA04);
            super.A00.AEY(j10, 1, iA04, 0, null);
            return;
        }
        int iA0E = c0655Hc.A0E();
        int packetType = A04[2].length();
        if (packetType != 16) {
            throw new RuntimeException();
        }
        A04[7] = "";
        if (iA0E == 0 && !this.A01) {
            byte[] audioSpecificConfig = new byte[c0655Hc.A04()];
            c0655Hc.A0c(audioSpecificConfig, 0, audioSpecificConfig.length);
            Pair<Integer, Integer> pairA03 = HH.A03(audioSpecificConfig);
            super.A00.A5X(Format.A07(null, A00(58, 15, 9), null, -1, -1, ((Integer) pairA03.second).intValue(), ((Integer) pairA03.first).intValue(), Collections.singletonList(audioSpecificConfig), null, 0, null));
            this.A01 = true;
            return;
        }
        int packetType2 = this.A00;
        if (packetType2 == 10 && iA0E != 1) {
            return;
        }
        int iA05 = c0655Hc.A04();
        super.A00.AEX(c0655Hc, iA05);
        super.A00.AEY(j10, 1, iA05, 0, null);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x007c  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ee  */
    @Override // com.facebook.ads.redexgen.X.AbstractC0524Bj
    public final boolean A0C(C0655Hc c0655Hc) throws WN {
        String strA00;
        int i10;
        if (!this.A02) {
            int iA0E = c0655Hc.A0E();
            if (A04[2].length() == 16) {
                A04[5] = "dXuDB62giJCeOUzZyzuh";
                this.A00 = (iA0E >> 4) & 15;
                int i11 = this.A00;
                if (i11 == 2) {
                    int sampleRateIndex = (iA0E >> 2) & 3;
                    super.A00.A5X(Format.A07(null, A00(73, 10, 74), null, -1, -1, 1, A05[sampleRateIndex], null, null, 0, null));
                    this.A01 = true;
                } else if (i11 == 7 || i11 == 8) {
                    int i12 = this.A00;
                    if (A04[6].charAt(5) != 'f') {
                        A04[1] = "bdaabLL8Eb5C3yGzSaly5kq0vW8MXJiz";
                        if (i12 == 7) {
                            strA00 = A00(28, 15, 81);
                        } else {
                            strA00 = A00(43, 15, 0);
                        }
                    } else {
                        A04[2] = "JnE3bAe8rCZCbZRY";
                        if (i12 == 7) {
                            strA00 = A00(28, 15, 81);
                        } else {
                            strA00 = A00(43, 15, 0);
                        }
                    }
                    int i13 = iA0E & 1;
                    if (A04[6].charAt(5) != 'f') {
                        String[] strArr = A04;
                        strArr[0] = "67e5viEAgdTJgFpltyeuQ9ID7B8uOm9W";
                        strArr[3] = "NjJKhzA4PQd1jff3VLTIWnYDVJ77mlOV";
                        if (i13 == 1) {
                            i10 = 2;
                        } else {
                            i10 = 3;
                        }
                    } else {
                        String[] strArr2 = A04;
                        strArr2[0] = "djhmnqlqymC5Q73OUXkT4i1DWjo9zvfQ";
                        strArr2[3] = "ki5p88WYcepcJ6c6jmVwxixDmNN88WHV";
                        if (i13 == 1) {
                            i10 = 2;
                        } else {
                            i10 = 3;
                        }
                    }
                    if (A04[4].charAt(28) != 'G') {
                        A04[2] = "D3nrdbG1S9jOwsKl";
                        Format format = Format.A06(null, strA00, null, -1, -1, 1, 8000, i10, null, null, 0, null);
                        super.A00.A5X(format);
                        this.A01 = true;
                    }
                } else if (i11 != 10) {
                    throw new WN(A00(0, 28, 104) + this.A00);
                }
                this.A02 = true;
            }
            throw new RuntimeException();
        }
        c0655Hc.A0Z(1);
        return true;
    }
}
