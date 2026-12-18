package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.widget.ImageView;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ot, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@SuppressLint({"ViewConstructor"})
public final class C0846Ot extends ImageView {
    public static byte[] A03;
    public static final int A04;
    public final Paint A00;
    public final EnumC0844Or A01;
    public final InterfaceC0845Os A02;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 78);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{11, Field.GLOSSARY, 33, Field.DATA, 29, -40, 36, 29, 30, 44, 14, Field.GOTOBUTTON, 36, 43, 32, -37, Field.DDE, 36, 34, Field.QUOTE, Field.GLOSSARY};
    }

    static {
        A03();
        A04 = (int) (Kk.A02 * 4.0f);
    }

    public C0846Ot(C1059Xc c1059Xc, EnumC0844Or enumC0844Or, InterfaceC0845Os interfaceC0845Os) {
        super(c1059Xc);
        this.A01 = enumC0844Or;
        this.A02 = interfaceC0845Os;
        this.A00 = new Paint();
        this.A00.setColor(-1728053248);
        setColorFilter(-1);
        int i10 = A04;
        setPadding(i10, i10, i10, i10);
        boolean z10 = this.A01 == EnumC0844Or.A03;
        setContentDescription(z10 ? A02(0, 10, 106) : A02(10, 11, 109));
        Bitmap arrowIcon = LU.A01(LT.TO_RIGHT_ARROW);
        if (z10) {
            Matrix matrix = new Matrix();
            matrix.postRotate(180.0f);
            arrowIcon = Bitmap.createBitmap(arrowIcon, 0, 0, arrowIcon.getWidth(), arrowIcon.getHeight(), matrix, true);
        }
        setImageBitmap(arrowIcon);
        setOnClickListener(new ViewOnClickListenerC0843Oq(this));
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        int y7 = getWidth() / 2;
        int x = getHeight() / 2;
        canvas.drawCircle(y7, x, Math.min(y7, x), this.A00);
        super.onDraw(canvas);
    }
}
