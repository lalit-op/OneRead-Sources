package qc;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f15574c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WeakReference<b> f15575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public sc.d f15576f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f15572a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15573b = new a();
    public boolean d = true;

    public class a extends androidx.appcompat.widget.wps.system.b {
        public a() {
        }

        @Override // androidx.appcompat.widget.wps.system.b
        public final void B(int i10) {
            g gVar = g.this;
            gVar.d = true;
            b bVar = gVar.f15575e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // androidx.appcompat.widget.wps.system.b
        public final void C(Typeface typeface, boolean z10) {
            if (z10) {
                return;
            }
            g gVar = g.this;
            gVar.d = true;
            b bVar = gVar.f15575e.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public g(b bVar) {
        this.f15575e = new WeakReference<>(null);
        this.f15575e = new WeakReference<>(bVar);
    }

    public final float a(String str) {
        if (!this.d) {
            return this.f15574c;
        }
        float fMeasureText = str == null ? 0.0f : this.f15572a.measureText((CharSequence) str, 0, str.length());
        this.f15574c = fMeasureText;
        this.d = false;
        return fMeasureText;
    }

    public final void b(sc.d dVar, Context context) {
        if (this.f15576f != dVar) {
            this.f15576f = dVar;
            if (dVar != null) {
                TextPaint textPaint = this.f15572a;
                dVar.a();
                dVar.d(textPaint, dVar.f16060l);
                a aVar = this.f15573b;
                dVar.b(context, new sc.e(dVar, textPaint, aVar));
                b bVar = this.f15575e.get();
                if (bVar != null) {
                    textPaint.drawableState = bVar.getState();
                }
                dVar.c(context, textPaint, aVar);
                this.d = true;
            }
            b bVar2 = this.f15575e.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }
}
