package e3;

import android.graphics.Point;
import androidx.appcompat.widget.wps.fc.codec.CharEncoding;
import androidx.appcompat.widget.wps.java.awt.Color;
import androidx.appcompat.widget.wps.java.awt.Dimension;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.java.awt.geom.AffineTransform;
import java.io.EOFException;
import java.io.FileInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class c extends g3.e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f10535k;

    public c(FileInputStream fileInputStream) {
        super(fileInputStream, new h2.c(0));
    }

    public final Color D() throws EOFException {
        Color color = new Color(readUnsignedByte(), readUnsignedByte(), readUnsignedByte());
        readByte();
        return color;
    }

    public final Point G() {
        return new Point(readInt(), readInt());
    }

    public final Point[] I(int i10) {
        Point[] pointArr = new Point[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            pointArr[i11] = G();
        }
        return pointArr;
    }

    public final Point[] J(int i10) {
        Point[] pointArr = new Point[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            pointArr[i11] = new Point(readShort(), readShort());
        }
        return pointArr;
    }

    public final Rectangle M() throws EOFException {
        int i10 = readInt();
        int i11 = readInt();
        return new Rectangle(i10, i11, readInt() - i10, readInt() - i11);
    }

    public final Dimension N() {
        return new Dimension(readInt(), readInt());
    }

    public final String P(int i10) throws EOFException {
        int i11 = i10 * 2;
        byte[] bArrB = b(i11);
        for (int i12 = 0; i12 < i11; i12 += 2) {
            if (bArrB[i12] == 0 && bArrB[i12 + 1] == 0) {
                i11 = i12;
                break;
            }
        }
        return new String(bArrB, 0, i11, CharEncoding.UTF_16LE);
    }

    public final AffineTransform R() {
        return new AffineTransform(readFloat(), readFloat(), readFloat(), readFloat(), readFloat(), readFloat());
    }

    public final byte[] u(int i10) {
        byte[] bArr = new byte[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[i11] = readByte();
        }
        return bArr;
    }
}
