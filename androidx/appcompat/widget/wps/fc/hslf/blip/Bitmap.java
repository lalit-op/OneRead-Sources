package androidx.appcompat.widget.wps.fc.hslf.blip;

import androidx.appcompat.widget.wps.fc.hslf.usermodel.PictureData;

/* JADX INFO: loaded from: classes.dex */
public abstract class Bitmap extends PictureData {
    @Override // androidx.appcompat.widget.wps.fc.hslf.usermodel.PictureData
    public byte[] getData() {
        byte[] rawData = getRawData();
        int length = rawData.length - 17;
        byte[] bArr = new byte[length];
        System.arraycopy(rawData, 17, bArr, 0, length);
        return bArr;
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.usermodel.PictureData
    public void setData(byte[] bArr) {
    }
}
