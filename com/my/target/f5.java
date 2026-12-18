package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebSettings;

/* JADX INFO: loaded from: classes2.dex */
public class f5 extends d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f9091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9092c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9093e;

    public interface a {
        void a(boolean z10);

        void c();
    }

    public static class b extends GestureDetector {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f9094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f9095b;

        public interface a {
            void a();
        }

        public b(Context context, View view) {
            this(context, view, new GestureDetector.SimpleOnGestureListener());
        }

        public b(Context context, View view, GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
            super(context, simpleOnGestureListener);
            this.f9094a = view;
            setIsLongpressEnabled(false);
        }

        public void a(MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1) {
                    if (this.f9095b == null) {
                        c9.a("MraidWebView$ViewGestureDetector: View's onUserClick() is not registered");
                        return;
                    } else {
                        c9.a("MraidWebView$ViewGestureDetector: Gestures - user clicked");
                        this.f9095b.a();
                        return;
                    }
                }
                if (action != 2 || !a(motionEvent, this.f9094a)) {
                    return;
                }
            }
            onTouchEvent(motionEvent);
        }

        public void a(a aVar) {
            this.f9095b = aVar;
        }

        public final boolean a(MotionEvent motionEvent, View view) {
            if (motionEvent == null || view == null) {
                return false;
            }
            float x = motionEvent.getX();
            float y7 = motionEvent.getY();
            return x >= 0.0f && x <= ((float) view.getWidth()) && y7 >= 0.0f && y7 <= ((float) view.getHeight());
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public f5(Context context) {
        super(context);
        int i10 = 1;
        this.f9092c = getVisibility() == 0;
        WebSettings settings = getSettings();
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setAppCacheEnabled(true);
            settings.setAppCachePath(getContext().getCacheDir().getAbsolutePath());
            settings.setAllowFileAccess(false);
            settings.setAllowContentAccess(false);
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
        }
        b bVar = new b(getContext(), this);
        bVar.a(new alldocumentreader.office.viewer.filereader.pages.d(this, 10));
        setOnTouchListener(new h.k(bVar, i10));
    }

    public static /* synthetic */ boolean a(b bVar, View view, MotionEvent motionEvent) {
        bVar.a(motionEvent);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        this.d = true;
    }

    public final void a(int i10, int i11) {
        int i12 = ((float) i10) / ((float) i11) > 1.0f ? 2 : 1;
        if (i12 != this.f9093e) {
            this.f9093e = i12;
            a aVar = this.f9091b;
            if (aVar != null) {
                aVar.c();
            }
        }
    }

    public void a(boolean z10) {
        c9.a("MraidWebView: Pause, finishing " + z10);
        if (z10) {
            f();
            a("");
        }
        d();
    }

    public boolean g() {
        return this.d;
    }

    public boolean h() {
        return this.f9092c;
    }

    @Override // com.my.target.d0, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        a(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11));
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        boolean z10 = i10 == 0;
        if (z10 != this.f9092c) {
            this.f9092c = z10;
            a aVar = this.f9091b;
            if (aVar != null) {
                aVar.a(z10);
            }
        }
    }

    public void setClicked(boolean z10) {
        this.d = z10;
    }

    public void setVisibilityChangedListener(a aVar) {
        this.f9091b = aVar;
    }
}
