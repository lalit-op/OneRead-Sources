package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
class FullLifecycleObserverAdapter implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f3846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f3847b;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3848a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            f3848a = iArr;
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3848a[Lifecycle.Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3848a[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3848a[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3848a[Lifecycle.Event.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3848a[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3848a[Lifecycle.Event.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public FullLifecycleObserverAdapter(b bVar, d dVar) {
        this.f3846a = bVar;
        this.f3847b = dVar;
    }

    @Override // androidx.lifecycle.d
    public final void a(f fVar, Lifecycle.Event event) {
        int i10 = a.f3848a[event.ordinal()];
        b bVar = this.f3846a;
        switch (i10) {
            case 1:
                bVar.b();
                break;
            case 2:
                bVar.onStart();
                break;
            case 3:
                bVar.onResume();
                break;
            case 4:
                bVar.d();
                break;
            case 5:
                bVar.onStop();
                break;
            case 6:
                bVar.c();
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        d dVar = this.f3847b;
        if (dVar != null) {
            dVar.a(fVar, event);
        }
    }
}
