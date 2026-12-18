package e3;

import androidx.appcompat.widget.wps.fc.hpsf.Variant;
import androidx.appcompat.widget.wps.java.awt.Dimension;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rectangle f10522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rectangle f10523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10524c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10528h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f10529i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f10530j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Dimension f10531k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Dimension f10532l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Dimension f10533m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f10534n;

    static {
        new Dimension(320, 240);
    }

    public a(c cVar) throws EOFException {
        cVar.m();
        int iM = (int) cVar.m();
        this.f10522a = cVar.M();
        this.f10523b = cVar.M();
        this.f10524c = new String(cVar.u(4));
        int iM2 = (int) cVar.m();
        this.d = iM2 >> 16;
        this.f10525e = iM2 & Variant.VT_ILLEGAL;
        this.f10526f = (int) cVar.m();
        this.f10527g = (int) cVar.m();
        this.f10528h = cVar.readUnsignedShort();
        cVar.readUnsignedShort();
        int iM3 = (int) cVar.m();
        int iM4 = (int) cVar.m();
        this.f10530j = (int) cVar.m();
        this.f10531k = cVar.N();
        this.f10532l = cVar.N();
        int i10 = 88;
        if (iM4 > 88) {
            cVar.m();
            cVar.m();
            this.f10534n = ((int) cVar.m()) != 0;
            i10 = 100;
            if (iM4 > 100) {
                this.f10533m = cVar.N();
                i10 = 108;
            }
        }
        if (i10 < iM4) {
            cVar.skipBytes(iM4 - i10);
        } else {
            iM4 = i10;
        }
        this.f10529i = cVar.P(iM3);
        int i11 = (iM3 * 2) + iM4;
        if (i11 < iM) {
            cVar.skipBytes(iM - i11);
        }
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("EMF Header\n  bounds: ");
        stringBuffer.append(this.f10522a);
        stringBuffer.append("\n  frame: ");
        stringBuffer.append(this.f10523b);
        stringBuffer.append("\n  signature: ");
        stringBuffer.append(this.f10524c);
        stringBuffer.append("\n  versionMajor: ");
        stringBuffer.append(this.d);
        stringBuffer.append("\n  versionMinor: ");
        stringBuffer.append(this.f10525e);
        stringBuffer.append("\n  #bytes: ");
        stringBuffer.append(this.f10526f);
        stringBuffer.append("\n  #records: ");
        stringBuffer.append(this.f10527g);
        stringBuffer.append("\n  #handles: ");
        stringBuffer.append(this.f10528h);
        stringBuffer.append("\n  description: ");
        stringBuffer.append(this.f10529i);
        stringBuffer.append("\n  #palEntries: ");
        stringBuffer.append(this.f10530j);
        stringBuffer.append("\n  device: ");
        stringBuffer.append(this.f10531k);
        stringBuffer.append("\n  millimeters: ");
        stringBuffer.append(this.f10532l);
        stringBuffer.append("\n  openGL: ");
        stringBuffer.append(this.f10534n);
        stringBuffer.append("\n  micrometers: ");
        stringBuffer.append(this.f10533m);
        return stringBuffer.toString();
    }
}
