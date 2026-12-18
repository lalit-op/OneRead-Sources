package androidx.appcompat.app.d;

import a5.p;
import android.content.Context;
import android.media.MediaCodec;
import com.google.android.exoplayer2.drm.c;
import com.my.target.d2;
import com.my.target.i4;
import java.util.Collections;
import kotlin.jvm.internal.f;
import u9.v;
import u9.w;
import y8.u;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1688c;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f1686a = i10;
        this.f1688c = obj;
        this.f1687b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1686a) {
            case 0:
                BaseSdPermissionActivity2 this$0 = (BaseSdPermissionActivity2) this.f1688c;
                String path = (String) this.f1687b;
                f.f(this$0, "this$0");
                f.f(path, "$path");
                this$0.Q(path);
                return;
            case 1:
                ((p) this.f1688c).getClass();
                Collections.emptyList();
                throw null;
            case 2:
                c.a aVar = (c.a) this.f1688c;
                ((c) this.f1687b).w(aVar.f6062a, aVar.f6063b);
                return;
            case 3:
                j9.f fVar = (j9.f) this.f1688c;
                MediaCodec mediaCodec = (MediaCodec) this.f1687b;
                synchronized (fVar.f13003a) {
                    if (!fVar.f13013l) {
                        long j10 = fVar.f13012k - 1;
                        fVar.f13012k = j10;
                        if (j10 <= 0) {
                            if (j10 < 0) {
                                e = new IllegalStateException();
                            } else {
                                fVar.b();
                                if (mediaCodec != null) {
                                    try {
                                        mediaCodec.start();
                                    } catch (IllegalStateException e4) {
                                        e = e4;
                                        fVar.c(e);
                                    } catch (Exception e10) {
                                        fVar.c(new IllegalStateException(e10));
                                    }
                                }
                            }
                            fVar.c(e);
                            break;
                        }
                    }
                    break;
                }
                return;
            case 4:
                v vVar = (v) this.f1688c;
                u uVar = (u) this.f1687b;
                vVar.f16651y = vVar.f16646r == null ? uVar : new u.b(-9223372036854775807L);
                vVar.f16652z = uVar.i();
                boolean z10 = vVar.F == -1 && uVar.i() == -9223372036854775807L;
                vVar.A = z10;
                vVar.B = z10 ? 7 : 1;
                ((w) vVar.f16635g).u(vVar.f16652z, uVar.c(), vVar.A);
                if (vVar.f16649v) {
                    return;
                }
                vVar.z();
                return;
            case 5:
                ((ka.p.a) this.f1687b).a(((ka.p) this.f1688c).b());
                return;
            case 6:
                ((d2) this.f1688c).a((Context) this.f1687b);
                return;
            default:
                ((i4) this.f1688c).a((Context) this.f1687b);
                return;
        }
    }
}
