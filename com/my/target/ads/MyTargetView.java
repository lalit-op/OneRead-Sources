package com.my.target.ads;

import a5.e;
import a5.g;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.my.target.R;
import com.my.target.a1;
import com.my.target.c9;
import com.my.target.common.CustomParams;
import com.my.target.d9;
import com.my.target.j;
import com.my.target.mediation.AdNetworkConfig;
import com.my.target.o8;
import com.my.target.p8;
import com.my.target.s8;
import com.my.target.y4;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class MyTargetView extends FrameLayout {
    private final j adConfig;
    private AdSize adSize;
    private boolean attached;
    private p8 engine;
    private boolean fixedSize;
    private final AtomicBoolean isLoaded;
    private MyTargetViewListener listener;
    private MyTargetViewRenderCrashListener webViewCrashListener;

    public static final class AdSize {
        public static final int BANNER_300x250 = 1;
        public static final int BANNER_320x50 = 0;
        public static final int BANNER_728x90 = 2;
        public static final int BANNER_ADAPTIVE = 3;
        private static final float MAX_HEIGHT_PROPORTION = 0.15f;
        private static final int MIN_HEIGHT = 50;
        private final int height;
        private final int heightPixels;
        private final int type;
        private final int width;
        private final int widthPixels;
        public static final AdSize ADSIZE_320x50 = new AdSize(320, 50, 0);
        public static final AdSize ADSIZE_300x250 = new AdSize(300, 250, 1);
        public static final AdSize ADSIZE_728x90 = new AdSize(728, 90, 2);

        private AdSize(int i10, int i11, int i12) {
            this.width = i10;
            this.height = i11;
            float fA = d9.a();
            this.widthPixels = (int) (i10 * fA);
            this.heightPixels = (int) (i11 * fA);
            this.type = i12;
        }

        private AdSize(int i10, int i11, int i12, int i13, int i14) {
            this.width = i10;
            this.height = i11;
            this.widthPixels = i12;
            this.heightPixels = i13;
            this.type = i14;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static AdSize fromInt(int i10, Context context) {
            if (i10 == 1) {
                return ADSIZE_300x250;
            }
            if (i10 != 2) {
                return i10 != 3 ? ADSIZE_320x50 : getAdSizeForCurrentOrientation(context);
            }
            return ADSIZE_728x90;
        }

        public static AdSize getAdSizeForCurrentOrientation(int i10, int i11, Context context) {
            Point pointB = d9.b(context);
            float fA = d9.a();
            return getSize(i10 * fA, Math.min(i11 * fA, pointB.y * MAX_HEIGHT_PROPORTION));
        }

        public static AdSize getAdSizeForCurrentOrientation(int i10, Context context) {
            return getSize(d9.a() * i10, d9.b(context).y * MAX_HEIGHT_PROPORTION);
        }

        public static AdSize getAdSizeForCurrentOrientation(Context context) {
            Point pointB = d9.b(context);
            return getSize(pointB.x, pointB.y * MAX_HEIGHT_PROPORTION);
        }

        private static AdSize getSize(float f10, float f11) {
            float fA = d9.a();
            float fMax = Math.max(Math.min(f10 > 524.0f ? (f10 / 728.0f) * 90.0f : (f10 / 320.0f) * 50.0f, f11), 50.0f * fA);
            return new AdSize((int) (f10 / fA), (int) (fMax / fA), (int) f10, (int) fMax, 3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isSame(AdSize adSize, AdSize adSize2) {
            return adSize.height == adSize2.height && adSize.width == adSize2.width && adSize.type == adSize2.type;
        }

        public int getHeight() {
            return this.height;
        }

        public int getHeightPixels() {
            return this.heightPixels;
        }

        public int getType() {
            return this.type;
        }

        public int getWidth() {
            return this.width;
        }

        public int getWidthPixels() {
            return this.widthPixels;
        }
    }

    public interface MyTargetViewListener {
        void onClick(MyTargetView myTargetView);

        void onLoad(MyTargetView myTargetView);

        void onNoAd(String str, MyTargetView myTargetView);

        void onShow(MyTargetView myTargetView);
    }

    public interface MyTargetViewRenderCrashListener {
        void onViewRenderCrash(MyTargetView myTargetView);
    }

    public MyTargetView(Context context) {
        this(context, null);
    }

    public MyTargetView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MyTargetView(Context context, AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet, i10);
        this.isLoaded = new AtomicBoolean();
        this.fixedSize = false;
        c9.c("MyTargetView created. Version - 5.16.5");
        this.adConfig = j.newConfig(0, "");
        this.adSize = AdSize.getAdSizeForCurrentOrientation(context);
        if (attributeSet == null) {
            return;
        }
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MyTargetView);
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("MyTargetView: Unable to get view attributes - "));
            typedArrayObtainStyledAttributes = null;
        }
        if (typedArrayObtainStyledAttributes == null) {
            return;
        }
        this.adConfig.setSlotId(typedArrayObtainStyledAttributes.getInt(R.styleable.MyTargetView_myTarget_slotId, 0));
        this.adConfig.setRefreshAd(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MyTargetView_myTarget_isRefreshAd, true));
        int i11 = typedArrayObtainStyledAttributes.getInt(R.styleable.MyTargetView_myTarget_adSize, -1);
        if (i11 >= 0) {
            if (i11 != 3) {
                this.fixedSize = true;
            }
            this.adSize = AdSize.fromInt(i11, context);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: handleResult, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$load$0(s8 s8Var, String str, y4.a aVar) {
        MyTargetViewListener myTargetViewListener = this.listener;
        if (myTargetViewListener == null) {
            return;
        }
        if (s8Var == null) {
            if (str == null) {
                str = "no ad";
            }
            myTargetViewListener.onNoAd(str, this);
            return;
        }
        p8 p8Var = this.engine;
        if (p8Var != null) {
            p8Var.a();
        }
        p8 p8VarA = p8.a(this, this.adConfig, aVar);
        this.engine = p8VarA;
        p8VarA.a(this.attached);
        this.engine.b(s8Var);
        this.adConfig.setBidId(null);
    }

    private void setFormat() {
        j jVar;
        String str;
        AdSize adSize = this.adSize;
        if (adSize == AdSize.ADSIZE_320x50) {
            jVar = this.adConfig;
            str = "standard_320x50";
        } else if (adSize == AdSize.ADSIZE_300x250) {
            jVar = this.adConfig;
            str = "standard_300x250";
        } else if (adSize == AdSize.ADSIZE_728x90) {
            jVar = this.adConfig;
            str = "standard_728x90";
        } else {
            jVar = this.adConfig;
            str = "standard";
        }
        jVar.setFormat(str);
    }

    private void updateAdaptiveSize() {
        Context context = getContext();
        Point pointB = d9.b(context);
        int i10 = pointB.x;
        float f10 = pointB.y;
        if (i10 != this.adSize.width || this.adSize.height > f10 * 0.15f) {
            AdSize adSizeForCurrentOrientation = AdSize.getAdSizeForCurrentOrientation(context);
            this.adSize = adSizeForCurrentOrientation;
            p8 p8Var = this.engine;
            if (p8Var != null) {
                p8Var.a(adSizeForCurrentOrientation);
            }
        }
    }

    public void destroy() {
        p8 p8Var = this.engine;
        if (p8Var != null) {
            p8Var.a();
            this.engine = null;
        }
        this.listener = null;
        if (Build.VERSION.SDK_INT >= 26) {
            this.webViewCrashListener = null;
        }
    }

    public String getAdSource() {
        p8 p8Var = this.engine;
        if (p8Var != null) {
            return p8Var.b();
        }
        return null;
    }

    public float getAdSourcePriority() {
        p8 p8Var = this.engine;
        if (p8Var != null) {
            return p8Var.c();
        }
        return 0.0f;
    }

    public CustomParams getCustomParams() {
        return this.adConfig.getCustomParams();
    }

    public MyTargetViewListener getListener() {
        return this.listener;
    }

    public MyTargetViewRenderCrashListener getRenderCrashListener() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            return this.webViewCrashListener;
        }
        c9.b("Trying to get a MyTargetViewRenderCrashListener on api = " + i10 + ", but min api = 26, return null");
        return null;
    }

    public AdSize getSize() {
        return this.adSize;
    }

    public final void handleSection(s8 s8Var, AdSize adSize) {
        y4.a aVarA = y4.a(this.adConfig.getSlotId());
        o8.a(s8Var, this.adConfig, aVarA).a(new g(6, this, aVarA)).a(aVarA.a(), getContext());
    }

    @Deprecated
    public void init(int i10) {
        init(i10, true);
    }

    @Deprecated
    public void init(int i10, int i11) {
        init(i10, i11, true);
    }

    @Deprecated
    public void init(int i10, int i11, boolean z10) {
        setAdSize(AdSize.fromInt(i11, getContext()));
        this.adConfig.setSlotId(i10);
        this.adConfig.setRefreshAd(z10);
        c9.a("MyTargetView: Initialized");
    }

    @Deprecated
    public void init(int i10, boolean z10) {
        init(i10, 0, z10);
    }

    public boolean isMediationEnabled() {
        return this.adConfig.isMediationEnabled();
    }

    public final void load() {
        if (!this.isLoaded.compareAndSet(false, true)) {
            c9.a("MyTargetView: Doesn't support multiple load");
            return;
        }
        y4.a aVarA = y4.a(this.adConfig.getSlotId());
        y4 y4VarA = aVarA.a();
        c9.a("MyTargetView: View load");
        setFormat();
        o8.a(this.adConfig, aVarA).a(new e(4, this, aVarA)).a(y4VarA, getContext());
    }

    public void loadFromBid(String str) {
        this.adConfig.setBidId(str);
        this.adConfig.setRefreshAd(false);
        load();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.attached = true;
        p8 p8Var = this.engine;
        if (p8Var != null) {
            p8Var.a(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.attached = false;
        p8 p8Var = this.engine;
        if (p8Var != null) {
            p8Var.a(false);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        if (!this.fixedSize) {
            updateAdaptiveSize();
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        p8 p8Var = this.engine;
        if (p8Var != null) {
            p8Var.b(z10);
        }
    }

    public void setAdNetworkConfig(String str, AdNetworkConfig adNetworkConfig) {
        this.adConfig.setAdNetworkConfig(str, adNetworkConfig);
    }

    public void setAdSize(AdSize adSize) {
        if (adSize == null) {
            c9.a("MyTargetView: AdSize cannot be null");
            return;
        }
        if (this.fixedSize && AdSize.isSame(this.adSize, adSize)) {
            return;
        }
        this.fixedSize = true;
        if (this.isLoaded.get()) {
            AdSize adSize2 = this.adSize;
            AdSize adSize3 = AdSize.ADSIZE_300x250;
            if (AdSize.isSame(adSize2, adSize3) || AdSize.isSame(adSize, adSize3)) {
                c9.a("MyTargetView: unable to switch size to/from 300x250");
                return;
            }
        }
        p8 p8Var = this.engine;
        if (p8Var != null) {
            p8Var.a(adSize);
            View childAt = getChildAt(0);
            if (childAt instanceof a1) {
                childAt.requestLayout();
            }
        }
        this.adSize = adSize;
        setFormat();
    }

    public void setListener(MyTargetViewListener myTargetViewListener) {
        this.listener = myTargetViewListener;
    }

    public void setMediationEnabled(boolean z10) {
        this.adConfig.setMediationEnabled(z10);
    }

    public void setRefreshAd(boolean z10) {
        this.adConfig.setRefreshAd(z10);
    }

    public void setRenderCrashListener(MyTargetViewRenderCrashListener myTargetViewRenderCrashListener) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            this.webViewCrashListener = myTargetViewRenderCrashListener;
            return;
        }
        c9.b("Can't set MyTargetViewRenderCrashListener: available only on api >= 26, your api = " + i10);
    }

    public void setSlotId(int i10) {
        if (this.isLoaded.get()) {
            return;
        }
        this.adConfig.setSlotId(i10);
    }
}
