package com.bumptech.glide.request;

/* JADX INFO: loaded from: classes.dex */
public final class a implements RequestCoordinator, s7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RequestCoordinator f5618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile s7.b f5619c;
    public volatile s7.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RequestCoordinator.RequestState f5620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RequestCoordinator.RequestState f5621f;

    public a(Object obj, RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f5620e = requestState;
        this.f5621f = requestState;
        this.f5617a = obj;
        this.f5618b = requestCoordinator;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, s7.b
    public final boolean a() {
        boolean z10;
        synchronized (this.f5617a) {
            z10 = this.f5619c.a() || this.d.a();
        }
        return z10;
    }

    @Override // s7.b
    public final boolean b() {
        boolean z10;
        synchronized (this.f5617a) {
            RequestCoordinator.RequestState requestState = this.f5620e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.SUCCESS;
            z10 = requestState == requestState2 || this.f5621f == requestState2;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final void c(s7.b bVar) {
        synchronized (this.f5617a) {
            if (bVar.equals(this.d)) {
                this.f5621f = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator requestCoordinator = this.f5618b;
                if (requestCoordinator != null) {
                    requestCoordinator.c(this);
                }
                return;
            }
            this.f5620e = RequestCoordinator.RequestState.FAILED;
            RequestCoordinator.RequestState requestState = this.f5621f;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState != requestState2) {
                this.f5621f = requestState2;
                this.d.j();
            }
        }
    }

    @Override // s7.b
    public final void clear() {
        synchronized (this.f5617a) {
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.f5620e = requestState;
            this.f5619c.clear();
            if (this.f5621f != requestState) {
                this.f5621f = requestState;
                this.d.clear();
            }
        }
    }

    @Override // s7.b
    public final void d() {
        synchronized (this.f5617a) {
            RequestCoordinator.RequestState requestState = this.f5620e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState == requestState2) {
                this.f5620e = RequestCoordinator.RequestState.PAUSED;
                this.f5619c.d();
            }
            if (this.f5621f == requestState2) {
                this.f5621f = RequestCoordinator.RequestState.PAUSED;
                this.d.d();
            }
        }
    }

    @Override // s7.b
    public final boolean e(s7.b bVar) {
        if (!(bVar instanceof a)) {
            return false;
        }
        a aVar = (a) bVar;
        return this.f5619c.e(aVar.f5619c) && this.d.e(aVar.d);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final void f(s7.b bVar) {
        synchronized (this.f5617a) {
            if (bVar.equals(this.f5619c)) {
                this.f5620e = RequestCoordinator.RequestState.SUCCESS;
            } else if (bVar.equals(this.d)) {
                this.f5621f = RequestCoordinator.RequestState.SUCCESS;
            }
            RequestCoordinator requestCoordinator = this.f5618b;
            if (requestCoordinator != null) {
                requestCoordinator.f(this);
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final boolean g(s7.b bVar) {
        boolean z10;
        synchronized (this.f5617a) {
            RequestCoordinator requestCoordinator = this.f5618b;
            z10 = false;
            if ((requestCoordinator == null || requestCoordinator.g(this)) && l(bVar)) {
                z10 = true;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f5617a) {
            RequestCoordinator requestCoordinator = this.f5618b;
            root = requestCoordinator != null ? requestCoordinator.getRoot() : this;
        }
        return root;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final boolean h(s7.b bVar) {
        boolean z10;
        synchronized (this.f5617a) {
            RequestCoordinator requestCoordinator = this.f5618b;
            z10 = false;
            if ((requestCoordinator == null || requestCoordinator.h(this)) && l(bVar)) {
                z10 = true;
            }
        }
        return z10;
    }

    @Override // s7.b
    public final boolean i() {
        boolean z10;
        synchronized (this.f5617a) {
            RequestCoordinator.RequestState requestState = this.f5620e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.CLEARED;
            z10 = requestState == requestState2 && this.f5621f == requestState2;
        }
        return z10;
    }

    @Override // s7.b
    public final boolean isRunning() {
        boolean z10;
        synchronized (this.f5617a) {
            RequestCoordinator.RequestState requestState = this.f5620e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            z10 = requestState == requestState2 || this.f5621f == requestState2;
        }
        return z10;
    }

    @Override // s7.b
    public final void j() {
        synchronized (this.f5617a) {
            RequestCoordinator.RequestState requestState = this.f5620e;
            RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
            if (requestState != requestState2) {
                this.f5620e = requestState2;
                this.f5619c.j();
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final boolean k(s7.b bVar) {
        boolean z10;
        synchronized (this.f5617a) {
            RequestCoordinator requestCoordinator = this.f5618b;
            z10 = false;
            if ((requestCoordinator == null || requestCoordinator.k(this)) && l(bVar)) {
                z10 = true;
            }
        }
        return z10;
    }

    public final boolean l(s7.b bVar) {
        return bVar.equals(this.f5619c) || (this.f5620e == RequestCoordinator.RequestState.FAILED && bVar.equals(this.d));
    }
}
