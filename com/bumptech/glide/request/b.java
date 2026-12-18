package com.bumptech.glide.request;

/* JADX INFO: loaded from: classes.dex */
public final class b implements RequestCoordinator, s7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RequestCoordinator f5622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile s7.b f5624c;
    public volatile s7.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RequestCoordinator.RequestState f5625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RequestCoordinator.RequestState f5626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5627g;

    public b(Object obj, RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f5625e = requestState;
        this.f5626f = requestState;
        this.f5623b = obj;
        this.f5622a = requestCoordinator;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, s7.b
    public final boolean a() {
        boolean z10;
        synchronized (this.f5623b) {
            z10 = this.d.a() || this.f5624c.a();
        }
        return z10;
    }

    @Override // s7.b
    public final boolean b() {
        boolean z10;
        synchronized (this.f5623b) {
            z10 = this.f5625e == RequestCoordinator.RequestState.SUCCESS;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final void c(s7.b bVar) {
        synchronized (this.f5623b) {
            if (!bVar.equals(this.f5624c)) {
                this.f5626f = RequestCoordinator.RequestState.FAILED;
                return;
            }
            this.f5625e = RequestCoordinator.RequestState.FAILED;
            RequestCoordinator requestCoordinator = this.f5622a;
            if (requestCoordinator != null) {
                requestCoordinator.c(this);
            }
        }
    }

    @Override // s7.b
    public final void clear() {
        synchronized (this.f5623b) {
            this.f5627g = false;
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.f5625e = requestState;
            this.f5626f = requestState;
            this.d.clear();
            this.f5624c.clear();
        }
    }

    @Override // s7.b
    public final void d() {
        synchronized (this.f5623b) {
            if (!this.f5626f.isComplete()) {
                this.f5626f = RequestCoordinator.RequestState.PAUSED;
                this.d.d();
            }
            if (!this.f5625e.isComplete()) {
                this.f5625e = RequestCoordinator.RequestState.PAUSED;
                this.f5624c.d();
            }
        }
    }

    @Override // s7.b
    public final boolean e(s7.b bVar) {
        if (!(bVar instanceof b)) {
            return false;
        }
        b bVar2 = (b) bVar;
        if (this.f5624c == null) {
            if (bVar2.f5624c != null) {
                return false;
            }
        } else if (!this.f5624c.e(bVar2.f5624c)) {
            return false;
        }
        if (this.d == null) {
            if (bVar2.d != null) {
                return false;
            }
        } else if (!this.d.e(bVar2.d)) {
            return false;
        }
        return true;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final void f(s7.b bVar) {
        synchronized (this.f5623b) {
            if (bVar.equals(this.d)) {
                this.f5626f = RequestCoordinator.RequestState.SUCCESS;
                return;
            }
            this.f5625e = RequestCoordinator.RequestState.SUCCESS;
            RequestCoordinator requestCoordinator = this.f5622a;
            if (requestCoordinator != null) {
                requestCoordinator.f(this);
            }
            if (!this.f5626f.isComplete()) {
                this.d.clear();
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final boolean g(s7.b bVar) {
        boolean z10;
        synchronized (this.f5623b) {
            RequestCoordinator requestCoordinator = this.f5622a;
            z10 = false;
            if ((requestCoordinator == null || requestCoordinator.g(this)) && (bVar.equals(this.f5624c) || this.f5625e != RequestCoordinator.RequestState.SUCCESS)) {
                z10 = true;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f5623b) {
            RequestCoordinator requestCoordinator = this.f5622a;
            root = requestCoordinator != null ? requestCoordinator.getRoot() : this;
        }
        return root;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final boolean h(s7.b bVar) {
        boolean z10;
        synchronized (this.f5623b) {
            RequestCoordinator requestCoordinator = this.f5622a;
            z10 = false;
            if ((requestCoordinator == null || requestCoordinator.h(this)) && bVar.equals(this.f5624c) && this.f5625e != RequestCoordinator.RequestState.PAUSED) {
                z10 = true;
            }
        }
        return z10;
    }

    @Override // s7.b
    public final boolean i() {
        boolean z10;
        synchronized (this.f5623b) {
            z10 = this.f5625e == RequestCoordinator.RequestState.CLEARED;
        }
        return z10;
    }

    @Override // s7.b
    public final boolean isRunning() {
        boolean z10;
        synchronized (this.f5623b) {
            z10 = this.f5625e == RequestCoordinator.RequestState.RUNNING;
        }
        return z10;
    }

    @Override // s7.b
    public final void j() {
        synchronized (this.f5623b) {
            this.f5627g = true;
            try {
                if (this.f5625e != RequestCoordinator.RequestState.SUCCESS) {
                    RequestCoordinator.RequestState requestState = this.f5626f;
                    RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                    if (requestState != requestState2) {
                        this.f5626f = requestState2;
                        this.d.j();
                    }
                }
                if (this.f5627g) {
                    RequestCoordinator.RequestState requestState3 = this.f5625e;
                    RequestCoordinator.RequestState requestState4 = RequestCoordinator.RequestState.RUNNING;
                    if (requestState3 != requestState4) {
                        this.f5625e = requestState4;
                        this.f5624c.j();
                    }
                }
                this.f5627g = false;
            } catch (Throwable th2) {
                this.f5627g = false;
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public final boolean k(s7.b bVar) {
        boolean z10;
        synchronized (this.f5623b) {
            RequestCoordinator requestCoordinator = this.f5622a;
            z10 = false;
            if ((requestCoordinator == null || requestCoordinator.k(this)) && bVar.equals(this.f5624c) && !a()) {
                z10 = true;
            }
        }
        return z10;
    }
}
