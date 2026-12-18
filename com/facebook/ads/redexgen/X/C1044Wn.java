package com.facebook.ads.redexgen.X;

import android.annotation.TargetApi;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1044Wn implements AR {
    public static boolean A0p;
    public static boolean A0q;
    public static byte[] A0r;
    public static String[] A0s = {"hUCCDXcY4t01difYD4QJmSlSRe7RVS9F", "yHOnf8lHgEM0FI0EKX1KbB3TaozNa", "kXByBOPR65DToxooqsu0gGt9HKAYl4Vo", "NIkyagP1AzDGImvyfrRhWneTEqqmK", "aXPRHAu0VDe5efXXlwPVbrYy41", "xYrm6yKJij65q9D2CisZETvgfz", "Fi2DTXQipqprJDEroL63LN5SWS4FAMqA", "8o6UBOAn3xAy4ZEKn0SjK2UR42QgxF0P"};
    public float A00;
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
    public int A0B;
    public int A0C;
    public int A0D;
    public long A0E;
    public long A0F;
    public long A0G;
    public long A0H;
    public long A0I;
    public long A0J;
    public long A0K;
    public long A0L;
    public AudioTrack A0M;

    @Nullable
    public AudioTrack A0N;

    @Nullable
    public C04679a A0O;
    public C04679a A0P;
    public A6 A0Q;

    @Nullable
    public AP A0R;

    @Nullable
    public ByteBuffer A0S;

    @Nullable
    public ByteBuffer A0T;

    @Nullable
    public ByteBuffer A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public byte[] A0c;
    public AE[] A0d;
    public ByteBuffer[] A0e;
    public final ConditionVariable A0f;

    @Nullable
    public final A7 A0g;
    public final AX A0h;
    public final C1047Wq A0i;
    public final InterfaceC0492Aa A0j;
    public final C1038Wh A0k;
    public final ArrayDeque<C0494Ac> A0l;
    public final boolean A0m;
    public final AE[] A0n;
    public final AE[] A0o;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private AudioTrack A0F(int i10) {
        return new AudioTrack(3, 4000, 4, 2, 2, 0, i10);
    }

    public static String A0I(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0r, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 10);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0O() {
        A0r = new byte[]{33, Field.DDE, 106, 98, 121, Field.DDE, 82, 102, 119, 122, 124, Field.FORMCHECKBOX, 97, 114, 112, 120, Field.GLOSSARY, 2, 24, 8, 4, 5, 31, 2, 5, 30, 2, 31, 18, Field.MERGESEQ, 15, 14, 31, 14, 8, 31, 14, 15, Field.MERGESEQ, 48, 14, 19, Field.NUMWORDS, 14, 8, 31, 14, 15, Field.MERGESEQ, 33, Field.SYMBOL, Field.ASK, 43, Field.ASK, Field.DDEAUTO, 78, 121, 111, 121, 104, 104, 117, 114, 123, 60, 111, 104, 125, 112, 112, 121, 120, 60, 125, 105, 120, 117, 115, 60, 104, 110, 125, 127, 119, Field.DDEAUTO, 21, 30, 3, 11, 30, 24, 15, 30, 31, Field.HTMLCONTROL, 26, 14, 31, 18, 20, Field.HTMLCONTROL, 30, 21, 24, 20, 31, 18, 21, Field.NUMCHARS, Field.SECTION, Field.HTMLCONTROL, 58, 1, Field.NUMCHARS, 26, 31, 31, 0, 29, Field.NUMWORDS, 10, 11, Field.AUTOTEXT, 12, 7, 14, 1, 1, 10, 3, Field.AUTOTEXT, 12, 0, 26, 1, Field.NUMWORDS, Field.DOCPROPERTY, Field.AUTOTEXT, 24, 121, 112, 108, 107, 122, 109, 41, 58, Field.DATA, 58};
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:115:0x0210  */
    /* JADX WARN: Code duplicated, block: B:117:0x0213  */
    /* JADX WARN: Code duplicated, block: B:118:0x021a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0149  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.AR
    public final void A49(int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14, int i15) throws AN {
        int i16;
        boolean z10;
        boolean zA4A = false;
        this.A06 = i12;
        this.A0X = C0671Hs.A0c(i10);
        this.A0a = this.A0m && A8g(1073741824) && C0671Hs.A0b(i10);
        if (this.A0X) {
            this.A0B = C0671Hs.A05(i10, i11);
        }
        int iA7F = i10;
        boolean z11 = this.A0X && i10 != 4;
        this.A0V = z11 && !this.A0a;
        if (z11) {
            C1038Wh c1038Wh = this.A0k;
            String[] strArr = A0s;
            if (strArr[2].charAt(5) != strArr[7].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[2] = "ej7gIOv1RSWnjsTxHmkmyi8L1IunU9uG";
            strArr2[7] = "hfKjQOc2MeS54BGnG6pnxpZTrszWdpVu";
            c1038Wh.A00(i14, i15);
            this.A0i.A00(iArr);
            for (AE ae2 : A0V()) {
                try {
                    zA4A |= ae2.A4A(i12, i11, iA7F);
                    if (ae2.A8c()) {
                        i11 = ae2.A7E();
                        i12 = ae2.A7G();
                        iA7F = ae2.A7F();
                    }
                } catch (AD e4) {
                    throw new AN(e4);
                }
            }
        }
        switch (i11) {
            case 1:
                i16 = 4;
                break;
            case 2:
                i16 = 12;
                break;
            case 3:
                i16 = 28;
                break;
            case 4:
                i16 = 204;
                break;
            case 5:
                i16 = 220;
                break;
            case 6:
                i16 = 252;
                break;
            case 7:
                i16 = 1276;
                break;
            case 8:
                i16 = AnonymousClass99.A00;
                break;
            default:
                throw new AN(A0I(111, 27, 101) + i11);
        }
        if (C0671Hs.A02 <= 23) {
            if (A0I(ShapeTypes.FLOW_CHART_TERMINATOR, 6, 21).equals(C0671Hs.A03)) {
                if (A0I(49, 6, 101).equals(C0671Hs.A05)) {
                    if (i11 == 3 || i11 == 5) {
                        i16 = 252;
                    } else if (i11 == 7) {
                        i16 = AnonymousClass99.A00;
                    }
                }
            }
        }
        if (C0671Hs.A02 > 25) {
            z10 = true;
        } else if (!A0I(ShapeTypes.FLOW_CHART_PUNCHED_TAPE, 4, 69).equals(C0671Hs.A03) || this.A0X) {
            z10 = true;
        } else {
            z10 = true;
            if (i11 == 1) {
                i16 = 12;
            }
        }
        if (!zA4A) {
            boolean zA0U = A0U();
            String[] strArr3 = A0s;
            if (strArr3[2].charAt(5) != strArr3[7].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr4 = A0s;
            strArr4[4] = "2P4sAJj5H8su2Kql34JpmWdGsV";
            strArr4[5] = "OFAs5NVG4MXG40xPwcgngyVWUB";
            if (zA0U && this.A08 == iA7F && this.A0A == i12 && this.A07 == i16) {
                return;
            }
        }
        reset();
        this.A0Z = z11;
        this.A0A = i12;
        this.A07 = i16;
        this.A08 = iA7F;
        this.A09 = this.A0X ? C0671Hs.A05(this.A08, i11) : -1;
        if (i13 != 0) {
            this.A02 = i13;
            return;
        }
        boolean z12 = this.A0X;
        String[] strArr5 = A0s;
        if (strArr5[1].length() != strArr5[3].length()) {
            throw new RuntimeException();
        }
        String[] strArr6 = A0s;
        strArr6[1] = "JEf65lHdUDTWWXcvppHPLDuHJPaEY";
        strArr6[3] = "pRthtIw4YpkIuyl1CfNLwzeT5NMhW";
        if (z12) {
            int minBufferSize = AudioTrack.getMinBufferSize(i12, i16, this.A08);
            if (minBufferSize == -2) {
                z10 = false;
            }
            HD.A04(z10);
            this.A02 = C0671Hs.A06(minBufferSize * 4, ((int) A07(250000L)) * this.A09, (int) Math.max(minBufferSize, A07(750000L) * ((long) this.A09)));
            return;
        }
        int i17 = this.A08;
        String[] strArr7 = A0s;
        if (strArr7[1].length() == strArr7[3].length()) {
            String[] strArr8 = A0s;
            strArr8[1] = "RP6XYYaVHN0AgUr14nowEFL6Yk6bT";
            strArr8[3] = "HhGEAerIHyFSwhsLbLpoTkO7JKoY0";
            if (i17 != 5) {
                if (i17 != 6) {
                    if (i17 == 7) {
                        this.A02 = 49152;
                        return;
                    } else {
                        this.A02 = 294912;
                        return;
                    }
                }
            }
        } else if (i17 != 5) {
            if (i17 != 6) {
                if (i17 == 7) {
                    this.A02 = 49152;
                    return;
                } else {
                    this.A02 = 294912;
                    return;
                }
            }
        }
        this.A02 = 20480;
    }

    static {
        A0O();
        A0p = false;
        A0q = false;
    }

    public C1044Wn(@Nullable A7 a10, InterfaceC0492Aa interfaceC0492Aa, boolean z10) {
        this.A0g = a10;
        this.A0j = (InterfaceC0492Aa) HD.A01(interfaceC0492Aa);
        this.A0m = z10;
        this.A0f = new ConditionVariable(true);
        this.A0h = new AX(new C1045Wo(this, null));
        this.A0i = new C1047Wq();
        this.A0k = new C1038Wh();
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new C1041Wk(), this.A0i, this.A0k);
        Collections.addAll(arrayList, interfaceC0492Aa.A5n());
        this.A0o = (AE[]) arrayList.toArray(new AE[arrayList.size()]);
        this.A0n = new AE[]{new C1043Wm()};
        this.A00 = 1.0f;
        this.A0D = 0;
        this.A0Q = A6.A04;
        this.A01 = 0;
        this.A0P = C04679a.A04;
        this.A04 = -1;
        this.A0d = new AE[0];
        this.A0e = new ByteBuffer[0];
        this.A0l = new ArrayDeque<>();
    }

    public C1044Wn(@Nullable A7 a10, AE[] aeArr) {
        this(a10, aeArr, false);
    }

    public C1044Wn(@Nullable A7 a10, AE[] aeArr, boolean z10) {
        this(a10, new C1046Wp(aeArr), z10);
    }

    public static int A00(int i10, ByteBuffer byteBuffer) {
        if (i10 == 7 || i10 == 8) {
            return C0496Ae.A00(byteBuffer);
        }
        if (i10 == 5) {
            return A3.A00();
        }
        if (i10 == 6) {
            int iA03 = A3.A03(byteBuffer);
            String[] strArr = A0s;
            if (strArr[2].charAt(5) != strArr[7].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[4] = "kQJQgIYBfsXVI0BXiDfXFh8Y0v";
            strArr2[5] = "xmKGBElaJ1P1UFLQWjzE2KvoVx";
            return iA03;
        }
        if (i10 == 14) {
            int iA02 = A3.A02(byteBuffer);
            if (iA02 == -1) {
                return 0;
            }
            int syncframeOffset = A3.A04(byteBuffer, iA02);
            return syncframeOffset * 16;
        }
        throw new IllegalStateException(A0I(84, 27, ShapeTypes.BORDER_CALLOUT_3) + i10);
    }

    @TargetApi(21)
    public static int A01(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10) {
        return audioTrack.write(byteBuffer, i10, 1);
    }

    @TargetApi(21)
    private int A02(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10, long j10) {
        if (this.A0S == null) {
            this.A0S = ByteBuffer.allocate(16);
            this.A0S.order(ByteOrder.BIG_ENDIAN);
            this.A0S.putInt(1431633921);
        }
        if (this.A03 == 0) {
            this.A0S.putInt(4, i10);
            this.A0S.putLong(8, 1000 * j10);
            this.A0S.position(0);
            this.A03 = i10;
        }
        int iRemaining = this.A0S.remaining();
        String[] strArr = A0s;
        if (strArr[4].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0s;
        strArr2[6] = "ZxHEhXNaRaOeicOuVS0y7eKtBmJV15x7";
        strArr2[0] = "lpmrRXkhPpBf5A8LovnLhyOg75mNhzFm";
        if (iRemaining > 0) {
            int avSyncHeaderBytesRemaining = audioTrack.write(this.A0S, iRemaining, 1);
            if (avSyncHeaderBytesRemaining < 0) {
                this.A03 = 0;
                return avSyncHeaderBytesRemaining;
            }
            if (avSyncHeaderBytesRemaining < iRemaining) {
                return 0;
            }
        }
        int iA01 = A01(audioTrack, byteBuffer, i10);
        if (iA01 < 0) {
            this.A03 = 0;
            String[] strArr3 = A0s;
            String str = strArr3[6];
            String str2 = strArr3[0];
            int iCharAt = str.charAt(5);
            int avSyncHeaderBytesRemaining2 = str2.charAt(5);
            if (iCharAt != avSyncHeaderBytesRemaining2) {
                throw new RuntimeException();
            }
            String[] strArr4 = A0s;
            strArr4[6] = "98oBXXwj84JUUigMvdtlS6TYqH9EDAiG";
            strArr4[0] = "VyAxkX5UR8Pe4wLdxiezRSIVcQQDizsa";
            return iA01;
        }
        int avSyncHeaderBytesRemaining3 = this.A03;
        this.A03 = avSyncHeaderBytesRemaining3 - iA01;
        return iA01;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long A03() {
        return this.A0X ? this.A0J / ((long) this.A0B) : this.A0I;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long A04() {
        return this.A0X ? this.A0L / ((long) this.A09) : this.A0K;
    }

    private long A05(long j10) {
        return A08(this.A0j.A7h()) + j10;
    }

    private long A06(long j10) {
        C0494Ac c0494Ac = null;
        while (!this.A0l.isEmpty()) {
            C0494Ac checkpoint = this.A0l.getFirst();
            if (j10 < checkpoint.A01) {
                break;
            }
            C0494Ac c0494AcRemove = this.A0l.remove();
            String[] strArr = A0s;
            if (strArr[1].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[1] = "EqLX22Mle1kVg1sX5ZT6YkRLc5f35";
            strArr2[3] = "gdY2b1urbXezKivfsFNrjnMWNzK4t";
            c0494Ac = c0494AcRemove;
        }
        if (c0494Ac != null) {
            this.A0P = c0494Ac.A02;
            this.A0G = c0494Ac.A01;
            this.A0F = c0494Ac.A00 - this.A0H;
        }
        if (this.A0P.A01 == 1.0f) {
            return (this.A0F + j10) - this.A0G;
        }
        if (this.A0l.isEmpty()) {
            return this.A0F + this.A0j.A76(j10 - this.A0G);
        }
        return this.A0F + C0671Hs.A0C(j10 - this.A0G, this.A0P.A01);
    }

    private long A07(long j10) {
        return (((long) this.A0A) * j10) / 1000000;
    }

    private long A08(long j10) {
        return (1000000 * j10) / ((long) this.A0A);
    }

    private long A09(long j10) {
        return (1000000 * j10) / ((long) this.A06);
    }

    @TargetApi(21)
    private AudioTrack A0D() {
        AudioAttributes audioAttributesA00;
        if (this.A0b) {
            audioAttributesA00 = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        } else {
            audioAttributesA00 = this.A0Q.A00();
        }
        AudioFormat audioFormatBuild = new AudioFormat.Builder().setChannelMask(this.A07).setEncoding(this.A08).setSampleRate(this.A0A).build();
        int audioSessionId = this.A01;
        if (audioSessionId == 0) {
            audioSessionId = 0;
        }
        return new AudioTrack(audioAttributesA00, audioFormatBuild, this.A02, 1, audioSessionId);
    }

    private AudioTrack A0E() throws AO {
        AudioTrack audioTrack;
        if (C0671Hs.A02 >= 21) {
            audioTrack = A0D();
        } else {
            int iA03 = C0671Hs.A03(this.A0Q.A03);
            int i10 = this.A01;
            if (i10 == 0) {
                audioTrack = new AudioTrack(iA03, this.A0A, this.A07, this.A08, this.A02, 1);
            } else {
                audioTrack = new AudioTrack(iA03, this.A0A, this.A07, this.A08, this.A02, 1, i10);
            }
        }
        int state = audioTrack.getState();
        if (state == 1) {
            return audioTrack;
        }
        try {
            audioTrack.release();
        } catch (Exception unused) {
        }
        throw new AO(state, this.A0A, this.A07, this.A02);
    }

    private void A0J() {
        int i10 = 0;
        while (true) {
            AE[] aeArr = this.A0d;
            int i11 = aeArr.length;
            if (i10 < i11) {
                AE ae2 = aeArr[i10];
                ae2.flush();
                this.A0e[i10] = ae2.A7D();
                i10++;
            } else {
                return;
            }
        }
    }

    private void A0K() throws AO {
        C04679a c04679aA3R;
        this.A0f.block();
        this.A0M = A0E();
        int audioSessionId = this.A0M.getAudioSessionId();
        if (A0p && C0671Hs.A02 < 21) {
            AudioTrack audioTrack = this.A0N;
            if (audioTrack != null) {
                int audioSessionId2 = audioTrack.getAudioSessionId();
                if (audioSessionId != audioSessionId2) {
                    A0L();
                }
            }
            if (this.A0N == null) {
                this.A0N = A0F(audioSessionId);
            }
        }
        int audioSessionId3 = this.A01;
        if (audioSessionId3 != audioSessionId) {
            this.A01 = audioSessionId;
            AP ap = this.A0R;
            if (ap != null) {
                ap.AAK(audioSessionId);
            }
        }
        if (this.A0V) {
            c04679aA3R = this.A0j.A3R(this.A0P);
        } else {
            c04679aA3R = C04679a.A04;
        }
        this.A0P = c04679aA3R;
        A0N();
        AX ax = this.A0h;
        AudioTrack audioTrack2 = this.A0M;
        int i10 = this.A08;
        int i11 = this.A09;
        int audioSessionId4 = this.A02;
        ax.A0G(audioTrack2, i10, i11, audioSessionId4);
        A0M();
    }

    private void A0L() {
        if (this.A0N == null) {
            return;
        }
        AudioTrack audioTrack = this.A0N;
        this.A0N = null;
        new AZ(this, audioTrack).start();
    }

    private void A0M() {
        if (!A0U()) {
            return;
        }
        if (C0671Hs.A02 >= 21) {
            A0Q(this.A0M, this.A00);
            return;
        }
        AudioTrack audioTrack = this.A0M;
        String[] strArr = A0s;
        if (strArr[4].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0s;
        strArr2[2] = "RUPACOvpiKp7bcWaTWyqVFSR7GtEantX";
        strArr2[7] = "RzQzoOWLdvYkkdkBCtRhC7yU7hWBsadG";
        A0R(audioTrack, this.A00);
    }

    private void A0N() {
        ArrayList arrayList = new ArrayList();
        for (AE ae2 : A0V()) {
            if (ae2.A8c()) {
                arrayList.add(ae2);
            } else {
                ae2.flush();
            }
        }
        int count = arrayList.size();
        this.A0d = (AE[]) arrayList.toArray(new AE[count]);
        this.A0e = new ByteBuffer[count];
        A0J();
    }

    private void A0P(long j10) throws AQ {
        ByteBuffer input;
        int length = this.A0d.length;
        int i10 = length;
        while (i10 >= 0) {
            if (i10 > 0) {
                int count = i10 - 1;
                input = this.A0e[count];
            } else {
                input = this.A0T;
                if (input == null) {
                    input = AE.A00;
                }
            }
            if (i10 == length) {
                A0S(input, j10);
            } else {
                AE ae2 = this.A0d[i10];
                ae2.ADn(input);
                ByteBuffer byteBufferA7D = ae2.A7D();
                this.A0e[i10] = byteBufferA7D;
                if (byteBufferA7D.hasRemaining()) {
                    i10++;
                }
            }
            boolean zHasRemaining = input.hasRemaining();
            String[] strArr = A0s;
            String str = strArr[4];
            String str2 = strArr[5];
            int index = str.length();
            int count2 = str2.length();
            if (index != count2) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[2] = "GvJ2yOfBgit1iG3ukbpo3ztMvZtxyKui";
            strArr2[7] = "YNNwMOgGE9szKpvyLkHk1WmQlE5xjnt7";
            if (zHasRemaining) {
                return;
            } else {
                i10--;
            }
        }
    }

    @TargetApi(21)
    public static void A0Q(AudioTrack audioTrack, float f10) {
        audioTrack.setVolume(f10);
    }

    public static void A0R(AudioTrack audioTrack, float f10) {
        audioTrack.setStereoVolume(f10, f10);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:55:0x0126  */
    private void A0S(ByteBuffer byteBuffer, long j10) throws AQ {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        ByteBuffer byteBuffer2 = this.A0U;
        String[] strArr = A0s;
        if (strArr[2].charAt(5) == strArr[7].charAt(5)) {
            String[] strArr2 = A0s;
            strArr2[1] = "Y8Mrx0I9TdYWTjTrSbpDFDKjoXuQO";
            strArr2[3] = "wRs1O0frPXGaUer72uaPv4p6RCTih";
            if (byteBuffer2 != null) {
                HD.A03(byteBuffer2 == byteBuffer);
            } else {
                this.A0U = byteBuffer;
                if (C0671Hs.A02 < 21) {
                    int bytesWritten = byteBuffer.remaining();
                    String[] strArr3 = A0s;
                    String str = strArr3[6];
                    String str2 = strArr3[0];
                    int bytesToWrite = str.charAt(5);
                    if (bytesToWrite == str2.charAt(5)) {
                        String[] strArr4 = A0s;
                        strArr4[4] = "1jUDMcEtA2KKoK4SyK7PPGWzmm";
                        strArr4[5] = "akJoJSQKBsKumx0jdp0o5J2KOx";
                        byte[] bArr = this.A0c;
                        if (bArr != null) {
                            int bytesRemaining = bArr.length;
                            if (bytesRemaining < bytesWritten) {
                                this.A0c = new byte[bytesWritten];
                            }
                        } else {
                            this.A0c = new byte[bytesWritten];
                        }
                        int bytesToWrite2 = byteBuffer.position();
                        byteBuffer.get(this.A0c, 0, bytesWritten);
                        byteBuffer.position(bytesToWrite2);
                        this.A0C = 0;
                    }
                }
            }
            int iRemaining = byteBuffer.remaining();
            int bytesWritten2 = 0;
            if (C0671Hs.A02 < 21) {
                int iA0B = this.A0h.A0B(this.A0L);
                if (iA0B > 0) {
                    bytesWritten2 = this.A0M.write(this.A0c, this.A0C, Math.min(iRemaining, iA0B));
                    if (bytesWritten2 > 0) {
                        this.A0C += bytesWritten2;
                        byteBuffer.position(byteBuffer.position() + bytesWritten2);
                    }
                }
            } else if (!this.A0b) {
                bytesWritten2 = A01(this.A0M, byteBuffer, iRemaining);
            } else {
                HD.A04(j10 != -9223372036854775807L);
                bytesWritten2 = A02(this.A0M, byteBuffer, iRemaining, j10);
            }
            this.A0E = SystemClock.elapsedRealtime();
            if (bytesWritten2 >= 0) {
                if (this.A0X) {
                    this.A0L += (long) bytesWritten2;
                }
                if (bytesWritten2 == iRemaining) {
                    boolean z10 = this.A0X;
                    String[] strArr5 = A0s;
                    String str3 = strArr5[4];
                    String str4 = strArr5[5];
                    int bytesToWrite3 = str3.length();
                    if (bytesToWrite3 != str4.length()) {
                        String[] strArr6 = A0s;
                        strArr6[6] = "iyvNpXODWm0bbKy0KQ8NljVqdaUdXQ0u";
                        strArr6[0] = "7EDMlX7iPIrFTvwyQrxZlqPqqPNApsZQ";
                        if (!z10) {
                            this.A0K += (long) this.A05;
                        }
                    } else {
                        String[] strArr7 = A0s;
                        strArr7[6] = "1Au27XsLCNHwUcxuoattkgftCg2MVExX";
                        strArr7[0] = "JZBGwXd3AzVpl4ILhmTS5GjgrZn0xgwL";
                        if (!z10) {
                            this.A0K += (long) this.A05;
                        }
                    }
                    String[] strArr8 = A0s;
                    String str5 = strArr8[2];
                    String str6 = strArr8[7];
                    int bytesToWrite4 = str5.charAt(5);
                    if (bytesToWrite4 == str6.charAt(5)) {
                        String[] strArr9 = A0s;
                        strArr9[1] = "kN0r3XGSyaPXiD1vfn2KbuLuaogzQ";
                        strArr9[3] = "5GR7LVehK4lLnlCMYxENCKp6B9195";
                        this.A0U = null;
                        return;
                    }
                } else {
                    return;
                }
            } else {
                throw new AQ(bytesWritten2);
            }
        }
        throw new RuntimeException();
    }

    private boolean A0T() throws AQ {
        boolean z10 = false;
        if (this.A04 == -1) {
            boolean audioProcessorNeedsEndOfStream = this.A0Z;
            this.A04 = audioProcessorNeedsEndOfStream ? 0 : this.A0d.length;
            z10 = true;
        }
        while (true) {
            int i10 = this.A04;
            AE[] aeArr = this.A0d;
            if (i10 < aeArr.length) {
                AE ae2 = aeArr[i10];
                if (z10) {
                    ae2.ADm();
                }
                A0P(-9223372036854775807L);
                boolean audioProcessorNeedsEndOfStream2 = ae2.A8h();
                if (!audioProcessorNeedsEndOfStream2) {
                    return false;
                }
                z10 = true;
                this.A04++;
            } else {
                ByteBuffer byteBuffer = this.A0U;
                if (byteBuffer != null) {
                    A0S(byteBuffer, -9223372036854775807L);
                    if (this.A0U != null) {
                        return false;
                    }
                }
                this.A04 = -1;
                return true;
            }
        }
    }

    private boolean A0U() {
        return this.A0M != null;
    }

    private AE[] A0V() {
        if (this.A0a) {
            return this.A0n;
        }
        return this.A0o;
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final void A4r() {
        if (this.A0b) {
            this.A0b = false;
            this.A01 = 0;
            reset();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final void A5E(int i10) {
        HD.A04(C0671Hs.A02 >= 21);
        if (this.A0b) {
            int i11 = this.A01;
            String[] strArr = A0s;
            if (strArr[1].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[2] = "PS7IBOM7NZDOoVGPPjdQOv1dv3IkizxK";
            strArr2[7] = "jjqtzOvKeeqNL4elNx3MZRV4owozeHXU";
            if (i11 == i10) {
                return;
            }
        }
        this.A0b = true;
        this.A01 = i10;
        reset();
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final long A6M(boolean z10) {
        if (!A0U() || this.A0D == 0) {
            return Long.MIN_VALUE;
        }
        long jA0C = this.A0h.A0C(z10);
        long positionUs = A04();
        return this.A0H + A05(A06(Math.min(jA0C, A08(positionUs))));
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final C04679a A7O() {
        return this.A0P;
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final boolean A88(ByteBuffer byteBuffer, long j10) throws AQ, AO {
        ByteBuffer byteBuffer2 = this.A0T;
        HD.A03(byteBuffer2 == null || byteBuffer == byteBuffer2);
        boolean zA0U = A0U();
        String[] strArr = A0s;
        if (strArr[4].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0s;
        strArr2[6] = "RcCB0XsFwDDOAw3euoH2B524NJP5PtQP";
        strArr2[0] = "S6sRDXDIUBrBns4w0IFsbKHJgfJaiswv";
        if (!zA0U) {
            A0K();
            if (this.A0Y) {
                ADW();
            }
        }
        if (!this.A0h.A0L(A04())) {
            return false;
        }
        ByteBuffer byteBuffer3 = this.A0T;
        String strA0I = A0I(6, 10, 25);
        if (byteBuffer3 == null) {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.A0X && this.A05 == 0) {
                this.A05 = A00(this.A08, byteBuffer);
                if (this.A05 == 0) {
                    return true;
                }
            }
            if (this.A0O != null) {
                if (!A0T()) {
                    return false;
                }
                C04679a c04679a = this.A0O;
                this.A0O = null;
                this.A0l.add(new C0494Ac(this.A0j.A3R(c04679a), Math.max(0L, j10), A08(A04()), null));
                A0N();
            }
            if (this.A0D == 0) {
                this.A0H = Math.max(0L, j10);
                this.A0D = 1;
            } else {
                long expectedPresentationTimeUs = this.A0H + A09(A03());
                if (this.A0D == 1 && Math.abs(expectedPresentationTimeUs - j10) > 200000) {
                    Log.e(strA0I, A0I(16, 33, 97) + expectedPresentationTimeUs + A0I(0, 6, 7) + j10 + A0I(ShapeTypes.FLOW_CHART_MULTIDOCUMENT, 1, 79));
                    this.A0D = 2;
                }
                if (this.A0D == 2) {
                    this.A0H += j10 - expectedPresentationTimeUs;
                    this.A0D = 1;
                    AP ap = this.A0R;
                    if (ap != null) {
                        ap.AC6();
                    }
                }
            }
            if (this.A0X) {
                this.A0J += (long) byteBuffer.remaining();
            } else {
                this.A0I += (long) this.A05;
            }
            this.A0T = byteBuffer;
        }
        if (!this.A0Z) {
            A0S(this.A0T, j10);
        } else {
            A0P(j10);
        }
        if (!this.A0T.hasRemaining()) {
            this.A0T = null;
            return true;
        }
        if (this.A0h.A0K(A04())) {
            Log.w(strA0I, A0I(55, 29, 22));
            reset();
            return true;
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final void A8B() {
        if (this.A0D == 1) {
            this.A0D = 2;
        }
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final boolean A8G() {
        if (A0U()) {
            boolean zA0J = this.A0h.A0J(A04());
            String[] strArr = A0s;
            if (strArr[4].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[4] = "9qaAbWK7Rz0EURQ8gVPoKZJ79p";
            strArr2[5] = "PQsLZF4zdgMsSCMdKk30KO6aPE";
            if (zA0J) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final boolean A8g(int i10) {
        if (C0671Hs.A0c(i10)) {
            return i10 != 4 || C0671Hs.A02 >= 21;
        }
        A7 a10 = this.A0g;
        return a10 != null && a10.A04(i10);
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final boolean A8h() {
        return !A0U() || (this.A0W && !A8G());
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final void ADW() {
        this.A0Y = true;
        if (A0U()) {
            this.A0h.A0E();
            this.A0M.play();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final void ADX() throws AQ {
        if (!this.A0W && A0U() && A0T()) {
            this.A0h.A0F(A04());
            String[] strArr = A0s;
            if (strArr[4].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[1] = "3Beu4rQqJml6K6p71ugtSnl6z4kve";
            strArr2[3] = "vTiWK9GhFZyDb3TQGI4eNztci47gx";
            this.A0M.stop();
            this.A03 = 0;
            this.A0W = true;
        }
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final void AE4() {
        reset();
        A0L();
        for (AE ae2 : this.A0o) {
            ae2.reset();
        }
        for (AE ae3 : this.A0n) {
            ae3.reset();
        }
        this.A01 = 0;
        this.A0Y = false;
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final void AEo(A6 a10) {
        if (this.A0Q.equals(a10)) {
            return;
        }
        this.A0Q = a10;
        if (this.A0b) {
            return;
        }
        reset();
        this.A01 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final void AEy(AP ap) {
        this.A0R = ap;
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final C04679a AF4(C04679a c04679a) {
        if (A0U() && !this.A0V) {
            this.A0P = C04679a.A04;
            return this.A0P;
        }
        C04679a c04679a2 = this.A0O;
        String[] strArr = A0s;
        if (strArr[6].charAt(5) != strArr[0].charAt(5)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0s;
        strArr2[1] = "qknQOXr2sfI1wZbS1fFTxKCHwtwOF";
        strArr2[3] = "6hx8Cx11JAWA8IEiphxLzKnZtiWJj";
        if (c04679a2 == null) {
            if (!this.A0l.isEmpty()) {
                c04679a2 = this.A0l.getLast().A02;
            } else {
                c04679a2 = this.A0P;
            }
        }
        boolean zEquals = c04679a.equals(c04679a2);
        String[] strArr3 = A0s;
        if (strArr3[6].charAt(5) != strArr3[0].charAt(5)) {
            throw new RuntimeException();
        }
        String[] strArr4 = A0s;
        strArr4[4] = "rapNwYGl5aH6wSWwsREtxqAYY9";
        strArr4[5] = "Swk5nrnVyktI66zCHmEiilSuas";
        if (!zEquals) {
            if (A0U()) {
                this.A0O = c04679a;
            } else {
                C04679a lastSetPlaybackParameters = this.A0j.A3R(c04679a);
                this.A0P = lastSetPlaybackParameters;
            }
        }
        C04679a lastSetPlaybackParameters2 = this.A0P;
        return lastSetPlaybackParameters2;
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final void pause() {
        this.A0Y = false;
        if (A0U() && this.A0h.A0I()) {
            AudioTrack audioTrack = this.A0M;
            String[] strArr = A0s;
            if (strArr[2].charAt(5) != strArr[7].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[2] = "3LzsBOqgGe30i16a9NIVlDJcub4Z4Vvr";
            strArr2[7] = "hMaFPO8QBdBmzyeIOXtEGbbLXROtxATQ";
            audioTrack.pause();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final void reset() {
        if (A0U()) {
            this.A0J = 0L;
            this.A0I = 0L;
            this.A0L = 0L;
            this.A0K = 0L;
            this.A05 = 0;
            C04679a c04679a = this.A0O;
            if (c04679a != null) {
                this.A0P = c04679a;
                String[] strArr = A0s;
                if (strArr[2].charAt(5) != strArr[7].charAt(5)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0s;
                strArr2[1] = "rnKZk3c8Taby0V4iUj7wGFJub43iz";
                strArr2[3] = "VEk4k7rPnS3kvq1QwagsAStWXQ6pG";
                this.A0O = null;
            } else if (!this.A0l.isEmpty()) {
                this.A0P = this.A0l.getLast().A02;
            }
            this.A0l.clear();
            this.A0F = 0L;
            this.A0G = 0L;
            this.A0T = null;
            this.A0U = null;
            A0J();
            this.A0W = false;
            this.A04 = -1;
            this.A0S = null;
            this.A03 = 0;
            this.A0D = 0;
            if (this.A0h.A0H()) {
                this.A0M.pause();
            }
            AudioTrack audioTrack = this.A0M;
            this.A0M = null;
            this.A0h.A0D();
            this.A0f.close();
            new AY(this, audioTrack).start();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AR
    public final void setVolume(float f10) {
        if (this.A00 != f10) {
            this.A00 = f10;
            A0M();
        }
    }
}
