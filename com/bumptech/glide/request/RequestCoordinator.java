package com.bumptech.glide.request;

/* JADX INFO: loaded from: classes.dex */
public interface RequestCoordinator {

    public enum RequestState {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);

        private final boolean isComplete;

        RequestState(boolean z10) {
            this.isComplete = z10;
        }

        public boolean isComplete() {
            return this.isComplete;
        }
    }

    boolean a();

    void c(s7.b bVar);

    void f(s7.b bVar);

    boolean g(s7.b bVar);

    RequestCoordinator getRoot();

    boolean h(s7.b bVar);

    boolean k(s7.b bVar);
}
