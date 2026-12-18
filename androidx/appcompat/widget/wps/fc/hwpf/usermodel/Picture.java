package androidx.appcompat.widget.wps.fc.hwpf.usermodel;

import alldocumentreader.office.viewer.filereader.utils.d;
import androidx.appcompat.widget.wps.fc.hwpf.model.PictureDescriptor;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.zip.InflaterInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class Picture extends PictureDescriptor {
    public static final byte[] COMPRESSED1;
    public static final byte[] COMPRESSED2;

    @Deprecated
    public static final byte[] EMF;
    public static final byte[] IHDR;
    static final int MFPMM_OFFSET = 6;
    static final int PICF_OFFSET = 0;
    static final int PICF_SHAPE_OFFSET = 14;
    static final int PICT_HEADER_OFFSET = 4;
    private static final int PRELOADDATA_LENGTH = 128;

    @Deprecated
    public static final byte[] TIFF;

    @Deprecated
    public static final byte[] TIFF1;
    static final int UNKNOWN_HEADER_SIZE = 73;

    @Deprecated
    public static final byte[] WMF1;

    @Deprecated
    public static final byte[] WMF2;
    private byte[] _dataStream;
    private byte[] content;
    private int dataBlockSize;
    private int dataBlockStartOfsset;
    private int height;
    private int pictureBytesStartOffset;
    private byte[] preloadRawContent;
    private byte[] rawContent;
    private int size;
    private String tempFilePath;
    private String tempPath;
    private int width;

    @Deprecated
    public static final byte[] GIF = PictureType.GIF.getSignatures()[0];

    @Deprecated
    public static final byte[] PNG = PictureType.PNG.getSignatures()[0];

    @Deprecated
    public static final byte[] JPG = PictureType.JPEG.getSignatures()[0];

    @Deprecated
    public static final byte[] BMP = PictureType.BMP.getSignatures()[0];

    /* JADX INFO: renamed from: androidx.appcompat.widget.wps.fc.hwpf.usermodel.Picture$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$appcompat$widget$wps$fc$hwpf$usermodel$PictureType;

        static {
            int[] iArr = new int[PictureType.values().length];
            $SwitchMap$androidx$appcompat$widget$wps$fc$hwpf$usermodel$PictureType = iArr;
            try {
                iArr[PictureType.JPEG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$androidx$appcompat$widget$wps$fc$hwpf$usermodel$PictureType[PictureType.PNG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        PictureType pictureType = PictureType.TIFF;
        TIFF = pictureType.getSignatures()[0];
        TIFF1 = pictureType.getSignatures()[1];
        EMF = PictureType.EMF.getSignatures()[0];
        PictureType pictureType2 = PictureType.WMF;
        WMF1 = pictureType2.getSignatures()[0];
        WMF2 = pictureType2.getSignatures()[1];
        IHDR = new byte[]{Field.TOA, Field.NOTEREF, Field.INCLUDETEXT, 82};
        COMPRESSED1 = new byte[]{-2, 120, -38};
        COMPRESSED2 = new byte[]{-2, 120, -100};
    }

    public Picture(String str, int i10, byte[] bArr, boolean z10) throws Exception {
        super(bArr, i10);
        this.height = -1;
        this.width = -1;
        this._dataStream = bArr;
        this.dataBlockStartOfsset = i10;
        int i11 = LittleEndian.getInt(bArr, i10);
        this.dataBlockSize = i11;
        int pictureBytesStartOffset = getPictureBytesStartOffset(i10, bArr, i11);
        this.pictureBytesStartOffset = pictureBytesStartOffset;
        int i12 = this.dataBlockSize - (pictureBytesStartOffset - i10);
        this.size = i12;
        if (i12 < 0) {
            throw new Exception("picture size is wrong");
        }
        if (z10) {
            fillImageContent();
        }
        this.tempPath = str;
    }

    public Picture(byte[] bArr) {
        this.height = -1;
        this.width = -1;
        this._dataStream = bArr;
        this.dataBlockStartOfsset = 0;
        this.dataBlockSize = bArr.length;
        this.pictureBytesStartOffset = 0;
        this.size = bArr.length;
    }

    private void fillImageContent() {
        String absolutePath;
        byte[] bArr = this.content;
        if (bArr != null && bArr.length > 0) {
            return;
        }
        byte[] preLoadRawContent = getPreLoadRawContent();
        this.content = preLoadRawContent;
        int i10 = this.pictureBytesStartOffset;
        int i11 = this.size;
        if (!matchSignature(preLoadRawContent, COMPRESSED1, 32) && !matchSignature(preLoadRawContent, COMPRESSED2, 32)) {
            try {
                InflaterInputStream inflaterInputStream = new InflaterInputStream(new ByteArrayInputStream(this._dataStream, this.pictureBytesStartOffset + 33, this.size - 33));
                byte[] bArr2 = new byte[128];
                inflaterInputStream.read(bArr2);
                String extension = PictureType.findMatchingType(bArr2).getExtension();
                if ("wmf".equalsIgnoreCase(extension) || "emf".equalsIgnoreCase(extension)) {
                    this.content = bArr2;
                    File file = new File(this.tempPath + File.separator + System.currentTimeMillis() + ".tmp");
                    file.createNewFile();
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    fileOutputStream.write(bArr2);
                    byte[] bArr3 = new byte[4096];
                    while (true) {
                        int i12 = inflaterInputStream.read(bArr3);
                        if (i12 <= 0) {
                            break;
                        } else {
                            fileOutputStream.write(bArr3, 0, i12);
                        }
                    }
                    fileOutputStream.close();
                    absolutePath = file.getAbsolutePath();
                } else {
                    absolutePath = writeTempFile(this._dataStream, i10, i11);
                }
                this.tempFilePath = absolutePath;
                inflaterInputStream.close();
                return;
            } catch (Exception unused) {
                this.tempFilePath = writeTempFile(this._dataStream, i10, i11);
                return;
            }
        }
        try {
            InflaterInputStream inflaterInputStream2 = new InflaterInputStream(new ByteArrayInputStream(this._dataStream, this.pictureBytesStartOffset + 33, this.size - 33));
            this.tempFilePath = this.tempPath + File.separator + String.valueOf(System.currentTimeMillis()) + ".tmp";
            File file2 = new File(this.tempFilePath);
            file2.createNewFile();
            FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
            byte[] bArr4 = new byte[4096];
            boolean z10 = false;
            while (true) {
                int i13 = inflaterInputStream2.read(bArr4);
                if (i13 <= 0) {
                    fileOutputStream2.close();
                    return;
                }
                if (!z10) {
                    byte[] bArr5 = new byte[i13];
                    this.content = bArr5;
                    System.arraycopy(bArr4, 0, bArr5, 0, i13);
                    z10 = true;
                }
                fileOutputStream2.write(bArr4, 0, i13);
            }
        } catch (Exception unused2) {
        }
    }

    private void fillJPGWidthHeight() {
        byte[] bArr;
        byte b10;
        byte b11;
        int i10 = this.pictureBytesStartOffset;
        int bigEndianShort = i10 + 2;
        byte[] bArr2 = this._dataStream;
        byte b12 = bArr2[bigEndianShort];
        byte b13 = bArr2[bigEndianShort + 1];
        int i11 = i10 + this.size;
        while (true) {
            int i12 = i11 - 1;
            if (bigEndianShort >= i12) {
                return;
            }
            do {
                bArr = this._dataStream;
                b10 = bArr[bigEndianShort];
                b11 = bArr[bigEndianShort + 1];
                bigEndianShort += 2;
                if (b10 == -1) {
                    break;
                }
            } while (bigEndianShort < i12);
            if (b10 != -1 || bigEndianShort >= i12) {
                bigEndianShort++;
            } else {
                if (b11 == -39 || b11 == -38) {
                    return;
                }
                if ((b11 & 240) == 192 && b11 != -60 && b11 != -56 && b11 != -52) {
                    int i13 = bigEndianShort + 5;
                    this.height = getBigEndianShort(bArr, i13);
                    this.width = getBigEndianShort(this._dataStream, i13 + 2);
                    return;
                }
                int i14 = bigEndianShort + 1 + 1;
                bigEndianShort = i14 + getBigEndianShort(bArr, i14);
            }
        }
    }

    private void fillPNGWidthHeight() {
        int length = this.pictureBytesStartOffset + PNG.length + 4;
        if (matchSignature(this._dataStream, IHDR, length)) {
            int i10 = length + 4;
            this.width = getBigEndianInt(this._dataStream, i10);
            this.height = getBigEndianInt(this._dataStream, i10 + 4);
        }
    }

    private void fillPreloadRawImageContent() {
        byte[] bArr = this.preloadRawContent;
        if (bArr == null || bArr.length <= 0) {
            byte[] bArr2 = new byte[Math.min(this.size, 128)];
            this.preloadRawContent = bArr2;
            try {
                System.arraycopy(this._dataStream, this.pictureBytesStartOffset, bArr2, 0, bArr2.length);
            } catch (Exception unused) {
            }
        }
    }

    private void fillRawImageContent() {
        byte[] bArr = this.rawContent;
        if (bArr == null || bArr.length <= 0) {
            int i10 = this.size;
            byte[] bArr2 = new byte[i10];
            this.rawContent = bArr2;
            try {
                System.arraycopy(this._dataStream, this.pictureBytesStartOffset, bArr2, 0, i10);
            } catch (Exception unused) {
            }
        }
    }

    private void fillWidthHeight() {
        int i10 = AnonymousClass1.$SwitchMap$androidx$appcompat$widget$wps$fc$hwpf$usermodel$PictureType[suggestPictureType().ordinal()];
        if (i10 == 1) {
            fillJPGWidthHeight();
        } else {
            if (i10 != 2) {
                return;
            }
            fillPNGWidthHeight();
        }
    }

    private static int getBigEndianInt(byte[] bArr, int i10) {
        return ((bArr[i10] & 255) << 24) + ((bArr[i10 + 1] & 255) << 16) + ((bArr[i10 + 2] & 255) << 8) + (bArr[i10 + 3] & 255);
    }

    private static int getBigEndianShort(byte[] bArr, int i10) {
        return ((bArr[i10] & 255) << 8) + (bArr[i10 + 1] & 255);
    }

    private static int getPictureBytesStartOffset(int i10, byte[] bArr, int i11) {
        int i12 = i11 + i10;
        int i13 = i10 + 4;
        int unsignedByte = LittleEndian.getShort(bArr, i13) + 4;
        if (LittleEndian.getShort(bArr, i13 + 2) == 102) {
            unsignedByte += LittleEndian.getUnsignedByte(bArr, unsignedByte) + 1;
        }
        int i14 = LittleEndian.getInt(bArr, i10 + unsignedByte) + unsignedByte;
        if (i14 < i12) {
            unsignedByte = i14;
        }
        int i15 = unsignedByte + 73 + i10;
        return i15 >= i12 ? i15 - 73 : i15;
    }

    private static boolean matchSignature(byte[] bArr, byte[] bArr2, int i10) {
        boolean z10 = i10 < bArr.length;
        int i11 = 0;
        while (true) {
            int i12 = i11 + i10;
            if (i12 >= bArr.length || i11 >= bArr2.length) {
                break;
            }
            if (bArr[i12] != bArr2[i11]) {
                return false;
            }
            i11++;
        }
        return z10;
    }

    private String writeTempFile(byte[] bArr, int i10, int i11) {
        String str = String.valueOf(System.currentTimeMillis()) + ".tmp";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.tempPath);
        File file = new File(d.e(sb2, File.separator, str));
        try {
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(bArr, i10, i11);
            fileOutputStream.close();
        } catch (Exception unused) {
        }
        return file.getAbsolutePath();
    }

    @Deprecated
    public int getAspectRatioX() {
        return this.mx / 10;
    }

    @Deprecated
    public int getAspectRatioY() {
        return this.my / 10;
    }

    public byte[] getContent() {
        fillImageContent();
        return this.content;
    }

    public float getDxaCropLeft() {
        return this.dxaCropLeft;
    }

    public float getDxaCropRight() {
        return this.dxaCropRight;
    }

    public int getDxaGoal() {
        return this.dxaGoal;
    }

    public float getDyaCropBottom() {
        return this.dyaCropBottom;
    }

    public float getDyaCropTop() {
        return this.dyaCropTop;
    }

    public int getDyaGoal() {
        return this.dyaGoal;
    }

    public int getHeight() {
        if (this.height == -1) {
            fillWidthHeight();
        }
        return this.height;
    }

    public int getHorizontalScalingFactor() {
        return this.mx;
    }

    public String getMimeType() {
        return suggestPictureType().getMime();
    }

    public byte[] getPreLoadRawContent() {
        fillPreloadRawImageContent();
        return this.preloadRawContent;
    }

    public byte[] getRawContent() {
        fillRawImageContent();
        return this.rawContent;
    }

    public int getSize() {
        return this.size;
    }

    public int getStartOffset() {
        return this.dataBlockStartOfsset;
    }

    public String getTempFilePath() {
        return this.tempFilePath;
    }

    public int getVerticalScalingFactor() {
        return this.my;
    }

    public int getWidth() {
        if (this.width == -1) {
            fillWidthHeight();
        }
        return this.width;
    }

    public void setTempFilePath(String str) {
        this.tempFilePath = str;
    }

    public String suggestFileExtension() {
        return suggestPictureType().getExtension();
    }

    public String suggestFullFileName() {
        String strSuggestFileExtension = suggestFileExtension();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Integer.toHexString(this.dataBlockStartOfsset));
        sb2.append(strSuggestFileExtension.length() > 0 ? ".".concat(strSuggestFileExtension) : "");
        return sb2.toString();
    }

    public PictureType suggestPictureType() {
        return PictureType.findMatchingType(getContent());
    }
}
