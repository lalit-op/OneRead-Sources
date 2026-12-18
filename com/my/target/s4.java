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
import com.my.target.mediation.MediationNativeAdAdapter;
import com.my.target.mediation.MediationNativeAdConfig;
import com.my.target.mediation.MyTargetNativeAdAdapter;
import com.my.target.nativeads.NativeAd;
import com.my.target.nativeads.banners.NativePromoBanner;
import com.my.target.nativeads.views.IconAdView;
import com.my.target.nativeads.views.MediaAdView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class s4 extends q4<MediationNativeAdAdapter> implements y1, NativeAd.NativeAdChoicesOptionListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final NativeAd f9797k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MenuFactory f9798l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public NativePromoBanner f9799m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public WeakReference<MediaAdView> f9800n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public WeakReference<View> f9801o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public WeakReference<IconAdView> f9802p;

    public class a implements MediationNativeAdAdapter.MediationNativeAdListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p4 f9803a;

        public a(p4 p4Var) {
            this.f9803a = p4Var;
        }

        public final boolean a() {
            return ("myTarget".equals(this.f9803a.b()) || "0".equals(this.f9803a.c().get("lg"))) ? false : true;
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void closeIfAutomaticallyDisabled(MediationNativeAdAdapter mediationNativeAdAdapter) {
            NativeAd.NativeAdChoicesOptionListener adChoicesOptionListener = s4.this.f9797k.getAdChoicesOptionListener();
            if (adChoicesOptionListener == null) {
                return;
            }
            adChoicesOptionListener.closeIfAutomaticallyDisabled(s4.this.f9797k);
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onAdChoicesIconLoad(ImageData imageData, boolean z10, MediationNativeAdAdapter mediationNativeAdAdapter) {
            NativeAd.NativeAdChoicesListener adChoicesListener;
            StringBuilder sb2;
            String str;
            s4 s4Var = s4.this;
            if (s4Var.d == mediationNativeAdAdapter && (adChoicesListener = s4Var.f9797k.getAdChoicesListener()) != null) {
                String strB = this.f9803a.b();
                if (z10) {
                    sb2 = new StringBuilder("MediationNativeAdEngine: AdChoices icon from");
                    sb2.append(strB);
                    str = " ad network loaded successfully";
                } else {
                    sb2 = new StringBuilder("MediationNativeAdEngine: AdChoices icon from");
                    sb2.append(strB);
                    str = " hasn't loaded";
                }
                sb2.append(str);
                c9.a(sb2.toString());
                adChoicesListener.onAdChoicesIconLoad(imageData, z10, s4.this.f9797k);
            }
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onClick(MediationNativeAdAdapter mediationNativeAdAdapter) {
            s4 s4Var = s4.this;
            if (s4Var.d != mediationNativeAdAdapter) {
                return;
            }
            Context contextL = s4Var.l();
            if (contextL != null) {
                y8.a(this.f9803a.h().b("click"), contextL);
            }
            NativeAd.NativeAdListener listener = s4.this.f9797k.getListener();
            if (listener != null) {
                listener.onClick(s4.this.f9797k);
            }
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onCloseAutomatically(MediationNativeAdAdapter mediationNativeAdAdapter) {
            NativeAd.NativeAdChoicesOptionListener adChoicesOptionListener = s4.this.f9797k.getAdChoicesOptionListener();
            if (adChoicesOptionListener == null) {
                return;
            }
            adChoicesOptionListener.onCloseAutomatically(s4.this.f9797k);
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onLoad(NativePromoBanner nativePromoBanner, MediationNativeAdAdapter mediationNativeAdAdapter) {
            if (s4.this.d != mediationNativeAdAdapter) {
                return;
            }
            String strB = this.f9803a.b();
            c9.a("MediationNativeAdEngine: Data from " + strB + " ad network loaded successfully");
            Context contextL = s4.this.l();
            if (a() && contextL != null) {
                v5.b(strB, nativePromoBanner, contextL);
            }
            s4.this.a(this.f9803a, true);
            s4 s4Var = s4.this;
            s4Var.f9799m = nativePromoBanner;
            NativeAd.NativeAdListener listener = s4Var.f9797k.getListener();
            if (listener != null) {
                listener.onLoad(nativePromoBanner, s4.this.f9797k);
            }
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onNoAd(String str, MediationNativeAdAdapter mediationNativeAdAdapter) {
            if (s4.this.d != mediationNativeAdAdapter) {
                return;
            }
            c9.a("MediationNativeAdEngine: No data from " + this.f9803a.b() + " ad network");
            s4.this.a(this.f9803a, false);
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onShow(MediationNativeAdAdapter mediationNativeAdAdapter) {
            s4 s4Var = s4.this;
            if (s4Var.d != mediationNativeAdAdapter) {
                return;
            }
            Context contextL = s4Var.l();
            if (contextL != null) {
                y8.a(this.f9803a.h().b("playbackStarted"), contextL);
            }
            NativeAd.NativeAdListener listener = s4.this.f9797k.getListener();
            if (listener != null) {
                listener.onShow(s4.this.f9797k);
            }
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onVideoComplete(MediationNativeAdAdapter mediationNativeAdAdapter) {
            NativeAd.NativeAdListener listener;
            s4 s4Var = s4.this;
            if (s4Var.d == mediationNativeAdAdapter && (listener = s4Var.f9797k.getListener()) != null) {
                listener.onVideoComplete(s4.this.f9797k);
            }
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onVideoPause(MediationNativeAdAdapter mediationNativeAdAdapter) {
            NativeAd.NativeAdListener listener;
            s4 s4Var = s4.this;
            if (s4Var.d == mediationNativeAdAdapter && (listener = s4Var.f9797k.getListener()) != null) {
                listener.onVideoPause(s4.this.f9797k);
            }
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public void onVideoPlay(MediationNativeAdAdapter mediationNativeAdAdapter) {
            NativeAd.NativeAdListener listener;
            s4 s4Var = s4.this;
            if (s4Var.d == mediationNativeAdAdapter && (listener = s4Var.f9797k.getListener()) != null) {
                listener.onVideoPlay(s4.this.f9797k);
            }
        }

        @Override // com.my.target.mediation.MediationNativeAdAdapter.MediationNativeAdListener
        public boolean shouldCloseAutomatically() {
            NativeAd.NativeAdChoicesOptionListener adChoicesOptionListener = s4.this.f9797k.getAdChoicesOptionListener();
            if (adChoicesOptionListener == null) {
                return true;
            }
            return adChoicesOptionListener.shouldCloseAutomatically();
        }
    }

    public static class b extends q4.a implements MediationNativeAdConfig {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f9805h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f9806i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final MenuFactory f9807j;

        public b(String str, String str2, Map<String, String> map, int i10, int i11, MyTargetPrivacy myTargetPrivacy, int i12, int i13, AdNetworkConfig adNetworkConfig, MenuFactory menuFactory) {
            super(str, str2, map, i10, i11, myTargetPrivacy, adNetworkConfig);
            this.f9805h = i12;
            this.f9806i = i13;
            this.f9807j = menuFactory;
        }

        public static b a(String str, String str2, Map<String, String> map, int i10, int i11, MyTargetPrivacy myTargetPrivacy, int i12, int i13, AdNetworkConfig adNetworkConfig, MenuFactory menuFactory) {
            return new b(str, str2, map, i10, i11, myTargetPrivacy, i12, i13, adNetworkConfig, menuFactory);
        }

        @Override // com.my.target.mediation.MediationNativeAdConfig
        public int getAdChoicesPlacement() {
            return this.f9806i;
        }

        @Override // com.my.target.mediation.MediationNativeAdConfig
        public int getCachePolicy() {
            return this.f9805h;
        }

        @Override // com.my.target.mediation.MediationNativeAdConfig
        public MenuFactory getMenuFactory() {
            return this.f9807j;
        }

        @Override // com.my.target.mediation.MediationNativeAdConfig
        @Deprecated
        public boolean isAutoLoadImages() {
            int i10 = this.f9805h;
            return i10 == 0 || i10 == 1;
        }

        @Override // com.my.target.mediation.MediationNativeAdConfig
        @Deprecated
        public boolean isAutoLoadVideo() {
            int i10 = this.f9805h;
            return i10 == 0 || i10 == 2;
        }
    }

    public s4(NativeAd nativeAd, o4 o4Var, j jVar, y4.a aVar, MenuFactory menuFactory) {
        super(o4Var, jVar, aVar);
        this.f9797k = nativeAd;
        this.f9798l = menuFactory;
    }

    public static final s4 a(NativeAd nativeAd, o4 o4Var, j jVar, y4.a aVar, MenuFactory menuFactory) {
        return new s4(nativeAd, o4Var, jVar, aVar, menuFactory);
    }

    @Override // com.my.target.y1
    public void a(View view, List<View> list, int i10, MediaAdView mediaAdView) {
        ArrayList arrayList;
        String str;
        if (this.d == 0) {
            str = "MediationNativeAdEngine error: can't register view, adapter is not set";
        } else {
            if (this.f9799m != null) {
                unregisterView();
                View mediaView = null;
                if (list != null) {
                    arrayList = new ArrayList();
                    for (View view2 : list) {
                        if (view2 != null) {
                            arrayList.add(view2);
                        }
                    }
                } else {
                    arrayList = null;
                }
                if (!(this.d instanceof MyTargetNativeAdAdapter) && (view instanceof ViewGroup)) {
                    p6 p6VarA = p6.a((ViewGroup) view, mediaAdView);
                    MediaAdView mediaAdViewE = p6VarA.e();
                    if (mediaAdViewE != null) {
                        this.f9800n = new WeakReference<>(mediaAdViewE);
                        try {
                            mediaView = ((MediationNativeAdAdapter) this.d).getMediaView(view.getContext());
                        } catch (Throwable th2) {
                            c9.b("MediationNativeAdEngine error: " + th2);
                        }
                        View view3 = mediaView;
                        if (view3 != null) {
                            this.f9801o = new WeakReference<>(view3);
                        }
                        a(mediaAdViewE, view3, this.f9799m.getImage(), this.f9799m.hasVideo(), arrayList);
                    }
                    IconAdView iconAdViewD = p6VarA.d();
                    ImageData icon = this.f9799m.getIcon();
                    if (iconAdViewD != null && icon != null) {
                        this.f9802p = new WeakReference<>(iconAdViewD);
                        b(icon, (k8) iconAdViewD.getImageView());
                    }
                }
                try {
                    ((MediationNativeAdAdapter) this.d).registerView(view, arrayList, i10);
                    return;
                } catch (Throwable th3) {
                    c9.b("MediationNativeAdEngine error: " + th3);
                    return;
                }
            }
            str = "MediationNativeAdEngine error: can't register view, banner is null or not loaded yet";
        }
        c9.b(str);
    }

    public final void a(ImageData imageData, k8 k8Var) {
        if (imageData != null) {
            d2.a(imageData, k8Var);
        }
        k8Var.setImageData(null);
    }

    @Override // com.my.target.q4
    public void a(MediationNativeAdAdapter mediationNativeAdAdapter, p4 p4Var, Context context) {
        b bVarA = b.a(p4Var.e(), p4Var.d(), p4Var.c(), this.f9692a.getCustomParams().getAge(), this.f9692a.getCustomParams().getGender(), MyTargetPrivacy.currentPrivacy(), this.f9692a.getCachePolicy(), this.f9797k.getAdChoicesPlacement(), TextUtils.isEmpty(this.f9698h) ? null : this.f9692a.getAdNetworkConfig(this.f9698h), this.f9798l);
        if (mediationNativeAdAdapter instanceof MyTargetNativeAdAdapter) {
            o oVarG = p4Var.g();
            if (oVarG instanceof a6) {
                ((MyTargetNativeAdAdapter) mediationNativeAdAdapter).setSection((a6) oVarG);
            }
        }
        try {
            mediationNativeAdAdapter.load(bVarA, new a(p4Var), context);
        } catch (Throwable th2) {
            c9.b("MediationNativeAdEngine error: " + th2);
        }
    }

    @Override // com.my.target.y1
    public void a(NativeAd.NativeAdMediaListener nativeAdMediaListener) {
        c9.a("MediationNativeAdEngine: NativeAdMediaListener is not currently supported for mediation");
    }

    public final void a(MediaAdView mediaAdView, View view, ImageData imageData, boolean z10, List<View> list) {
        int width;
        int height;
        int iIndexOf;
        if (imageData != null || z10) {
            if (imageData == null || imageData.getWidth() <= 0 || imageData.getHeight() <= 0) {
                width = 16;
                height = 10;
            } else {
                width = imageData.getWidth();
                height = imageData.getHeight();
            }
            mediaAdView.setPlaceHolderDimension(width, height);
        } else {
            mediaAdView.setPlaceHolderDimension(0, 0);
        }
        if (view == null) {
            b(imageData, (k8) mediaAdView.getImageView());
            return;
        }
        c9.a("MediationNativeAdEngine: Got MediaView from adapter");
        mediaAdView.addView(view);
        if (list == null || (iIndexOf = list.indexOf(mediaAdView)) < 0) {
            return;
        }
        list.remove(iIndexOf);
        list.add(view);
    }

    @Override // com.my.target.q4
    public boolean a(MediationAdapter mediationAdapter) {
        return mediationAdapter instanceof MediationNativeAdAdapter;
    }

    public final void b(ImageData imageData, k8 k8Var) {
        k8Var.setImageData(imageData);
        if (imageData == null || imageData.getBitmap() != null) {
            return;
        }
        d2.b(imageData, k8Var);
    }

    @Override // com.my.target.nativeads.NativeAd.NativeAdChoicesOptionListener
    public void closeIfAutomaticallyDisabled(NativeAd nativeAd) {
        NativeAd.NativeAdChoicesOptionListener adChoicesOptionListener = this.f9797k.getAdChoicesOptionListener();
        if (adChoicesOptionListener == null) {
            return;
        }
        adChoicesOptionListener.closeIfAutomaticallyDisabled(this.f9797k);
    }

    @Override // com.my.target.y1
    public NativePromoBanner g() {
        return this.f9799m;
    }

    @Override // com.my.target.y1
    public void handleAdChoicesClick(Context context) {
        T t = this.d;
        if (t instanceof AdChoicesClickHandler) {
            ((AdChoicesClickHandler) t).handleAdChoicesClick(context);
        }
    }

    @Override // com.my.target.q4
    public void j() {
        NativeAd.NativeAdListener listener = this.f9797k.getListener();
        if (listener != null) {
            listener.onNoAd("No data for available ad networks", this.f9797k);
        }
    }

    @Override // com.my.target.q4
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public MediationNativeAdAdapter k() {
        return new MyTargetNativeAdAdapter();
    }

    @Override // com.my.target.nativeads.NativeAd.NativeAdChoicesOptionListener
    public void onCloseAutomatically(NativeAd nativeAd) {
        NativeAd.NativeAdChoicesOptionListener adChoicesOptionListener = this.f9797k.getAdChoicesOptionListener();
        if (adChoicesOptionListener == null) {
            return;
        }
        adChoicesOptionListener.onCloseAutomatically(this.f9797k);
    }

    @Override // com.my.target.nativeads.NativeAd.NativeAdChoicesOptionListener
    public boolean shouldCloseAutomatically() {
        NativeAd.NativeAdChoicesOptionListener adChoicesOptionListener = this.f9797k.getAdChoicesOptionListener();
        if (adChoicesOptionListener == null) {
            return true;
        }
        return adChoicesOptionListener.shouldCloseAutomatically();
    }

    @Override // com.my.target.y1
    public void unregisterView() {
        if (this.d == 0) {
            c9.b("MediationNativeAdEngine error: can't unregister view, adapter is not set");
            return;
        }
        WeakReference<View> weakReference = this.f9801o;
        View view = weakReference != null ? weakReference.get() : null;
        if (view != null) {
            this.f9801o.clear();
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
        WeakReference<MediaAdView> weakReference2 = this.f9800n;
        MediaAdView mediaAdView = weakReference2 != null ? weakReference2.get() : null;
        if (mediaAdView != null) {
            this.f9800n.clear();
            NativePromoBanner nativePromoBanner = this.f9799m;
            a(nativePromoBanner != null ? nativePromoBanner.getImage() : null, (k8) mediaAdView.getImageView());
            mediaAdView.setPlaceHolderDimension(0, 0);
        }
        WeakReference<IconAdView> weakReference3 = this.f9802p;
        IconAdView iconAdView = weakReference3 != null ? weakReference3.get() : null;
        if (iconAdView != null) {
            this.f9802p.clear();
            NativePromoBanner nativePromoBanner2 = this.f9799m;
            a(nativePromoBanner2 != null ? nativePromoBanner2.getIcon() : null, (k8) iconAdView.getImageView());
        }
        this.f9801o = null;
        this.f9800n = null;
        try {
            ((MediationNativeAdAdapter) this.d).unregisterView();
        } catch (Throwable th2) {
            c9.b("MediationNativeAdEngine error: " + th2);
        }
    }
}
