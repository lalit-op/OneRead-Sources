package o9;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k9.d;

/* JADX INFO: loaded from: classes.dex */
public final class a extends androidx.appcompat.widget.wps.system.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f15015c = Pattern.compile("(.+?)='(.*?)';", 32);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharsetDecoder f15016a = com.google.common.base.b.f8160c.newDecoder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharsetDecoder f15017b = com.google.common.base.b.f8159b.newDecoder();

    @Override // androidx.appcompat.widget.wps.system.b
    public final k9.a t(d dVar, ByteBuffer byteBuffer) {
        String string;
        CharsetDecoder charsetDecoder = this.f15017b;
        CharsetDecoder charsetDecoder2 = this.f15016a;
        String str = null;
        try {
            string = charsetDecoder2.decode(byteBuffer).toString();
            charsetDecoder2.reset();
            byteBuffer.rewind();
        } catch (CharacterCodingException unused) {
            charsetDecoder2.reset();
            byteBuffer.rewind();
            try {
                String string2 = charsetDecoder.decode(byteBuffer).toString();
                charsetDecoder.reset();
                byteBuffer.rewind();
                string = string2;
            } catch (CharacterCodingException unused2) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                string = null;
            } catch (Throwable th2) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                throw th2;
            }
        } catch (Throwable th3) {
            charsetDecoder2.reset();
            byteBuffer.rewind();
            throw th3;
        }
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        if (string == null) {
            return new k9.a(new c(null, bArr, null));
        }
        Matcher matcher = f15015c.matcher(string);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strQ = a0.a.Q(strGroup);
                strQ.getClass();
                if (strQ.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strQ.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new k9.a(new c(str, bArr, str2));
    }
}
