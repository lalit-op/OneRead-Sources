package com.airbnb.lottie;

import a.m;
import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import c6.f;
import c6.h;
import c6.i;
import c6.j;
import c6.k;
import c6.n;
import c6.o;
import c6.p;
import c6.s;
import c6.t;
import c6.u;
import c6.v;
import java.io.ByteArrayInputStream;
import java.io.InterruptedIOException;
import java.lang.ref.WeakReference;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import javax.net.ssl.SSLException;
import m6.g;

/* JADX INFO: loaded from: classes.dex */
public class LottieAnimationView extends AppCompatImageView {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f5179u = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f5180c;
    public final c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n<Throwable> f5181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f5183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5184h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f5185i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5186j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5187k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5188l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5189m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5190n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5191o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public RenderMode f5192p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final HashSet f5193q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5194r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public s<c6.e> f5195s;
    public c6.e t;

    public class a implements n<Throwable> {
        @Override // c6.n
        public final void onResult(Throwable th2) {
            Throwable th3 = th2;
            g.a aVar = g.f14383a;
            if (!((th3 instanceof SocketException) || (th3 instanceof ClosedChannelException) || (th3 instanceof InterruptedIOException) || (th3 instanceof ProtocolException) || (th3 instanceof SSLException) || (th3 instanceof UnknownHostException) || (th3 instanceof UnknownServiceException))) {
                throw new IllegalStateException("Unable to parse composition", th3);
            }
            m6.c.f14372a.getClass();
            HashSet hashSet = m6.b.f14371a;
            if (hashSet.contains("Unable to load composition.")) {
                return;
            }
            Log.w("LOTTIE", "Unable to load composition.", th3);
            hashSet.add("Unable to load composition.");
        }
    }

    public class b implements n<c6.e> {
        public b() {
        }

        @Override // c6.n
        public final void onResult(c6.e eVar) {
            LottieAnimationView.this.setComposition(eVar);
        }
    }

    public class c implements n<Throwable> {
        public c() {
        }

        @Override // c6.n
        public final void onResult(Throwable th2) {
            Throwable th3 = th2;
            LottieAnimationView lottieAnimationView = LottieAnimationView.this;
            int i10 = lottieAnimationView.f5182f;
            if (i10 != 0) {
                lottieAnimationView.setImageResource(i10);
            }
            n nVar = lottieAnimationView.f5181e;
            if (nVar == null) {
                nVar = LottieAnimationView.f5179u;
            }
            nVar.onResult(th3);
        }
    }

    public static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5198a;

        static {
            int[] iArr = new int[RenderMode.values().length];
            f5198a = iArr;
            try {
                iArr[RenderMode.HARDWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5198a[RenderMode.SOFTWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5198a[RenderMode.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class e extends View.BaseSavedState {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f5199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f5201c;
        public boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f5202e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f5203f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f5204g;

        public class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            public final e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final e[] newArray(int i10) {
                return new e[i10];
            }
        }

        public e(Parcel parcel) {
            super(parcel);
            this.f5199a = parcel.readString();
            this.f5201c = parcel.readFloat();
            this.d = parcel.readInt() == 1;
            this.f5202e = parcel.readString();
            this.f5203f = parcel.readInt();
            this.f5204g = parcel.readInt();
        }

        public e(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f5199a);
            parcel.writeFloat(this.f5201c);
            parcel.writeInt(this.d ? 1 : 0);
            parcel.writeString(this.f5202e);
            parcel.writeInt(this.f5203f);
            parcel.writeInt(this.f5204g);
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.f5180c = new b();
        this.d = new c();
        this.f5182f = 0;
        this.f5183g = new k();
        this.f5187k = false;
        this.f5188l = false;
        this.f5189m = false;
        this.f5190n = false;
        this.f5191o = true;
        this.f5192p = RenderMode.AUTOMATIC;
        this.f5193q = new HashSet();
        this.f5194r = 0;
        e(null, R.attr.lottieAnimationViewStyle);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5180c = new b();
        this.d = new c();
        this.f5182f = 0;
        this.f5183g = new k();
        this.f5187k = false;
        this.f5188l = false;
        this.f5189m = false;
        this.f5190n = false;
        this.f5191o = true;
        this.f5192p = RenderMode.AUTOMATIC;
        this.f5193q = new HashSet();
        this.f5194r = 0;
        e(attributeSet, R.attr.lottieAnimationViewStyle);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f5180c = new b();
        this.d = new c();
        this.f5182f = 0;
        this.f5183g = new k();
        this.f5187k = false;
        this.f5188l = false;
        this.f5189m = false;
        this.f5190n = false;
        this.f5191o = true;
        this.f5192p = RenderMode.AUTOMATIC;
        this.f5193q = new HashSet();
        this.f5194r = 0;
        e(attributeSet, i10);
    }

    private void setCompositionTask(s<c6.e> sVar) {
        this.t = null;
        this.f5183g.c();
        b();
        b bVar = this.f5180c;
        synchronized (sVar) {
            if (sVar.d != null && sVar.d.f5001a != null) {
                bVar.onResult(sVar.d.f5001a);
            }
            sVar.f5005a.add(bVar);
        }
        sVar.b(this.d);
        this.f5195s = sVar;
    }

    public final void b() {
        s<c6.e> sVar = this.f5195s;
        if (sVar != null) {
            b bVar = this.f5180c;
            synchronized (sVar) {
                sVar.f5005a.remove(bVar);
            }
            this.f5195s.c(this.d);
        }
    }

    @Override // android.view.View
    public final void buildDrawingCache(boolean z10) {
        this.f5194r++;
        super.buildDrawingCache(z10);
        if (this.f5194r == 1 && getWidth() > 0 && getHeight() > 0 && getLayerType() == 1 && getDrawingCache(z10) == null) {
            setRenderMode(RenderMode.HARDWARE);
        }
        this.f5194r--;
        fd.b.v();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void d() {
        int i10;
        int i11 = d.f5198a[this.f5192p.ordinal()];
        int i12 = 2;
        if (i11 != 1) {
            if (i11 == 2 || i11 != 3) {
                i12 = 1;
            } else {
                c6.e eVar = this.t;
                boolean z10 = false;
                if ((eVar == null || !eVar.f4914n || Build.VERSION.SDK_INT >= 28) && ((eVar == null || eVar.f4915o <= 4) && (i10 = Build.VERSION.SDK_INT) != 24 && i10 != 25)) {
                    z10 = true;
                }
                if (!z10) {
                    i12 = 1;
                }
            }
        }
        if (i12 != getLayerType()) {
            setLayerType(i12, null);
        }
    }

    public final void e(AttributeSet attributeSet, int i10) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, m.f26i, i10, 0);
        this.f5191o = typedArrayObtainStyledAttributes.getBoolean(1, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(9);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(5);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(15);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(9, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(5);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(15)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(4, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(0, false)) {
            this.f5189m = true;
            this.f5190n = true;
        }
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(7, false);
        k kVar = this.f5183g;
        if (z10) {
            kVar.f4933c.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(12)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(12, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(11)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(11, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(14)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(14, 1.0f));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(6));
        setProgress(typedArrayObtainStyledAttributes.getFloat(8, 0.0f));
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(3, false);
        if (kVar.f4941l != z11) {
            kVar.f4941l = z11;
            if (kVar.f4932b != null) {
                kVar.b();
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            kVar.a(new h6.d("**"), p.C, new n6.c(new u(typedArrayObtainStyledAttributes.getColor(2, 0))));
        }
        if (typedArrayObtainStyledAttributes.hasValue(13)) {
            kVar.d = typedArrayObtainStyledAttributes.getFloat(13, 1.0f);
            kVar.p();
        }
        if (typedArrayObtainStyledAttributes.hasValue(10)) {
            RenderMode renderMode = RenderMode.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(10, renderMode.ordinal());
            if (iOrdinal >= RenderMode.values().length) {
                iOrdinal = renderMode.ordinal();
            }
            setRenderMode(RenderMode.values()[iOrdinal]);
        }
        if (getScaleType() != null) {
            kVar.f4937h = getScaleType();
        }
        typedArrayObtainStyledAttributes.recycle();
        Context context = getContext();
        g.a aVar = g.f14383a;
        kVar.f4934e = Boolean.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f).booleanValue();
        d();
        this.f5184h = true;
    }

    public final void f() {
        if (!isShown()) {
            this.f5187k = true;
        } else {
            this.f5183g.e();
            d();
        }
    }

    public c6.e getComposition() {
        return this.t;
    }

    public long getDuration() {
        c6.e eVar = this.t;
        if (eVar != null) {
            return (long) eVar.b();
        }
        return 0L;
    }

    public int getFrame() {
        return (int) this.f5183g.f4933c.f14375f;
    }

    public String getImageAssetsFolder() {
        return this.f5183g.f4939j;
    }

    public float getMaxFrame() {
        return this.f5183g.f4933c.c();
    }

    public float getMinFrame() {
        return this.f5183g.f4933c.d();
    }

    public t getPerformanceTracker() {
        c6.e eVar = this.f5183g.f4932b;
        if (eVar != null) {
            return eVar.f4902a;
        }
        return null;
    }

    public float getProgress() {
        m6.d dVar = this.f5183g.f4933c;
        c6.e eVar = dVar.f14379j;
        if (eVar == null) {
            return 0.0f;
        }
        float f10 = dVar.f14375f;
        float f11 = eVar.f4911k;
        return (f10 - f11) / (eVar.f4912l - f11);
    }

    public int getRepeatCount() {
        return this.f5183g.f4933c.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.f5183g.f4933c.getRepeatMode();
    }

    public float getScale() {
        return this.f5183g.d;
    }

    public float getSpeed() {
        return this.f5183g.f4933c.f14373c;
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        k kVar = this.f5183g;
        if (drawable2 == kVar) {
            super.invalidateDrawable(kVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode() && (this.f5190n || this.f5189m)) {
            f();
            this.f5190n = false;
            this.f5189m = false;
        }
        if (Build.VERSION.SDK_INT < 23) {
            onVisibilityChanged(this, getVisibility());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        k kVar = this.f5183g;
        m6.d dVar = kVar.f4933c;
        if (dVar == null ? false : dVar.f14380k) {
            this.f5189m = false;
            this.f5188l = false;
            this.f5187k = false;
            kVar.f4936g.clear();
            kVar.f4933c.cancel();
            d();
            this.f5189m = true;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof e)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        e eVar = (e) parcelable;
        super.onRestoreInstanceState(eVar.getSuperState());
        String str = eVar.f5199a;
        this.f5185i = str;
        if (!TextUtils.isEmpty(str)) {
            setAnimation(this.f5185i);
        }
        int i10 = eVar.f5200b;
        this.f5186j = i10;
        if (i10 != 0) {
            setAnimation(i10);
        }
        setProgress(eVar.f5201c);
        if (eVar.d) {
            f();
        }
        this.f5183g.f4939j = eVar.f5202e;
        setRepeatMode(eVar.f5203f);
        setRepeatCount(eVar.f5204g);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003c  */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        float f10;
        e eVar = new e(super.onSaveInstanceState());
        eVar.f5199a = this.f5185i;
        eVar.f5200b = this.f5186j;
        k kVar = this.f5183g;
        m6.d dVar = kVar.f4933c;
        c6.e eVar2 = dVar.f14379j;
        if (eVar2 == null) {
            f10 = 0.0f;
        } else {
            float f11 = dVar.f14375f;
            float f12 = eVar2.f4911k;
            f10 = (f11 - f12) / (eVar2.f4912l - f12);
        }
        eVar.f5201c = f10;
        boolean z10 = false;
        if (dVar == null ? false : dVar.f14380k) {
            z10 = true;
        } else {
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            if (!n4.n.f.b(this) && this.f5189m) {
                z10 = true;
            }
        }
        eVar.d = z10;
        eVar.f5202e = kVar.f4939j;
        m6.d dVar2 = kVar.f4933c;
        eVar.f5203f = dVar2.getRepeatMode();
        eVar.f5204g = dVar2.getRepeatCount();
        return eVar;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i10) {
        if (this.f5184h) {
            boolean zIsShown = isShown();
            k kVar = this.f5183g;
            if (zIsShown) {
                if (this.f5188l) {
                    if (isShown()) {
                        kVar.f();
                        d();
                    } else {
                        this.f5187k = false;
                        this.f5188l = true;
                    }
                } else if (this.f5187k) {
                    f();
                }
                this.f5188l = false;
                this.f5187k = false;
                return;
            }
            m6.d dVar = kVar.f4933c;
            if (dVar == null ? false : dVar.f14380k) {
                this.f5190n = false;
                this.f5189m = false;
                this.f5188l = false;
                this.f5187k = false;
                kVar.f4936g.clear();
                kVar.f4933c.f(true);
                d();
                this.f5188l = true;
            }
        }
    }

    public void setAnimation(int i10) {
        s<c6.e> sVarA;
        s<c6.e> sVar;
        this.f5186j = i10;
        this.f5185i = null;
        if (isInEditMode()) {
            sVar = new s<>(new c6.c(this, i10), true);
        } else {
            if (this.f5191o) {
                Context context = getContext();
                String strH = f.h(context, i10);
                sVarA = f.a(strH, new i(new WeakReference(context), context.getApplicationContext(), i10, strH));
            } else {
                Context context2 = getContext();
                HashMap map = f.f4916a;
                sVarA = f.a(null, new i(new WeakReference(context2), context2.getApplicationContext(), i10, null));
            }
            sVar = sVarA;
        }
        setCompositionTask(sVar);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        setCompositionTask(f.a(null, new j(new ByteArrayInputStream(str.getBytes()))));
    }

    public void setAnimationFromUrl(String str) {
        s<c6.e> sVarA;
        if (this.f5191o) {
            Context context = getContext();
            HashMap map = f.f4916a;
            String strD = a.a.d("url_", str);
            sVarA = f.a(strD, new c6.g(context, str, strD));
        } else {
            sVarA = f.a(null, new c6.g(getContext(), str, null));
        }
        setCompositionTask(sVarA);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z10) {
        this.f5183g.f4945p = z10;
    }

    public void setCacheComposition(boolean z10) {
        this.f5191o = z10;
    }

    public void setComposition(c6.e eVar) {
        float fMax;
        float fMin;
        k kVar = this.f5183g;
        kVar.setCallback(this);
        this.t = eVar;
        boolean z10 = false;
        if (kVar.f4932b != eVar) {
            kVar.f4947r = false;
            kVar.c();
            kVar.f4932b = eVar;
            kVar.b();
            m6.d dVar = kVar.f4933c;
            z10 = dVar.f14379j == null;
            dVar.f14379j = eVar;
            if (z10) {
                fMax = (int) Math.max(dVar.f14377h, eVar.f4911k);
                fMin = Math.min(dVar.f14378i, eVar.f4912l);
            } else {
                fMax = (int) eVar.f4911k;
                fMin = eVar.f4912l;
            }
            dVar.h(fMax, (int) fMin);
            float f10 = dVar.f14375f;
            dVar.f14375f = 0.0f;
            dVar.g((int) f10);
            dVar.b();
            kVar.o(dVar.getAnimatedFraction());
            kVar.d = kVar.d;
            kVar.p();
            kVar.p();
            ArrayList<k.n> arrayList = kVar.f4936g;
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                ((k.n) it.next()).run();
                it.remove();
            }
            arrayList.clear();
            eVar.f4902a.f5009a = kVar.f4944o;
            Drawable.Callback callback = kVar.getCallback();
            if (callback instanceof ImageView) {
                ImageView imageView = (ImageView) callback;
                imageView.setImageDrawable(null);
                imageView.setImageDrawable(kVar);
            }
            z10 = true;
        }
        d();
        if (getDrawable() != kVar || z10) {
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it2 = this.f5193q.iterator();
            while (it2.hasNext()) {
                ((o) it2.next()).a();
            }
        }
    }

    public void setFailureListener(n<Throwable> nVar) {
        this.f5181e = nVar;
    }

    public void setFallbackResource(int i10) {
        this.f5182f = i10;
    }

    public void setFontAssetDelegate(c6.a aVar) {
        g6.a aVar2 = this.f5183g.f4940k;
    }

    public void setFrame(int i10) {
        this.f5183g.g(i10);
    }

    public void setImageAssetDelegate(c6.b bVar) {
        g6.b bVar2 = this.f5183g.f4938i;
    }

    public void setImageAssetsFolder(String str) {
        this.f5183g.f4939j = str;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        b();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        b();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        b();
        super.setImageResource(i10);
    }

    public void setMaxFrame(int i10) {
        this.f5183g.h(i10);
    }

    public void setMaxFrame(String str) {
        this.f5183g.i(str);
    }

    public void setMaxProgress(float f10) {
        this.f5183g.j(f10);
    }

    public void setMinAndMaxFrame(String str) {
        this.f5183g.k(str);
    }

    public void setMinFrame(int i10) {
        this.f5183g.l(i10);
    }

    public void setMinFrame(String str) {
        this.f5183g.m(str);
    }

    public void setMinProgress(float f10) {
        this.f5183g.n(f10);
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        k kVar = this.f5183g;
        kVar.f4944o = z10;
        c6.e eVar = kVar.f4932b;
        if (eVar != null) {
            eVar.f4902a.f5009a = z10;
        }
    }

    public void setProgress(float f10) {
        this.f5183g.o(f10);
    }

    public void setRenderMode(RenderMode renderMode) {
        this.f5192p = renderMode;
        d();
    }

    public void setRepeatCount(int i10) {
        this.f5183g.f4933c.setRepeatCount(i10);
    }

    public void setRepeatMode(int i10) {
        this.f5183g.f4933c.setRepeatMode(i10);
    }

    public void setSafeMode(boolean z10) {
        this.f5183g.f4935f = z10;
    }

    public void setScale(float f10) {
        k kVar = this.f5183g;
        kVar.d = f10;
        kVar.p();
        if (getDrawable() == kVar) {
            setImageDrawable(null);
            setImageDrawable(kVar);
        }
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        super.setScaleType(scaleType);
        k kVar = this.f5183g;
        if (kVar != null) {
            kVar.f4937h = scaleType;
        }
    }

    public void setSpeed(float f10) {
        this.f5183g.f4933c.f14373c = f10;
    }

    public void setTextDelegate(v vVar) {
        this.f5183g.getClass();
    }

    public void setAnimation(String str) {
        s<c6.e> sVarA;
        s<c6.e> sVar;
        this.f5185i = str;
        this.f5186j = 0;
        if (isInEditMode()) {
            sVar = new s<>(new c6.d(this, str), true);
        } else {
            if (this.f5191o) {
                Context context = getContext();
                HashMap map = f.f4916a;
                String strD = a.a.d("asset_", str);
                sVarA = f.a(strD, new h(context.getApplicationContext(), str, strD));
            } else {
                Context context2 = getContext();
                HashMap map2 = f.f4916a;
                sVarA = f.a(null, new h(context2.getApplicationContext(), str, null));
            }
            sVar = sVarA;
        }
        setCompositionTask(sVar);
    }
}
