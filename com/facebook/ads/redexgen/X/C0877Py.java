package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Py, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0877Py {
    public static C0877Py A09;
    public static byte[] A0A;
    public static final DownloadAction.Deserializer[] A0B;
    public C0572Dt A00;

    @Nullable
    public InterfaceC0650Gx A01;
    public File A02;
    public boolean A03;
    public final C1058Xb A06;
    public final Handler A04 = new Handler(Looper.getMainLooper());
    public final SparseArray<C0875Pw> A05 = new SparseArray<>();
    public final Runnable A08 = new RunnableC0874Pv(this);
    public final InterfaceC0565Dm A07 = new JL(this);

    public static String A07(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 103);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0C() {
        A0A = new byte[]{-103, -69, -14, -19, -34, -20, -77, -103, -69, -3, 20, 15, 0, 14, -69, -24, 19, Field.NUMWORDS, 18, 16, 19, 5, 8, 9, 8, -46, -60, -9, 24, 5, 24, 9, -34, -60, Field.NUMWORDS, Field.NOTEREF, Field.NOTEREF, Field.FILESIZE, Field.NOTEREF, 4, -10, 41, 74, Field.IMPORT, 74, 59, 16, -10, -44, -31, -13, -21, 33, 36, Field.DDEAUTO, Field.IMPORT, -19, 33, Field.QUOTE, Field.AUTONUMOUT, 41, Field.GLOSSARY, Field.DDEAUTO, Field.MACROBUTTON, -40, -37, -27, -18, -92, -37, -26, -18, -27, -29, -26, -40, -37, -22, 33, 36, Field.MACROBUTTON, -40, -42, -40, -35, -38};
    }

    static {
        A0C();
        A0B = new DownloadAction.Deserializer[]{VJ.A03};
    }

    @VisibleForTesting
    public C0877Py(C1058Xb c1058Xb, @Nullable C0572Dt c0572Dt) {
        this.A06 = c1058Xb;
        if (c0572Dt != null) {
            this.A00 = c0572Dt;
            c0572Dt.A0Q(this.A07);
        }
        A01().A0P();
    }

    private synchronized C0572Dt A01() {
        if (this.A00 == null) {
            this.A00 = new C0572Dt(new C0577Dy(A03(), A02()), 10, 5, new File(A06(), A07(52, 12, 89)), A0B);
            this.A00.A0Q(this.A07);
        }
        return this.A00;
    }

    private InterfaceC0986Ue A02() {
        return new C2N(A07(78, 3, 89), null);
    }

    private final synchronized InterfaceC0650Gx A03() {
        if (this.A01 == null) {
            this.A01 = new UQ(new File(A06(), A07(64, 14, 16)), new C0500Ai(IK.A0O(this.A06)));
        }
        return this.A01;
    }

    public static UT A04(C0992Uk c0992Uk, InterfaceC0650Gx interfaceC0650Gx) {
        return new UT(interfaceC0650Gx, c0992Uk, new C0988Ug(), null, 2, null);
    }

    public static synchronized C0877Py A05(C1058Xb c1058Xb) {
        if (A09 == null) {
            A09 = new C0877Py(c1058Xb, null);
        }
        return A09;
    }

    private File A06() {
        if (this.A02 == null) {
            this.A02 = this.A06.getCacheDir();
        }
        return this.A02;
    }

    @Nullable
    public static String A08(C1058Xb c1058Xb, Uri uri) {
        try {
            if (!IK.A1N(c1058Xb)) {
                return null;
            }
            return new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), null, uri.getFragment()).toString();
        } catch (URISyntaxException e4) {
            c1058Xb.A07().A9C(A07(81, 5, 14), C04347s.A0u, new C04357t(e4));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09() {
        for (C0571Ds c0571Ds : A01().A0S()) {
            int taskId = c0571Ds.A02;
            C0875Pw c0875Pw = this.A05.get(taskId);
            if (c0875Pw != null) {
                int i10 = c0571Ds.A01;
                if (i10 == 2 || c0571Ds.A03 > c0875Pw.A00) {
                    String str = A07(15, 19, 61) + i10 + A07(0, 8, 18) + c0571Ds.A03;
                    c0875Pw.A01.AAl(c0875Pw.A02);
                    this.A05.remove(taskId);
                } else if (i10 == 4 || i10 == 3) {
                    String str2 = A07(34, 14, 111) + i10;
                    c0875Pw.A01.AAx(c0571Ds.A05);
                    this.A05.remove(taskId);
                }
            }
            String str3 = A07(48, 4, 25) + taskId + A07(8, 7, 52) + c0571Ds.A03;
        }
    }

    private void A0A() {
        if (!this.A03) {
            this.A03 = true;
            this.A04.post(this.A08);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0B() {
        this.A04.removeCallbacks(this.A08);
        this.A03 = false;
    }

    public final GW A0F(Context context) {
        return A04(new C0992Uk(context, (InterfaceC0646Gt<? super GX>) null, A02()), A03());
    }

    public final void A0G(Uri uri, InterfaceC0876Px interfaceC0876Px, long j10) {
        String strA08 = A08(this.A06, uri);
        if (strA08 == null) {
            strA08 = uri.toString();
        }
        boolean zA0H = A0H(strA08);
        this.A05.put(A01().A0O(new VJ(uri, false, null, strA08)), new C0875Pw(interfaceC0876Px, j10, zA0H, null));
        A0A();
    }

    public final boolean A0H(String str) {
        return A03().A5z(str, 0L, 1L) > 0;
    }
}
