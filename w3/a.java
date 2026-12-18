package w3;

import alldocumentreader.office.viewer.filereader.utils.d;
import androidx.constraintlayout.solver.b;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f17496c;

    public a() {
        this.f17494a = 1;
        this.f17496c = new byte[10240];
    }

    public final Object a() {
        int i10 = this.f17495b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object obj = this.f17496c;
        Object obj2 = ((Object[]) obj)[i11];
        ((Object[]) obj)[i11] = null;
        this.f17495b = i10 - 1;
        return obj2;
    }

    public final void b(int i10) {
        int i11 = this.f17495b;
        Object obj = this.f17496c;
        if (i11 == ((byte[]) obj).length) {
            byte[] bArr = new byte[((byte[]) obj).length + (((byte[]) obj).length >> 1)];
            System.arraycopy((byte[]) obj, 0, bArr, 0, i11);
            this.f17496c = bArr;
        }
        byte[] bArr2 = (byte[]) this.f17496c;
        int i12 = this.f17495b;
        this.f17495b = i12 + 1;
        bArr2[i12] = (byte) i10;
    }

    public final void c(b bVar) {
        int i10 = this.f17495b;
        Object[] objArr = (Object[]) this.f17496c;
        if (i10 < objArr.length) {
            objArr[i10] = bVar;
            this.f17495b = i10 + 1;
        }
    }

    public final String toString() {
        switch (this.f17494a) {
            case 1:
                StringBuilder sb2 = new StringBuilder("[ByteBuffer bufferSize=");
                sb2.append(this.f17495b);
                sb2.append(" buffer=");
                return d.e(sb2, new String((byte[]) this.f17496c, 0, this.f17495b), "]");
            default:
                return super.toString();
        }
    }

    public a(int i10) {
        this.f17494a = 0;
        this.f17496c = new Object[256];
    }
}
