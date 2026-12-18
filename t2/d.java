package t2;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short f16162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16164c;
    public Rect d;

    public d() {
        this.f16162a = (short) 0;
    }

    public d(short s10, Rect rect, int i10, int i11) {
        this.f16162a = s10;
        this.d = rect;
        if (s10 == 1) {
            this.f16163b = i10;
        } else if (s10 == 2) {
            this.f16164c = i11;
        }
    }

    public final Object clone() {
        return new d(this.f16162a, new Rect(this.d), this.f16163b, this.f16164c);
    }
}
