package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.my.target.common.MyTargetPrivacy;
import com.my.target.common.menu.MenuFactory;
import com.my.target.common.models.ImageData;
import com.my.target.mediation.AdChoicesClickHandler;
import com.my.target.mediation.AdNetworkConfig;
import com.my.target.mediation.MediationAdapter;
import com.my.target.mediation.MediationNativeBannerAdAdapter;
import com.my.target.mediation.MediationNativeBannerAdConfig;
import com.my.target.mediation.MyTargetNativeBannerAdAdapter;
import com.my.target.nativeads.NativeBannerAd;
import com.my.target.nativeads.banners.NativeBanner;
import com.my.target.nativeads.views.IconAdView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class t4 extends q4<MediationNativeBannerAdAdapter> implements z1, NativeBannerAd.NativeBannerAdChoicesOptionListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final NativeBannerAd f9881k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MenuFactory f9882l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public NativeBanner f9883m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public WeakReference<IconAdView> f9884n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public WeakReference<View> f9885o;

    public class a implements MediationNativeBannerAdAdapter.MediationNativeBannerAdListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p4 f9886a;

        public a(p4 p4Var) {
            this.f9886a = p4Var;
        }

        public final boolean a() {
            return ("myTarget".equals(this.f9886a.b()) || "0".equals(this.f9886a.c().get("lg"))) ? false : true;
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdAdapter.MediationNativeBannerAdListener
        public void closeIfAutomaticallyDisabled(MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter) {
            NativeBannerAd.NativeBannerAdChoicesOptionListener adChoicesOptionListener = t4.this.f9881k.getAdChoicesOptionListener();
            if (adChoicesOptionListener == null) {
                return;
            }
            adChoicesOptionListener.closeIfAutomaticallyDisabled(t4.this.f9881k);
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdAdapter.MediationNativeBannerAdListener
        public void onAdChoicesIconLoad(ImageData imageData, boolean z10, MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter) {
            StringBuilder sb2;
            String str;
            NativeBannerAd.NativeBannerAdChoicesListener adChoicesListener = t4.this.f9881k.getAdChoicesListener();
            if (adChoicesListener == null) {
                return;
            }
            String strB = this.f9886a.b();
            if (z10) {
                sb2 = new StringBuilder("MediationNativeBannerAdEngine: AdChoices icon from");
                sb2.append(strB);
                str = " ad network loaded successfully";
            } else {
                sb2 = new StringBuilder("MediationNativeBannerAdEngine: AdChoices icon from");
                sb2.append(strB);
                str = " hasn't loaded";
            }
            sb2.append(str);
            c9.a(sb2.toString());
            adChoicesListener.onAdChoicesIconLoad(imageData, z10, t4.this.f9881k);
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdAdapter.MediationNativeBannerAdListener
        public void onClick(MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter) {
            t4 t4Var = t4.this;
            if (t4Var.d != mediationNativeBannerAdAdapter) {
                return;
            }
            Context contextL = t4Var.l();
            if (contextL != null) {
                y8.a(this.f9886a.h().b("click"), contextL);
            }
            NativeBannerAd.NativeBannerAdListener listener = t4.this.f9881k.getListener();
            if (listener != null) {
                listener.onClick(t4.this.f9881k);
            }
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdAdapter.MediationNativeBannerAdListener
        public void onCloseAutomatically(MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter) {
            NativeBannerAd.NativeBannerAdChoicesOptionListener adChoicesOptionListener = t4.this.f9881k.getAdChoicesOptionListener();
            if (adChoicesOptionListener == null) {
                return;
            }
            adChoicesOptionListener.onCloseAutomatically(t4.this.f9881k);
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdAdapter.MediationNativeBannerAdListener
        public void onLoad(NativeBanner nativeBanner, MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter) {
            if (t4.this.d != mediationNativeBannerAdAdapter) {
                return;
            }
            String strB = this.f9886a.b();
            c9.a("MediationNativeBannerAdEngine: Data from " + strB + " ad network loaded successfully");
            Context contextL = t4.this.l();
            if (a() && contextL != null) {
                v5.b(strB, nativeBanner, contextL);
            }
            t4.this.a(this.f9886a, true);
            t4 t4Var = t4.this;
            t4Var.f9883m = nativeBanner;
            NativeBannerAd.NativeBannerAdListener listener = t4Var.f9881k.getListener();
            if (listener != null) {
                listener.onLoad(nativeBanner, t4.this.f9881k);
            }
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdAdapter.MediationNativeBannerAdListener
        public void onNoAd(String str, MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter) {
            if (t4.this.d != mediationNativeBannerAdAdapter) {
                return;
            }
            c9.a("MediationNativeBannerAdEngine: No data from " + this.f9886a.b() + " ad network");
            t4.this.a(this.f9886a, false);
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdAdapter.MediationNativeBannerAdListener
        public void onShow(MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter) {
            t4 t4Var = t4.this;
            if (t4Var.d != mediationNativeBannerAdAdapter) {
                return;
            }
            Context contextL = t4Var.l();
            if (contextL != null) {
                y8.a(this.f9886a.h().b("playbackStarted"), contextL);
            }
            NativeBannerAd.NativeBannerAdListener listener = t4.this.f9881k.getListener();
            if (listener != null) {
                listener.onShow(t4.this.f9881k);
            }
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdAdapter.MediationNativeBannerAdListener
        public boolean shouldCloseAutomatically() {
            NativeBannerAd.NativeBannerAdChoicesOptionListener adChoicesOptionListener = t4.this.f9881k.getAdChoicesOptionListener();
            if (adChoicesOptionListener == null) {
                return true;
            }
            return adChoicesOptionListener.shouldCloseAutomatically();
        }
    }

    public static class b extends q4.a implements MediationNativeBannerAdConfig {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f9888h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f9889i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final MenuFactory f9890j;

        public b(String str, String str2, Map<String, String> map, int i10, int i11, MyTargetPrivacy myTargetPrivacy, int i12, int i13, AdNetworkConfig adNetworkConfig, MenuFactory menuFactory) {
            super(str, str2, map, i10, i11, myTargetPrivacy, adNetworkConfig);
            this.f9888h = i12;
            this.f9889i = i13;
            this.f9890j = menuFactory;
        }

        public static b a(String str, String str2, Map<String, String> map, int i10, int i11, MyTargetPrivacy myTargetPrivacy, int i12, int i13, AdNetworkConfig adNetworkConfig, MenuFactory menuFactory) {
            return new b(str, str2, map, i10, i11, myTargetPrivacy, i12, i13, adNetworkConfig, menuFactory);
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdConfig
        public int getAdChoicesPlacement() {
            return this.f9889i;
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdConfig
        public int getCachePolicy() {
            return this.f9888h;
        }

        @Override // com.my.target.mediation.MediationNativeBannerAdConfig
        public MenuFactory getMenuFactory() {
            return this.f9890j;
        }
    }

    public t4(NativeBannerAd nativeBannerAd, o4 o4Var, j jVar, y4.a aVar, MenuFactory menuFactory) {
        super(o4Var, jVar, aVar);
        this.f9881k = nativeBannerAd;
        this.f9882l = menuFactory;
    }

    public static t4 a(NativeBannerAd nativeBannerAd, o4 o4Var, j jVar, y4.a aVar, MenuFactory menuFactory) {
        return new t4(nativeBannerAd, o4Var, jVar, aVar, menuFactory);
    }

    public final void a(ImageData imageData, k8 k8Var) {
        if (imageData != null) {
            d2.a(imageData, k8Var);
        }
        k8Var.setImageData(null);
    }

    @Override // com.my.target.q4
    public void a(MediationNativeBannerAdAdapter mediationNativeBannerAdAdapter, p4 p4Var, Context context) {
        b bVarA = b.a(p4Var.e(), p4Var.d(), p4Var.c(), this.f9692a.getCustomParams().getAge(), this.f9692a.getCustomParams().getGender(), MyTargetPrivacy.currentPrivacy(), this.f9692a.getCachePolicy(), this.f9881k.getAdChoicesPlacement(), TextUtils.isEmpty(this.f9698h) ? null : this.f9692a.getAdNetworkConfig(this.f9698h), this.f9882l);
        if (mediationNativeBannerAdAdapter instanceof MyTargetNativeBannerAdAdapter) {
            o oVarG = p4Var.g();
            if (oVarG instanceof a6) {
                ((MyTargetNativeBannerAdAdapter) mediationNativeBannerAdAdapter).setSection((a6) oVarG);
            }
        }
        try {
            mediationNativeBannerAdAdapter.load(bVarA, new a(p4Var), context);
        } catch (Throwable th2) {
            c9.b("MediationNativeBannerAdEngine error: " + th2);
        }
    }

    @Override // com.my.target.z1
    public void a(NativeBannerAd.NativeBannerAdMediaListener nativeBannerAdMediaListener) {
        c9.a("MediationNativeBannerAdEngine: NativeBannerAdMediaListener is not currently supported for mediation");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public final void a(IconAdView iconAdView, View view, ImageData imageData, List<View> list) {
        int i10;
        int iIndexOf;
        if (imageData != null) {
            if (imageData.getWidth() <= 0 || imageData.getHeight() <= 0) {
                i10 = 1;
            } else {
                iconAdView.setPlaceHolderDimension(imageData.getWidth(), imageData.getHeight());
            }
            if (view != null) {
                b(imageData, (k8) iconAdView.getImageView());
                return;
            }
            c9.a("MediationNativeBannerAdEngine: Got IconView from adapter");
            iconAdView.addView(view);
            iIndexOf = list.indexOf(iconAdView);
            if (iIndexOf >= 0) {
                list.remove(iIndexOf);
                list.add(view);
            }
        }
        i10 = 0;
        iconAdView.setPlaceHolderDimension(i10, i10);
        if (view != null) {
            b(imageData, (k8) iconAdView.getImageView());
            return;
        }
        c9.a("MediationNativeBannerAdEngine: Got IconView from adapter");
        iconAdView.addView(view);
        iIndexOf = list.indexOf(iconAdView);
        if (iIndexOf >= 0) {
            list.remove(iIndexOf);
            list.add(view);
        }
    }

    @Override // com.my.target.q4
    public boolean a(MediationAdapter mediationAdapter) {
        return mediationAdapter instanceof MediationNativeBannerAdAdapter;
    }

    public final void b(ImageData imageData, k8 k8Var) {
        k8Var.setImageData(imageData);
        if (imageData == null || imageData.getBitmap() != null) {
            return;
        }
        d2.b(imageData, k8Var);
    }

    @Override // com.my.target.nativeads.NativeBannerAd.NativeBannerAdChoicesOptionListener
    public void closeIfAutomaticallyDisabled(NativeBannerAd nativeBannerAd) {
        NativeBannerAd.NativeBannerAdChoicesOptionListener adChoicesOptionListener = this.f9881k.getAdChoicesOptionListener();
        if (adChoicesOptionListener == null) {
            return;
        }
        adChoicesOptionListener.closeIfAutomaticallyDisabled(this.f9881k);
    }

    @Override // com.my.target.z1
    public NativeBanner h() {
        return this.f9883m;
    }

    @Override // com.my.target.z1
    public void handleAdChoicesClick(Context context) {
        T t = this.d;
        if (t instanceof AdChoicesClickHandler) {
            ((AdChoicesClickHandler) t).handleAdChoicesClick(context);
        }
    }

    @Override // com.my.target.q4
    public void j() {
        NativeBannerAd.NativeBannerAdListener listener = this.f9881k.getListener();
        if (listener != null) {
            listener.onNoAd("No data for available ad networks", this.f9881k);
        }
    }

    @Override // com.my.target.q4
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public MediationNativeBannerAdAdapter k() {
        return new MyTargetNativeBannerAdAdapter();
    }

    @Override // com.my.target.nativeads.NativeBannerAd.NativeBannerAdChoicesOptionListener
    public void onCloseAutomatically(NativeBannerAd nativeBannerAd) {
        NativeBannerAd.NativeBannerAdChoicesOptionListener adChoicesOptionListener = this.f9881k.getAdChoicesOptionListener();
        if (adChoicesOptionListener == null) {
            return;
        }
        adChoicesOptionListener.onCloseAutomatically(this.f9881k);
    }

    @Override // com.my.target.z1
    public void registerView(View view, List<View> list, int i10) {
        String str;
        View iconView;
        if (this.d == 0) {
            str = "MediationNativeBannerAdEngine error: Can't register view, adapter is not set";
        } else {
            if (this.f9883m != null) {
                unregisterView();
                List<View> arrayList = list != null ? new ArrayList<>(list) : Collections.EMPTY_LIST;
                if (!(this.d instanceof MyTargetNativeBannerAdAdapter) && (view instanceof ViewGroup)) {
                    IconAdView iconAdViewD = p6.c((ViewGroup) view).d();
                    if (iconAdViewD != null) {
                        this.f9884n = new WeakReference<>(iconAdViewD);
                        try {
                            iconView = ((MediationNativeBannerAdAdapter) this.d).getIconView(view.getContext());
                        } catch (Throwable th2) {
                            c9.b("MediationNativeBannerAdEngine: Error - " + th2);
                            iconView = null;
                        }
                        if (iconView != null) {
                            this.f9885o = new WeakReference<>(iconView);
                        }
                        a(iconAdViewD, iconView, this.f9883m.getIcon(), arrayList);
                    } else {
                        str = "MediationNativeBannerAdEngine: IconView component not found in ad view  " + view + ". It's required";
                    }
                }
                try {
                    ((MediationNativeBannerAdAdapter) this.d).registerView(view, arrayList, i10);
                    return;
                } catch (Throwable th3) {
                    c9.b("MediationNativeBannerAdEngine: Error - " + th3);
                    return;
                }
            }
            str = "MediationNativeBannerAdEngine error: Can't register view, banner is null or not loaded yet";
        }
        c9.b(str);
    }

    @Override // com.my.target.nativeads.NativeBannerAd.NativeBannerAdChoicesOptionListener
    public boolean shouldCloseAutomatically() {
        NativeBannerAd.NativeBannerAdChoicesOptionListener adChoicesOptionListener = this.f9881k.getAdChoicesOptionListener();
        if (adChoicesOptionListener == null) {
            return true;
        }
        return adChoicesOptionListener.shouldCloseAutomatically();
    }

    @Override // com.my.target.z1
    public void unregisterView() {
        if (this.d == 0) {
            c9.b("MediationNativeBannerAdEngine error: can't unregister view, adapter is not set");
            return;
        }
        WeakReference<View> weakReference = this.f9885o;
        View view = weakReference != null ? weakReference.get() : null;
        if (view != null) {
            this.f9885o.clear();
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
        WeakReference<IconAdView> weakReference2 = this.f9884n;
        IconAdView iconAdView = weakReference2 != null ? weakReference2.get() : null;
        if (iconAdView != null) {
            this.f9884n.clear();
            NativeBanner nativeBanner = this.f9883m;
            a(nativeBanner != null ? nativeBanner.getIcon() : null, (k8) iconAdView.getImageView());
        }
        this.f9885o = null;
        this.f9884n = null;
        try {
            ((MediationNativeBannerAdAdapter) this.d).unregisterView();
        } catch (Throwable th2) {
            c9.b("MediationNativeBannerAdEngine error: " + th2);
        }
    }
}
