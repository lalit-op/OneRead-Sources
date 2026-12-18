package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C1139a7 implements InterfaceC02560i, InterfaceC02600n {
    public static byte[] A0A;
    public static String[] A0B = {"OTBhn", "woE0GsYsDC", "jJJsRhZ6eh", "RbmDZKGZyk", "MbYnCV2deeCvNEpfUSPgn7RvJuamywdV", "va4Mi1JJiq4w08mNkhVxy34L1bzftr4W", "QQZqW8pW387BdDH3gcXSwYVoWAeaIxNz", "E72k8"};
    public static final String A0C;
    public int A00;
    public AnonymousClass11 A01;

    @Nullable
    public AnonymousClass12 A02;

    @Nullable
    public InterfaceC0700Ix A03;

    @Nullable
    public List<C0971Tp> A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public final C1059Xc A09;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 106);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A0A = new byte[]{124, Field.AUTOTEXTLIST, Field.BIDIOUTLINE, 77, Field.TOA, Field.HYPERLINK, Field.AUTOTEXT, 29, Field.BIDIOUTLINE, Field.ADDIN, Field.AUTOTEXT, Field.HYPERLINK, Field.BIDIOUTLINE, Field.AUTOTEXTLIST, Field.INCLUDETEXT, 29, Field.ADDIN, 82, Field.BIDIOUTLINE, Field.AUTOTEXTLIST, Field.HYPERLINK, Field.AUTOTEXTLIST, 29, Field.AUTOTEXTLIST, Field.BIDIOUTLINE, Field.TOA, Field.BIDIOUTLINE, Field.ADDRESSBLOCK, 114, 119, 125, 117, Field.USERADDRESS, 118, 127, 110, 110, 123, 112, 123, 122, Field.USERADDRESS, 113, 112, Field.USERADDRESS, 114, 113, 125, 117, 109, 125, 108, 123, 123, 112, Field.USERADDRESS, 127, 122, 104, Field.FORMCHECKBOX, Field.SECTIONPAGES, Field.NOTEREF, 64, 11, Field.FORMCHECKBOX, Field.INCLUDETEXT, 76, 76, 78, Field.AUTOTEXT, Field.DDE, 26, 26, 7, 26, Field.NOTEREF, 13, 16, 13, 11, 29, Field.NUMCHARS, 1, 6, 15, Field.NOTEREF, 9, 11, Field.NUMCHARS, 1, 7, 6, 64, Field.SECTIONPAGES, Field.ADDIN, Field.FORMCHECKBOX, 64, 77, Field.CONTROL, Field.AUTONUM, Field.AUTONUMOUT, Field.FILLIN, Field.EQ, 60, 59, Field.EQ, Field.BIDIOUTLINE, Field.MERGESEQ, 48, Field.DDE, 34, Field.MACROBUTTON, 48, 43, 44, Field.IMPORT, Field.SECTIONPAGES, Field.ADDRESSBLOCK, Field.ADDIN, Field.INCLUDEPICTURE};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A06(Map<String, String> map, Map<String, String> map2) {
        try {
            new Handler().postDelayed(new C1140a8(this, map2, A03(map)), this.A01.A07() * 1000);
        } catch (Exception unused) {
        }
    }

    static {
        A04();
        A0C = C1139a7.class.getSimpleName();
    }

    public C1139a7(C1059Xc c1059Xc) {
        this(c1059Xc, new AnonymousClass11());
    }

    public C1139a7(C1059Xc c1059Xc, AnonymousClass11 anonymousClass11) {
        this.A00 = 200;
        this.A01 = anonymousClass11;
        this.A09 = c1059Xc;
    }

    private Map<String, String> A03(Map<String, String> map) {
        HashMap map2 = new HashMap();
        String strA02 = A02(ShapeTypes.ACCENT_BORDER_CALLOUT_3, 4, 94);
        if (map.containsKey(strA02)) {
            map2.put(strA02, map.get(strA02));
        }
        String strA03 = A02(108, 8, 41);
        if (map.containsKey(strA03)) {
            map2.put(strA03, map.get(strA03));
        }
        return map2;
    }

    private void A05(AnonymousClass11 anonymousClass11) {
        if (!this.A05) {
            this.A01 = anonymousClass11;
            List<AnonymousClass11> listA0f = this.A01.A0f();
            if (listA0f != null && listA0f.size() > 0) {
                int size = listA0f.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    C1139a7 adapter = new C1139a7(this.A09);
                    adapter.A05(listA0f.get(i10));
                    arrayList.add(new C0971Tp(this.A09, adapter, (C8B) null, this.A03));
                }
                this.A04 = arrayList;
            }
            this.A05 = true;
            this.A06 = A07();
            return;
        }
        throw new IllegalStateException(A02(0, 27, 87));
    }

    private boolean A07() {
        if (((!this.A01.A0h() && !TextUtils.isEmpty(this.A01.A0W())) || (!TextUtils.isEmpty(this.A01.A0T()) && this.A01.A0h())) && (this.A01.A0G() != null || this.A01.A0h())) {
            C0701Iy c0701IyA0F = this.A01.A0F();
            if (A0B[2].length() != 10) {
                throw new RuntimeException();
            }
            A0B[6] = "coz4LHwVNN2LSDndRSBnj9WvwXuRM5HO";
            if (c0701IyA0F != null || A7L() == AdPlacementType.NATIVE_BANNER) {
                return true;
            }
        }
        return false;
    }

    public final int A08() {
        return this.A01.A02();
    }

    public final int A09() {
        return this.A01.A05();
    }

    public final int A0A() {
        int iA06 = this.A01.A06();
        if (iA06 < 0 || iA06 > 100) {
            return 0;
        }
        return iA06;
    }

    public final int A0B() {
        return this.A00;
    }

    public final int A0C() {
        return this.A01.A08();
    }

    public final int A0D() {
        return this.A01.A09();
    }

    public final AnonymousClass11 A0E() {
        return this.A01;
    }

    @Nullable
    public final AnonymousClass12 A0F() {
        return this.A02;
    }

    public final String A0G() {
        return this.A01.A0a();
    }

    @Nullable
    public final List<C0971Tp> A0H() {
        if (!A0T()) {
            return null;
        }
        return this.A04;
    }

    public final void A0I() {
        if (!this.A08) {
            String strA0b = A0E().A0b();
            if (A0B[2].length() != 10) {
                throw new RuntimeException();
            }
            A0B[5] = "8ArINtb0xmmgo9NmELWQk3NiIhKYvaDc";
            if (strA0b != null) {
                this.A09.A09().ADV(strA0b);
            }
            this.A08 = true;
        }
    }

    public final void A0J() {
        Iterator<C0971Tp> it;
        List<C0971Tp> list = this.A04;
        if (list == null) {
            return;
        }
        boolean zIsEmpty = list.isEmpty();
        if (A0B[6].charAt(13) != 'D') {
            throw new RuntimeException();
        }
        A0B[6] = "kj4WnsmCok25qDrlf1kxSYggARLvW33C";
        if (!zIsEmpty) {
            List<C0971Tp> list2 = this.A04;
            if (A0B[2].length() != 10) {
                it = list2.iterator();
            } else {
                A0B[2] = "wGXHpE1nya";
                it = list2.iterator();
            }
            while (true) {
                boolean zHasNext = it.hasNext();
                if (A0B[2].length() != 10) {
                    A0B[6] = "0lb5BUzW8n1EJDWyWAqaA7d0lZJNpkzV";
                    if (!zHasNext) {
                        return;
                    }
                } else {
                    A0B[5] = "QJQdkpg5cmGOeaue26HVF3aLtsB2qwfM";
                    if (!zHasNext) {
                        return;
                    }
                }
                it.next().unregisterView();
            }
        }
    }

    public final void A0K(AnonymousClass12 anonymousClass12) {
        this.A02 = anonymousClass12;
    }

    public final void A0L(C1059Xc c1059Xc, AnonymousClass12 anonymousClass12, InterfaceC0677Ia interfaceC0677Ia, C02891q c02891q, InterfaceC0700Ix interfaceC0700Ix) {
        int iA06;
        this.A02 = anonymousClass12;
        this.A03 = interfaceC0700Ix;
        JSONObject jSONObjectA03 = c02891q.A03();
        C8B c8bA01 = c02891q.A01();
        if (c8bA01 != null) {
            iA06 = c8bA01.A06();
        } else {
            iA06 = 200;
        }
        this.A00 = iA06;
        A05(AnonymousClass13.A00(c1059Xc, jSONObjectA03, C0740Kq.A02(jSONObjectA03, A02(106, 2, 85))));
        if (C02570j.A06(c1059Xc, this, interfaceC0677Ia)) {
            c1059Xc.A0E().A44();
            anonymousClass12.ABr(this, JA.A00(AdErrorType.NO_FILL));
        } else if (anonymousClass12 != null) {
            anonymousClass12.ABo(this);
        }
    }

    public final void A0M(Map<String, String> map) {
        if (!A0T()) {
            return;
        }
        boolean shouldBlockLockscreenClicks = IK.A1V(this.A09);
        if (shouldBlockLockscreenClicks) {
            boolean shouldBlockLockscreenClicks2 = LM.A03(map);
            if (shouldBlockLockscreenClicks2) {
                String str = A0C;
                if (A0B[4].charAt(15) != 'f') {
                    throw new RuntimeException();
                }
                A0B[6] = "D3JUlaax70Z19DqZX7Vx94n8SobUQcIP";
                Log.e(str, A02(27, 31, ShapeTypes.ACCENT_BORDER_CALLOUT_3));
                return;
            }
        }
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        KZ.A02(this.A09, A02(58, 12, 65));
        AnonymousClass12 anonymousClass12 = this.A02;
        if (anonymousClass12 != null) {
            anonymousClass12.ABn(this);
        }
        boolean shouldBlockLockscreenClicks3 = this.A01.A0h();
        if (shouldBlockLockscreenClicks3) {
            map2.put(A02(99, 7, 63), String.valueOf(A0E().A04()));
            map2.put(A02(92, 7, 73), String.valueOf(A0E().A03()));
        }
        C1059Xc c1059Xc = this.A09;
        AbstractC02530f abstractC02530fA00 = C02540g.A00(c1059Xc, c1059Xc.A09(), this.A01.A0Y(), this.A01.A0B(), map2);
        if (abstractC02530fA00 != null) {
            try {
                abstractC02530fA00.A0C();
            } catch (Exception e4) {
                Log.e(A0C, A02(70, 22, 2), e4);
            }
        }
    }

    public final void A0N(Map<String, String> extraData) {
        this.A09.A09().A98(this.A01.A0Y(), extraData);
    }

    public final void A0O(Map<String, String> map) {
        if (A0T() && !this.A07) {
            AnonymousClass12 anonymousClass12 = this.A02;
            if (anonymousClass12 != null) {
                anonymousClass12.ABp(this);
            }
            HashMap map2 = new HashMap();
            if (map != null) {
                map2.putAll(map);
            }
            if (this.A01.A0h()) {
                map2.put(A02(99, 7, 63), String.valueOf(A0E().A04()));
                map2.put(A02(92, 7, 73), String.valueOf(A0E().A03()));
            }
            if (!TextUtils.isEmpty(A6B())) {
                if (!this.A01.A0h()) {
                    this.A09.A0E().A2Z();
                    AnonymousClass29.A00(this.A01.A0Z());
                }
                this.A09.A09().A9H(A6B(), map2);
            }
            if (A0V() || A0W()) {
                A06(map, map2);
            }
            this.A07 = true;
        }
    }

    public final void A0P(Map<String, String> extraData) {
        this.A09.A09().A9Z(this.A01.A0Y(), extraData);
    }

    public final void A0Q(Map<String, String> extraData) {
        this.A09.A09().A9a(this.A01.A0Y(), extraData);
    }

    public final boolean A0R() {
        return true;
    }

    public final boolean A0S() {
        return A0T() && this.A01.A0B() != null;
    }

    public final boolean A0T() {
        return this.A05 && this.A06;
    }

    public final boolean A0U() {
        return this.A01.A0g();
    }

    public final boolean A0V() {
        if (IK.A16(this.A09) && A0T()) {
            boolean zA0i = this.A01.A0i();
            if (A0B[4].charAt(15) != 'f') {
                throw new RuntimeException();
            }
            A0B[6] = "hsrOxssvGH6abDOIeI9T6FJFSNjQSl4a";
            if (zA0i) {
                return true;
            }
        }
        return false;
    }

    public final boolean A0W() {
        if (IK.A16(this.A09) && A0T()) {
            boolean zA0j = this.A01.A0j();
            String[] strArr = A0B;
            if (strArr[0].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            A0B[2] = "qputmJyOXU";
            if (zA0j) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02560i
    public final String A6B() {
        return this.A01.A0Y();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02560i
    @Nullable
    public final Collection<String> A6U() {
        return A0E().A0e();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02560i
    @Nullable
    public final EnumC02550h A6w() {
        return A0E().A0C();
    }

    public AdPlacementType A7L() {
        return AdPlacementType.NATIVE;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02600n
    public final boolean AFX() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02600n
    public final void onDestroy() {
    }
}
