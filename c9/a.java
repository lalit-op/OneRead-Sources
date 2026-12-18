package c9;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ContentTypes;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.j0;
import f9.g;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.List;
import ka.q;
import ka.z;
import org.xmlpull.v1.XmlPullParserException;
import y8.h;
import y8.i;
import y8.j;
import y8.t;
import y8.u;
import y8.w;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f5054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5055c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5056e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q9.b f5058g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i f5059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f5060i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public g f5061j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f5053a = new q(6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f5057f = -1;

    public final void a() {
        c(new k9.a.b[0]);
        j jVar = this.f5054b;
        jVar.getClass();
        jVar.m();
        this.f5054b.u(new u.b(-9223372036854775807L));
        this.f5055c = 6;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a2  */
    @Override // y8.h
    public final int b(i iVar, t tVar) throws ParserException {
        int i10;
        String strM;
        String strM2;
        b bVarA;
        long j10;
        int i11 = this.f5055c;
        int i12 = 4;
        q qVar = this.f5053a;
        if (i11 == 0) {
            qVar.y(2);
            iVar.readFully(qVar.f13436a, 0, 2);
            int iW = qVar.w();
            this.d = iW;
            if (iW == 65498) {
                if (this.f5057f != -1) {
                    this.f5055c = i12;
                } else {
                    a();
                }
            } else if ((iW < 65488 || iW > 65497) && iW != 65281) {
                i12 = 1;
                this.f5055c = i12;
            }
            return 0;
        }
        if (i11 == 1) {
            qVar.y(2);
            iVar.readFully(qVar.f13436a, 0, 2);
            this.f5056e = qVar.w() - 2;
            this.f5055c = 2;
            return 0;
        }
        if (i11 != 2) {
            if (i11 != 4) {
                if (i11 != 5) {
                    if (i11 == 6) {
                        return -1;
                    }
                    throw new IllegalStateException();
                }
                if (this.f5060i == null || iVar != this.f5059h) {
                    this.f5059h = iVar;
                    this.f5060i = new c(iVar, this.f5057f);
                }
                g gVar = this.f5061j;
                gVar.getClass();
                int iB = gVar.b(this.f5060i, tVar);
                if (iB == 1) {
                    tVar.f19022a += this.f5057f;
                }
                return iB;
            }
            long position = iVar.getPosition();
            long j11 = this.f5057f;
            if (position != j11) {
                tVar.f19022a = j11;
                return 1;
            }
            if (iVar.e(qVar.f13436a, 0, 1, true)) {
                iVar.i();
                if (this.f5061j == null) {
                    this.f5061j = new g();
                }
                c cVar = new c(iVar, this.f5057f);
                this.f5060i = cVar;
                if (this.f5061j.e(cVar)) {
                    g gVar2 = this.f5061j;
                    long j12 = this.f5057f;
                    j jVar = this.f5054b;
                    jVar.getClass();
                    gVar2.f11190r = new d(j12, jVar);
                    q9.b bVar = this.f5058g;
                    bVar.getClass();
                    c(bVar);
                    this.f5055c = 5;
                } else {
                    a();
                }
            } else {
                a();
            }
            return 0;
        }
        if (this.d == 65505) {
            int i13 = this.f5056e;
            byte[] bArr = new byte[i13];
            iVar.readFully(bArr, 0, i13);
            if (this.f5058g == null) {
                q9.b bVar2 = null;
                if (i13 + 0 == 0) {
                    strM = null;
                    i10 = 0;
                } else {
                    i10 = 0;
                    while (i10 < i13 && bArr[i10] != 0) {
                        i10++;
                    }
                    strM = z.m(0, i10 + 0, bArr);
                    if (i10 < i13) {
                        i10++;
                    }
                }
                if ("http://ns.adobe.com/xap/1.0/".equals(strM)) {
                    if (i13 - i10 == 0) {
                        strM2 = null;
                    } else {
                        int i14 = i10;
                        while (i14 < i13 && bArr[i14] != 0) {
                            i14++;
                        }
                        strM2 = z.m(i10, i14 - i10, bArr);
                    }
                    if (strM2 != null) {
                        long length = iVar.getLength();
                        if (length != -1) {
                            try {
                                bVarA = e.a(strM2);
                            } catch (ParserException | NumberFormatException | XmlPullParserException unused) {
                                Log.w("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                                bVarA = null;
                            }
                            if (bVarA != null) {
                                List<b.a> list = bVarA.f5063b;
                                if (list.size() >= 2) {
                                    long j13 = -1;
                                    long j14 = -1;
                                    long j15 = -1;
                                    long j16 = -1;
                                    boolean zEquals = false;
                                    for (int size = list.size() - 1; size >= 0; size--) {
                                        b.a aVar = list.get(size);
                                        zEquals |= "video/mp4".equals(aVar.f5064a);
                                        if (size == 0) {
                                            length -= aVar.f5066c;
                                            j10 = 0;
                                        } else {
                                            j10 = length - aVar.f5065b;
                                        }
                                        long j17 = j10;
                                        long j18 = length;
                                        length = j17;
                                        if (zEquals && length != j18) {
                                            j16 = j18 - length;
                                            j15 = length;
                                            zEquals = false;
                                        }
                                        if (size == 0) {
                                            j14 = j18;
                                            j13 = length;
                                        }
                                    }
                                    if (j15 != -1 && j16 != -1 && j13 != -1 && j14 != -1) {
                                        bVar2 = new q9.b(j13, j14, bVarA.f5062a, j15, j16);
                                    }
                                }
                            }
                        }
                        this.f5058g = bVar2;
                        if (bVar2 != null) {
                            this.f5057f = bVar2.d;
                        }
                    }
                }
            }
        } else {
            iVar.j(this.f5056e);
        }
        this.f5055c = 0;
        return 0;
    }

    public final void c(k9.a.b... bVarArr) {
        j jVar = this.f5054b;
        jVar.getClass();
        w wVarR = jVar.r(1024, 4);
        j0.a aVar = new j0.a();
        aVar.f6204j = ContentTypes.IMAGE_JPEG;
        aVar.f6203i = new k9.a(bVarArr);
        wVarR.d(new j0(aVar));
    }

    public final int d(y8.e eVar) {
        q qVar = this.f5053a;
        qVar.y(2);
        eVar.e(qVar.f13436a, 0, 2, false);
        return qVar.w();
    }

    @Override // y8.h
    public final boolean e(i iVar) throws EOFException, InterruptedIOException {
        y8.e eVar = (y8.e) iVar;
        if (d(eVar) != 65496) {
            return false;
        }
        int iD = d(eVar);
        this.d = iD;
        q qVar = this.f5053a;
        if (iD == 65504) {
            qVar.y(2);
            eVar.e(qVar.f13436a, 0, 2, false);
            eVar.k(qVar.w() - 2, false);
            this.d = d(eVar);
        }
        if (this.d != 65505) {
            return false;
        }
        eVar.k(2, false);
        qVar.y(6);
        eVar.e(qVar.f13436a, 0, 6, false);
        return qVar.s() == 1165519206 && qVar.w() == 0;
    }

    @Override // y8.h
    public final void f(long j10, long j11) {
        if (j10 == 0) {
            this.f5055c = 0;
            this.f5061j = null;
        } else if (this.f5055c == 5) {
            g gVar = this.f5061j;
            gVar.getClass();
            gVar.f(j10, j11);
        }
    }

    @Override // y8.h
    public final void g(j jVar) {
        this.f5054b = jVar;
    }

    @Override // y8.h
    public final void release() {
        g gVar = this.f5061j;
        if (gVar != null) {
            gVar.getClass();
        }
    }
}
