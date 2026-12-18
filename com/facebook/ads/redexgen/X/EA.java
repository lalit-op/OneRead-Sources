package com.facebook.ads.redexgen.X;

import android.graphics.PointF;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.a;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class EA extends YO {
    public static String[] A02 = {"C44Ajl3kvJruV1G0pt7gVRuztfjSJyFq", "J5x5lFquh7whloqA7FngbvBzLsCb", "NWBvU5bW0Pue", "3", "BTAVkHunqM91yRRN2KcoYuZCergWfboL", "2NY5ANPTvwBPWrnTgdotgLNYCmp8", "bg7eF9CjngMlwdFplTojabi", "lLeEucKPPYu6Z0yxrpg2o1MG4v3W39r2"};

    @Nullable
    public C4J A00;

    @Nullable
    public C4J A01;

    private int A00(@NonNull C4Z c4z, @NonNull View view, C4J c4j) {
        int containerCenter;
        int iA0F = c4j.A0F(view) + (c4j.A0D(view) / 2);
        if (c4z.A1X()) {
            int iA0A = c4j.A0A();
            int childCenter = c4j.A0B();
            containerCenter = iA0A + (childCenter / 2);
        } else {
            int childCenter2 = c4j.A06();
            containerCenter = childCenter2 / 2;
        }
        return iA0F - containerCenter;
    }

    @Nullable
    private View A01(C4Z c4z, C4J c4j) {
        int childCenter;
        int iA0W = c4z.A0W();
        if (iA0W == 0) {
            return null;
        }
        View view = null;
        if (c4z.A1X()) {
            int iA0A = c4j.A0A();
            int iA0B = c4j.A0B();
            if (A02[3].length() != 1) {
                throw new RuntimeException();
            }
            A02[4] = "QSrTWOl4jyYASaYHeqwJw7nAVlZS9nVf";
            int childCount = iA0B / 2;
            childCenter = iA0A + childCount;
        } else {
            int childCount2 = c4j.A06();
            childCenter = childCount2 / 2;
        }
        int i10 = a.d.API_PRIORITY_OTHER;
        for (int absClosest = 0; absClosest < iA0W; absClosest++) {
            View viewA0t = c4z.A0t(absClosest);
            int iA0F = c4j.A0F(viewA0t);
            int childCount3 = c4j.A0D(viewA0t);
            int childCount4 = Math.abs((iA0F + (childCount3 / 2)) - childCenter);
            if (childCount4 < i10) {
                i10 = childCount4;
                view = viewA0t;
            }
        }
        return view;
    }

    @Nullable
    private View A02(C4Z c4z, C4J c4j) {
        int iA0W = c4z.A0W();
        if (iA0W == 0) {
            return null;
        }
        View closestChild = null;
        int childStart = a.d.API_PRIORITY_OTHER;
        for (int i10 = 0; i10 < iA0W; i10++) {
            View viewA0t = c4z.A0t(i10);
            int childCount = c4j.A0F(viewA0t);
            if (childCount < childStart) {
                childStart = childCount;
                if (A02[3].length() != 1) {
                    throw new RuntimeException();
                }
                A02[3] = "0";
                closestChild = viewA0t;
            }
        }
        return closestChild;
    }

    @NonNull
    private C4J A03(@NonNull C4Z c4z) {
        C4J c4j = this.A00;
        if (c4j == null || c4j.A02 != c4z) {
            this.A00 = C4J.A00(c4z);
        }
        return this.A00;
    }

    @NonNull
    private C4J A04(@NonNull C4Z c4z) {
        C4J c4j = this.A01;
        if (c4j == null || c4j.A02 != c4z) {
            this.A01 = C4J.A01(c4z);
        }
        return this.A01;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.ads.redexgen.X.YO
    public final int A0C(C4Z c4z, int i10, int i11) {
        int centerPosition;
        boolean reverseLayout;
        int iA0Z = c4z.A0Z();
        if (iA0Z == 0) {
            return -1;
        }
        View viewA02 = null;
        if (c4z.A25()) {
            viewA02 = A02(c4z, A04(c4z));
        } else if (c4z.A24()) {
            C4J c4jA03 = A03(c4z);
            if (A02[3].length() != 1) {
                throw new RuntimeException();
            }
            A02[4] = "gb7KateBwDTMhlVKT6fWGE4qrSBelOuo";
            viewA02 = A02(c4z, c4jA03);
        }
        if (viewA02 == null || (centerPosition = c4z.A0p(viewA02)) == -1) {
            return -1;
        }
        if (c4z.A24()) {
            reverseLayout = i10 > 0;
        } else {
            reverseLayout = i11 > 0;
        }
        boolean z10 = false;
        if (c4z instanceof InterfaceC03594l) {
            int itemCount = iA0Z - 1;
            PointF pointFA48 = ((InterfaceC03594l) c4z).A48(itemCount);
            if (A02[3].length() != 1) {
                String[] strArr = A02;
                strArr[6] = "yuw4mNpzW34AqVSRehlxNeo";
                strArr[2] = "wkUUhZpWZ02e";
                if (pointFA48 != null) {
                    z10 = pointFA48.x >= 0.0f || pointFA48.y < 0.0f;
                }
            } else {
                A02[0] = "mSLQWLSJnMsLfeZB8hd0gvJZQvTgwPgU";
                if (pointFA48 != null) {
                    z10 = pointFA48.x >= 0.0f || pointFA48.y < 0.0f;
                }
            }
        }
        if (z10) {
            return reverseLayout ? centerPosition - 1 : centerPosition;
        }
        return reverseLayout ? centerPosition + 1 : centerPosition;
    }

    @Override // com.facebook.ads.redexgen.X.YO
    @Nullable
    public final View A0D(C4Z c4z) {
        if (c4z.A25()) {
            return A01(c4z, A04(c4z));
        }
        if (c4z.A24()) {
            return A01(c4z, A03(c4z));
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.YO
    public final C1086Yd A0E(C4Z c4z) {
        if (!(c4z instanceof InterfaceC03594l)) {
            return null;
        }
        return new EB(this, super.A00.getContext());
    }

    @Override // com.facebook.ads.redexgen.X.YO
    @Nullable
    public final int[] A0H(@NonNull C4Z c4z, @NonNull View view) {
        int[] iArr = new int[2];
        if (c4z.A24()) {
            iArr[0] = A00(c4z, view, A03(c4z));
        } else {
            iArr[0] = 0;
        }
        boolean zA25 = c4z.A25();
        String[] strArr = A02;
        if (strArr[1].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        A02[0] = "E62MX6H1I4NpqQbgkpQnwXfK7jhgOp7C";
        if (zA25) {
            iArr[1] = A00(c4z, view, A04(c4z));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }
}
