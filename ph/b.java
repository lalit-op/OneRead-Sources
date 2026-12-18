package ph;

import fh.h;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15377c;
    public int d;

    public b(int i10, int i11, int i12) {
        this.f15375a = i12;
        this.f15376b = i11;
        boolean z10 = true;
        if (i12 <= 0 ? i10 < i11 : i10 > i11) {
            z10 = false;
        }
        this.f15377c = z10;
        this.d = z10 ? i10 : i11;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15377c;
    }

    @Override // fh.h
    public final int nextInt() {
        int i10 = this.d;
        if (i10 != this.f15376b) {
            this.d = this.f15375a + i10;
        } else {
            if (!this.f15377c) {
                throw new NoSuchElementException();
            }
            this.f15377c = false;
        }
        return i10;
    }
}
