package l4;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0156d f13729a = new C0156d(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0156d f13730b = new C0156d(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0156d f13731c;
    public static final C0156d d;

    public static class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f13732a = new a();

        /* JADX WARN: Code duplicated, block: B:11:0x001f  */
        /* JADX WARN: Code duplicated, block: B:12:0x0021  */
        @Override // l4.d.b
        public final int a(CharSequence charSequence, int i10) {
            int i11 = i10 + 0;
            int i12 = 2;
            for (int i13 = 0; i13 < i11 && i12 == 2; i13++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i13));
                C0156d c0156d = d.f13729a;
                if (directionality == 0) {
                    i12 = 1;
                } else if (directionality != 1 && directionality != 2) {
                    switch (directionality) {
                        case 14:
                        case 15:
                            i12 = 1;
                            break;
                        case 16:
                        case 17:
                            i12 = 0;
                            break;
                        default:
                            i12 = 2;
                            break;
                    }
                } else {
                    i12 = 0;
                }
            }
            return i12;
        }
    }

    public interface b {
        int a(CharSequence charSequence, int i10);
    }

    public static abstract class c implements l4.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f13733a;

        public c(a aVar) {
            this.f13733a = aVar;
        }

        public abstract boolean a();

        public final boolean b(CharSequence charSequence, int i10) {
            if (charSequence == null || i10 < 0 || charSequence.length() - i10 < 0) {
                throw new IllegalArgumentException();
            }
            b bVar = this.f13733a;
            if (bVar == null) {
                return a();
            }
            int iA = bVar.a(charSequence, i10);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return a();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: l4.d$d, reason: collision with other inner class name */
    public static class C0156d extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f13734b;

        public C0156d(a aVar, boolean z10) {
            super(aVar);
            this.f13734b = z10;
        }

        @Override // l4.d.c
        public final boolean a() {
            return this.f13734b;
        }
    }

    static {
        a aVar = a.f13732a;
        f13731c = new C0156d(aVar, false);
        d = new C0156d(aVar, true);
    }
}
