package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ViewOnClickListenerC0931Sa extends NM implements View.OnClickListener {
    public static byte[] A0D;
    public static String[] A0E = {"idQnrwKrPQs0c3zYYHT6WTvW1aXoRMqQ", "Gekt1WHQiHnIJqxdwB9j8FzDtIJy1cfJ", "sF2V", "CdtBVDHmuEaNC9R8", "jtmNaJ8NDkAfiILRFeCM3WK", "aXO2Ks7stxeTyHMnCxwSATKtkmhK3bmt", "xmLEl9t0StR", ""};
    public static final int A0F;
    public int A00;
    public int A01;

    @Nullable
    public Bitmap A02;

    @Nullable
    public Paint A03;

    @Nullable
    public Rect A04;
    public C1059Xc A05;

    @Nullable
    public C0730Ke A06;

    @Nullable
    public C0933Sc A07;

    @Nullable
    public String A08;

    @Nullable
    public String A09;
    public boolean A0A;
    public final NI A0B;
    public final Map<String, String> A0C;

    public static String A04(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            int i14 = bArrCopyOfRange[i13] ^ i12;
            if (A0E[2].length() != 4) {
                throw new RuntimeException();
            }
            A0E[3] = "DG";
            bArrCopyOfRange[i13] = (byte) (i14 ^ 83);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0D = new byte[]{3, 12, 9, 3, 11, Field.BARCODE, 19, 15, 21, 18, 3, 5, 8, 12, Field.INCLUDEPICTURE, 3, 11, 29, 29, 11, 0, 9, 11, Field.NUMCHARS, 127, 121, 111, 120, 105, 102, 99, 105, 97};
    }

    static {
        A07();
        A0F = (int) (Kk.A02 * 24.0f);
    }

    public ViewOnClickListenerC0931Sa(C1059Xc c1059Xc, String str, C1L c1l, InterfaceC0677Ia interfaceC0677Ia, InterfaceC0759Lj interfaceC0759Lj, QA qa2, LD ld2) {
        this(c1059Xc, str, c1l, false, interfaceC0677Ia, interfaceC0759Lj, qa2, ld2);
    }

    public ViewOnClickListenerC0931Sa(C1059Xc c1059Xc, String str, C1L c1l, boolean z10, InterfaceC0677Ia interfaceC0677Ia, InterfaceC0759Lj interfaceC0759Lj, QA qa2, LD ld2) {
        super(c1059Xc, c1l);
        this.A0C = new HashMap();
        this.A05 = c1059Xc;
        this.A0A = z10;
        this.A0B = new NI(c1059Xc, str, qa2, ld2, interfaceC0677Ia, interfaceC0759Lj);
        setOnClickListener(this);
        LL.A0G(1001, this);
    }

    @Nullable
    public static Bitmap A03(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private void A05() {
        String str;
        if (this.A0A && (str = this.A09) != null) {
            this.A02 = A03(LU.A03(this.A05, str.contains(A04(12, 12, 61)) ? LT.MESSENGER : LT.WHATSAPP));
            this.A03 = new Paint();
            int i10 = A0F;
            setPadding(i10, 0, i10, 0);
        }
    }

    private void A06() {
        C0730Ke c0730Ke = this.A06;
        if (c0730Ke != null) {
            c0730Ke.A07();
        }
        C0933Sc c0933Sc = this.A07;
        if (c0933Sc != null) {
            c0933Sc.A04();
        }
    }

    public static boolean A08(AbstractC1124Zs abstractC1124Zs) {
        return ((long) abstractC1124Zs.A0e()) > 0 && abstractC1124Zs.A0c() >= 0;
    }

    public final void A09(String str) {
        if (TextUtils.isEmpty(this.A08) || TextUtils.isEmpty(this.A09)) {
            return;
        }
        A06();
        this.A0C.put(A04(0, 12, 51), str);
        this.A0B.A08(this.A08, this.A09, this.A0C);
    }

    public final boolean A0A(AbstractC1124Zs abstractC1124Zs, @Nullable AbstractC0758Li abstractC0758Li) {
        if (this.A06 != null || !A08(abstractC1124Zs) || abstractC1124Zs.A0l().A01() == null || abstractC1124Zs.A0l().A00() == null) {
            return false;
        }
        this.A07 = new C0933Sc(abstractC1124Zs.A0c(), abstractC1124Zs.A0e(), abstractC1124Zs.A0d(), abstractC1124Zs.A0l().A01(), abstractC1124Zs.A0l().A00(), abstractC0758Li, this);
        this.A06 = new C0730Ke(abstractC1124Zs.A0e(), this.A07);
        this.A06.A08();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            A09(A04(24, 9, 89));
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        A06();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap = this.A02;
        if (bitmap != null) {
            this.A04 = new Rect(0, 0, bitmap.getWidth(), this.A02.getHeight());
            this.A01 = this.A02.getWidth();
            this.A00 = 12;
            int shift = (this.A01 + this.A00) / 2;
            canvas.save();
            canvas.translate(shift, 0.0f);
        }
        super.onDraw(canvas);
        if (this.A02 != null) {
            float width = (getWidth() / 2.0f) - ((getPaint().measureText((String) getText()) + 10.0f) / 2.0f);
            float textWidth = this.A01;
            float f10 = width - textWidth;
            float textWidth2 = this.A00;
            int i10 = (int) (f10 - textWidth2);
            int height = getHeight() / 2;
            int left = this.A01;
            int top = height - (left / 2);
            Rect destRect = new Rect(i10, top, i10 + left, left + top);
            canvas.drawBitmap(this.A02, this.A04, destRect, this.A03);
            canvas.restore();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (i10 != 0) {
            A06();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        if (!z10) {
            A06();
        }
    }

    public void setCta(C1M c1m, String str, Map<String, String> extraData) {
        setCta(c1m, str, extraData, null);
    }

    public void setCta(C1M c1m, String str, Map<String, String> extraData, @Nullable NH nh2) {
        this.A08 = str;
        this.A09 = c1m.A05();
        this.A0C.putAll(extraData);
        this.A0B.A07(nh2);
        String strA04 = c1m.A04();
        if (!TextUtils.isEmpty(strA04)) {
            String buttonText = this.A09;
            if (!TextUtils.isEmpty(buttonText)) {
                setText(strA04);
                A05();
                return;
            }
        }
        setVisibility(8);
    }

    public void setIsInAppBrowser(boolean z10) {
        this.A0B.A09(z10);
    }
}
