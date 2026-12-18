package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.internal.adapters.datamodels.AdInfo;
import com.facebook.ads.internal.view.ToolbarActionView$ToolbarActionMode;
import com.facebook.proguard.annotations.DoNotStrip;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7E, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7E extends T9 {
    public static byte[] A0F;
    public static String[] A0G = {"hEO5MspmmQwWZDjfO9hYkGtE8t8ljCUN", "895GOd6GqHS2SDNwtQvAqIE", "zBXblOu1CdgXx49mdyV8flA", "GxqIbNjcrUQMSJiuMkyJv1mwkudVYaGP", "be3ZgXhlaup3yXbKLr41yKjcTusIQNjx", "HLi8FTj59ZkYUe8FmXrpO0CEflvtIm0o", "7bereGXxKpIS6kk2UNHV0kt11i4QSfeP", "LRvrjmvhZNKPrr4qRukG9JYrfPQqD7wd"};
    public static final int A0H;
    public static final int A0I;
    public static final int A0J;
    public static final int A0K;
    public static final int A0L;
    public int A00;
    public int A01;

    @Nullable
    public LinearLayout A02;
    public AbstractC1124Zs A03;
    public C6M A04;

    @Nullable
    public C2M A05;

    @Nullable
    public NT A06;
    public C0908Rd A07;

    @DoNotStrip
    public Q9 A08;
    public QA A09;
    public String A0A;
    public List<C0840On> A0B;
    public boolean A0C;
    public final C1059Xc A0D;
    public final LD A0E;

    public static String A08(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0G;
            if (strArr[0].charAt(22) != strArr[6].charAt(22)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0G;
            strArr2[5] = "I427OJiZERIl1pgFYs7VIJxgJMuHqTWY";
            strArr2[4] = "m1VK8a3APoHjuOOKlTc7gi9yCeUy6Tbh";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 74);
            i13++;
        }
    }

    public static void A0A() {
        A0F = new byte[]{118, 115, Field.NOTEREF, 115, 118, 99, 118, Field.NOTEREF, 117, 98, 121, 115, 123, 114, 117, 98, 112, 102, 117, 99, 98, 99, Field.ADDIN, 110, 99, 98, 104, Field.FORMTEXT, 99, Field.INCLUDEPICTURE, 102, 115, 102, Field.FILESIZE, 114, 105, 99, 107, 98};
    }

    static {
        A0A();
        A0H = (int) (Kk.A02 * 48.0f);
        A0I = (int) (Kk.A02 * 8.0f);
        A0J = (int) (Kk.A02 * 8.0f);
        A0L = (int) (Kk.A02 * 56.0f);
        A0K = (int) (Kk.A02 * 12.0f);
    }

    public C7E(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, C6M c6m, InterfaceC0759Lj interfaceC0759Lj, C0599Eu c0599Eu) {
        super(c1059Xc, interfaceC0677Ia, interfaceC0759Lj, c0599Eu);
        this.A0E = new LD();
        this.A0C = false;
        super.A07 = true;
        super.A06 = new P5(c1059Xc, new C0953Sw(), super.A0A.A0M(), interfaceC0759Lj);
        this.A04 = c6m;
        this.A0D = c1059Xc;
    }

    public C7E(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, C6M c6m, InterfaceC0759Lj interfaceC0759Lj, F1 f10) {
        super(c1059Xc, interfaceC0677Ia, interfaceC0759Lj, f10);
        this.A0E = new LD();
        this.A0C = false;
        this.A04 = c6m;
        this.A0D = c1059Xc;
    }

    private AbstractC1124Zs A00(Intent intent) {
        if (super.A07) {
            return (AbstractC1124Zs) intent.getSerializableExtra(A08(14, 25, 77));
        }
        return (AbstractC1124Zs) intent.getSerializableExtra(A08(0, 14, 93));
    }

    private final void A0B() {
        LinearLayout linearLayout = this.A02;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            this.A02 = null;
        }
        C2M c2m = this.A05;
        if (c2m != null) {
            c2m.removeAllViews();
            this.A05.A1R();
            this.A05 = null;
        }
        NT nt = this.A06;
        if (nt != null) {
            nt.removeAllViews();
            this.A06 = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0136  */
    private final void A0C(int height, @Nullable Bundle bundle) {
        int extraSpacing;
        int i10;
        int i11;
        this.A02 = new LinearLayout(getContext());
        if (height == 1) {
            this.A02.setGravity(17);
        } else {
            this.A02.setGravity(48);
        }
        this.A02.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.A02.setOrientation(1);
        int i12 = Kk.A03.widthPixels;
        int i13 = Kk.A03.heightPixels;
        if (height == 1) {
            extraSpacing = Math.min(i12 - (A0I * 4), i13 / 2);
            i10 = (i12 - extraSpacing) / 8;
            i11 = i10 * 4;
        } else {
            extraSpacing = i13 - ((A0L + A0H) + (A0I * 4));
            i10 = A0I;
            i11 = i10 * 2;
        }
        this.A08 = new RS(this);
        this.A09 = new QA(this, 1, new WeakReference(this.A08), this.A0D);
        this.A09.A0W(this.A00);
        this.A09.A0X(this.A01);
        this.A05 = new C2M(this.A0D);
        this.A05.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        this.A07 = new C0908Rd(this.A05, height, this.A0B, this.A09, bundle);
        int extraSpacing2 = i10;
        int childSpacing = extraSpacing;
        this.A05.setAdapter(new RV(this.A0D, this.A0B, this.A03, super.A0C, this.A04, this.A09, this.A0E, getAudienceNetworkListener(), this.A0A, childSpacing, extraSpacing2, i11, height, this.A07, super.A0E));
        C2M c2m = this.A05;
        c2m.A1k(c2m.getOnScrollListener());
        if (height == 1) {
            A0E(this.A07);
        }
        LinearLayout linearLayout = this.A02;
        C2M c2m2 = this.A05;
        if (A0G[7].charAt(26) == 'a') {
            throw new RuntimeException();
        }
        String[] strArr = A0G;
        strArr[0] = "pS0yYjaDPNGuTrfnUmeGhxtdEtLadoEJ";
        strArr[6] = "mwC7eMAbLdHre0yQkkMBVztsNAF33a9m";
        linearLayout.addView(c2m2);
        NT nt = this.A06;
        if (nt != null) {
            LinearLayout linearLayout2 = this.A02;
            String[] strArr2 = A0G;
            if (strArr2[5].charAt(16) == strArr2[4].charAt(16)) {
                throw new RuntimeException();
            }
            A0G[3] = "7ZjVpxQcOo2BFfYt51qxyVC8jdlns0bj";
            linearLayout2.addView(nt);
        }
        boolean zA1Q = IK.A1Q(this.A0D);
        String[] strArr3 = A0G;
        if (strArr3[0].charAt(22) == strArr3[6].charAt(22)) {
            A0G[3] = "nKvQ299cRrmi8SltfoUYXILZ1CbfqCSq";
            if (zA1Q) {
                this.A0D.A0A().AFp(this.A05, super.A0A.A0m(), false);
            }
        } else if (zA1Q) {
            this.A0D.A0A().AFp(this.A05, super.A0A.A0m(), false);
        }
        A0U(this.A02, false, height);
    }

    private void A0D(AbstractC1124Zs abstractC1124Zs) {
        this.A03 = abstractC1124Zs;
        this.A0A = this.A03.A0m();
        this.A00 = this.A03.A0A();
        this.A01 = this.A03.A0B();
        List<C1C> listA0o = this.A03.A0o();
        List<AdInfo> adInfoList = new ArrayList<>(listA0o.size());
        this.A0B = adInfoList;
        int i10 = 0;
        while (true) {
            int size = listA0o.size();
            String[] strArr = A0G;
            String str = strArr[5];
            String str2 = strArr[4];
            int i11 = str.charAt(16);
            if (i11 == str2.charAt(16)) {
                throw new RuntimeException();
            }
            A0G[3] = "1AHb04hcylshFNuVFPVd0IA840Fx90m0";
            if (i10 < size) {
                C1C c1c = listA0o.get(i10);
                List<C0840On> list = this.A0B;
                int i12 = listA0o.size();
                list.add(new C0840On(i10, i12, c1c));
                i10++;
            } else {
                return;
            }
        }
    }

    private void A0E(C0908Rd c0908Rd) {
        new EA().A0G(this.A05);
        c0908Rd.A0Z(new RR(this));
        this.A06 = new NT(this.A0D, super.A05.A01(), this.A0B.size());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, A0J);
        layoutParams.setMargins(0, A0K, 0, 0);
        this.A06.setLayoutParams(layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.T9
    public final boolean A0a() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final void A92(Intent intent, Bundle bundle, C5F c5f) {
        AbstractC1124Zs dataBundle = A00(intent);
        A0V(c5f);
        A0D(dataBundle);
        A0C(c5f.A0H().getResources().getConfiguration().orientation, bundle);
        c5f.A0K(new RQ(this, c5f));
        AbstractC1124Zs dataBundle2 = super.A0A;
        int iA03 = dataBundle2.A0h().A0D().A03();
        if (iA03 > 0) {
            A0T(iA03);
        }
    }

    @Override // com.facebook.ads.redexgen.X.T9, com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final void ABw(boolean z10) {
        super.ABw(z10);
        C0908Rd c0908Rd = this.A07;
        if (c0908Rd != null) {
            c0908Rd.A0Q();
        }
    }

    @Override // com.facebook.ads.redexgen.X.T9, com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final void ACM(boolean z10) {
        super.ACM(z10);
        this.A07.A0R();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final void AEZ(Bundle bundle) {
        C0908Rd c0908Rd = this.A07;
        if (c0908Rd != null) {
            c0908Rd.A0X(bundle);
        }
    }

    @Override // com.facebook.ads.redexgen.X.T9
    @ToolbarActionView$ToolbarActionMode
    public int getCloseButtonStyle() {
        return 0;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        Bundle bundle = new Bundle();
        AEZ(bundle);
        A0B();
        A0C(configuration.orientation, bundle);
        super.onConfigurationChanged(configuration);
    }

    @Override // com.facebook.ads.redexgen.X.T9, com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final void onDestroy() {
        super.onDestroy();
        if (IK.A1Q(this.A0D)) {
            this.A0D.A0A().AFe(this.A05);
        }
        if (!TextUtils.isEmpty(this.A0A)) {
            super.A0C.A99(this.A0A, new NA().A03(this.A09).A02(this.A0E).A05());
        }
        A0B();
        this.A09.A0V();
        this.A09 = null;
        this.A08 = null;
        this.A0B = null;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.A0E.A06(this.A0D, motionEvent, this, this);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
