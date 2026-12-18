package androidx.appcompat.widget.wps.system;

import android.graphics.Path;
import android.graphics.Typeface;
import android.view.View;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements g, k9.b, w6.i {
    public abstract View A(int i10);

    public abstract void B(int i10);

    public abstract void C(Typeface typeface, boolean z10);

    public abstract boolean D();

    public abstract int E();

    public abstract int[] F();

    @Override // k9.b
    public k9.a e(k9.d dVar) {
        ByteBuffer byteBuffer = dVar.f5991c;
        byteBuffer.getClass();
        ka.a.c(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (dVar.g()) {
            return null;
        }
        return t(dVar, byteBuffer);
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public k m() {
        return null;
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public boolean o() {
        return false;
    }

    @Override // androidx.appcompat.widget.wps.system.g
    public int p() {
        return -1;
    }

    public abstract int[] r();

    public abstract String s();

    public abstract k9.a t(k9.d dVar, ByteBuffer byteBuffer);

    public abstract Path u(float f10, float f11, float f12, float f13);

    public abstract boolean v();

    public abstract float[] w();

    public abstract float x();

    public abstract float[] y();

    public abstract float z();
}
