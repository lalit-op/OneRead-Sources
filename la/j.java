package la;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Choreographer;
import android.view.Surface;
import android.view.WindowManager;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final la.e f13863a = new la.e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f13864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f13865c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Surface f13866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f13867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f13868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f13869h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f13870i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13871j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f13872k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f13873l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f13874m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f13875n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f13876o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f13877p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f13878q;

    public static final class a {
        public static void a(Surface surface, float f10) {
            try {
                surface.setFrameRate(f10, f10 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e4) {
                ka.a.g("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e4);
            }
        }
    }

    public interface b {

        public interface a {
        }

        void a(s6.b bVar);

        void b();
    }

    public static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WindowManager f13879a;

        public c(WindowManager windowManager) {
            this.f13879a = windowManager;
        }

        @Override // la.j.b
        public final void a(s6.b bVar) {
            bVar.d(this.f13879a.getDefaultDisplay());
        }

        @Override // la.j.b
        public final void b() {
        }
    }

    public static final class d implements b, DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final DisplayManager f13880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b.a f13881b;

        public d(DisplayManager displayManager) {
            this.f13880a = displayManager;
        }

        @Override // la.j.b
        public final void a(s6.b bVar) {
            this.f13881b = bVar;
            Handler handlerK = z.k(null);
            DisplayManager displayManager = this.f13880a;
            displayManager.registerDisplayListener(this, handlerK);
            bVar.d(displayManager.getDisplay(0));
        }

        @Override // la.j.b
        public final void b() {
            this.f13880a.unregisterDisplayListener(this);
            this.f13881b = null;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i10) {
            b.a aVar = this.f13881b;
            if (aVar == null || i10 != 0) {
                return;
            }
            ((s6.b) aVar).d(this.f13880a.getDisplay(0));
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i10) {
        }
    }

    public static final class e implements Choreographer.FrameCallback, Handler.Callback {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final e f13882e = new e();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile long f13883a = -9223372036854775807L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Handler f13884b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Choreographer f13885c;
        public int d;

        public e() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            handlerThread.start();
            Looper looper = handlerThread.getLooper();
            int i10 = z.f13456a;
            Handler handler = new Handler(looper, this);
            this.f13884b = handler;
            handler.sendEmptyMessage(0);
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j10) {
            this.f13883a = j10;
            Choreographer choreographer = this.f13885c;
            choreographer.getClass();
            choreographer.postFrameCallbackDelayed(this, 500L);
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                try {
                    this.f13885c = Choreographer.getInstance();
                } catch (RuntimeException e4) {
                    ka.a.i("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e4);
                }
                return true;
            }
            if (i10 == 1) {
                Choreographer choreographer = this.f13885c;
                if (choreographer != null) {
                    int i11 = this.d + 1;
                    this.d = i11;
                    if (i11 == 1) {
                        choreographer.postFrameCallback(this);
                    }
                }
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            Choreographer choreographer2 = this.f13885c;
            if (choreographer2 != null) {
                int i12 = this.d - 1;
                this.d = i12;
                if (i12 == 0) {
                    choreographer2.removeFrameCallback(this);
                    this.f13883a = -9223372036854775807L;
                }
            }
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    public j(Context context) {
        b dVar;
        DisplayManager displayManager;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            dVar = (z.f13456a < 17 || (displayManager = (DisplayManager) applicationContext.getSystemService("display")) == null) ? null : new d(displayManager);
            if (dVar == null) {
                WindowManager windowManager = (WindowManager) applicationContext.getSystemService("window");
                if (windowManager != null) {
                    dVar = new c(windowManager);
                } else {
                    dVar = null;
                }
            }
        } else {
            dVar = null;
        }
        this.f13864b = dVar;
        this.f13865c = dVar != null ? e.f13882e : null;
        this.f13872k = -9223372036854775807L;
        this.f13873l = -9223372036854775807L;
        this.f13867f = -1.0f;
        this.f13870i = 1.0f;
        this.f13871j = 0;
    }

    public final void a() {
        Surface surface;
        if (z.f13456a < 30 || (surface = this.f13866e) == null || this.f13871j == Integer.MIN_VALUE || this.f13869h == 0.0f) {
            return;
        }
        this.f13869h = 0.0f;
        a.a(surface, 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0088  */
    public final void b() {
        float f10;
        boolean z10;
        if (z.f13456a < 30 || this.f13866e == null) {
            return;
        }
        la.e eVar = this.f13863a;
        if (!eVar.a()) {
            f10 = this.f13867f;
        } else if (eVar.a()) {
            la.e.a aVar = eVar.f13820a;
            long j10 = aVar.f13827e;
            f10 = (float) (1.0E9d / (j10 != 0 ? aVar.f13828f / j10 : 0L));
        } else {
            f10 = -1.0f;
        }
        float f11 = this.f13868g;
        if (f10 == f11) {
            return;
        }
        boolean z11 = true;
        if (f10 != -1.0f && f11 != -1.0f) {
            if (eVar.a()) {
                if ((eVar.a() ? eVar.f13820a.f13828f : -9223372036854775807L) >= 5000000000L) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (Math.abs(f10 - this.f13868g) < (z10 ? 0.02f : 1.0f)) {
                z11 = false;
            }
        } else if (f10 == -1.0f && eVar.f13823e < 30) {
            z11 = false;
        }
        if (z11) {
            this.f13868g = f10;
            c(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    public final void c(boolean z10) {
        Surface surface;
        float f10;
        if (z.f13456a < 30 || (surface = this.f13866e) == null || this.f13871j == Integer.MIN_VALUE) {
            return;
        }
        if (this.d) {
            float f11 = this.f13868g;
            if (f11 != -1.0f) {
                f10 = f11 * this.f13870i;
            } else {
                f10 = 0.0f;
            }
        } else {
            f10 = 0.0f;
        }
        if (z10 || this.f13869h != f10) {
            this.f13869h = f10;
            a.a(surface, f10);
        }
    }
}
