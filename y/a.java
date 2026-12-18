package y;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0219a f18818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f18819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f18820c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f18821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f18822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f18823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f18824h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final defpackage.a f18825i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final defpackage.b f18826j;

    /* JADX INFO: renamed from: y.a$a, reason: collision with other inner class name */
    public interface InterfaceC0219a {
        void c();

        void d();
    }

    public a(InterfaceC0219a interfaceC0219a) {
        f.f(interfaceC0219a, fd.b.t("CGk+dAFuKHI=", "nvIEZZZj"));
        this.f18818a = interfaceC0219a;
        this.f18819b = new Handler(Looper.getMainLooper());
        this.f18825i = new defpackage.a(this, 8);
        this.f18826j = new defpackage.b(this, 9);
    }

    public final void a(MotionEvent motionEvent) {
        f.f(motionEvent, fd.b.t("AXYobnQ=", "gs3Y34xV"));
        if (this.f18823g || motionEvent.getAction() == 0) {
            int action = motionEvent.getAction();
            Handler handler = this.f18819b;
            defpackage.a aVar = this.f18825i;
            if (action == 0) {
                this.f18820c = motionEvent.getX();
                this.d = motionEvent.getY();
                this.f18823g = true;
                handler.postDelayed(aVar, 250L);
                return;
            }
            if (action == 1) {
                this.f18822f = motionEvent.getX();
                this.f18821e = motionEvent.getY();
                if (Math.abs(this.f18822f - this.f18820c) <= 100.0f && Math.abs(this.f18821e - this.d) <= 100.0f) {
                    this.f18823g = false;
                    handler.removeCallbacks(aVar);
                    boolean z10 = this.f18824h;
                    defpackage.b bVar = this.f18826j;
                    if (!z10) {
                        this.f18824h = true;
                        handler.postDelayed(bVar, 400L);
                        return;
                    } else {
                        this.f18818a.d();
                        this.f18824h = false;
                        handler.removeCallbacks(bVar);
                        return;
                    }
                }
            } else if (action == 2) {
                this.f18822f = motionEvent.getX();
                this.f18821e = motionEvent.getY();
                if (Math.abs(this.f18822f - this.f18820c) <= 100.0f && Math.abs(this.f18821e - this.d) <= 100.0f) {
                    return;
                }
            } else if (action != 3) {
                return;
            }
            this.f18823g = false;
            handler.removeCallbacks(aVar);
        }
    }
}
