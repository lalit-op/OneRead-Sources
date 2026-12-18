package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements ka.l.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6898c;

    public /* synthetic */ w(int i10, int i11, Object obj) {
        this.f6896a = i11;
        this.f6898c = obj;
        this.f6897b = i10;
    }

    @Override // ka.l.a
    public final void invoke(Object obj) {
        int i10 = this.f6896a;
        int i11 = this.f6897b;
        Object obj2 = this.f6898c;
        switch (i10) {
            case 0:
                ((z0.c) obj).onPlayWhenReadyChanged(((x0) obj2).f6913l, i11);
                break;
            case 1:
                ((z0.c) obj).onMediaItemTransition((n0) obj2, i11);
                break;
            default:
                ((u8.b) obj).i0();
                break;
        }
    }
}
