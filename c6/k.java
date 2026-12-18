package c6;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Choreographer;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class k extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f4931a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c6.e f4932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m6.d f4933c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<n> f4936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView.ScaleType f4937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g6.b f4938i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f4939j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g6.a f4940k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4941l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.airbnb.lottie.model.layer.b f4942m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4943n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4944o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4945p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f4946q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4947r;

    public class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f4948a;

        public a(String str) {
            this.f4948a = str;
        }

        @Override // c6.k.n
        public final void run() {
            k.this.k(this.f4948a);
        }
    }

    public class b implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f4950a;

        public b(int i10) {
            this.f4950a = i10;
        }

        @Override // c6.k.n
        public final void run() {
            k.this.g(this.f4950a);
        }
    }

    public class c implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f4952a;

        public c(float f10) {
            this.f4952a = f10;
        }

        @Override // c6.k.n
        public final void run() {
            k.this.o(this.f4952a);
        }
    }

    public class d implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h6.d f4954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f4955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ n6.c f4956c;

        public d(h6.d dVar, Object obj, n6.c cVar) {
            this.f4954a = dVar;
            this.f4955b = obj;
            this.f4956c = cVar;
        }

        @Override // c6.k.n
        public final void run() {
            k.this.a(this.f4954a, this.f4955b, this.f4956c);
        }
    }

    public class e implements ValueAnimator.AnimatorUpdateListener {
        public e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float f10;
            k kVar = k.this;
            com.airbnb.lottie.model.layer.b bVar = kVar.f4942m;
            if (bVar != null) {
                m6.d dVar = kVar.f4933c;
                c6.e eVar = dVar.f14379j;
                if (eVar == null) {
                    f10 = 0.0f;
                } else {
                    float f11 = dVar.f14375f;
                    float f12 = eVar.f4911k;
                    f10 = (f11 - f12) / (eVar.f4912l - f12);
                }
                bVar.o(f10);
            }
        }
    }

    public class f implements n {
        public f() {
        }

        @Override // c6.k.n
        public final void run() {
            k.this.e();
        }
    }

    public class g implements n {
        public g() {
        }

        @Override // c6.k.n
        public final void run() {
            k.this.f();
        }
    }

    public class h implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f4960a;

        public h(int i10) {
            this.f4960a = i10;
        }

        @Override // c6.k.n
        public final void run() {
            k.this.l(this.f4960a);
        }
    }

    public class i implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f4962a;

        public i(float f10) {
            this.f4962a = f10;
        }

        @Override // c6.k.n
        public final void run() {
            k.this.n(this.f4962a);
        }
    }

    public class j implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f4964a;

        public j(int i10) {
            this.f4964a = i10;
        }

        @Override // c6.k.n
        public final void run() {
            k.this.h(this.f4964a);
        }
    }

    /* JADX INFO: renamed from: c6.k$k, reason: collision with other inner class name */
    public class C0044k implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f4966a;

        public C0044k(float f10) {
            this.f4966a = f10;
        }

        @Override // c6.k.n
        public final void run() {
            k.this.j(this.f4966a);
        }
    }

    public class l implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f4968a;

        public l(String str) {
            this.f4968a = str;
        }

        @Override // c6.k.n
        public final void run() {
            k.this.m(this.f4968a);
        }
    }

    public class m implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f4970a;

        public m(String str) {
            this.f4970a = str;
        }

        @Override // c6.k.n
        public final void run() {
            k.this.i(this.f4970a);
        }
    }

    public interface n {
        void run();
    }

    public k() {
        m6.d dVar = new m6.d();
        this.f4933c = dVar;
        this.d = 1.0f;
        this.f4934e = true;
        this.f4935f = false;
        new HashSet();
        this.f4936g = new ArrayList<>();
        e eVar = new e();
        this.f4943n = FunctionEval.FunctionID.EXTERNAL_FUNC;
        this.f4946q = true;
        this.f4947r = false;
        dVar.addUpdateListener(eVar);
    }

    public final <T> void a(h6.d dVar, T t, n6.c cVar) {
        float f10;
        com.airbnb.lottie.model.layer.b bVar = this.f4942m;
        if (bVar == null) {
            this.f4936g.add(new d(dVar, t, cVar));
            return;
        }
        boolean zIsEmpty = true;
        if (dVar == h6.d.f11809c) {
            bVar.g(cVar, t);
        } else {
            h6.e eVar = dVar.f11811b;
            if (eVar != null) {
                eVar.g(cVar, t);
            } else {
                ArrayList arrayList = new ArrayList();
                this.f4942m.e(dVar, 0, arrayList, new h6.d(new String[0]));
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    ((h6.d) arrayList.get(i10)).f11811b.g(cVar, t);
                }
                zIsEmpty = true ^ arrayList.isEmpty();
            }
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t == p.A) {
                m6.d dVar2 = this.f4933c;
                c6.e eVar2 = dVar2.f14379j;
                if (eVar2 == null) {
                    f10 = 0.0f;
                } else {
                    float f11 = dVar2.f14375f;
                    float f12 = eVar2.f4911k;
                    f10 = (f11 - f12) / (eVar2.f4912l - f12);
                }
                o(f10);
            }
        }
    }

    public final void b() {
        c6.e eVar = this.f4932b;
        JsonReader.a aVar = l6.p.f13775a;
        Rect rect = eVar.f4910j;
        Layer layer = new Layer(Collections.emptyList(), eVar, "__container", -1L, Layer.LayerType.PRE_COMP, -1L, null, Collections.emptyList(), new i6.i(), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, Collections.emptyList(), Layer.MatteType.NONE, null, false);
        c6.e eVar2 = this.f4932b;
        this.f4942m = new com.airbnb.lottie.model.layer.b(this, layer, eVar2.f4909i, eVar2);
    }

    public final void c() {
        m6.d dVar = this.f4933c;
        if (dVar.f14380k) {
            dVar.cancel();
        }
        this.f4932b = null;
        this.f4942m = null;
        this.f4938i = null;
        dVar.f14379j = null;
        dVar.f14377h = -2.1474836E9f;
        dVar.f14378i = 2.1474836E9f;
        invalidateSelf();
    }

    public final void d(Canvas canvas) {
        float f10;
        float f11;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        ImageView.ScaleType scaleType2 = this.f4937h;
        Matrix matrix = this.f4931a;
        int iSave = -1;
        if (scaleType != scaleType2) {
            if (this.f4942m == null) {
                return;
            }
            float f12 = this.d;
            float fMin = Math.min(canvas.getWidth() / this.f4932b.f4910j.width(), canvas.getHeight() / this.f4932b.f4910j.height());
            if (f12 > fMin) {
                f10 = this.d / fMin;
            } else {
                fMin = f12;
                f10 = 1.0f;
            }
            if (f10 > 1.0f) {
                iSave = canvas.save();
                float fWidth = this.f4932b.f4910j.width() / 2.0f;
                float fHeight = this.f4932b.f4910j.height() / 2.0f;
                float f13 = fWidth * fMin;
                float f14 = fHeight * fMin;
                float f15 = this.d;
                canvas.translate((fWidth * f15) - f13, (f15 * fHeight) - f14);
                canvas.scale(f10, f10, f13, f14);
            }
            matrix.reset();
            matrix.preScale(fMin, fMin);
            this.f4942m.f(canvas, matrix, this.f4943n);
            if (iSave > 0) {
                canvas.restoreToCount(iSave);
                return;
            }
            return;
        }
        if (this.f4942m == null) {
            return;
        }
        Rect bounds = getBounds();
        float fWidth2 = bounds.width() / this.f4932b.f4910j.width();
        float fHeight2 = bounds.height() / this.f4932b.f4910j.height();
        if (this.f4946q) {
            float fMin2 = Math.min(fWidth2, fHeight2);
            if (fMin2 < 1.0f) {
                f11 = 1.0f / fMin2;
                fWidth2 /= f11;
                fHeight2 /= f11;
            } else {
                f11 = 1.0f;
            }
            if (f11 > 1.0f) {
                iSave = canvas.save();
                float fWidth3 = bounds.width() / 2.0f;
                float fHeight3 = bounds.height() / 2.0f;
                float f16 = fWidth3 * fMin2;
                float f17 = fMin2 * fHeight3;
                canvas.translate(fWidth3 - f16, fHeight3 - f17);
                canvas.scale(f11, f11, f16, f17);
            }
        }
        matrix.reset();
        matrix.preScale(fWidth2, fHeight2);
        this.f4942m.f(canvas, matrix, this.f4943n);
        if (iSave > 0) {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.f4947r = false;
        if (this.f4935f) {
            try {
                d(canvas);
            } catch (Throwable unused) {
                m6.c.f14372a.getClass();
            }
        } else {
            d(canvas);
        }
        fd.b.v();
    }

    public final void e() {
        if (this.f4942m == null) {
            this.f4936g.add(new f());
            return;
        }
        boolean z10 = this.f4934e;
        m6.d dVar = this.f4933c;
        if (z10 || dVar.getRepeatCount() == 0) {
            dVar.f14380k = true;
            boolean zE = dVar.e();
            for (Animator.AnimatorListener animatorListener : dVar.f14370b) {
                if (Build.VERSION.SDK_INT >= 26) {
                    animatorListener.onAnimationStart(dVar, zE);
                } else {
                    animatorListener.onAnimationStart(dVar);
                }
            }
            dVar.g((int) (dVar.e() ? dVar.c() : dVar.d()));
            dVar.f14374e = 0L;
            dVar.f14376g = 0;
            if (dVar.f14380k) {
                dVar.f(false);
                Choreographer.getInstance().postFrameCallback(dVar);
            }
        }
        if (this.f4934e) {
            return;
        }
        g((int) (dVar.f14373c < 0.0f ? dVar.d() : dVar.c()));
        dVar.f(true);
        dVar.a(dVar.e());
    }

    public final void f() {
        float fD;
        if (this.f4942m == null) {
            this.f4936g.add(new g());
            return;
        }
        boolean z10 = this.f4934e;
        m6.d dVar = this.f4933c;
        if (z10 || dVar.getRepeatCount() == 0) {
            dVar.f14380k = true;
            dVar.f(false);
            Choreographer.getInstance().postFrameCallback(dVar);
            dVar.f14374e = 0L;
            if (dVar.e() && dVar.f14375f == dVar.d()) {
                fD = dVar.c();
            } else if (!dVar.e() && dVar.f14375f == dVar.c()) {
                fD = dVar.d();
            }
            dVar.f14375f = fD;
        }
        if (this.f4934e) {
            return;
        }
        g((int) (dVar.f14373c < 0.0f ? dVar.d() : dVar.c()));
        dVar.f(true);
        dVar.a(dVar.e());
    }

    public final void g(int i10) {
        if (this.f4932b == null) {
            this.f4936g.add(new b(i10));
        } else {
            this.f4933c.g(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f4943n;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        c6.e eVar = this.f4932b;
        if (eVar == null) {
            return -1;
        }
        return (int) (eVar.f4910j.height() * this.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        c6.e eVar = this.f4932b;
        if (eVar == null) {
            return -1;
        }
        return (int) (eVar.f4910j.width() * this.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h(int i10) {
        if (this.f4932b == null) {
            this.f4936g.add(new j(i10));
            return;
        }
        m6.d dVar = this.f4933c;
        dVar.h(dVar.f14377h, i10 + 0.99f);
    }

    public final void i(String str) {
        c6.e eVar = this.f4932b;
        if (eVar == null) {
            this.f4936g.add(new m(str));
            return;
        }
        h6.g gVarC = eVar.c(str);
        if (gVarC == null) {
            throw new IllegalArgumentException(androidx.appcompat.widget.wps.fc.codec.a.i("Cannot find marker with name ", str, "."));
        }
        h((int) (gVarC.f11815b + gVarC.f11816c));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (this.f4947r) {
            return;
        }
        this.f4947r = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        m6.d dVar = this.f4933c;
        if (dVar == null) {
            return false;
        }
        return dVar.f14380k;
    }

    public final void j(float f10) {
        c6.e eVar = this.f4932b;
        if (eVar == null) {
            this.f4936g.add(new C0044k(f10));
            return;
        }
        float f11 = eVar.f4911k;
        float f12 = eVar.f4912l;
        PointF pointF = m6.f.f14382a;
        h((int) a.i.b(f12, f11, f10, f11));
    }

    public final void k(String str) {
        c6.e eVar = this.f4932b;
        ArrayList<n> arrayList = this.f4936g;
        if (eVar == null) {
            arrayList.add(new a(str));
            return;
        }
        h6.g gVarC = eVar.c(str);
        if (gVarC == null) {
            throw new IllegalArgumentException(androidx.appcompat.widget.wps.fc.codec.a.i("Cannot find marker with name ", str, "."));
        }
        int i10 = (int) gVarC.f11815b;
        int i11 = ((int) gVarC.f11816c) + i10;
        if (this.f4932b == null) {
            arrayList.add(new c6.l(this, i10, i11));
        } else {
            this.f4933c.h(i10, i11 + 0.99f);
        }
    }

    public final void l(int i10) {
        if (this.f4932b == null) {
            this.f4936g.add(new h(i10));
        } else {
            m6.d dVar = this.f4933c;
            dVar.h(i10, (int) dVar.f14378i);
        }
    }

    public final void m(String str) {
        c6.e eVar = this.f4932b;
        if (eVar == null) {
            this.f4936g.add(new l(str));
            return;
        }
        h6.g gVarC = eVar.c(str);
        if (gVarC == null) {
            throw new IllegalArgumentException(androidx.appcompat.widget.wps.fc.codec.a.i("Cannot find marker with name ", str, "."));
        }
        l((int) gVarC.f11815b);
    }

    public final void n(float f10) {
        c6.e eVar = this.f4932b;
        if (eVar == null) {
            this.f4936g.add(new i(f10));
            return;
        }
        float f11 = eVar.f4911k;
        float f12 = eVar.f4912l;
        PointF pointF = m6.f.f14382a;
        l((int) a.i.b(f12, f11, f10, f11));
    }

    public final void o(float f10) {
        c6.e eVar = this.f4932b;
        if (eVar == null) {
            this.f4936g.add(new c(f10));
            return;
        }
        float f11 = eVar.f4911k;
        float f12 = eVar.f4912l;
        PointF pointF = m6.f.f14382a;
        this.f4933c.g(a.i.b(f12, f11, f10, f11));
        fd.b.v();
    }

    public final void p() {
        c6.e eVar = this.f4932b;
        if (eVar == null) {
            return;
        }
        float f10 = this.d;
        setBounds(0, 0, (int) (eVar.f4910j.width() * f10), (int) (this.f4932b.f4910j.height() * f10));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f4943n = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        m6.c.b("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View) || ((View) callback).isInEditMode()) {
            return;
        }
        e();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f4936g.clear();
        m6.d dVar = this.f4933c;
        dVar.f(true);
        dVar.a(dVar.e());
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }
}
