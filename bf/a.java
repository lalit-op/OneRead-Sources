package bf;

import af.b;
import com.rtfparserkit.rtf.Command;
import java.io.EOFException;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f4789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4791c;
    public w3.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public af.a f4792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4793f;

    /* JADX INFO: renamed from: bf.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0041a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4794a;

        static {
            int[] iArr = new int[Command.values().length];
            f4794a = iArr;
            try {
                iArr[Command.bin.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4794a[Command.hex.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public final void a() {
        w3.a aVar = this.d;
        int i10 = aVar.f17495b;
        byte[] bArr = new byte[i10];
        System.arraycopy((byte[]) aVar.f17496c, 0, bArr, 0, i10);
        this.d.f17495b = 0;
        this.f4792e.c(bArr);
    }

    public final void b(StringBuilder sb2, int i10, boolean z10) throws EOFException {
        Command command = Command.getInstance(sb2.toString());
        if (command == null) {
            this.f4793f = true;
            return;
        }
        this.f4793f = false;
        if (command != Command.hex) {
            a();
        }
        int i11 = C0041a.f4794a[command.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                this.f4792e.l(command, i10, z10);
                return;
            } else {
                this.f4791c = true;
                return;
            }
        }
        byte[] bArr = new byte[i10];
        if (this.f4789a.read(bArr) != i10) {
            throw new EOFException();
        }
        this.f4792e.p(bArr);
    }
}
