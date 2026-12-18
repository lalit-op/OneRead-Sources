package h9;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends y8.a {

    public static final class a implements y8.a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ka.w f11859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ka.q f11860b = new ka.q();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11861c;
        public final int d;

        public a(int i10, ka.w wVar, int i11) {
            this.f11861c = i10;
            this.f11859a = wVar;
            this.d = i11;
        }

        @Override // y8.a.f
        public final y8.a.e a(y8.i iVar, long j10) {
            long j11;
            long position = iVar.getPosition();
            int iMin = (int) Math.min(this.d, iVar.getLength() - position);
            ka.q qVar = this.f11860b;
            qVar.y(iMin);
            iVar.a(0, iMin, qVar.f13436a);
            int i10 = qVar.f13438c;
            long j12 = -1;
            long j13 = -1;
            long j14 = -9223372036854775807L;
            while (true) {
                int i11 = qVar.f13438c;
                int i12 = qVar.f13437b;
                if (i11 - i12 < 188) {
                    break;
                }
                byte[] bArr = qVar.f13436a;
                while (i12 < i10 && bArr[i12] != 71) {
                    i12++;
                }
                int i13 = i12 + 188;
                if (i13 > i10) {
                    break;
                }
                long jK = alldocumentreader.office.viewer.filereader.utils.o.k(qVar, i12, this.f11861c);
                if (jK != -9223372036854775807L) {
                    long jB = this.f11859a.b(jK);
                    if (jB > j10) {
                        if (j14 == -9223372036854775807L) {
                            return new y8.a.e(-1, jB, position);
                        }
                        j11 = position + j13;
                    } else if (100000 + jB > j10) {
                        j11 = position + ((long) i12);
                    } else {
                        j14 = jB;
                        j13 = i12;
                    }
                    return y8.a.e.a(j11);
                }
                qVar.B(i13);
                j12 = i13;
            }
            return j14 != -9223372036854775807L ? new y8.a.e(-2, j14, position + j12) : y8.a.e.d;
        }

        @Override // y8.a.f
        public final void b() {
            byte[] bArr = ka.z.f13460f;
            ka.q qVar = this.f11860b;
            qVar.getClass();
            qVar.z(bArr.length, bArr);
        }
    }

    public a0(ka.w wVar, long j10, long j11, int i10, int i11) {
        super(new y8.a.b(), new a(i10, wVar, i11), j10, j10 + 1, 0L, j11, 188L, 940);
    }
}
