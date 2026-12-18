package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.AdSettings;
import com.facebook.ads.ExtraHints;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.internal.api.AdNativeComponentView;
import com.facebook.ads.internal.api.NativeAdBaseApi;
import com.facebook.ads.internal.api.NativeAdImageApi;
import com.facebook.ads.internal.context.Repairable;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.proguard.annotations.DoNotStrip;
import java.lang.ref.WeakReference;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0971Tp implements com.facebook.ads.Ad, NativeAdBaseApi, Repairable, J6 {
    public static C6M A0k;
    public static byte[] A0l;
    public static String[] A0m = {"Bl7Z7O36thNMsAQG86cT5hXAswukL2TU", "w0l3kgVUfrf8f1EzcfbBJ9JqF1JIQyF1", "3FYeVZ4P9Hva0brxRfDXnSutu97odoaf", "TkemScCQ72wM3yeu7V5OcaIZTlgQuG0T", "aV5nfdXEnoj7uvLi", "brDFWAS69jf159nGVdOYVvf", "WGIwYSb5Wjcv", "W7skGFSknqdZoaqu210O1mF"};
    public static final String A0n;
    public static final WeakHashMap<View, WeakReference<C0971Tp>> A0o;
    public long A00;

    @Nullable
    public Drawable A01;

    @Nullable
    public View.OnTouchListener A02;

    @Nullable
    public View A03;

    @Nullable
    public View A04;

    @Nullable
    public View A05;

    @Nullable
    public View A06;

    @Nullable
    public NativeAdLayout A07;
    public EnumC02720z A08;

    @Nullable
    public C1129Zx A09;

    @Nullable
    public C0596Er A0A;

    @Nullable
    public ZU A0B;

    @Nullable
    public C6S A0C;

    @Nullable
    public C8B A0D;
    public EnumC0695Is A0E;

    @Nullable
    public ViewOnClickListenerC0973Tr A0F;

    @Nullable
    public InterfaceC0970To A0G;

    @Nullable
    public J0 A0H;
    public J1 A0I;
    public JF A0J;

    @Nullable
    public MB A0K;

    @Nullable
    public N8 A0L;

    @Nullable
    @DoNotStrip
    public OM A0M;

    @Nullable
    public C0848Ov A0N;

    @Nullable
    @DoNotStrip
    public Q9 A0O;

    @Nullable
    @DoNotStrip
    public Q9 A0P;

    @Nullable
    public QA A0Q;

    @Nullable
    public QA A0R;

    @Nullable
    public String A0S;

    @Nullable
    public String A0T;
    public WeakReference<YM> A0U;

    @Nullable
    public WeakReference<Q9> A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;

    @Nullable
    public C1139a7 A0a;
    public final C6M A0b;
    public final C1059Xc A0c;

    @Nullable
    public final InterfaceC0700Ix A0d;
    public final J8 A0e;
    public final LD A0f;
    public final String A0g;
    public final String A0h;
    public final List<View> A0i;
    public volatile boolean A0j;

    public static String A0W(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0l, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 40);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0d() {
        A0l = new byte[]{86, -112, -100, -107, -108, -90, -89, -85, -90, -40, -88, -85, -40, -72, -71, -75, -70, -76, -28, -27, -25, 10, -58, 20, 21, 26, -58, 18, 21, 7, 10, 11, 10, 125, -96, -112, -95, -87, -84, -88, -99, -80, -95, Field.BIDIOUTLINE, 99, 97, -81, 99, Field.BIDIOUTLINE, -91, -81, Field.BIDIOUTLINE, -86, -85, -80, Field.BIDIOUTLINE, -99, Field.BIDIOUTLINE, -86, -99, -80, -91, -78, -95, Field.BIDIOUTLINE, -99, -96, -62, -66, -67, -15, -32, -27, -31, -22, -33, -31, -54, -31, -16, -13, -21, -18, -25, -105, -78, -70, -67, -74, -75, 113, -59, -64, 113, -67, -64, -78, -75, 113, -98, -74, -75, -70, -78, 127, -83, -56, -48, -45, -52, -53, -121, -37, -42, -121, -42, -55, -37, -56, -48, -43, -121, -37, -52, -44, -41, -45, -56, -37, -52, -121, -80, -85, -121, -51, -39, -42, -44, -121, -55, -48, -53, -121, -41, -56, -32, -45, -42, -56, -53, -121, -114, -116, -38, -114, -93, -56, -50, -65, -52, -56, -69, -58, 122, -65, -52, -52, -55, -52, -120, 100, -79, -42, -34, -55, -44, -47, -52, -120, -37, -51, -36, -120, -41, -50, -120, -53, -44, -47, -53, -45, -55, -54, -44, -51, -120, -34, -47, -51, -33, -37, -43, -19, -20, -15, -23, -34, -15, -19, -1, -88, -18, -9, -6, -88, -15, -21, -9, -10, -88, -15, -5, -88, -15, -5, -88, -11, -15, -5, -5, -15, -10, -17, -74, -73, -49, -50, -45, -53, -64, -45, -49, -31, -118, -45, -35, -118, -41, -45, -35, -35, -45, -40, -47, -104, -71, -31, -33, -32, -116, -36, -34, -37, -30, -43, -48, -47, -116, -51, -116, -62, -43, -47, -29, -116, -97, -78, -89, -76, -93, Field.GREETINGLINE, 127, -94, Field.GREETINGLINE, -75, -97, -79, Field.GREETINGLINE, -97, -86, -80, -93, -97, -94, -73, Field.GREETINGLINE, -80, -93, -91, -89, -79, -78, -93, -80, -93, -94, Field.GREETINGLINE, -75, -89, -78, -90, Field.GREETINGLINE, -97, Field.GREETINGLINE, -108, -89, -93, -75, 108, Field.GREETINGLINE, 127, -77, -78, -83, Field.GREETINGLINE, -77, -84, -80, -93, -91, -89, -79, -78, -93, -80, -89, -84, -91, Field.GREETINGLINE, -97, -84, -94, Field.GREETINGLINE, -82, -80, -83, -95, -93, -93, -94, -89, -84, -91, 108, -49, -30, -11, -22, -9, -26, -95, -30, -27, -95, -27, -26, -12, -11, -13, -16, -6, -26, -27, -115, -96, -77, -88, -75, -92, Field.SHAPE, -96, -93, Field.SHAPE, -85, -82, -96, -93, Field.SHAPE, -79, -92, -80, -76, -92, -78, -77, -92, -93, -32, -13, -17, 1, -86, -21, -10, -4, -17, -21, -18, 3, -86, -4, -17, -15, -13, -3, -2, -17, -4, -17, -18, -86, 1, -13, -2, -14, -86, -21, -86, -40, -21, -2, -13, 0, -17, -53, -18, -72, -86, -53, -1, -2, -7, -86, -1, -8, -4, -17, -15, -13, -3, -2, -17, -4, -13, -8, -15, -86, -21, -8, -18, -86, -6, -4, -7, -19, -17, -17, -18, -13, -8, -15, -72, -115, -96, -100, -82, Field.CONTROL, -91, -90, -85, Field.CONTROL, -87, -100, -98, -96, -86, -85, -100, -87, -100, -101, Field.CONTROL, -82, -96, -85, -97, Field.CONTROL, -85, -97, -96, -86, Field.CONTROL, -123, -104, -85, -96, -83, -100, 120, -101, -47, -44, -112, -35, -43, -44, -39, -47, -112, -28, -23, -32, -43, -112, -39, -29, -112, -34, -33, -28, -112, -29, -27, -32, -32, -33, -30, -28, -43, -44, -98, -104, -89, -96, -113, -112, -98, -97, -99, -102, -92, -107, 99, 104, 97, 97, -108, 104, -94, -91, -105, -102, 119, -102, 7, 10, -4, -1, -36, -1, -61, -60, -69, -2, -4, 7, 7, 0, -1, -69, 8, 10, 13, 0, -69, 15, 3, -4, 9, -69, 10, 9, -2, 0, -17, -30, -11, -22, -9, -26};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 24 out of bounds for length 17
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A0f(View view, View view2, List<View> list, boolean z10) {
        InterfaceC0970To interfaceC0970To;
        if (!A0q()) {
            this.A0c.A0E().AE3();
        }
        if (view == null) {
            String strA0W = A0W(FunctionEval.FunctionID.EXTERNAL_FUNC, 19, 68);
            if (!A0q()) {
                this.A0c.A0E().AE2(strA0W);
            }
            throw new IllegalArgumentException(strA0W);
        }
        if (list == null || list.size() == 0) {
            String strA0W2 = A0W(ShapeTypes.ACTION_BUTTON_SOUND, 30, 64);
            if (!A0q()) {
                this.A0c.A0E().AE2(strA0W2);
            }
            throw new IllegalArgumentException(strA0W2);
        }
        C1139a7 c1139a7A0C = A0C();
        if (c1139a7A0C == null) {
            String strA0W3 = A0W(20, 13, ShapeTypes.LEFT_RIGHT_RIBBON);
            if (!A0q()) {
                this.A0c.A0E().AE2(strA0W3);
            }
            Log.e(A0n, strA0W3);
            JA ja2 = new JA(AdErrorType.NATIVE_AD_IS_NOT_LOADED, strA0W3);
            A11().A0E().A2b(LC.A01(this.A00), ja2.A03().getErrorCode(), ja2.A04());
            if (!IK.A24(this.A0c) || (interfaceC0970To = this.A0G) == null) {
                return;
            }
            interfaceC0970To.AAv(ja2);
            return;
        }
        String str = this.A0T;
        boolean z11 = view instanceof FrameLayout;
        String[] strArr = A0m;
        if (strArr[7].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0m;
        strArr2[0] = "EctJGKY0XxsuqG0UQd3u1zsk6i1LiKEB";
        strArr2[2] = "xfmrtxxFdZMJNwdY4ICwqytBKlocc6OO";
        if (z11 && str != null) {
            A0g((FrameLayout) view, str);
        }
        NativeAdLayout nativeAdLayout = this.A07;
        if (nativeAdLayout != null) {
            ((Y5) nativeAdLayout.getNativeAdLayoutApi()).A02();
        }
        YM ym = this.A0U.get();
        if (ym != null && c1139a7A0C.A08() == 1) {
            ym.A03(LT.AN_INFO_ICON);
        }
        if (view2 == null) {
            if (this.A0J == JF.A05) {
                AdErrorType adErrorType = AdErrorType.NO_MEDIAVIEW_IN_NATIVEAD;
                String strA0W4 = A0W(234, 21, 66);
                JA ja3 = new JA(adErrorType, strA0W4);
                A11().A0E().A2b(LC.A01(this.A00), ja3.A03().getErrorCode(), ja3.A04());
                InterfaceC0970To interfaceC0970To2 = this.A0G;
                if (interfaceC0970To2 != null) {
                    interfaceC0970To2.AAv(ja3);
                }
                if (AdInternalSettings.isDebugBuild()) {
                    Log.e(A0n, strA0W4);
                    return;
                }
                return;
            }
            AdErrorType adErrorType2 = AdErrorType.NO_MEDIAVIEW_IN_NATIVEBANNERAD;
            String strA0W5 = A0W(201, 33, 96);
            JA ja4 = new JA(adErrorType2, strA0W5);
            A11().A0E().A2b(LC.A01(this.A00), ja4.A03().getErrorCode(), ja4.A04());
            InterfaceC0970To interfaceC0970To3 = this.A0G;
            if (interfaceC0970To3 != null) {
                interfaceC0970To3.AAv(ja4);
            }
            if (AdInternalSettings.isDebugBuild()) {
                Log.e(A0n, strA0W5);
                return;
            }
            return;
        }
        boolean z12 = (view2 instanceof AdNativeComponentView) && ((AdNativeComponentView) view2).getAdContentsView() != null;
        boolean z13 = z10 && (view2 instanceof ImageView);
        if (!z12 && !z13) {
            if (this.A0G != null) {
                JA ja5 = new JA(AdErrorType.UNSUPPORTED_AD_ASSET_NATIVEAD, A0W(510, 31, 72));
                A11().A0E().A2b(LC.A01(this.A00), ja5.A03().getErrorCode(), ja5.A04());
                this.A0G.AAv(ja5);
                return;
            }
            return;
        }
        if (this.A04 != null) {
            Log.w(A0n, A0W(274, 80, 22));
            String[] strArr3 = A0m;
            if (strArr3[7].length() != strArr3[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr4 = A0m;
            strArr4[7] = "Yitqb4l5O5wHhToyiUZG328";
            strArr4[5] = "n4uNZUYEyoiQJdMJgH58rRy";
            unregisterView();
        }
        if (A0o.containsKey(view) && A0o.get(view).get() != null) {
            Log.w(A0n, A0W(397, 75, 98));
            A0o.get(view).get().unregisterView();
        }
        this.A0F = new ViewOnClickListenerC0973Tr(this, this.A0c, null);
        this.A04 = view;
        this.A06 = view2;
        if (view instanceof ViewGroup) {
            this.A0K = new MB(this.A0c, new C0977Tv(this));
            ((ViewGroup) view).addView(this.A0K);
        }
        if (c1139a7A0C.A0U()) {
            this.A0O = new C0976Tu(this);
            this.A0Q = new QA(view, 1, new WeakReference(this.A0O), this.A0c);
            this.A0Q.A0Y(false);
            this.A0Q.A0X(c1139a7A0C.A09());
            this.A0Q.A0U();
            this.A0c.A0E().A9q();
        }
        ArrayList arrayList = new ArrayList(list);
        View view3 = this.A05;
        if (view3 != null) {
            arrayList.add(view3);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            A1K((View) it.next());
        }
        int iA00 = A00();
        this.A0P = new C0975Tt(this, view2, z13, c1139a7A0C);
        if (view2 instanceof AdNativeComponentView) {
            this.A03 = ((AdNativeComponentView) view2).getAdContentsView();
        } else {
            this.A03 = view2;
        }
        if (IK.A1Q(this.A0c)) {
            String strA1B = A1B();
            InterfaceC0689Im interfaceC0689ImA0A = A11().A0A();
            View view4 = this.A03;
            if (strA1B == null) {
                strA1B = A0W(0, 0, 21);
            }
            interfaceC0689ImA0A.AFq(view4, strA1B, this.A03 instanceof PH, true);
        }
        this.A0R = new QA(this.A03, iA00, A03(), true, new WeakReference(this.A0P), this.A0c);
        this.A0R.A0Y(!A0q());
        this.A0R.A0W(A01());
        this.A0R.A0X(A02());
        View view5 = this.A03;
        if (view5 instanceof C0800My) {
            ((C0800My) view5).A06(this.A0R);
        }
        this.A09 = new C1129Zx(this.A0c, new C0972Tq(this, null), this.A0R, this.A0a);
        this.A09.A0D(arrayList);
        A0o.put(view, new WeakReference<>(this));
        if (Build.VERSION.SDK_INT < 18 || !IK.A10(this.A0c)) {
            return;
        }
        this.A0L = new N8();
        this.A0L.A0C(this.A0g);
        this.A0L.A0B(this.A0c.getPackageName());
        this.A0L.A0A(this.A0R);
        C1139a7 c1139a7 = this.A0a;
        if (c1139a7 != null && c1139a7.A0E().A03() > 0) {
            AnonymousClass11 anonymousClass11A0E = this.A0a.A0E();
            this.A0L.A08(anonymousClass11A0E.A03(), anonymousClass11A0E.A04());
        }
        C8B c8b = this.A0D;
        if (c8b != null) {
            this.A0L.A09(c8b.A0C());
        } else {
            C0596Er c0596Er = this.A0A;
            if (c0596Er != null && c0596Er.A0G() != null) {
                this.A0L.A09(this.A0A.A0G().A0C());
            }
        }
        View view6 = this.A04;
        String[] strArr5 = A0m;
        if (strArr5[4].length() != strArr5[6].length()) {
            String[] strArr6 = A0m;
            strArr6[4] = "DFdj5aRKmThGOYGM";
            strArr6[6] = "4rU7VADNdisg";
            view6.getOverlay().add(this.A0L);
            return;
        }
        String[] strArr7 = A0m;
        strArr7[7] = "HovrQjOKGOU1glve9p8eAJs";
        strArr7[5] = "lnqkcQfVF9X2NaZpGo2NogE";
        view6.getOverlay().add(this.A0L);
    }

    static {
        A0d();
        A0n = C0971Tp.class.getSimpleName();
        A0o = new WeakHashMap<>();
    }

    public C0971Tp(Context context, String str, @Nullable InterfaceC0700Ix interfaceC0700Ix, boolean z10) {
        this.A0h = UUID.randomUUID().toString();
        this.A0J = JF.A05;
        this.A0E = EnumC0695Is.A04;
        this.A08 = EnumC02720z.A03;
        this.A0U = new WeakReference<>(null);
        this.A0i = new ArrayList();
        this.A0f = new LD();
        this.A0Z = false;
        this.A0Y = false;
        this.A00 = -1L;
        if (context instanceof C1059Xc) {
            this.A0c = (C1059Xc) context;
        } else if (!z10) {
            this.A0c = C5M.A04(context);
        } else {
            this.A0c = C5M.A02(context);
        }
        this.A0c.A0H(this);
        this.A0g = str;
        this.A0d = interfaceC0700Ix;
        C6M c6m = A0k;
        if (c6m != null) {
            this.A0b = c6m;
        } else {
            this.A0b = new C6M(this.A0c);
        }
        this.A05 = new View(context);
        this.A0e = new J8(this.A0c, this);
    }

    public C0971Tp(C0971Tp c0971Tp) {
        this((Context) c0971Tp.A0c, (String) null, c0971Tp.A0d, true);
        this.A0D = c0971Tp.A0D;
        this.A0a = c0971Tp.A0a;
        this.A0B = c0971Tp.A0B;
        this.A0j = true;
        this.A05 = new View(this.A0c);
    }

    public C0971Tp(C1059Xc c1059Xc, C1139a7 c1139a7, @Nullable C8B c8b, @Nullable InterfaceC0700Ix interfaceC0700Ix) {
        this((Context) c1059Xc, (String) null, interfaceC0700Ix, true);
        this.A0a = c1139a7;
        this.A0D = c8b;
        this.A0j = true;
        this.A05 = new View(c1059Xc);
    }

    public C0971Tp(C1059Xc c1059Xc, C1139a7 c1139a7, @Nullable C8B c8b, InterfaceC0700Ix interfaceC0700Ix, @Nullable ZU zu) {
        this(c1059Xc, c1139a7, c8b, interfaceC0700Ix);
        this.A0B = zu;
    }

    private int A00() {
        C8B c8b = this.A0D;
        if (c8b != null) {
            return c8b.A04();
        }
        C0596Er c0596Er = this.A0A;
        if (c0596Er == null || c0596Er.A0G() == null) {
            return 1;
        }
        return this.A0A.A0G().A04();
    }

    private int A01() {
        C8B c8b = this.A0D;
        if (c8b != null) {
            return c8b.A07();
        }
        C1139a7 c1139a7 = this.A0a;
        if (c1139a7 != null) {
            int iA0C = c1139a7.A0C();
            String[] strArr = A0m;
            if (strArr[1].charAt(16) == strArr[3].charAt(16)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[7] = "EUscbuPuA5cZxxPx7y6ncGc";
            strArr2[5] = "07NrZ6juCFttxvE5hiFlF8c";
            return iA0C;
        }
        C0596Er c0596Er = this.A0A;
        if (c0596Er != null && c0596Er.A0G() != null) {
            return this.A0A.A0G().A07();
        }
        return 0;
    }

    private int A02() {
        C8B c8b = this.A0D;
        if (c8b != null) {
            return c8b.A08();
        }
        C1139a7 c1139a7 = this.A0a;
        if (c1139a7 != null) {
            int iA0D = c1139a7.A0D();
            String[] strArr = A0m;
            if (strArr[0].charAt(5) == strArr[2].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[1] = "wlXrbCoONy6aNPfJSLZ4JGG9g8lWOQWJ";
            strArr2[3] = "zMDzXw8vWIk5v34E7N5RdIcOKoPIh5je";
            return iA0D;
        }
        C0596Er c0596Er = this.A0A;
        String[] strArr3 = A0m;
        if (strArr3[4].length() != strArr3[6].length()) {
            String[] strArr4 = A0m;
            strArr4[7] = "IJhE7OuQr9AUmHg0gZAU0NE";
            strArr4[5] = "Tpbr9nnLmrgR8Cas3OKWnYo";
            if (c0596Er == null) {
                return 1000;
            }
        } else {
            String[] strArr5 = A0m;
            strArr5[0] = "x7i9CQzVOJPdqJX1dHOWNRL80PPtBuUS";
            strArr5[2] = "xh5QtfSCbDAINUU48h4MV8p0ljd4aaCa";
            if (c0596Er == null) {
                return 1000;
            }
        }
        if (c0596Er.A0G() != null) {
            return this.A0A.A0G().A08();
        }
        return 1000;
    }

    private int A03() {
        C8B c8b = this.A0D;
        if (c8b != null) {
            return c8b.A09();
        }
        C0596Er c0596Er = this.A0A;
        if (c0596Er == null || c0596Er.A0G() == null) {
            return 0;
        }
        return this.A0A.A0G().A09();
    }

    public static Drawable A05(C1059Xc c1059Xc, Bitmap bitmap, boolean z10, @Nullable String str) {
        BitmapDrawable bitmapDrawableA00;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(c1059Xc.getResources(), bitmap);
        if (z10 && (bitmapDrawableA00 = C0847Ou.A00(c1059Xc, str)) != null) {
            Drawable iconViewDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawableA00});
            return iconViewDrawable;
        }
        return bitmapDrawable;
    }

    public static NativeAdBase A0A(Context context, String str, String str2) throws JB {
        JF jfA00 = JK.A00(str2);
        if (jfA00 != null) {
            JF jf2 = JF.A04;
            String[] strArr = A0m;
            if (strArr[7].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[0] = "9sjWaS9CbZxjWOFrlYfgckD2h0ahWze6";
            strArr2[2] = "CgLfFBC4KJYZcdRIWMiGUMQeYT9XpqO1";
            if (jfA00 == jf2) {
                return new NativeBannerAd(context, str);
            }
            JF template = JF.A05;
            if (jfA00 == template) {
                return new NativeAd(context, str);
            }
            throw new JB(AdErrorType.BID_PAYLOAD_ERROR, String.format(Locale.US, A0W(33, 34, 20), jfA00));
        }
        throw new JB(AdErrorType.BID_PAYLOAD_ERROR, String.format(Locale.US, A0W(105, 50, 63), str2));
    }

    @Nullable
    private final C1139a7 A0C() {
        C1139a7 c1139a7 = this.A0a;
        if (c1139a7 != null && c1139a7.A0T()) {
            return c1139a7;
        }
        return null;
    }

    private AnonymousClass11 A0F() {
        return A0G(false);
    }

    private AnonymousClass11 A0G(boolean z10) {
        C1139a7 c1139a7 = this.A0a;
        if (c1139a7 != null && c1139a7.A0T()) {
            if (z10) {
                this.A0a.A0I();
            }
            C1139a7 c1139a8 = this.A0a;
            String[] strArr = A0m;
            if (strArr[0].charAt(5) == strArr[2].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[7] = "bGIdjP48JCmqHZjd8yMcvy0";
            strArr2[5] = "TixE3qv3ULKos9kbBUakVg1";
            return c1139a8.A0E();
        }
        return new AnonymousClass11();
    }

    public static InterfaceC0700Ix A0K() {
        return new C0974Ts();
    }

    public static C0971Tp A0L(NativeAdBaseApi nativeAdBaseApi) {
        if (nativeAdBaseApi instanceof Proxy) {
            return (C0971Tp) ((AnonymousClass56) Proxy.getInvocationHandler(nativeAdBaseApi)).A04();
        }
        return (C0971Tp) nativeAdBaseApi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    /* JADX INFO: renamed from: A0M, reason: merged with bridge method [inline-methods] */
    public final C0701Iy getAdChoicesIcon() {
        return A0F().A0E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    /* JADX INFO: renamed from: A0O, reason: merged with bridge method [inline-methods] */
    public final C0702Iz getAdStarRating() {
        return A0F().A0H();
    }

    private AdPlacementType A0R() {
        if (this.A0J == JF.A05) {
            return AdPlacementType.NATIVE;
        }
        return AdPlacementType.NATIVE_BANNER;
    }

    private void A0Z() {
        for (View v10 : this.A0i) {
            v10.setOnClickListener(null);
            v10.setOnTouchListener(null);
            v10.setOnLongClickListener(null);
        }
        this.A0i.clear();
    }

    private void A0a() {
        if (!TextUtils.isEmpty(getAdChoicesLinkUrl())) {
            KS.A0E(new KS(), this.A0c, KT.A00(getAdChoicesLinkUrl()), A1B());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0b() {
        this.A0f.A05();
        this.A0e.A05();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0c() {
        QA qa2 = this.A0Q;
        if (qa2 != null) {
            qa2.A0V();
            this.A0c.A0E().A9r();
            this.A0Q = null;
        }
    }

    public static void A0e(@Nullable Drawable drawable, ImageView imageView) {
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            imageView.setBackground(null);
        } else {
            imageView.setBackgroundDrawable(null);
        }
    }

    private void A0g(FrameLayout frameLayout, String str) {
        C0848Ov c0848Ov = this.A0N;
        if (c0848Ov != null) {
            frameLayout.removeView(c0848Ov);
        }
        this.A0N = C0847Ou.A01(C5M.A02(this.A0c), str);
        C0848Ov c0848Ov2 = this.A0N;
        if (c0848Ov2 != null) {
            frameLayout.addView(c0848Ov2, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringChildToFront(this.A0N);
        }
    }

    private void A0h(@Nullable C1139a7 c1139a7, boolean z10) {
        if (c1139a7 == null) {
            return;
        }
        boolean zEquals = this.A0E.equals(EnumC0695Is.A04);
        String strA0W = A0W(594, 6, 89);
        if (zEquals) {
            AnonymousClass11 anonymousClass11A0E = c1139a7.A0E();
            String clientToken = c1139a7.A6B();
            if (!TextUtils.isEmpty(clientToken)) {
                this.A0b.A0d(new C0685Ii(clientToken, this.A0c.A09()));
            }
            if (anonymousClass11A0E.A0G() != null) {
                C6K c6k = new C6K(anonymousClass11A0E.A0G().getUrl(), anonymousClass11A0E.A0G().getHeight(), anonymousClass11A0E.A0G().getWidth(), c1139a7.A0G(), A0W(594, 6, 89));
                c6k.A00 = this.A0C;
                this.A0b.A0V();
                this.A0b.A0b(c6k);
            }
            if (!this.A0J.equals(JF.A04)) {
                if (anonymousClass11A0E.A0F() != null) {
                    this.A0b.A0b(new C6K(anonymousClass11A0E.A0F().getUrl(), anonymousClass11A0E.A0F().getHeight(), anonymousClass11A0E.A0F().getWidth(), c1139a7.A0G(), A0W(594, 6, 89)));
                }
                List<C0971Tp> listA0H = c1139a7.A0H();
                String[] strArr = A0m;
                if (strArr[1].charAt(16) == strArr[3].charAt(16)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0m;
                strArr2[1] = "BiVeVWtUTguxpSjeMqAkCwQXeKWOVTz4";
                strArr2[3] = "8sdR9nWPZ664Gt9BvBocaDJi5It1hBkX";
                if (listA0H != null) {
                    for (C0971Tp c0971Tp : c1139a7.A0H()) {
                        if (c0971Tp.getAdCoverImage() != null) {
                            this.A0b.A0b(new C6K(c0971Tp.getAdCoverImage().getUrl(), c0971Tp.getAdCoverImage().getHeight(), c0971Tp.getAdCoverImage().getWidth(), c1139a7.A0G(), A0W(594, 6, 89)));
                        }
                    }
                }
                String strA0d = anonymousClass11A0E.A0d();
                if (!TextUtils.isEmpty(strA0d)) {
                    this.A0b.A0a(new C6I(strA0d, c1139a7.A0G(), A0W(594, 6, 89), anonymousClass11A0E.A0A()));
                }
            }
            AbstractC1124Zs abstractC1124ZsA0D = anonymousClass11A0E.A0D();
            if (abstractC1124ZsA0D != null && abstractC1124ZsA0D.A0a()) {
                C6I c6i = new C6I(abstractC1124ZsA0D.A0H(), abstractC1124ZsA0D.A0L(), strA0W);
                c6i.A04 = true;
                c6i.A03 = A0W(0, 5, 0);
                this.A0b.A0X(c6i);
            }
        }
        this.A0b.A0W(new C0978Tw(this, c1139a7, z10), new C6F(c1139a7.A0G(), strA0W));
    }

    private void A0i(AnonymousClass12 anonymousClass12) {
        C1139a7 c1139a7 = this.A0a;
        if (c1139a7 == null) {
            return;
        }
        c1139a7.A0K(anonymousClass12);
    }

    public static void A0j(NativeAdImageApi nativeAdImageApi, ImageView imageView, C1059Xc c1059Xc) {
        if (nativeAdImageApi != null && imageView != null) {
            new AsyncTaskC0936Sf(imageView, c1059Xc).A05(nativeAdImageApi.getHeight(), nativeAdImageApi.getWidth()).A07(nativeAdImageApi.getUrl());
        }
    }

    private final void A0m(InterfaceC0970To interfaceC0970To) {
        this.A0G = interfaceC0970To;
    }

    private final void A0n(String str) {
        this.A0S = str;
    }

    private void A0o(List<View> list, View view) {
        InterfaceC0700Ix interfaceC0700Ix = this.A0d;
        if (interfaceC0700Ix != null && interfaceC0700Ix.AFE(view)) {
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                View childAt = viewGroup.getChildAt(i10);
                String[] strArr = A0m;
                String str = strArr[7];
                String str2 = strArr[5];
                int i11 = str.length();
                if (i11 != str2.length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0m;
                strArr2[1] = "SQxDsveS3BVeMl0nUnJayKxDlwKiSRwM";
                strArr2[3] = "CPUPH8uU8pe6dd8URnD7AGDEQ4lKFlLs";
                A0o(list, childAt);
            }
            return;
        }
        list.add(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0p() {
        return A18() == J3.A05 || A18() == J3.A03;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0q() {
        return A0F().A0h();
    }

    public final long A0x() {
        return this.A00;
    }

    @Nullable
    public final C1139a7 A0y() {
        return this.A0a;
    }

    @Nullable
    public final AbstractC1124Zs A0z() {
        return A0F().A0D();
    }

    public final C6M A10() {
        return this.A0b;
    }

    public final C1059Xc A11() {
        return this.A0c;
    }

    @Nullable
    public final ViewOnClickListenerC0973Tr A12() {
        return this.A0F;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    /* JADX INFO: renamed from: A13, reason: merged with bridge method [inline-methods] */
    public final C0701Iy getAdCoverImage() {
        return A0F().A0F();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    /* JADX INFO: renamed from: A14, reason: merged with bridge method [inline-methods] */
    public final C0701Iy getAdIcon() {
        return A0F().A0G();
    }

    @Nullable
    public final InterfaceC0970To A15() {
        return this.A0G;
    }

    @Nullable
    public final J0 A16() {
        return this.A0H;
    }

    public final J1 A17() {
        return this.A0I;
    }

    public final J3 A18() {
        return A0F().A0I();
    }

    public final LD A19() {
        return this.A0f;
    }

    @Nullable
    public final QA A1A() {
        return this.A0R;
    }

    @Nullable
    public final String A1B() {
        if (this.A0a == null || !isAdLoaded()) {
            return null;
        }
        return this.A0a.A6B();
    }

    @Nullable
    public final String A1C() {
        return this.A0T;
    }

    @Nullable
    public final String A1D() {
        return A0G(true).A0O();
    }

    @Nullable
    public final String A1E() {
        return A0G(true).A0P();
    }

    @Nullable
    public final String A1F() {
        return A0F().A0c();
    }

    @Nullable
    public final String A1G() {
        C1139a7 c1139a7 = this.A0a;
        if (c1139a7 == null || TextUtils.isEmpty(c1139a7.A0E().A0d())) {
            return null;
        }
        return this.A0b.A0S(this.A0a.A0E().A0d());
    }

    @Nullable
    public final List<C0971Tp> A1H() {
        if (this.A0a == null || !isAdLoaded()) {
            return null;
        }
        return this.A0a.A0H();
    }

    public final void A1I() {
        if (!C2E.A00(this.A0c.A01()).A0O(this.A0c, false)) {
            A0a();
            return;
        }
        C1059Xc c1059Xc = this.A0c;
        MH mhA01 = MI.A01(c1059Xc, c1059Xc.A09(), A1B(), this.A07);
        if (mhA01 == null) {
            A0a();
        } else {
            ((Y5) this.A07.getNativeAdLayoutApi()).A03(mhA01);
            mhA01.A0K();
        }
    }

    public final void A1J(@Nullable Drawable drawable) {
        this.A01 = drawable;
        A1c(drawable != null, true);
        String[] strArr = A0m;
        if (strArr[4].length() == strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0m;
        strArr2[4] = "Q96JEqttX0oIb74l";
        strArr2[6] = "mqYIcYUMJzEb";
    }

    public final void A1K(View view) {
        this.A0i.add(view);
        view.setOnClickListener(this.A0F);
        view.setOnTouchListener(this.A0F);
        if (Build.VERSION.SDK_INT >= 18) {
            boolean zA10 = IK.A10(view.getContext());
            String[] strArr = A0m;
            if (strArr[1].charAt(16) == strArr[3].charAt(16)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[4] = "GeTsVetQiODT9yUx";
            strArr2[6] = "UPeG8QvAHkrx";
            if (zA10) {
                view.setOnLongClickListener(this.A0F);
            }
        }
    }

    public final void A1L(View view, ImageView imageView) {
        ArrayList arrayList = new ArrayList();
        A0o(arrayList, view);
        A0f(view, imageView, arrayList, true);
    }

    public final void A1M(View view, ImageView imageView, List<View> clickableViews) {
        A0f(view, imageView, clickableViews, true);
    }

    public final void A1N(View view, AdNativeComponentView adNativeComponentView) {
        ArrayList arrayList = new ArrayList();
        A0o(arrayList, view);
        A0f(view, adNativeComponentView, arrayList, false);
    }

    public final void A1O(View view, AdNativeComponentView adNativeComponentView, List<View> clickableViews) {
        A0f(view, adNativeComponentView, clickableViews, false);
    }

    public final void A1P(MediaView mediaView) {
        if (mediaView != null) {
            this.A0Y = true;
        }
    }

    public final void A1Q(MediaView mediaView) {
        if (mediaView != null) {
            this.A0Z = true;
        }
    }

    public final void A1R(NativeAdBase nativeAdBase, NativeAdListener nativeAdListener) {
        if (nativeAdListener == null) {
            return;
        }
        A0m(new C0499Ah(nativeAdListener, nativeAdBase));
    }

    public final void A1S(@Nullable NativeAdLayout nativeAdLayout) {
        this.A07 = nativeAdLayout;
    }

    public final void A1T(C1139a7 c1139a7) {
        A0h(c1139a7, true);
        if (this.A0G != null) {
            List<C0971Tp> listA0H = c1139a7.A0H();
            String[] strArr = A0m;
            if (strArr[7].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[0] = "OfB2JsewzcYgCxMvn97l0AOaUV28WOmd";
            strArr2[2] = "fN7XzjPm8qHCAEGwTiZWrbsVWAwnjwvJ";
            if (listA0H != null) {
                C0980Ty c0980Ty = new C0980Ty(this);
                Iterator<C0971Tp> it = c1139a7.A0H().iterator();
                while (it.hasNext()) {
                    it.next().A0i(c0980Ty);
                }
            }
        }
    }

    public final void A1U(@Nullable YM ym) {
        this.A0U = new WeakReference<>(ym);
    }

    public final void A1V(EnumC0695Is enumC0695Is, @Nullable String str, C6S c6s) {
        if (str == null) {
            this.A0c.A0E().A2e();
        } else {
            this.A0c.A0E().A2d();
        }
        this.A00 = System.currentTimeMillis();
        if (this.A0j) {
            AdSettings.IntegrationErrorMode integrationErrorModeA00 = C02901r.A00(this.A0c);
            String strA0W = A0W(564, 30, ShapeTypes.ACCENT_BORDER_CALLOUT_2);
            AdSettings.IntegrationErrorMode integrationErrorMode = AdSettings.IntegrationErrorMode.INTEGRATION_ERROR_CRASH_DEBUG_MODE;
            if (!integrationErrorMode.equals(integrationErrorModeA00)) {
                JA ja2 = new JA(AdErrorType.LOAD_AD_CALLED_MORE_THAN_ONCE, A0W(564, 30, ShapeTypes.ACCENT_BORDER_CALLOUT_2));
                A11().A0E().A2b(LC.A01(this.A00), ja2.A03().getErrorCode(), ja2.A04());
                InterfaceC0970To interfaceC0970To = this.A0G;
                if (interfaceC0970To != null) {
                    interfaceC0970To.AAv(ja2);
                } else {
                    Log.e(A0W(67, 17, 84), strA0W);
                }
                C04357t c04357t = new C04357t(strA0W);
                A11().A07().A9C(A0W(541, 3, 15), C04347s.A0c, c04357t);
            } else {
                throw new C02951w(strA0W);
            }
        }
        this.A0j = true;
        this.A0E = enumC0695Is;
        if (enumC0695Is.equals(EnumC0695Is.A05)) {
            this.A08 = EnumC02720z.A05;
        }
        this.A0C = c6s;
        C02881p c02881p = new C02881p(this.A0g, this.A0J, A0R(), null, 1);
        c02881p.A05(enumC0695Is);
        c02881p.A06(this.A0S);
        c02881p.A07(this.A0T);
        this.A0A = new C0596Er(this.A0c, c02881p);
        this.A0A.A0O(new C0981Tz(this));
        this.A0A.A0R(str);
    }

    public final void A1W(@Nullable J0 j10) {
        this.A0H = j10;
    }

    public final void A1X(J1 j10) {
        this.A0I = j10;
    }

    public final void A1Y(JF jf2) {
        if (!A0q()) {
            if (JF.A04.equals(jf2)) {
                C1059Xc c1059Xc = this.A0c;
                String[] strArr = A0m;
                if (strArr[7].length() != strArr[5].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0m;
                strArr2[7] = "er71GFUENUkH6mVEmd80tsw";
                strArr2[5] = "eRFgtOOg0hnVr16Te1PNaNs";
                c1059Xc.A0E().A2h(AdPlacementType.NATIVE_BANNER.toString(), this.A0g);
            } else {
                this.A0c.A0E().A2h(AdPlacementType.NATIVE.toString(), this.A0g);
            }
        }
        this.A0J = jf2;
    }

    public final void A1Z(Q9 q10) {
        this.A0V = new WeakReference<>(q10);
    }

    public final void A1a(boolean z10) {
        this.A0W = z10;
    }

    public final void A1b(boolean z10) {
        this.A0X = z10;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006d  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e7  */
    public final void A1c(boolean z10, boolean z11) {
        String strA0W;
        InterfaceC0970To interfaceC0970To;
        if (z10) {
            boolean zEquals = this.A0E.equals(EnumC0695Is.A05);
            String[] strArr = A0m;
            if (strArr[0].charAt(5) == strArr[2].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[7] = "JLY2qeoxINM9b6rKgxvdoo5";
            strArr2[5] = "SO3TgjdXtMDnoN5cYw5MldE";
            if (zEquals && !A0q() && (interfaceC0970To = this.A0G) != null) {
                interfaceC0970To.ABg();
            }
            QA qa2 = this.A0R;
            if (qa2 != null) {
                qa2.A0U();
                this.A0e.A09();
                return;
            }
            return;
        }
        if (this.A0R != null) {
            C1139a7 c1139a7A0y = A0y();
            String[] strArr3 = A0m;
            if (strArr3[7].length() != strArr3[5].length()) {
                String[] strArr4 = A0m;
                strArr4[7] = "USSBWMStI3ylD2K7nffeYBb";
                strArr4[5] = "raKwme25MGMDEpiUbEFBbTJ";
                if (c1139a7A0y != null) {
                    strA0W = c1139a7A0y.A0G();
                } else {
                    strA0W = A0W(0, 0, 21);
                }
            } else {
                String[] strArr5 = A0m;
                strArr5[0] = "bG4PdUDVMluUNyK8pZyXt2dq2VQBZyfQ";
                strArr5[2] = "sHMyAJzOe9OYyidAIXRm3TyTiII6Suie";
                if (c1139a7A0y != null) {
                    strA0W = c1139a7A0y.A0G();
                } else {
                    strA0W = A0W(0, 0, 21);
                }
            }
            this.A0e.A0C(this.A0c, strA0W);
            this.A0R.A0V();
        }
        InterfaceC0970To interfaceC0970To2 = this.A0G;
        String[] strArr6 = A0m;
        if (strArr6[4].length() != strArr6[6].length()) {
            String[] strArr7 = A0m;
            strArr7[0] = "FypWWsEn8bqXdPqUiIsc7hG8qhiMqauF";
            strArr7[2] = "IXlSBRmtDoTZUwhzIwgkgymkT50eT72S";
            if (interfaceC0970To2 == null) {
                return;
            }
        } else if (interfaceC0970To2 == null) {
            return;
        }
        if (!z11) {
            return;
        }
        JA jaA01 = JA.A01(AdErrorType.BROKEN_MEDIA_ERROR, A0W(84, 21, 41));
        A11().A0E().A2b(LC.A01(this.A00), jaA01.A03().getErrorCode(), jaA01.A04());
        this.A0G.AAv(jaA01);
    }

    public final boolean A1d() {
        return this.A07 == null;
    }

    @Override // com.facebook.ads.redexgen.X.J6
    public final int A6K() {
        View view = this.A06;
        if (view instanceof AdNativeComponentView) {
            View videoView = ((AdNativeComponentView) view).getAdContentsView();
            if (videoView instanceof PH) {
                return ((PH) videoView).getCurrentPosition();
            }
            return -1;
        }
        return -1;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final NativeAdBase.NativeAdLoadConfigBuilder buildLoadAdConfig(NativeAdBase nativeAdBase) {
        return new J4(this, nativeAdBase);
    }

    @Override // com.facebook.ads.Ad
    public final void destroy() {
        JO.A05(A0W(544, 7, 3), A0W(354, 19, 89), A0W(5, 8, 76));
        if (IK.A1Q(this.A0c)) {
            A11().A0A().AFe(this.A03);
        }
        if (!A0q()) {
            this.A0c.A0E().A2i();
        }
        C0596Er c0596Er = this.A0A;
        if (c0596Er != null) {
            c0596Er.A0T(true);
            this.A0A = null;
        }
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void downloadMedia() {
        if (this.A0E.equals(EnumC0695Is.A05)) {
            this.A08 = EnumC02720z.A04;
        }
        this.A0E = EnumC0695Is.A04;
        A0h(this.A0a, false);
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdBodyText() {
        return A0G(true).A0J();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdCallToAction() {
        return A0G(true).A0X();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdChoicesImageUrl() {
        if (getAdChoicesIcon() == null) {
            return null;
        }
        C0701Iy adChoicesIcon = getAdChoicesIcon();
        String[] strArr = A0m;
        if (strArr[0].charAt(5) == strArr[2].charAt(5)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0m;
        strArr2[7] = "MRTmAh7YnfwjJHGdoro5GGF";
        strArr2[5] = "5NAjexdbITBZf7E7VHPXfXw";
        return adChoicesIcon.getUrl();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdChoicesLinkUrl() {
        return A0F().A0K();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdChoicesText() {
        return A0F().A0L();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdHeadline() {
        return A0G(true).A0M();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdLinkDescription() {
        return A0G(true).A0N();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdSocialContext() {
        return A0G(true).A0R();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdTranslation() {
        return A0G(true).A0U();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdUntrimmedBodyText() {
        return A0G(true).A0V();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdvertiserName() {
        return A0G(true).A0W();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final float getAspectRatio() {
        C1139a7 c1139a7 = this.A0a;
        if (c1139a7 != null) {
            AnonymousClass11 anonymousClass11A0E = c1139a7.A0E();
            String[] strArr = A0m;
            if (strArr[7].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[1] = "Gk0JtmCCXYpL8dPDyrRdSPBqQO7pSw2M";
            strArr2[3] = "hZFl2ZrFl9W40ZKmdwMt57qcTxbjzHrP";
            C0701Iy nativeAdImage = anonymousClass11A0E.A0F();
            if (nativeAdImage != null) {
                int width = nativeAdImage.getWidth();
                int height = nativeAdImage.getHeight();
                if (height > 0) {
                    return width / height;
                }
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getId() {
        if (!isAdLoaded()) {
            return null;
        }
        String str = this.A0h;
        String[] strArr = A0m;
        if (strArr[4].length() == strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0m;
        strArr2[7] = "iawtn5ImZtHDfKUJHK1ePg9";
        strArr2[5] = "61vZsTsWUXSHOR043CjOsZn";
        return str;
    }

    @Override // com.facebook.ads.Ad
    public final String getPlacementId() {
        return this.A0g;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final Drawable getPreloadedIconViewDrawable() {
        C0701Iy c0701IyA0G;
        Bitmap bitmapA0M;
        C1139a7 adapter = this.A0a;
        if (adapter != null && (c0701IyA0G = A0F().A0G()) != null && (bitmapA0M = this.A0b.A0M(c0701IyA0G.getUrl())) != null) {
            C1059Xc c1059XcA11 = A11();
            boolean zA1d = A1d();
            String[] strArr = A0m;
            if (strArr[0].charAt(5) == strArr[2].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[4] = "5rXv1LFjMRKkpcU7";
            strArr2[6] = "SFgDKFOuseBk";
            return A05(c1059XcA11, bitmapA0M, zA1d, A1C());
        }
        return null;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getPromotedTranslation() {
        return A0G(true).A0Q();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getSponsoredTranslation() {
        return A0G(true).A0S();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final boolean hasCallToAction() {
        C1139a7 c1139a7 = this.A0a;
        return c1139a7 != null && c1139a7.A0S();
    }

    @Override // com.facebook.ads.Ad
    public final boolean isAdInvalidated() {
        boolean zA0A = true;
        C0596Er c0596Er = this.A0A;
        if (c0596Er != null) {
            zA0A = c0596Er.A0U();
        } else {
            ZU zu = this.A0B;
            String[] strArr = A0m;
            if (strArr[1].charAt(16) == strArr[3].charAt(16)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[7] = "v5uFzvuQ32LyebguaenlI2Y";
            strArr2[5] = "nsJGpwd0QPZOfVeZMyNRGWR";
            if (zu != null) {
                zA0A = zu.A0A();
            }
        }
        this.A0c.A0E().A4b(zA0A);
        return zA0A;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final boolean isAdLoaded() {
        C1139a7 c1139a7 = this.A0a;
        return c1139a7 != null && c1139a7.A0T();
    }

    @Override // com.facebook.ads.Ad
    public final void loadAd() {
        JO.A05(A0W(558, 6, 14), A0W(373, 24, 23), A0W(551, 7, 7));
        A1V(EnumC0695Is.A00(NativeAdBase.MediaCacheFlag.ALL), null, new C6S(false, -1, -1));
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void loadAd(NativeAdBase.NativeLoadAdConfig nativeLoadAdConfig) {
        JO.A05(A0W(558, 6, 14), A0W(373, 24, 23), A0W(13, 7, 89));
        ((J4) nativeLoadAdConfig).A00();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void onCtaBroadcast() {
        View view = this.A05;
        if (view != null) {
            view.performClick();
        }
    }

    @Override // com.facebook.ads.internal.context.Repairable
    public final void repair(Throwable th2) {
        View view = this.A04;
        if (view != null) {
            view.post(new U0(this));
        }
        String str = A0W(ShapeTypes.FLOW_CHART_MAGNETIC_DISK, 16, 50) + L3.A03(this.A0c, th2);
        A11().A0E().A2b(LC.A01(this.A00), 2001, str);
        InterfaceC0970To interfaceC0970To = this.A0G;
        if (interfaceC0970To != null) {
            interfaceC0970To.AAv(new JA(2001, str));
        }
    }

    @Override // com.facebook.ads.Ad
    public final void setExtraHints(ExtraHints extraHints) {
        if (extraHints == null) {
            return;
        }
        A0n(extraHints.getHints());
        this.A0T = extraHints.getMediationData();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.A02 = onTouchListener;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c1  */
    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void unregisterView() {
        MB mb2;
        C0848Ov c0848Ov = this.A0N;
        if (c0848Ov != null) {
            ViewParent parent = c0848Ov.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(c0848Ov);
            }
            this.A0N = null;
        }
        if (this.A04 == null || this.A06 == null) {
            return;
        }
        if (!A0q()) {
            C0R c0rA0E = this.A0c.A0E();
            String[] strArr = A0m;
            if (strArr[4].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[1] = "cYEHlIHF7Qe4IYNxEGisZavvdYqfT1NQ";
            strArr2[3] = "IvkWoeS5LcA5RnG3xI5yLmU1spuVl7qW";
            c0rA0E.unregisterView();
        }
        C1059Xc c1059Xc = this.A0c;
        String[] strArr3 = A0m;
        if (strArr3[1].charAt(16) != strArr3[3].charAt(16)) {
            String[] strArr4 = A0m;
            strArr4[0] = "MOnirYFFQGBOpDM1usFuy9dITQXNjsmg";
            strArr4[2] = "BENjy9ISBGpLCtRbprsy2gYEceZw0rIm";
            if (IK.A1Q(c1059Xc)) {
                A11().A0A().AFe(this.A03);
            }
        } else if (IK.A1Q(c1059Xc)) {
            A11().A0A().AFe(this.A03);
        }
        if (A0o.containsKey(this.A04) && A0o.get(this.A04).get() == this) {
            View view = this.A04;
            boolean z10 = view instanceof ViewGroup;
            String[] strArr5 = A0m;
            if (strArr5[4].length() != strArr5[6].length()) {
                String[] strArr6 = A0m;
                strArr6[0] = "lVWmVGygxw0UbRbggHe19cSptvLLteak";
                strArr6[2] = "yD1YSLWVotW9RM3Ng5RpEu8J61bKeSm7";
                if (z10) {
                    mb2 = this.A0K;
                    if (mb2 != null) {
                        ((ViewGroup) view).removeView(mb2);
                        this.A0K = null;
                    }
                }
            } else if (z10) {
                mb2 = this.A0K;
                if (mb2 != null) {
                    ((ViewGroup) view).removeView(mb2);
                    this.A0K = null;
                }
            }
            C1139a7 c1139a7 = this.A0a;
            if (c1139a7 != null) {
                c1139a7.A0J();
            }
            if (Build.VERSION.SDK_INT >= 18 && this.A0L != null && IK.A10(this.A0c)) {
                this.A0L.A07();
                this.A04.getOverlay().remove(this.A0L);
            }
            A0o.remove(this.A04);
            A0Z();
            this.A04 = null;
            this.A06 = null;
            QA qa2 = this.A0R;
            if (qa2 != null) {
                qa2.A0V();
                this.A0R = null;
            }
            A0c();
            this.A09 = null;
            return;
        }
        throw new IllegalStateException(A0W(472, 38, 15));
    }
}
