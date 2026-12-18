package t4;

import a.j;
import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.codec.CharEncoding;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final String[] F;
    public static final int[] G;
    public static final byte[] H;
    public static final d I;
    public static final d[][] J;
    public static final d[] K;
    public static final HashMap<Integer, d>[] L;
    public static final HashMap<String, d>[] M;
    public static final HashSet<String> N;
    public static final HashMap<Integer, Integer> O;
    public static final Charset P;
    public static final byte[] Q;
    public static final byte[] R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FileDescriptor f16229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AssetManager.AssetInputStream f16230c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap<String, c>[] f16231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f16232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteOrder f16233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f16234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16235i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16236j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f16237k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f16238l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f16239m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final boolean f16217n = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final List<Integer> f16218o = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final List<Integer> f16219p = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f16220q = {8, 8, 8};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f16221r = {8};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final byte[] f16222s = {-1, -40, -1};
    public static final byte[] t = {102, 116, 121, 112};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final byte[] f16223u = {109, 105, 102, Field.EQ};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final byte[] f16224v = {104, 101, 105, 99};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final byte[] f16225w = {Field.AUTOTEXT, 76, Field.AUTOTEXTLIST, 77, 80, 0};
    public static final byte[] x = {Field.AUTOTEXT, 76, Field.AUTOTEXTLIST, 77, 80, Field.DOCPROPERTY, Field.FORMDROPDOWN, 0, Field.TOA, Field.TOA};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final byte[] f16226y = {-119, 80, 78, Field.FORMCHECKBOX, 13, 10, 26, 10};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final byte[] f16227z = {101, Field.HYPERLINK, Field.TOA, 102};
    public static final byte[] A = {Field.TOA, Field.NOTEREF, Field.INCLUDETEXT, 82};
    public static final byte[] B = {Field.TOA, Field.FILESIZE, 78, Field.INCLUDETEXT};
    public static final byte[] C = {82, Field.TOA, Field.FORMTEXT, Field.FORMTEXT};
    public static final byte[] D = {Field.CONTROL, Field.FILESIZE, Field.SECTIONPAGES, 80};
    public static final byte[] E = {Field.FILESIZE, Field.HYPERLINK, Field.TOA, Field.FORMTEXT};

    /* JADX INFO: renamed from: t4.a$a, reason: collision with other inner class name */
    public class C0199a extends MediaDataSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f16240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b f16241b;

        public C0199a(b bVar) {
            this.f16241b = bVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // android.media.MediaDataSource
        public final long getSize() {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public final int readAt(long j10, byte[] bArr, int i10, int i11) {
            if (i11 == 0) {
                return 0;
            }
            if (j10 < 0) {
                return -1;
            }
            try {
                long j11 = this.f16240a;
                if (j11 != j10) {
                    if (j11 >= 0 && j10 >= j11 + ((long) this.f16241b.available())) {
                        return -1;
                    }
                    this.f16241b.a(j10);
                    this.f16240a = j10;
                }
                if (i11 > this.f16241b.available()) {
                    i11 = this.f16241b.available();
                }
                int i12 = this.f16241b.read(bArr, i10, i11);
                if (i12 >= 0) {
                    this.f16240a += (long) i12;
                    return i12;
                }
            } catch (IOException unused) {
            }
            this.f16240a = -1L;
            return -1;
        }
    }

    public static class b extends InputStream implements DataInput {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final ByteOrder f16242e = ByteOrder.LITTLE_ENDIAN;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final ByteOrder f16243f = ByteOrder.BIG_ENDIAN;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final DataInputStream f16244a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ByteOrder f16245b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f16246c;
        public int d;

        public b(InputStream inputStream) throws IOException {
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            this.f16245b = byteOrder;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f16244a = dataInputStream;
            int iAvailable = dataInputStream.available();
            this.f16246c = iAvailable;
            this.d = 0;
            dataInputStream.mark(iAvailable);
            this.f16245b = byteOrder;
        }

        public b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr));
        }

        public final void a(long j10) throws IOException {
            int i10 = this.d;
            if (i10 > j10) {
                this.d = 0;
                DataInputStream dataInputStream = this.f16244a;
                dataInputStream.reset();
                dataInputStream.mark(this.f16246c);
            } else {
                j10 -= (long) i10;
            }
            int i11 = (int) j10;
            if (skipBytes(i11) != i11) {
                throw new IOException("Couldn't seek up to the byteCount");
            }
        }

        @Override // java.io.InputStream
        public final int available() {
            return this.f16244a.available();
        }

        @Override // java.io.InputStream
        public final int read() {
            this.d++;
            return this.f16244a.read();
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f16244a.read(bArr, i10, i11);
            this.d += i12;
            return i12;
        }

        @Override // java.io.DataInput
        public final boolean readBoolean() {
            this.d++;
            return this.f16244a.readBoolean();
        }

        @Override // java.io.DataInput
        public final byte readByte() throws IOException {
            int i10 = this.d + 1;
            this.d = i10;
            if (i10 > this.f16246c) {
                throw new EOFException();
            }
            int i11 = this.f16244a.read();
            if (i11 >= 0) {
                return (byte) i11;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public final char readChar() {
            this.d += 2;
            return this.f16244a.readChar();
        }

        @Override // java.io.DataInput
        public final double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public final float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public final void readFully(byte[] bArr) throws IOException {
            int length = this.d + bArr.length;
            this.d = length;
            if (length > this.f16246c) {
                throw new EOFException();
            }
            if (this.f16244a.read(bArr, 0, bArr.length) != bArr.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public final void readFully(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.d + i11;
            this.d = i12;
            if (i12 > this.f16246c) {
                throw new EOFException();
            }
            if (this.f16244a.read(bArr, i10, i11) != i11) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public final int readInt() throws IOException {
            int i10 = this.d + 4;
            this.d = i10;
            if (i10 > this.f16246c) {
                throw new EOFException();
            }
            DataInputStream dataInputStream = this.f16244a;
            int i11 = dataInputStream.read();
            int i12 = dataInputStream.read();
            int i13 = dataInputStream.read();
            int i14 = dataInputStream.read();
            if ((i11 | i12 | i13 | i14) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f16245b;
            if (byteOrder == f16242e) {
                return (i14 << 24) + (i13 << 16) + (i12 << 8) + i11;
            }
            if (byteOrder == f16243f) {
                return (i11 << 24) + (i12 << 16) + (i13 << 8) + i14;
            }
            throw new IOException("Invalid byte order: " + this.f16245b);
        }

        @Override // java.io.DataInput
        public final String readLine() {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public final long readLong() throws IOException {
            int i10 = this.d + 8;
            this.d = i10;
            if (i10 > this.f16246c) {
                throw new EOFException();
            }
            DataInputStream dataInputStream = this.f16244a;
            int i11 = dataInputStream.read();
            int i12 = dataInputStream.read();
            int i13 = dataInputStream.read();
            int i14 = dataInputStream.read();
            int i15 = dataInputStream.read();
            int i16 = dataInputStream.read();
            int i17 = dataInputStream.read();
            int i18 = dataInputStream.read();
            if ((i11 | i12 | i13 | i14 | i15 | i16 | i17 | i18) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f16245b;
            if (byteOrder == f16242e) {
                return (((long) i18) << 56) + (((long) i17) << 48) + (((long) i16) << 40) + (((long) i15) << 32) + (((long) i14) << 24) + (((long) i13) << 16) + (((long) i12) << 8) + ((long) i11);
            }
            if (byteOrder == f16243f) {
                return (((long) i11) << 56) + (((long) i12) << 48) + (((long) i13) << 40) + (((long) i14) << 32) + (((long) i15) << 24) + (((long) i16) << 16) + (((long) i17) << 8) + ((long) i18);
            }
            throw new IOException("Invalid byte order: " + this.f16245b);
        }

        @Override // java.io.DataInput
        public final short readShort() throws IOException {
            int i10 = this.d + 2;
            this.d = i10;
            if (i10 > this.f16246c) {
                throw new EOFException();
            }
            DataInputStream dataInputStream = this.f16244a;
            int i11 = dataInputStream.read();
            int i12 = dataInputStream.read();
            if ((i11 | i12) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f16245b;
            if (byteOrder == f16242e) {
                return (short) ((i12 << 8) + i11);
            }
            if (byteOrder == f16243f) {
                return (short) ((i11 << 8) + i12);
            }
            throw new IOException("Invalid byte order: " + this.f16245b);
        }

        @Override // java.io.DataInput
        public final String readUTF() {
            this.d += 2;
            return this.f16244a.readUTF();
        }

        @Override // java.io.DataInput
        public final int readUnsignedByte() {
            this.d++;
            return this.f16244a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public final int readUnsignedShort() throws IOException {
            int i10 = this.d + 2;
            this.d = i10;
            if (i10 > this.f16246c) {
                throw new EOFException();
            }
            DataInputStream dataInputStream = this.f16244a;
            int i11 = dataInputStream.read();
            int i12 = dataInputStream.read();
            if ((i11 | i12) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f16245b;
            if (byteOrder == f16242e) {
                return (i12 << 8) + i11;
            }
            if (byteOrder == f16243f) {
                return (i11 << 8) + i12;
            }
            throw new IOException("Invalid byte order: " + this.f16245b);
        }

        @Override // java.io.DataInput
        public final int skipBytes(int i10) {
            int iMin = Math.min(i10, this.f16246c - this.d);
            int iSkipBytes = 0;
            while (iSkipBytes < iMin) {
                iSkipBytes += this.f16244a.skipBytes(iMin - iSkipBytes);
            }
            this.d += iSkipBytes;
            return iSkipBytes;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f16247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f16248b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f16249c;

        public c(int i10, int i11, byte[] bArr) {
            this(bArr, i10, i11);
        }

        public c(byte[] bArr, int i10, int i11) {
            this.f16247a = i10;
            this.f16248b = i11;
            this.f16249c = bArr;
        }

        public static c a(String str) {
            byte[] bytes = str.concat("\u0000").getBytes(a.P);
            return new c(bytes, 2, bytes.length);
        }

        public static c b(long j10, ByteOrder byteOrder) {
            long[] jArr = {j10};
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.G[4] * 1]);
            byteBufferWrap.order(byteOrder);
            byteBufferWrap.putInt((int) jArr[0]);
            return new c(4, 1, byteBufferWrap.array());
        }

        public static c c(e eVar, ByteOrder byteOrder) {
            e[] eVarArr = {eVar};
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.G[5] * 1]);
            byteBufferWrap.order(byteOrder);
            e eVar2 = eVarArr[0];
            byteBufferWrap.putInt((int) eVar2.f16253a);
            byteBufferWrap.putInt((int) eVar2.f16254b);
            return new c(5, 1, byteBufferWrap.array());
        }

        public static c d(int i10, ByteOrder byteOrder) {
            int[] iArr = {i10};
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.G[3] * 1]);
            byteBufferWrap.order(byteOrder);
            byteBufferWrap.putShort((short) iArr[0]);
            return new c(3, 1, byteBufferWrap.array());
        }

        public final double e(ByteOrder byteOrder) throws Throwable {
            Object objH = h(byteOrder);
            if (objH == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objH instanceof String) {
                return Double.parseDouble((String) objH);
            }
            if (objH instanceof long[]) {
                long[] jArr = (long[]) objH;
                if (jArr.length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objH instanceof int[]) {
                int[] iArr = (int[]) objH;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objH instanceof double[]) {
                double[] dArr = (double[]) objH;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objH instanceof e[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            e[] eVarArr = (e[]) objH;
            if (eVarArr.length != 1) {
                throw new NumberFormatException("There are more than one component");
            }
            e eVar = eVarArr[0];
            return eVar.f16253a / eVar.f16254b;
        }

        public final int f(ByteOrder byteOrder) throws Throwable {
            Object objH = h(byteOrder);
            if (objH == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objH instanceof String) {
                return Integer.parseInt((String) objH);
            }
            if (objH instanceof long[]) {
                long[] jArr = (long[]) objH;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objH instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objH;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public final String g(ByteOrder byteOrder) throws Throwable {
            Object objH = h(byteOrder);
            if (objH == null) {
                return null;
            }
            if (objH instanceof String) {
                return (String) objH;
            }
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            if (objH instanceof long[]) {
                long[] jArr = (long[]) objH;
                while (i10 < jArr.length) {
                    sb2.append(jArr[i10]);
                    i10++;
                    if (i10 != jArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objH instanceof int[]) {
                int[] iArr = (int[]) objH;
                while (i10 < iArr.length) {
                    sb2.append(iArr[i10]);
                    i10++;
                    if (i10 != iArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (objH instanceof double[]) {
                double[] dArr = (double[]) objH;
                while (i10 < dArr.length) {
                    sb2.append(dArr[i10]);
                    i10++;
                    if (i10 != dArr.length) {
                        sb2.append(",");
                    }
                }
                return sb2.toString();
            }
            if (!(objH instanceof e[])) {
                return null;
            }
            e[] eVarArr = (e[]) objH;
            while (i10 < eVarArr.length) {
                sb2.append(eVarArr[i10].f16253a);
                sb2.append('/');
                sb2.append(eVarArr[i10].f16254b);
                i10++;
                if (i10 != eVarArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }

        /* JADX WARN: Code duplicated, block: B:174:0x017f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Not initialized variable reg: 4, insn: 0x0167: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:360), block:B:132:0x0167 */
        /* JADX WARN: Type inference failed for: r15v23, types: [int[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r15v24, types: [java.io.Serializable, long[]] */
        /* JADX WARN: Type inference failed for: r15v25, types: [java.io.Serializable, t4.a$e[]] */
        /* JADX WARN: Type inference failed for: r15v26, types: [int[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r15v27, types: [int[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r15v28, types: [java.io.Serializable, t4.a$e[]] */
        /* JADX WARN: Type inference failed for: r15v29, types: [double[], java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r15v30, types: [double[], java.io.Serializable] */
        public final Serializable h(ByteOrder byteOrder) throws Throwable {
            b bVar;
            InputStream inputStream;
            byte b10;
            byte[] bArr;
            byte[] bArr2 = this.f16249c;
            InputStream inputStream2 = null;
            try {
                try {
                    bVar = new b(bArr2);
                    try {
                        bVar.f16245b = byteOrder;
                        int i10 = this.f16247a;
                        int length = 0;
                        boolean z10 = true;
                        int i11 = this.f16248b;
                        switch (i10) {
                            case 1:
                            case 6:
                                if (bArr2.length != 1 || (b10 = bArr2[0]) < 0 || b10 > 1) {
                                    String str = new String(bArr2, a.P);
                                    try {
                                        bVar.close();
                                        break;
                                    } catch (IOException e4) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                                    }
                                    return str;
                                }
                                String str2 = new String(new char[]{(char) (b10 + 48)});
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e10) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                }
                                return str2;
                            case 2:
                            case 7:
                                if (i11 >= a.H.length) {
                                    int i12 = 0;
                                    while (true) {
                                        bArr = a.H;
                                        if (i12 < bArr.length) {
                                            if (bArr2[i12] != bArr[i12]) {
                                                z10 = false;
                                            } else {
                                                i12++;
                                            }
                                        }
                                    }
                                    if (z10) {
                                        length = bArr.length;
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder();
                                try {
                                    while (length < i11) {
                                        byte b11 = bArr2[length];
                                        if (b11 == 0) {
                                            String string = sb2.toString();
                                            bVar.close();
                                            return string;
                                        }
                                        if (b11 >= 32) {
                                            sb2.append((char) b11);
                                        } else {
                                            sb2.append('?');
                                        }
                                        length++;
                                    }
                                    bVar.close();
                                    break;
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                }
                                String string2 = sb2.toString();
                                return string2;
                            case 3:
                                ?? r15 = new int[i11];
                                while (length < i11) {
                                    r15[length] = bVar.readUnsignedShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e12) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                }
                                return r15;
                            case 4:
                                ?? r16 = new long[i11];
                                while (length < i11) {
                                    r16[length] = ((long) bVar.readInt()) & 4294967295L;
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e13) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e13);
                                }
                                return r16;
                            case 5:
                                ?? r17 = new e[i11];
                                while (length < i11) {
                                    r17[length] = new e(((long) bVar.readInt()) & 4294967295L, ((long) bVar.readInt()) & 4294967295L);
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e14) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e14);
                                }
                                return r17;
                            case 8:
                                ?? r18 = new int[i11];
                                while (length < i11) {
                                    r18[length] = bVar.readShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e15) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e15);
                                }
                                return r18;
                            case 9:
                                ?? r19 = new int[i11];
                                while (length < i11) {
                                    r19[length] = bVar.readInt();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e16) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e16);
                                }
                                return r19;
                            case 10:
                                ?? r110 = new e[i11];
                                while (length < i11) {
                                    r110[length] = new e(bVar.readInt(), bVar.readInt());
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e17) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e17);
                                }
                                return r110;
                            case 11:
                                ?? r111 = new double[i11];
                                while (length < i11) {
                                    r111[length] = bVar.readFloat();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e18) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e18);
                                }
                                return r111;
                            case 12:
                                ?? r112 = new double[i11];
                                while (length < i11) {
                                    r112[length] = bVar.readDouble();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e19) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e19);
                                }
                                return r112;
                            default:
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e20) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e20);
                                }
                                return null;
                        }
                    } catch (IOException e21) {
                        e = e21;
                        Log.w("ExifInterface", "IOException occurred during reading a value", e);
                        if (bVar != null) {
                            try {
                                bVar.close();
                            } catch (IOException e22) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e22);
                            }
                        }
                        return null;
                    }
                } catch (IOException e23) {
                    e = e23;
                    bVar = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e24) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e24);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                throw th;
            }
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("(");
            sb2.append(a.F[this.f16247a]);
            sb2.append(", data length:");
            return j.j(sb2, this.f16249c.length, ")");
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f16250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f16251b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f16252c;
        public final int d;

        public d(String str, int i10) {
            this.f16251b = str;
            this.f16250a = i10;
            this.f16252c = 3;
            this.d = 4;
        }

        public d(String str, int i10, int i11) {
            this.f16251b = str;
            this.f16250a = i10;
            this.f16252c = i11;
            this.d = -1;
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f16253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f16254b;

        public e(long j10, long j11) {
            if (j11 == 0) {
                this.f16253a = 0L;
                this.f16254b = 1L;
            } else {
                this.f16253a = j10;
                this.f16254b = j11;
            }
        }

        public final String toString() {
            return this.f16253a + PackagingURIHelper.FORWARD_SLASH_STRING + this.f16254b;
        }
    }

    static {
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        "XMP ".getBytes(Charset.defaultCharset());
        F = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        G = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        H = new byte[]{Field.SECTION, Field.FORMDROPDOWN, Field.INCLUDEPICTURE, Field.TOA, Field.TOA, 0, 0, 0};
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", FunctionEval.FunctionID.EXTERNAL_FUNC, 4), new d("ImageWidth", 256), new d("ImageLength", 257), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278), new d("StripByteCounts", 279), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", 700, 1)};
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d("PixelXDimension", 40962), new d("PixelYDimension", 40963), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720)};
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d("GPSLatitude", 2, 5), new d("GPSLongitudeRef", 3, 2), new d("GPSLongitude", 4, 5), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", FunctionEval.FunctionID.EXTERNAL_FUNC, 4), new d("ThumbnailImageWidth", 256), new d("ThumbnailImageLength", 257), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273), new d("ThumbnailOrientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278), new d("StripByteCounts", 279), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720)};
        I = new d("StripOffsets", 273, 3);
        J = new d[][]{dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, new d[]{new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)}, new d[]{new d("PreviewImageStart", 257, 4), new d("PreviewImageLength", 258, 4)}, new d[]{new d("AspectFrame", 4371, 3)}, new d[]{new d("ColorSpace", 55, 3)}};
        K = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        L = new HashMap[10];
        M = new HashMap[10];
        N = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        O = new HashMap<>();
        Charset charsetForName = Charset.forName(CharEncoding.US_ASCII);
        P = charsetForName;
        Q = "Exif\u0000\u0000".getBytes(charsetForName);
        R = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss").setTimeZone(TimeZone.getTimeZone("UTC"));
        int i10 = 0;
        while (true) {
            d[][] dVarArr6 = J;
            if (i10 >= dVarArr6.length) {
                HashMap<Integer, Integer> map = O;
                d[] dVarArr7 = K;
                map.put(Integer.valueOf(dVarArr7[0].f16250a), 5);
                map.put(Integer.valueOf(dVarArr7[1].f16250a), 1);
                map.put(Integer.valueOf(dVarArr7[2].f16250a), 2);
                map.put(Integer.valueOf(dVarArr7[3].f16250a), 3);
                map.put(Integer.valueOf(dVarArr7[4].f16250a), 7);
                map.put(Integer.valueOf(dVarArr7[5].f16250a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^([0-9][0-9]):([0-9][0-9]):([0-9][0-9])$");
                return;
            }
            L[i10] = new HashMap<>();
            M[i10] = new HashMap<>();
            for (d dVar : dVarArr6[i10]) {
                L[i10].put(Integer.valueOf(dVar.f16250a), dVar);
                M[i10].put(dVar.f16251b, dVar);
            }
            i10++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004f  */
    public a(InputStream inputStream) throws IOException {
        boolean z10;
        d[][] dVarArr = J;
        this.f16231e = new HashMap[dVarArr.length];
        this.f16232f = new HashSet(dVarArr.length);
        this.f16233g = ByteOrder.BIG_ENDIAN;
        if (inputStream == null) {
            throw new NullPointerException("inputStream cannot be null");
        }
        FileDescriptor fd2 = null;
        this.f16228a = null;
        if (inputStream instanceof AssetManager.AssetInputStream) {
            this.f16230c = (AssetManager.AssetInputStream) inputStream;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                z10 = true;
            } catch (Exception unused) {
                if (f16217n) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
                z10 = false;
            }
            if (z10) {
                this.f16230c = null;
                fd2 = fileInputStream.getFD();
            } else {
                this.f16230c = null;
            }
        } else {
            this.f16230c = null;
        }
        this.f16229b = fd2;
        r(inputStream);
    }

    public static String b(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b10 : bArr) {
            sb2.append(String.format("%02x", Byte.valueOf(b10)));
        }
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] c(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            jArr[i10] = iArr[i10];
        }
        return jArr;
    }

    public static ByteOrder u(b bVar) throws IOException {
        short s10 = bVar.readShort();
        boolean z10 = f16217n;
        if (s10 == 18761) {
            if (z10) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s10 == 19789) {
            if (z10) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s10));
    }

    public final void A() throws Throwable {
        y(0, 5);
        y(0, 4);
        y(5, 4);
        HashMap<String, c>[] mapArr = this.f16231e;
        c cVar = mapArr[1].get("PixelXDimension");
        c cVar2 = mapArr[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            mapArr[0].put("ImageWidth", cVar);
            mapArr[0].put("ImageLength", cVar2);
        }
        if (mapArr[4].isEmpty() && q(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        if (q(mapArr[4])) {
            return;
        }
        Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
    }

    public final void a() {
        String strD = d("DateTimeOriginal");
        HashMap<String, c>[] mapArr = this.f16231e;
        if (strD != null && d("DateTime") == null) {
            mapArr[0].put("DateTime", c.a(strD));
        }
        if (d("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", c.b(0L, this.f16233g));
        }
        if (d("ImageLength") == null) {
            mapArr[0].put("ImageLength", c.b(0L, this.f16233g));
        }
        if (d("Orientation") == null) {
            mapArr[0].put("Orientation", c.b(0L, this.f16233g));
        }
        if (d("LightSource") == null) {
            mapArr[1].put("LightSource", c.b(0L, this.f16233g));
        }
    }

    public final String d(String str) {
        String strB;
        c cVarF = f(str);
        if (cVarF != null) {
            if (!N.contains(str)) {
                return cVarF.g(this.f16233g);
            }
            if (str.equals("GPSTimeStamp")) {
                int i10 = cVarF.f16247a;
                if (i10 == 5 || i10 == 10) {
                    e[] eVarArr = (e[]) cVarF.h(this.f16233g);
                    if (eVarArr != null && eVarArr.length == 3) {
                        e eVar = eVarArr[0];
                        e eVar2 = eVarArr[1];
                        e eVar3 = eVarArr[2];
                        return String.format("%02d:%02d:%02d", Integer.valueOf((int) (eVar.f16253a / eVar.f16254b)), Integer.valueOf((int) (eVar2.f16253a / eVar2.f16254b)), Integer.valueOf((int) (eVar3.f16253a / eVar3.f16254b)));
                    }
                    strB = "Invalid GPS Timestamp array. array=" + Arrays.toString(eVarArr);
                } else {
                    strB = alldocumentreader.office.viewer.filereader.utils.d.b("GPS Timestamp format is not rational. format=", i10);
                }
                Log.w("ExifInterface", strB);
                return null;
            }
            try {
                return Double.toString(cVarF.e(this.f16233g));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final int e() {
        c cVarF = f("Orientation");
        if (cVarF == null) {
            return 1;
        }
        try {
            return cVarF.f(this.f16233g);
        } catch (NumberFormatException unused) {
            return 1;
        }
    }

    public final c f(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            if (f16217n) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i10 = 0; i10 < J.length; i10++) {
            c cVar = this.f16231e[i10].get(str);
            if (cVar != null) {
                return cVar;
            }
        }
        return null;
    }

    public final void g(b bVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i10;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                mediaMetadataRetriever.setDataSource(new C0199a(bVar));
            } else {
                FileDescriptor fileDescriptor = this.f16229b;
                if (fileDescriptor != null) {
                    mediaMetadataRetriever.setDataSource(fileDescriptor);
                } else {
                    String str = this.f16228a;
                    if (str == null) {
                        mediaMetadataRetriever.release();
                        return;
                    }
                    mediaMetadataRetriever.setDataSource(str);
                }
            }
            String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
            String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
            String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
            String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
            if ("yes".equals(strExtractMetadata6)) {
                strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
            } else if ("yes".equals(strExtractMetadata7)) {
                strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
            } else {
                strExtractMetadata = null;
                strExtractMetadata2 = null;
                strExtractMetadata3 = null;
            }
            HashMap<String, c>[] mapArr = this.f16231e;
            if (strExtractMetadata != null) {
                mapArr[0].put("ImageWidth", c.d(Integer.parseInt(strExtractMetadata), this.f16233g));
            }
            if (strExtractMetadata2 != null) {
                mapArr[0].put("ImageLength", c.d(Integer.parseInt(strExtractMetadata2), this.f16233g));
            }
            if (strExtractMetadata3 != null) {
                int i11 = Integer.parseInt(strExtractMetadata3);
                if (i11 == 90) {
                    i10 = 6;
                } else if (i11 != 180) {
                    i10 = i11 != 270 ? 1 : 8;
                } else {
                    i10 = 3;
                }
                mapArr[0].put("Orientation", c.d(i10, this.f16233g));
            }
            if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                int i12 = Integer.parseInt(strExtractMetadata4);
                int i13 = Integer.parseInt(strExtractMetadata5);
                if (i13 <= 6) {
                    throw new IOException("Invalid exif length");
                }
                bVar.a(i12);
                byte[] bArr = new byte[6];
                if (bVar.read(bArr) != 6) {
                    throw new IOException("Can't read identifier");
                }
                int i14 = i12 + 6;
                int i15 = i13 - 6;
                if (!Arrays.equals(bArr, Q)) {
                    throw new IOException("Invalid identifier");
                }
                byte[] bArr2 = new byte[i15];
                if (bVar.read(bArr2) != i15) {
                    throw new IOException("Can't read exif");
                }
                this.f16235i = i14;
                v(0, bArr2);
            }
            if (f16217n) {
                Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata2 + ", rotation " + strExtractMetadata3);
            }
            mediaMetadataRetriever.release();
        } catch (Throwable th2) {
            mediaMetadataRetriever.release();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x0194 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x018c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b4 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:85:0x0181  */
    /* JADX WARN: Code duplicated, block: B:87:0x0187 A[LOOP:0: B:10:0x003b->B:87:0x0187, LOOP_END] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Unknown Source)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void h(t4.a.b r17, int r18, int r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t4.a.h(t4.a$b, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0128  */
    /* JADX WARN: Code duplicated, block: B:106:0x012a  */
    /* JADX WARN: Code duplicated, block: B:121:0x0147 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:123:0x014a  */
    /* JADX WARN: Code duplicated, block: B:126:0x0150  */
    /* JADX WARN: Code duplicated, block: B:129:0x0158 A[LOOP:2: B:124:0x014b->B:129:0x0158, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x015e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:134:0x0161  */
    /* JADX WARN: Code duplicated, block: B:137:0x0167  */
    /* JADX WARN: Code duplicated, block: B:140:0x016e A[LOOP:3: B:135:0x0162->B:140:0x016e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:144:0x0177  */
    /* JADX WARN: Code duplicated, block: B:147:0x0182 A[LOOP:4: B:142:0x0172->B:147:0x0182, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:150:0x0188 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:152:0x018b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:157:0x0191  */
    /* JADX WARN: Code duplicated, block: B:163:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0180 A[EDGE_INSN: B:180:0x0180->B:146:0x0180 BREAK  A[LOOP:3: B:135:0x0162->B:140:0x016e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0180 A[EDGE_INSN: B:181:0x0180->B:146:0x0180 BREAK  A[LOOP:3: B:135:0x0162->B:140:0x016e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:80:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:99:0x0111 A[RETURN] */
    public final int i(BufferedInputStream bufferedInputStream) throws Throwable {
        boolean z10;
        boolean z11;
        b bVar;
        b bVar2;
        boolean z12;
        b bVar3;
        b bVar4;
        boolean z13;
        b bVar5;
        b bVar6;
        boolean z14;
        int i10;
        byte[] bArr;
        boolean z15;
        int i11;
        byte[] bArr2;
        int i12;
        byte[] bArr3;
        boolean z16;
        b bVar7;
        short s10;
        long j10;
        bufferedInputStream.mark(5000);
        byte[] bArr4 = new byte[5000];
        bufferedInputStream.read(bArr4);
        bufferedInputStream.reset();
        int i13 = 0;
        while (true) {
            byte[] bArr5 = f16222s;
            if (i13 >= bArr5.length) {
                z10 = true;
                break;
            }
            if (bArr4[i13] != bArr5[i13]) {
                z10 = false;
                break;
            }
            i13++;
        }
        if (z10) {
            return 4;
        }
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        int i14 = 0;
        while (true) {
            if (i14 >= bytes.length) {
                z11 = true;
                break;
            }
            if (bArr4[i14] != bytes[i14]) {
                z11 = false;
                break;
            }
            i14++;
        }
        if (z11) {
            return 9;
        }
        try {
            bVar2 = new b(bArr4);
            try {
                long j11 = bVar2.readInt();
                byte[] bArr6 = new byte[4];
                bVar2.read(bArr6);
                if (Arrays.equals(bArr6, t)) {
                    if (j11 == 1) {
                        j11 = bVar2.readLong();
                        j10 = 16;
                        if (j11 < 16) {
                        }
                    } else {
                        j10 = 8;
                    }
                    long j12 = 5000;
                    if (j11 > j12) {
                        j11 = j12;
                    }
                    long j13 = j11 - j10;
                    if (j13 >= 8) {
                        byte[] bArr7 = new byte[4];
                        long j14 = 0;
                        boolean z17 = false;
                        boolean z18 = false;
                        while (true) {
                            if (j14 < j13 / 4 && bVar2.read(bArr7) == 4) {
                                if (j14 != 1) {
                                    if (Arrays.equals(bArr7, f16223u)) {
                                        z17 = true;
                                    } else if (Arrays.equals(bArr7, f16224v)) {
                                        z18 = true;
                                    }
                                    if (z17 && z18) {
                                        bVar2.close();
                                        z12 = true;
                                    }
                                }
                                j14++;
                            }
                            if (z12) {
                                return 12;
                            }
                            try {
                                bVar4 = new b(bArr4);
                                try {
                                    ByteOrder byteOrderU = u(bVar4);
                                    this.f16233g = byteOrderU;
                                    bVar4.f16245b = byteOrderU;
                                    s10 = bVar4.readShort();
                                    if (s10 != 20306 || s10 == 21330) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    bVar4.close();
                                } catch (Exception unused) {
                                    if (bVar4 != null) {
                                        bVar4.close();
                                    }
                                    z13 = false;
                                } catch (Throwable th2) {
                                    th = th2;
                                    bVar3 = bVar4;
                                    if (bVar3 != null) {
                                        bVar3.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception unused2) {
                                bVar4 = null;
                            } catch (Throwable th3) {
                                th = th3;
                                bVar3 = null;
                            }
                            if (z13) {
                                return 7;
                            }
                            try {
                                bVar7 = new b(bArr4);
                                try {
                                    ByteOrder byteOrderU2 = u(bVar7);
                                    this.f16233g = byteOrderU2;
                                    bVar7.f16245b = byteOrderU2;
                                    if (bVar7.readShort() == 85) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    bVar7.close();
                                } catch (Exception unused3) {
                                    bVar6 = bVar7;
                                    if (bVar6 != null) {
                                        bVar6.close();
                                    }
                                    z14 = false;
                                } catch (Throwable th4) {
                                    th = th4;
                                    bVar5 = bVar7;
                                    if (bVar5 != null) {
                                        bVar5.close();
                                    }
                                    throw th;
                                }
                            } catch (Exception unused4) {
                                bVar6 = null;
                            } catch (Throwable th5) {
                                th = th5;
                                bVar5 = null;
                            }
                            if (z14) {
                                return 10;
                            }
                            i10 = 0;
                            while (true) {
                                bArr = f16226y;
                                if (i10 >= bArr.length) {
                                    z15 = true;
                                    break;
                                }
                                if (bArr4[i10] != bArr[i10]) {
                                    z15 = false;
                                    break;
                                }
                                i10++;
                            }
                            if (z15) {
                                return 13;
                            }
                            i11 = 0;
                            while (true) {
                                bArr2 = C;
                                if (i11 >= bArr2.length) {
                                    i12 = 0;
                                    while (true) {
                                        bArr3 = D;
                                        if (i12 >= bArr3.length) {
                                            z16 = true;
                                        } else {
                                            if (bArr4[bArr2.length + i12 + 4] != bArr3[i12]) {
                                                break;
                                            }
                                            i12++;
                                        }
                                        if (z16) {
                                            return 14;
                                        }
                                        return 0;
                                    }
                                }
                                if (bArr4[i11] != bArr2[i11]) {
                                    break;
                                }
                                i11++;
                            }
                            z16 = false;
                            if (z16) {
                                return 14;
                            }
                            return 0;
                        }
                    }
                }
            } catch (Exception e4) {
                e = e4;
                try {
                    if (f16217n) {
                        Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                    }
                    if (bVar2 != null) {
                    }
                    z12 = false;
                    if (z12) {
                        return 12;
                    }
                    bVar4 = new b(bArr4);
                    ByteOrder byteOrderU3 = u(bVar4);
                    this.f16233g = byteOrderU3;
                    bVar4.f16245b = byteOrderU3;
                    s10 = bVar4.readShort();
                    if (s10 != 20306) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    bVar4.close();
                    if (z13) {
                        return 7;
                    }
                    bVar7 = new b(bArr4);
                    ByteOrder byteOrderU4 = u(bVar7);
                    this.f16233g = byteOrderU4;
                    bVar7.f16245b = byteOrderU4;
                    if (bVar7.readShort() == 85) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    bVar7.close();
                    if (z14) {
                        return 10;
                    }
                    i10 = 0;
                    while (true) {
                        bArr = f16226y;
                        if (i10 >= bArr.length) {
                            z15 = true;
                            break;
                        }
                        if (bArr4[i10] != bArr[i10]) {
                            z15 = false;
                            break;
                        }
                        i10++;
                    }
                    if (z15) {
                        return 13;
                    }
                    i11 = 0;
                    while (true) {
                        bArr2 = C;
                        if (i11 >= bArr2.length) {
                            i12 = 0;
                            while (true) {
                                bArr3 = D;
                                if (i12 >= bArr3.length) {
                                    z16 = true;
                                } else {
                                    if (bArr4[bArr2.length + i12 + 4] != bArr3[i12]) {
                                        break;
                                        break;
                                    }
                                    i12++;
                                }
                                if (z16) {
                                    return 14;
                                }
                                return 0;
                            }
                        }
                        if (bArr4[i11] != bArr2[i11]) {
                            break;
                            break;
                        }
                        i11++;
                    }
                    z16 = false;
                    if (z16) {
                        return 14;
                    }
                    return 0;
                } catch (Throwable th6) {
                    th = th6;
                    bVar = bVar2;
                    bVar2 = bVar;
                    if (bVar2 != null) {
                        bVar2.close();
                    }
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                if (bVar2 != null) {
                    bVar2.close();
                }
                throw th;
            }
        } catch (Exception e10) {
            e = e10;
            bVar2 = null;
        } catch (Throwable th8) {
            th = th8;
            bVar = null;
            bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.close();
            }
            throw th;
        }
        bVar2.close();
        z12 = false;
        if (z12) {
            return 12;
        }
        bVar4 = new b(bArr4);
        ByteOrder byteOrderU5 = u(bVar4);
        this.f16233g = byteOrderU5;
        bVar4.f16245b = byteOrderU5;
        s10 = bVar4.readShort();
        if (s10 != 20306) {
            z13 = true;
        } else {
            z13 = true;
        }
        bVar4.close();
        if (z13) {
            return 7;
        }
        bVar7 = new b(bArr4);
        ByteOrder byteOrderU6 = u(bVar7);
        this.f16233g = byteOrderU6;
        bVar7.f16245b = byteOrderU6;
        if (bVar7.readShort() == 85) {
            z14 = true;
        } else {
            z14 = false;
        }
        bVar7.close();
        if (z14) {
            return 10;
        }
        i10 = 0;
        while (true) {
            bArr = f16226y;
            if (i10 >= bArr.length) {
                z15 = true;
                break;
            }
            if (bArr4[i10] != bArr[i10]) {
                z15 = false;
                break;
            }
            i10++;
        }
        if (z15) {
            return 13;
        }
        i11 = 0;
        while (true) {
            bArr2 = C;
            if (i11 >= bArr2.length) {
                i12 = 0;
                while (true) {
                    bArr3 = D;
                    if (i12 >= bArr3.length) {
                        z16 = true;
                    } else {
                        if (bArr4[bArr2.length + i12 + 4] != bArr3[i12]) {
                            break;
                            break;
                        }
                        i12++;
                    }
                    if (z16) {
                        return 14;
                    }
                    return 0;
                }
            }
            if (bArr4[i11] != bArr2[i11]) {
                break;
                break;
            }
            i11++;
        }
        z16 = false;
        if (z16) {
            return 14;
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0080  */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    public final void j(b bVar) throws Throwable {
        c cVar;
        c cVar2;
        c cVar3;
        int[] iArr;
        int i10;
        int i11;
        long j10;
        m(bVar);
        HashMap<String, c>[] mapArr = this.f16231e;
        c cVar4 = mapArr[1].get("MakerNote");
        if (cVar4 != null) {
            b bVar2 = new b(cVar4.f16249c);
            bVar2.f16245b = this.f16233g;
            byte[] bArr = f16225w;
            byte[] bArr2 = new byte[bArr.length];
            bVar2.readFully(bArr2);
            bVar2.a(0L);
            byte[] bArr3 = x;
            byte[] bArr4 = new byte[bArr3.length];
            bVar2.readFully(bArr4);
            if (!Arrays.equals(bArr2, bArr)) {
                j10 = Arrays.equals(bArr4, bArr3) ? 12L : 8L;
                w(bVar2, 6);
                cVar = mapArr[7].get("PreviewImageStart");
                cVar2 = mapArr[7].get("PreviewImageLength");
                if (cVar != null && cVar2 != null) {
                    mapArr[5].put("JPEGInterchangeFormat", cVar);
                    mapArr[5].put("JPEGInterchangeFormatLength", cVar2);
                }
                cVar3 = mapArr[8].get("AspectFrame");
                if (cVar3 != null) {
                    iArr = (int[]) cVar3.h(this.f16233g);
                    if (iArr != null || iArr.length != 4) {
                        Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    }
                    int i12 = iArr[2];
                    int i13 = iArr[0];
                    if (i12 <= i13 || (i10 = iArr[3]) <= (i11 = iArr[1])) {
                        return;
                    }
                    int i14 = (i12 - i13) + 1;
                    int i15 = (i10 - i11) + 1;
                    if (i14 < i15) {
                        int i16 = i14 + i15;
                        i15 = i16 - i15;
                        i14 = i16 - i15;
                    }
                    c cVarD = c.d(i14, this.f16233g);
                    c cVarD2 = c.d(i15, this.f16233g);
                    mapArr[0].put("ImageWidth", cVarD);
                    mapArr[0].put("ImageLength", cVarD2);
                    return;
                }
            }
            bVar2.a(j10);
            w(bVar2, 6);
            cVar = mapArr[7].get("PreviewImageStart");
            cVar2 = mapArr[7].get("PreviewImageLength");
            if (cVar != null) {
                mapArr[5].put("JPEGInterchangeFormat", cVar);
                mapArr[5].put("JPEGInterchangeFormatLength", cVar2);
            }
            cVar3 = mapArr[8].get("AspectFrame");
            if (cVar3 != null) {
                iArr = (int[]) cVar3.h(this.f16233g);
                if (iArr != null) {
                }
                Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
            }
        }
    }

    public final void k(b bVar) throws Throwable {
        if (f16217n) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.f16245b = ByteOrder.BIG_ENDIAN;
        byte[] bArr = f16226y;
        bVar.skipBytes(bArr.length);
        int length = bArr.length + 0;
        while (true) {
            try {
                int i10 = bVar.readInt();
                int i11 = length + 4;
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i12 = i11 + 4;
                if (i12 == 16 && !Arrays.equals(bArr2, A)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, B)) {
                    return;
                }
                if (Arrays.equals(bArr2, f16227z)) {
                    byte[] bArr3 = new byte[i10];
                    if (bVar.read(bArr3) != i10) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + b(bArr2));
                    }
                    int i13 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i13) {
                        this.f16235i = i12;
                        v(0, bArr3);
                        A();
                        return;
                    } else {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i13 + ", calculated CRC value: " + crc32.getValue());
                    }
                }
                int i14 = i10 + 4;
                bVar.skipBytes(i14);
                length = i12 + i14;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void l(b bVar) throws IOException {
        bVar.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        bVar.read(bArr);
        bVar.skipBytes(4);
        bVar.read(bArr2);
        int i10 = ByteBuffer.wrap(bArr).getInt();
        int i11 = ByteBuffer.wrap(bArr2).getInt();
        h(bVar, i10, 5);
        bVar.a(i11);
        bVar.f16245b = ByteOrder.BIG_ENDIAN;
        int i12 = bVar.readInt();
        boolean z10 = f16217n;
        if (z10) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i12);
        }
        for (int i13 = 0; i13 < i12; i13++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == I.f16250a) {
                short s10 = bVar.readShort();
                short s11 = bVar.readShort();
                c cVarD = c.d(s10, this.f16233g);
                c cVarD2 = c.d(s11, this.f16233g);
                HashMap<String, c>[] mapArr = this.f16231e;
                mapArr[0].put("ImageLength", cVarD);
                mapArr[0].put("ImageWidth", cVarD2);
                if (z10) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s10) + ", width: " + ((int) s11));
                    return;
                }
                return;
            }
            bVar.skipBytes(unsignedShort2);
        }
    }

    public final void m(b bVar) throws Throwable {
        s(bVar, bVar.available());
        w(bVar, 0);
        z(bVar, 0);
        z(bVar, 5);
        z(bVar, 4);
        A();
        if (this.d == 8) {
            HashMap<String, c>[] mapArr = this.f16231e;
            c cVar = mapArr[1].get("MakerNote");
            if (cVar != null) {
                b bVar2 = new b(cVar.f16249c);
                bVar2.f16245b = this.f16233g;
                bVar2.a(6L);
                w(bVar2, 9);
                c cVar2 = mapArr[9].get("ColorSpace");
                if (cVar2 != null) {
                    mapArr[1].put("ColorSpace", cVar2);
                }
            }
        }
    }

    public final void n(b bVar) throws Throwable {
        m(bVar);
        HashMap<String, c>[] mapArr = this.f16231e;
        if (mapArr[0].get("JpgFromRaw") != null) {
            h(bVar, this.f16239m, 5);
        }
        c cVar = mapArr[0].get("ISO");
        c cVar2 = mapArr[1].get("PhotographicSensitivity");
        if (cVar == null || cVar2 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", cVar);
    }

    public final void o(b bVar) throws IOException {
        if (f16217n) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.f16245b = ByteOrder.LITTLE_ENDIAN;
        bVar.skipBytes(C.length);
        int i10 = bVar.readInt() + 8;
        int iSkipBytes = bVar.skipBytes(D.length) + 8;
        while (true) {
            try {
                byte[] bArr = new byte[4];
                if (bVar.read(bArr) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i11 = bVar.readInt();
                int i12 = iSkipBytes + 4 + 4;
                if (Arrays.equals(E, bArr)) {
                    byte[] bArr2 = new byte[i11];
                    if (bVar.read(bArr2) == i11) {
                        this.f16235i = i12;
                        v(0, bArr2);
                        this.f16235i = i12;
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + b(bArr));
                    }
                }
                if (i11 % 2 == 1) {
                    i11++;
                }
                int i13 = i12 + i11;
                if (i13 == i10) {
                    return;
                }
                if (i13 > i10) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                int iSkipBytes2 = bVar.skipBytes(i11);
                if (iSkipBytes2 != i11) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                iSkipBytes = i12 + iSkipBytes2;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public final void p(b bVar, HashMap map) throws Throwable {
        c cVar = (c) map.get("JPEGInterchangeFormat");
        c cVar2 = (c) map.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int iF = cVar.f(this.f16233g);
        int iF2 = cVar2.f(this.f16233g);
        if (this.d == 7) {
            iF += this.f16236j;
        }
        int iMin = Math.min(iF2, bVar.f16246c - iF);
        if (iF > 0 && iMin > 0) {
            int i10 = this.f16235i + iF;
            if (this.f16228a == null && this.f16230c == null && this.f16229b == null) {
                bVar.a(i10);
                bVar.readFully(new byte[iMin]);
            }
        }
        if (f16217n) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iF + ", length: " + iMin);
        }
    }

    public final boolean q(HashMap map) {
        c cVar = (c) map.get("ImageLength");
        c cVar2 = (c) map.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.f(this.f16233g) <= 512 && cVar2.f(this.f16233g) <= 512;
    }

    public final void r(InputStream inputStream) {
        boolean z10 = f16217n;
        if (inputStream == null) {
            throw new NullPointerException("inputstream shouldn't be null");
        }
        for (int i10 = 0; i10 < J.length; i10++) {
            try {
                try {
                    this.f16231e[i10] = new HashMap<>();
                } catch (IOException e4) {
                    if (z10) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e4);
                    }
                    a();
                    if (!z10) {
                        return;
                    }
                }
            } catch (Throwable th2) {
                a();
                if (z10) {
                    t();
                }
                throw th2;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        this.d = i(bufferedInputStream);
        b bVar = new b(bufferedInputStream);
        switch (this.d) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
                m(bVar);
                break;
            case 4:
                h(bVar, 0, 0);
                break;
            case 7:
                j(bVar);
                break;
            case 9:
                l(bVar);
                break;
            case 10:
                n(bVar);
                break;
            case 12:
                g(bVar);
                break;
            case 13:
                k(bVar);
                break;
            case 14:
                o(bVar);
                break;
        }
        x(bVar);
        a();
        if (!z10) {
            return;
        }
        t();
    }

    public final void s(b bVar, int i10) throws IOException {
        ByteOrder byteOrderU = u(bVar);
        this.f16233g = byteOrderU;
        bVar.f16245b = byteOrderU;
        int unsignedShort = bVar.readUnsignedShort();
        int i11 = this.d;
        if (i11 != 7 && i11 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i12 = bVar.readInt();
        if (i12 < 8 || i12 >= i10) {
            throw new IOException(alldocumentreader.office.viewer.filereader.utils.d.b("Invalid first Ifd offset: ", i12));
        }
        int i13 = i12 - 8;
        if (i13 > 0 && bVar.skipBytes(i13) != i13) {
            throw new IOException(alldocumentreader.office.viewer.filereader.utils.d.b("Couldn't jump to first Ifd: ", i13));
        }
    }

    public final void t() {
        int i10 = 0;
        while (true) {
            HashMap<String, c>[] mapArr = this.f16231e;
            if (i10 >= mapArr.length) {
                return;
            }
            StringBuilder sbI = a.a.i("The size of tag group[", i10, "]: ");
            sbI.append(mapArr[i10].size());
            Log.d("ExifInterface", sbI.toString());
            for (Map.Entry<String, c> entry : mapArr[i10].entrySet()) {
                c value = entry.getValue();
                Log.d("ExifInterface", "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.g(this.f16233g) + "'");
            }
            i10++;
        }
    }

    public final void v(int i10, byte[] bArr) throws IOException {
        b bVar = new b(bArr);
        s(bVar, bArr.length);
        w(bVar, i10);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:108:0x0212  */
    /* JADX WARN: Code duplicated, block: B:109:0x0219 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x021b  */
    /* JADX WARN: Code duplicated, block: B:112:0x0234  */
    /* JADX WARN: Code duplicated, block: B:115:0x0249  */
    /* JADX WARN: Code duplicated, block: B:117:0x0264  */
    /* JADX WARN: Code duplicated, block: B:119:0x0267  */
    /* JADX WARN: Code duplicated, block: B:121:0x026a  */
    /* JADX WARN: Code duplicated, block: B:123:0x026e  */
    /* JADX WARN: Code duplicated, block: B:129:0x027e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0283  */
    /* JADX WARN: Code duplicated, block: B:131:0x028f  */
    /* JADX WARN: Code duplicated, block: B:135:0x0297  */
    /* JADX WARN: Code duplicated, block: B:138:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:145:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:147:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:150:0x0304  */
    /* JADX WARN: Code duplicated, block: B:152:0x0325  */
    /* JADX WARN: Code duplicated, block: B:194:0x0363 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x016f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0179  */
    /* JADX WARN: Code duplicated, block: B:87:0x017f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0185  */
    /* JADX WARN: Code duplicated, block: B:92:0x019b  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a8  */
    /* JADX WARN: Instruction removed from duplicated block: B:110:0x021b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:115:0x0249, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:89:0x0185, please report this as an issue */
    public final void w(b bVar, int i10) throws IOException {
        HashMap<String, c>[] mapArr;
        StringBuilder sb2;
        int i11;
        HashSet hashSet;
        int i12;
        StringBuilder sb3;
        long j10;
        boolean z10;
        int i13;
        long j11;
        int i14;
        b bVar2;
        Integer num;
        HashSet hashSet2;
        String str;
        int unsignedShort;
        long j12;
        StringBuilder sb4;
        int i15;
        int i16;
        long j13;
        long j14;
        int i17;
        b bVar3 = bVar;
        Integer numValueOf = Integer.valueOf(bVar3.d);
        HashSet hashSet3 = this.f16232f;
        hashSet3.add(numValueOf);
        int i18 = bVar3.d + 2;
        int i19 = bVar3.f16246c;
        if (i18 > i19) {
            return;
        }
        short s10 = bVar.readShort();
        boolean z11 = f16217n;
        if (z11) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s10));
        }
        if ((s10 * 12) + bVar3.d > i19 || s10 <= 0) {
            return;
        }
        b bVar4 = bVar3;
        short s11 = 0;
        while (true) {
            mapArr = this.f16231e;
            if (s11 >= s10) {
                break;
            }
            int unsignedShort2 = bVar.readUnsignedShort();
            int unsignedShort3 = bVar.readUnsignedShort();
            int i20 = bVar.readInt();
            long j15 = ((long) bVar4.d) + 4;
            short s12 = s10;
            d dVar = L[i10].get(Integer.valueOf(unsignedShort2));
            if (z11) {
                Object[] objArr = new Object[5];
                objArr[0] = Integer.valueOf(i10);
                objArr[1] = Integer.valueOf(unsignedShort2);
                objArr[2] = dVar != null ? dVar.f16251b : null;
                objArr[3] = Integer.valueOf(unsignedShort3);
                objArr[4] = Integer.valueOf(i20);
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", objArr));
            }
            if (dVar == null) {
                if (z11) {
                    StringBuilder sb5 = new StringBuilder("Skip the tag entry since tag number is not defined: ");
                    i17 = unsignedShort2;
                    sb5.append(i17);
                    Log.d("ExifInterface", sb5.toString());
                } else {
                    i17 = unsignedShort2;
                }
                hashSet = hashSet3;
                i12 = i17;
            } else {
                if (unsignedShort3 > 0) {
                    int[] iArr = G;
                    hashSet = hashSet3;
                    if (unsignedShort3 < iArr.length) {
                        int i21 = dVar.f16252c;
                        i12 = unsignedShort2;
                        if (i21 == 7 || unsignedShort3 == 7 || i21 == unsignedShort3 || (i13 = dVar.d) == unsignedShort3 || ((i21 == 4 || i13 == 4) && unsignedShort3 == 3) || (((i21 == 9 || i13 == 9) && unsignedShort3 == 8) || ((i21 == 12 || i13 == 12) && unsignedShort3 == 11))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = i21;
                            }
                            j10 = ((long) i20) * ((long) iArr[unsignedShort3]);
                            if (j10 < 0 || j10 > 2147483647L) {
                                if (z11) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i20);
                                }
                                z10 = false;
                            } else {
                                z10 = true;
                            }
                        } else if (z11) {
                            sb3 = new StringBuilder("Skip the tag entry since data format (");
                            sb3.append(F[unsignedShort3]);
                            sb3.append(") is unexpected for tag: ");
                            sb3.append(dVar.f16251b);
                            Log.d("ExifInterface", sb3.toString());
                        }
                    }
                    if (z10) {
                        if (j10 > 4) {
                            i15 = bVar.readInt();
                            if (z11) {
                                Log.d("ExifInterface", "seek to data offset: " + i15);
                            }
                            i16 = this.d;
                            if (i16 == 7) {
                                if ("MakerNote".equals(dVar.f16251b)) {
                                    this.f16236j = i15;
                                } else if (i10 != 6 && "ThumbnailImage".equals(dVar.f16251b)) {
                                    this.f16237k = i15;
                                    this.f16238l = i20;
                                    c cVarD = c.d(6, this.f16233g);
                                    j13 = j15;
                                    c cVarB = c.b(this.f16237k, this.f16233g);
                                    i14 = i20;
                                    c cVarB2 = c.b(this.f16238l, this.f16233g);
                                    mapArr[4].put("Compression", cVarD);
                                    mapArr[4].put("JPEGInterchangeFormat", cVarB);
                                    mapArr[4].put("JPEGInterchangeFormatLength", cVarB2);
                                }
                                j13 = j15;
                                i14 = i20;
                            } else {
                                j13 = j15;
                                i14 = i20;
                                if (i16 == 10 && "JpgFromRaw".equals(dVar.f16251b)) {
                                    this.f16239m = i15;
                                }
                            }
                            j14 = i15;
                            bVar2 = bVar;
                            if (j14 + j10 <= i19) {
                                bVar2.a(j14);
                                bVar4 = bVar2;
                                j11 = j13;
                            } else {
                                if (z11) {
                                    Log.d("ExifInterface", "Skip the tag entry since data offset is invalid: " + i15);
                                }
                                bVar2.a(j13);
                                bVar4 = bVar2;
                            }
                        } else {
                            j11 = j15;
                            i14 = i20;
                            bVar2 = bVar;
                        }
                        num = O.get(Integer.valueOf(i12));
                        if (z11) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j10);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 != 4) {
                                    j12 = ((long) bVar.readInt()) & 4294967295L;
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = bVar.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = bVar.readInt();
                                } else {
                                    j12 = -1;
                                }
                                if (z11) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j12), dVar.f16251b));
                                }
                                if (j12 > 0 || j12 >= i19) {
                                    hashSet2 = hashSet;
                                    if (z11) {
                                        sb4 = new StringBuilder("Skip jump into the IFD since its offset is invalid: ");
                                        sb4.append(j12);
                                        Log.d("ExifInterface", sb4.toString());
                                    }
                                } else {
                                    hashSet2 = hashSet;
                                    if (!hashSet2.contains(Integer.valueOf((int) j12))) {
                                        bVar4.a(j12);
                                        w(bVar4, num.intValue());
                                    } else if (z11) {
                                        sb4 = new StringBuilder("Skip jump into the IFD since it has already been read: IfdType ");
                                        sb4.append(num);
                                        sb4.append(" (at ");
                                        sb4.append(j12);
                                        sb4.append(")");
                                        Log.d("ExifInterface", sb4.toString());
                                    }
                                }
                            } else {
                                unsignedShort = bVar.readUnsignedShort();
                            }
                            j12 = unsignedShort;
                            if (z11) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j12), dVar.f16251b));
                            }
                            if (j12 > 0) {
                                hashSet2 = hashSet;
                                if (z11) {
                                    sb4 = new StringBuilder("Skip jump into the IFD since its offset is invalid: ");
                                    sb4.append(j12);
                                    Log.d("ExifInterface", sb4.toString());
                                }
                            } else {
                                hashSet2 = hashSet;
                                if (z11) {
                                    sb4 = new StringBuilder("Skip jump into the IFD since its offset is invalid: ");
                                    sb4.append(j12);
                                    Log.d("ExifInterface", sb4.toString());
                                }
                            }
                        } else {
                            hashSet2 = hashSet;
                            byte[] bArr = new byte[(int) j10];
                            bVar4.readFully(bArr);
                            c cVar = new c(bArr, unsignedShort3, i14);
                            mapArr[i10].put(dVar.f16251b, cVar);
                            str = dVar.f16251b;
                            if ("DNGVersion".equals(str)) {
                                this.d = 3;
                            }
                            if (((!"Make".equals(str) || "Model".equals(str)) && cVar.g(this.f16233g).contains("PENTAX")) || ("Compression".equals(str) && cVar.f(this.f16233g) == 65535)) {
                                this.d = 8;
                            }
                            if (bVar4.d != j11) {
                            }
                            s11 = (short) (s11 + 1);
                            bVar3 = bVar2;
                            hashSet3 = hashSet2;
                            s10 = s12;
                        }
                        bVar4.a(j11);
                        s11 = (short) (s11 + 1);
                        bVar3 = bVar2;
                        hashSet3 = hashSet2;
                        s10 = s12;
                    } else {
                        bVar4.a(j15);
                        bVar2 = bVar;
                    }
                    hashSet2 = hashSet;
                    s11 = (short) (s11 + 1);
                    bVar3 = bVar2;
                    hashSet3 = hashSet2;
                    s10 = s12;
                } else {
                    hashSet = hashSet3;
                }
                i12 = unsignedShort2;
                if (z11) {
                    sb3 = new StringBuilder("Skip the tag entry since data format is invalid: ");
                    sb3.append(unsignedShort3);
                    Log.d("ExifInterface", sb3.toString());
                }
            }
            j10 = 0;
            z10 = false;
            if (z10) {
                bVar4.a(j15);
                bVar2 = bVar;
            } else {
                if (j10 > 4) {
                    i15 = bVar.readInt();
                    if (z11) {
                        Log.d("ExifInterface", "seek to data offset: " + i15);
                    }
                    i16 = this.d;
                    if (i16 == 7) {
                        if ("MakerNote".equals(dVar.f16251b)) {
                            this.f16236j = i15;
                        } else if (i10 != 6) {
                        }
                        j13 = j15;
                        i14 = i20;
                    } else {
                        j13 = j15;
                        i14 = i20;
                        if (i16 == 10) {
                            this.f16239m = i15;
                        }
                    }
                    j14 = i15;
                    bVar2 = bVar;
                    if (j14 + j10 <= i19) {
                        bVar2.a(j14);
                        bVar4 = bVar2;
                        j11 = j13;
                    } else {
                        if (z11) {
                            Log.d("ExifInterface", "Skip the tag entry since data offset is invalid: " + i15);
                        }
                        bVar2.a(j13);
                        bVar4 = bVar2;
                    }
                } else {
                    j11 = j15;
                    i14 = i20;
                    bVar2 = bVar;
                }
                num = O.get(Integer.valueOf(i12));
                if (z11) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j10);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 != 4) {
                            j12 = ((long) bVar.readInt()) & 4294967295L;
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = bVar.readInt();
                        } else {
                            unsignedShort = bVar.readShort();
                        }
                        if (z11) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j12), dVar.f16251b));
                        }
                        if (j12 > 0) {
                            hashSet2 = hashSet;
                            if (z11) {
                                sb4 = new StringBuilder("Skip jump into the IFD since its offset is invalid: ");
                                sb4.append(j12);
                                Log.d("ExifInterface", sb4.toString());
                            }
                        } else {
                            hashSet2 = hashSet;
                            if (z11) {
                                sb4 = new StringBuilder("Skip jump into the IFD since its offset is invalid: ");
                                sb4.append(j12);
                                Log.d("ExifInterface", sb4.toString());
                            }
                        }
                    } else {
                        unsignedShort = bVar.readUnsignedShort();
                    }
                    j12 = unsignedShort;
                    if (z11) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j12), dVar.f16251b));
                    }
                    if (j12 > 0) {
                        hashSet2 = hashSet;
                        if (z11) {
                            sb4 = new StringBuilder("Skip jump into the IFD since its offset is invalid: ");
                            sb4.append(j12);
                            Log.d("ExifInterface", sb4.toString());
                        }
                    } else {
                        hashSet2 = hashSet;
                        if (z11) {
                            sb4 = new StringBuilder("Skip jump into the IFD since its offset is invalid: ");
                            sb4.append(j12);
                            Log.d("ExifInterface", sb4.toString());
                        }
                    }
                } else {
                    hashSet2 = hashSet;
                    byte[] bArr2 = new byte[(int) j10];
                    bVar4.readFully(bArr2);
                    c cVar2 = new c(bArr2, unsignedShort3, i14);
                    mapArr[i10].put(dVar.f16251b, cVar2);
                    str = dVar.f16251b;
                    if ("DNGVersion".equals(str)) {
                        this.d = 3;
                    }
                    if (!"Make".equals(str)) {
                    }
                    this.d = 8;
                    if (bVar4.d != j11) {
                    }
                    s11 = (short) (s11 + 1);
                    bVar3 = bVar2;
                    hashSet3 = hashSet2;
                    s10 = s12;
                }
                bVar4.a(j11);
                s11 = (short) (s11 + 1);
                bVar3 = bVar2;
                hashSet3 = hashSet2;
                s10 = s12;
            }
            hashSet2 = hashSet;
            s11 = (short) (s11 + 1);
            bVar3 = bVar2;
            hashSet3 = hashSet2;
            s10 = s12;
        }
        HashSet hashSet4 = hashSet3;
        if (bVar4.d + 4 <= i19) {
            int i22 = bVar.readInt();
            if (z11) {
                Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i22)));
            }
            long j16 = i22;
            if (j16 <= 0 || i22 >= i19) {
                if (!z11) {
                    return;
                } else {
                    sb2 = new StringBuilder("Stop reading file since a wrong offset may cause an infinite loop: ");
                }
            } else {
                if (!hashSet4.contains(Integer.valueOf(i22))) {
                    bVar4.a(j16);
                    if (mapArr[4].isEmpty()) {
                        i11 = 4;
                    } else if (!mapArr[5].isEmpty()) {
                        return;
                    } else {
                        i11 = 5;
                    }
                    w(bVar4, i11);
                    return;
                }
                if (!z11) {
                    return;
                } else {
                    sb2 = new StringBuilder("Stop reading file since re-reading an IFD may cause an infinite loop: ");
                }
            }
            sb2.append(i22);
            Log.d("ExifInterface", sb2.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    public final void x(b bVar) throws Throwable {
        boolean z10;
        String str;
        c cVar;
        int iF;
        HashMap<String, c> map = this.f16231e[4];
        c cVar2 = map.get("Compression");
        if (cVar2 != null) {
            int iF2 = cVar2.f(this.f16233g);
            if (iF2 != 1) {
                if (iF2 != 6) {
                    if (iF2 != 7) {
                        return;
                    }
                }
            }
            c cVar3 = map.get("BitsPerSample");
            if (cVar3 != null) {
                int[] iArr = (int[]) cVar3.h(this.f16233g);
                int[] iArr2 = f16220q;
                if (Arrays.equals(iArr2, iArr) || (this.d == 3 && (cVar = map.get("PhotometricInterpretation")) != null && (((iF = cVar.f(this.f16233g)) == 1 && Arrays.equals(iArr, f16221r)) || (iF == 6 && Arrays.equals(iArr, iArr2))))) {
                    z10 = true;
                } else {
                    if (f16217n) {
                        Log.d("ExifInterface", "Unsupported data type value");
                    }
                    z10 = false;
                }
            } else {
                if (f16217n) {
                    Log.d("ExifInterface", "Unsupported data type value");
                }
                z10 = false;
            }
            if (z10) {
                c cVar4 = map.get("StripOffsets");
                c cVar5 = map.get("StripByteCounts");
                if (cVar4 == null || cVar5 == null) {
                    return;
                }
                long[] jArrC = c(cVar4.h(this.f16233g));
                long[] jArrC2 = c(cVar5.h(this.f16233g));
                if (jArrC == null || jArrC.length == 0) {
                    str = "stripOffsets should not be null or have zero length.";
                } else if (jArrC2 == null || jArrC2.length == 0) {
                    str = "stripByteCounts should not be null or have zero length.";
                } else {
                    if (jArrC.length == jArrC2.length) {
                        long j10 = 0;
                        for (long j11 : jArrC2) {
                            j10 += j11;
                        }
                        byte[] bArr = new byte[(int) j10];
                        this.f16234h = true;
                        int i10 = 0;
                        int i11 = 0;
                        for (int i12 = 0; i12 < jArrC.length; i12++) {
                            int i13 = (int) jArrC[i12];
                            int i14 = (int) jArrC2[i12];
                            if (i12 < jArrC.length - 1 && i13 + i14 != jArrC[i12 + 1]) {
                                this.f16234h = false;
                            }
                            int i15 = i13 - i10;
                            if (i15 < 0) {
                                Log.d("ExifInterface", "Invalid strip offset value");
                            }
                            bVar.a(i15);
                            int i16 = i10 + i15;
                            byte[] bArr2 = new byte[i14];
                            bVar.read(bArr2);
                            i10 = i16 + i14;
                            System.arraycopy(bArr2, 0, bArr, i11, i14);
                            i11 += i14;
                        }
                        if (this.f16234h) {
                            long j12 = jArrC[0];
                            return;
                        }
                        return;
                    }
                    str = "stripOffsets and stripByteCounts should have same length.";
                }
                Log.w("ExifInterface", str);
                return;
            }
            return;
        }
        p(bVar, map);
    }

    public final void y(int i10, int i11) throws Throwable {
        String str;
        HashMap<String, c>[] mapArr = this.f16231e;
        boolean zIsEmpty = mapArr[i10].isEmpty();
        boolean z10 = f16217n;
        if (zIsEmpty || mapArr[i11].isEmpty()) {
            if (z10) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        c cVar = mapArr[i10].get("ImageLength");
        c cVar2 = mapArr[i10].get("ImageWidth");
        c cVar3 = mapArr[i11].get("ImageLength");
        c cVar4 = mapArr[i11].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            if (!z10) {
                return;
            } else {
                str = "First image does not contain valid size information";
            }
        } else {
            if (cVar3 != null && cVar4 != null) {
                int iF = cVar.f(this.f16233g);
                int iF2 = cVar2.f(this.f16233g);
                int iF3 = cVar3.f(this.f16233g);
                int iF4 = cVar4.f(this.f16233g);
                if (iF >= iF3 || iF2 >= iF4) {
                    return;
                }
                HashMap<String, c> map = mapArr[i10];
                mapArr[i10] = mapArr[i11];
                mapArr[i11] = map;
                return;
            }
            if (!z10) {
                return;
            } else {
                str = "Second image does not contain valid size information";
            }
        }
        Log.d("ExifInterface", str);
    }

    public final void z(b bVar, int i10) throws Throwable {
        c cVar;
        StringBuilder sb2;
        String string;
        c cVarD;
        c cVarD2;
        HashMap<String, c>[] mapArr = this.f16231e;
        c cVar2 = mapArr[i10].get("DefaultCropSize");
        c cVar3 = mapArr[i10].get("SensorTopBorder");
        c cVar4 = mapArr[i10].get("SensorLeftBorder");
        c cVar5 = mapArr[i10].get("SensorBottomBorder");
        c cVar6 = mapArr[i10].get("SensorRightBorder");
        if (cVar2 == null) {
            if (cVar3 == null || cVar4 == null || cVar5 == null || cVar6 == null) {
                c cVar7 = mapArr[i10].get("ImageLength");
                c cVar8 = mapArr[i10].get("ImageWidth");
                if ((cVar7 == null || cVar8 == null) && (cVar = mapArr[i10].get("JPEGInterchangeFormat")) != null) {
                    h(bVar, cVar.f(this.f16233g), i10);
                    return;
                }
                return;
            }
            int iF = cVar3.f(this.f16233g);
            int iF2 = cVar5.f(this.f16233g);
            int iF3 = cVar6.f(this.f16233g);
            int iF4 = cVar4.f(this.f16233g);
            if (iF2 <= iF || iF3 <= iF4) {
                return;
            }
            c cVarD3 = c.d(iF2 - iF, this.f16233g);
            c cVarD4 = c.d(iF3 - iF4, this.f16233g);
            mapArr[i10].put("ImageLength", cVarD3);
            mapArr[i10].put("ImageWidth", cVarD4);
            return;
        }
        if (cVar2.f16247a == 5) {
            e[] eVarArr = (e[]) cVar2.h(this.f16233g);
            if (eVarArr == null || eVarArr.length != 2) {
                sb2 = new StringBuilder("Invalid crop size values. cropSize=");
                string = Arrays.toString(eVarArr);
                sb2.append(string);
                Log.w("ExifInterface", sb2.toString());
                return;
            }
            cVarD = c.c(eVarArr[0], this.f16233g);
            cVarD2 = c.c(eVarArr[1], this.f16233g);
            mapArr[i10].put("ImageWidth", cVarD);
            mapArr[i10].put("ImageLength", cVarD2);
        }
        int[] iArr = (int[]) cVar2.h(this.f16233g);
        if (iArr == null || iArr.length != 2) {
            sb2 = new StringBuilder("Invalid crop size values. cropSize=");
            string = Arrays.toString(iArr);
            sb2.append(string);
            Log.w("ExifInterface", sb2.toString());
            return;
        }
        cVarD = c.d(iArr[0], this.f16233g);
        cVarD2 = c.d(iArr[1], this.f16233g);
        mapArr[i10].put("ImageWidth", cVarD);
        mapArr[i10].put("ImageLength", cVarD2);
    }

    public a(String str) throws Throwable {
        boolean z10;
        d[][] dVarArr = J;
        this.f16231e = new HashMap[dVarArr.length];
        this.f16232f = new HashSet(dVarArr.length);
        this.f16233g = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            FileInputStream fileInputStream = null;
            this.f16230c = null;
            this.f16228a = str;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    try {
                        Os.lseek(fileInputStream2.getFD(), 0L, OsConstants.SEEK_CUR);
                        z10 = true;
                    } catch (Exception unused) {
                        if (f16217n) {
                            Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                        }
                        z10 = false;
                    }
                    if (z10) {
                        this.f16229b = fileInputStream2.getFD();
                    } else {
                        this.f16229b = null;
                    }
                    r(fileInputStream2);
                    try {
                        fileInputStream2.close();
                    } catch (RuntimeException e4) {
                        throw e4;
                    } catch (Exception unused2) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (RuntimeException e10) {
                            throw e10;
                        } catch (Exception unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            throw new NullPointerException("filename cannot be null");
        }
    }
}
