package com.facebook.ads.redexgen.X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class SurfaceHolderCallbackC1050Wt implements IG, AM, FU, DC, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public static String[] A01 = {"nMHZhEZSp5EcTMzj890UQSIKsf7nOssk", "WLzxKTE2vNTMCpqDs", "SfczCGFglH", "X5aT15p3N3rGxVL5g", "GbnJfxrb9aQYK7s9S1Y8QTSWgx7P8ZxV", "tLWa3XxeFvyx8wOT4", "wILb6N7ReXeeP8cmU", "dyBLf42uqj"};
    public final /* synthetic */ C0557De A00;

    public SurfaceHolderCallbackC1050Wt(C0557De c0557De) {
        this.A00 = c0557De;
    }

    @Override // com.facebook.ads.redexgen.X.AM
    public final void AAG(String str, long j10, long j11) {
        Iterator it = this.A00.A0I.iterator();
        while (it.hasNext()) {
            ((AM) it.next()).AAG(str, j10, j11);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AM
    public final void AAH(C0507Ap c0507Ap) {
        for (AM am : this.A00.A0I) {
            String[] strArr = A01;
            if (strArr[1].length() != strArr[6].length()) {
                throw new RuntimeException();
            }
            A01[4] = "5uZ3F86UAJ67QZD2oUJwcWpEFJTFqeup";
            am.AAH(c0507Ap);
        }
        this.A00.A06 = null;
        this.A00.A09 = null;
        this.A00.A01 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.AM
    public final void AAI(C0507Ap c0507Ap) {
        this.A00.A09 = c0507Ap;
        Iterator it = this.A00.A0I.iterator();
        while (it.hasNext()) {
            ((AM) it.next()).AAI(c0507Ap);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AM
    public final void AAJ(Format format) {
        this.A00.A06 = format;
        Iterator it = this.A00.A0I.iterator();
        while (it.hasNext()) {
            ((AM) it.next()).AAJ(format);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AM
    public final void AAK(int i10) {
        this.A00.A01 = i10;
        Iterator it = this.A00.A0I.iterator();
        while (it.hasNext()) {
            ((AM) it.next()).AAK(i10);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AM
    public final void AAL(int i10, long j10, long j11) {
        Iterator it = this.A00.A0I.iterator();
        while (it.hasNext()) {
            ((AM) it.next()).AAL(i10, j10, j11);
        }
    }

    @Override // com.facebook.ads.redexgen.X.FU
    public final void AAf(List<FQ> list) {
        this.A00.A0C = list;
        Iterator it = this.A00.A0K.iterator();
        while (it.hasNext()) {
            ((FU) it.next()).AAf(list);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IG
    public final void AAr(int i10, long j10) {
        Iterator it = this.A00.A0L.iterator();
        while (it.hasNext()) {
            ((IG) it.next()).AAr(i10, j10);
        }
    }

    @Override // com.facebook.ads.redexgen.X.DC
    public final void ABl(Metadata metadata) {
        Iterator it = this.A00.A0J.iterator();
        while (it.hasNext()) {
            ((DC) it.next()).ABl(metadata);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IG
    public final void ACL(Surface surface) {
        if (this.A00.A03 == surface) {
            Iterator it = this.A00.A0M.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        Iterator it2 = this.A00.A0L.iterator();
        while (it2.hasNext()) {
            ((IG) it2.next()).ACL(surface);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IG
    public final void ACw(String str, long j10, long j11) {
        Iterator it = this.A00.A0L.iterator();
        while (it.hasNext()) {
            ((IG) it.next()).ACw(str, j10, j11);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IG
    public final void ACx(C0507Ap c0507Ap) {
        Iterator it = this.A00.A0L.iterator();
        while (it.hasNext()) {
            ((IG) it.next()).ACx(c0507Ap);
        }
        this.A00.A07 = null;
        String[] strArr = A01;
        if (strArr[1].length() != strArr[6].length()) {
            throw new RuntimeException();
        }
        A01[0] = "zG8NefRqMKYqbgzRufdCrC4W5rqrDhRZ";
        this.A00.A0A = null;
    }

    @Override // com.facebook.ads.redexgen.X.IG
    public final void ACy(C0507Ap c0507Ap) {
        this.A00.A0A = c0507Ap;
        Iterator it = this.A00.A0L.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A01[0].charAt(5) == '7') {
                throw new RuntimeException();
            }
            A01[4] = "B3QwduSxUwudXX0SLqqw26pCzLpqq2sU";
            if (zHasNext) {
                ((IG) it.next()).ACy(c0507Ap);
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.IG
    public final void AD3(Format format) {
        this.A00.A07 = format;
        Iterator it = this.A00.A0L.iterator();
        while (it.hasNext()) {
            ((IG) it.next()).AD3(format);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IG
    public final void AD9(int i10, int i11, int i12, float f10) {
        Iterator it = this.A00.A0M.iterator();
        while (it.hasNext()) {
            ((I7) it.next()).AD9(i10, i11, i12, f10);
        }
        Iterator it2 = this.A00.A0L.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            String[] strArr = A01;
            if (strArr[3].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            A01[4] = "2vUTxC8fdDWhhRkArIujhTo4qLvFXYNt";
            if (zHasNext) {
                ((IG) it2.next()).AD9(i10, i11, i12, f10);
            } else {
                return;
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        this.A00.A0G(new Surface(surfaceTexture), true);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.A00.A0G(null, true);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.A00.A0G(surfaceHolder.getSurface(), false);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.A00.A0G(null, false);
    }
}
