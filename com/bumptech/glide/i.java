package com.bumptech.glide;

import a.m;
import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.widget.ImageView;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.SingleRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p7.n;

/* JADX INFO: loaded from: classes.dex */
public final class i<TranscodeType> extends s7.a<i<TranscodeType>> {
    public final Context A;
    public final j B;
    public final Class<TranscodeType> C;
    public final g D;
    public k<?, ? super TranscodeType> E;
    public Object F;
    public ArrayList G;
    public i<TranscodeType> H;
    public i<TranscodeType> I;
    public final boolean J = true;
    public boolean K;
    public boolean L;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5360a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f5361b;

        static {
            int[] iArr = new int[Priority.values().length];
            f5361b = iArr;
            try {
                iArr[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5361b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5361b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5361b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f5360a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5360a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5360a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5360a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5360a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f5360a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f5360a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f5360a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    static {
    }

    @SuppressLint({"CheckResult"})
    public i(b bVar, j jVar, Class<TranscodeType> cls, Context context) {
        s7.d dVar;
        this.B = jVar;
        this.C = cls;
        this.A = context;
        Map<Class<?>, k<?, ?>> map = jVar.f5363a.f5344c.f5353e;
        k value = map.get(cls);
        if (value == null) {
            for (Map.Entry<Class<?>, k<?, ?>> entry : map.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    value = entry.getValue();
                }
            }
        }
        this.E = value == null ? g.f5349j : value;
        this.D = bVar.f5344c;
        Iterator<s7.c<Object>> it = jVar.f5370i.iterator();
        while (it.hasNext()) {
            o((s7.c) it.next());
        }
        synchronized (jVar) {
            dVar = jVar.f5371j;
        }
        p(dVar);
    }

    @Override // s7.a
    public final s7.a a(s7.a aVar) {
        m.q(aVar);
        return (i) super.a(aVar);
    }

    public final i<TranscodeType> o(s7.c<TranscodeType> cVar) {
        if (this.f16039v) {
            return clone().o(cVar);
        }
        if (cVar != null) {
            if (this.G == null) {
                this.G = new ArrayList();
            }
            this.G.add(cVar);
        }
        h();
        return this;
    }

    public final i<TranscodeType> p(s7.a<?> aVar) {
        m.q(aVar);
        return (i) super.a(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008f  */
    /* JADX WARN: Code duplicated, block: B:48:0x010d  */
    /* JADX WARN: Multi-variable type inference failed */
    public final s7.b q(int i10, int i11, Priority priority, k kVar, i iVar, RequestCoordinator requestCoordinator, t7.a aVar, Object obj) {
        com.bumptech.glide.request.a aVar2;
        RequestCoordinator aVar3;
        s7.b bVarU;
        int i12;
        Priority priority2;
        int i13;
        int i14;
        if (this.I != null) {
            aVar3 = new com.bumptech.glide.request.a(obj, requestCoordinator);
            aVar2 = aVar3;
        } else {
            aVar2 = 0;
            aVar3 = requestCoordinator;
        }
        i<TranscodeType> iVar2 = this.H;
        if (iVar2 == null) {
            bVarU = u(i10, i11, priority, kVar, iVar, aVar3, aVar, obj);
        } else {
            if (this.L) {
                throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
            }
            k kVar2 = iVar2.J ? kVar : iVar2.E;
            if (s7.a.e(iVar2.f16020a, 8)) {
                priority2 = this.H.d;
            } else {
                int i15 = a.f5361b[priority.ordinal()];
                if (i15 == 1) {
                    priority2 = Priority.NORMAL;
                } else if (i15 == 2) {
                    priority2 = Priority.HIGH;
                } else {
                    if (i15 != 3 && i15 != 4) {
                        throw new IllegalArgumentException("unknown priority: " + this.d);
                    }
                    priority2 = Priority.IMMEDIATE;
                }
            }
            Priority priority3 = priority2;
            i<TranscodeType> iVar3 = this.H;
            int i16 = iVar3.f16029k;
            int i17 = iVar3.f16028j;
            if (w7.j.h(i10, i11)) {
                i<TranscodeType> iVar4 = this.H;
                if (w7.j.h(iVar4.f16029k, iVar4.f16028j)) {
                    i13 = i17;
                    i14 = i16;
                } else {
                    i14 = iVar.f16029k;
                    i13 = iVar.f16028j;
                }
            } else {
                i13 = i17;
                i14 = i16;
            }
            com.bumptech.glide.request.b bVar = new com.bumptech.glide.request.b(obj, aVar3);
            SingleRequest singleRequestU = u(i10, i11, priority, kVar, iVar, bVar, aVar, obj);
            this.L = true;
            i<TranscodeType> iVar5 = this.H;
            s7.b bVarQ = iVar5.q(i14, i13, priority3, kVar2, iVar5, bVar, aVar, obj);
            this.L = false;
            bVar.f5624c = singleRequestU;
            bVar.d = bVarQ;
            bVarU = bVar;
        }
        if (aVar2 == 0) {
            return bVarU;
        }
        i<TranscodeType> iVar6 = this.I;
        int i18 = iVar6.f16029k;
        int i19 = iVar6.f16028j;
        if (w7.j.h(i10, i11)) {
            i<TranscodeType> iVar7 = this.I;
            if (w7.j.h(iVar7.f16029k, iVar7.f16028j)) {
                i12 = i19;
            } else {
                int i20 = iVar.f16029k;
                i12 = iVar.f16028j;
                i18 = i20;
            }
        } else {
            i12 = i19;
        }
        i<TranscodeType> iVar8 = this.I;
        s7.b bVarQ2 = iVar8.q(i18, i12, iVar8.d, iVar8.E, iVar8, aVar2, aVar, obj);
        aVar2.f5619c = bVarU;
        aVar2.d = bVarQ2;
        return aVar2;
    }

    @Override // s7.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final i<TranscodeType> clone() {
        i<TranscodeType> iVar = (i) super.clone();
        iVar.E = iVar.E.clone();
        if (iVar.G != null) {
            iVar.G = new ArrayList(iVar.G);
        }
        i<TranscodeType> iVar2 = iVar.H;
        if (iVar2 != null) {
            iVar.H = iVar2.clone();
        }
        i<TranscodeType> iVar3 = iVar.I;
        if (iVar3 != null) {
            iVar.I = iVar3.clone();
        }
        return iVar;
    }

    public final void s(t7.a aVar) {
        m.q(aVar);
        if (!this.K) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        Object obj = new Object();
        s7.b bVarQ = q(this.f16029k, this.f16028j, this.d, this.E, this, null, aVar, obj);
        s7.b bVar = aVar.f16282c;
        if (bVarQ.e(bVar)) {
            if (!(!this.f16027i && bVar.b())) {
                m.q(bVar);
                if (bVar.isRunning()) {
                    return;
                }
                bVar.j();
                return;
            }
        }
        this.B.i(aVar);
        aVar.f16282c = bVarQ;
        j jVar = this.B;
        synchronized (jVar) {
            jVar.f5367f.f15252a.add(aVar);
            n nVar = jVar.d;
            nVar.f15244a.add(bVarQ);
            if (nVar.f15246c) {
                bVarQ.clear();
                if (Log.isLoggable("RequestTracker", 2)) {
                    Log.v("RequestTracker", "Paused, delaying request");
                }
                nVar.f15245b.add(bVarQ);
            } else {
                bVarQ.j();
            }
        }
    }

    public final i<TranscodeType> t(Object obj) {
        if (this.f16039v) {
            return clone().t(obj);
        }
        this.F = obj;
        this.K = true;
        h();
        return this;
    }

    public final SingleRequest u(int i10, int i11, Priority priority, k kVar, i iVar, RequestCoordinator requestCoordinator, t7.a aVar, Object obj) {
        Context context = this.A;
        Object obj2 = this.F;
        Class<TranscodeType> cls = this.C;
        ArrayList arrayList = this.G;
        g gVar = this.D;
        return new SingleRequest(context, gVar, obj, obj2, cls, iVar, i10, i11, priority, aVar, arrayList, requestCoordinator, gVar.f5354f, kVar.f5375a);
    }
}
