package androidx.appcompat.widget.wps.fc.hslf.blip;

import androidx.appcompat.widget.wps.fc.hslf.exceptions.HSLFException;
import androidx.appcompat.widget.wps.fc.hslf.usermodel.PictureData;
import androidx.appcompat.widget.wps.java.awt.Dimension;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.InflaterInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class EMF extends Metafile {
    @Override // androidx.appcompat.widget.wps.fc.hslf.usermodel.PictureData
    public byte[] getData() {
        try {
            byte[] rawData = getRawData();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(rawData);
            byteArrayInputStream.skip(8L);
            Metafile.Header header = new Metafile.Header();
            header.read(rawData, 16);
            byteArrayInputStream.skip(header.getSize() + 16);
            InflaterInputStream inflaterInputStream = new InflaterInputStream(byteArrayInputStream);
            byte[] bArr = new byte[4096];
            while (true) {
                int i10 = inflaterInputStream.read(bArr);
                if (i10 < 0) {
                    inflaterInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        } catch (IOException e4) {
            throw new HSLFException(e4);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.usermodel.PictureData
    public int getSignature() {
        return 15680;
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.usermodel.PictureData
    public int getType() {
        return 2;
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.usermodel.PictureData
    public void setData(byte[] bArr) throws IOException {
        byte[] bArrCompress = compress(bArr, 0, bArr.length);
        Metafile.Header header = new Metafile.Header();
        header.wmfsize = bArr.length;
        Rectangle rectangle = new Rectangle(0, 0, 200, 200);
        header.bounds = rectangle;
        header.size = new Dimension(rectangle.width * 12700, rectangle.height * 12700);
        header.zipsize = bArrCompress.length;
        byte[] checksum = PictureData.getChecksum(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(checksum);
        header.write(byteArrayOutputStream);
        byteArrayOutputStream.write(bArrCompress);
        setRawData(byteArrayOutputStream.toByteArray());
    }
}
