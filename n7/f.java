package n7;

import a.m;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.j;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z6.a f14820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f14821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f14822c;
    public final j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d7.c f14823e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14824f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14825g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.bumptech.glide.i<Bitmap> f14826h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f14827i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f14828j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f14829k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Bitmap f14830l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a7.h<Bitmap> f14831m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a f14832n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f14833o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f14834p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f14835q;

    public static class a extends t7.a<Bitmap> {
        public final Handler d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f14836e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f14837f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Bitmap f14838g;

        public a(Handler handler, int i10, long j10) {
            this.d = handler;
            this.f14836e = i10;
            this.f14837f = j10;
        }

        @Override // t7.c
        public final void e(Object obj) {
            this.f14838g = (Bitmap) obj;
            Handler handler = this.d;
            handler.sendMessageAtTime(handler.obtainMessage(1, this), this.f14837f);
        }

        @Override // t7.c
        public final void h() {
            this.f14838g = null;
        }
    }

    public interface b {
        void a();
    }

    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i10 = message.what;
            f fVar = f.this;
            if (i10 == 1) {
                fVar.b((a) message.obj);
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            fVar.d.i((a) message.obj);
            return false;
        }
    }

    public f(com.bumptech.glide.b bVar, z6.e eVar, int i10, int i11, i7.d dVar, Bitmap bitmap) {
        d7.c cVar = bVar.f5342a;
        com.bumptech.glide.g gVar = bVar.f5344c;
        Context baseContext = gVar.getBaseContext();
        if (baseContext == null) {
            throw new NullPointerException("You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        }
        j jVarF = com.bumptech.glide.b.b(baseContext).f5346f.f(baseContext);
        Context baseContext2 = gVar.getBaseContext();
        if (baseContext2 == null) {
            throw new NullPointerException("You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        }
        j jVarF2 = com.bumptech.glide.b.b(baseContext2).f5346f.f(baseContext2);
        jVarF2.getClass();
        com.bumptech.glide.i<Bitmap> iVarP = new com.bumptech.glide.i(jVarF2.f5363a, jVarF2, Bitmap.class, jVarF2.f5364b).p(j.f5362k).p(((s7.d) ((s7.d) new s7.d().d(c7.f.f5023a).n()).j()).f(i10, i11));
        this.f14822c = new ArrayList();
        this.d = jVarF;
        Handler handler = new Handler(Looper.getMainLooper(), new c());
        this.f14823e = cVar;
        this.f14821b = handler;
        this.f14826h = iVarP;
        this.f14820a = eVar;
        c(dVar, bitmap);
    }

    public final void a() {
        if (!this.f14824f || this.f14825g) {
            return;
        }
        a aVar = this.f14832n;
        if (aVar != null) {
            this.f14832n = null;
            b(aVar);
            return;
        }
        this.f14825g = true;
        z6.a aVar2 = this.f14820a;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) aVar2.d());
        aVar2.b();
        this.f14829k = new a(this.f14821b, aVar2.e(), jUptimeMillis);
        this.f14826h.p((s7.d) new s7.d().i(new v7.b(Double.valueOf(Math.random())))).t(aVar2).s(this.f14829k);
    }

    public final void b(a aVar) {
        this.f14825g = false;
        boolean z10 = this.f14828j;
        Handler handler = this.f14821b;
        if (z10) {
            handler.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f14824f) {
            this.f14832n = aVar;
            return;
        }
        if (aVar.f14838g != null) {
            Bitmap bitmap = this.f14830l;
            if (bitmap != null) {
                this.f14823e.d(bitmap);
                this.f14830l = null;
            }
            a aVar2 = this.f14827i;
            this.f14827i = aVar;
            ArrayList arrayList = this.f14822c;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else {
                    ((b) arrayList.get(size)).a();
                }
            }
            if (aVar2 != null) {
                handler.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        a();
    }

    public final void c(a7.h<Bitmap> hVar, Bitmap bitmap) {
        m.q(hVar);
        this.f14831m = hVar;
        m.q(bitmap);
        this.f14830l = bitmap;
        this.f14826h = this.f14826h.p(new s7.d().k(hVar));
        this.f14833o = w7.j.c(bitmap);
        this.f14834p = bitmap.getWidth();
        this.f14835q = bitmap.getHeight();
    }
}
