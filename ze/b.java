package ze;

import af.c;
import com.rtfparserkit.parser.standard.i;
import com.rtfparserkit.rtf.Command;
import java.io.EOFException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public class b extends a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Charset f19954v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public OutputStream f19955w;

    @Override // ze.a
    public final void Y(String str) {
        try {
            this.f19955w.write(str.getBytes(this.f19954v));
        } catch (IOException e4) {
            throw new RuntimeException(e4);
        }
    }

    public final void Z(c cVar, FileOutputStream fileOutputStream, String str) throws EOFException {
        int iA;
        int i10;
        boolean z10;
        int i11;
        this.f19955w = fileOutputStream;
        this.f19954v = Charset.forName(str);
        i iVar = new i();
        this.t = Command.rtf;
        iVar.f10088a = new com.rtfparserkit.parser.standard.c(this);
        bf.a aVar = new bf.a();
        aVar.f4789a = cVar;
        aVar.f4792e = iVar;
        aVar.f4790b = 0;
        aVar.f4791c = false;
        aVar.d = new w3.a();
        iVar.e();
        aVar.f4791c = false;
        while (true) {
            int i12 = cVar.read();
            if (i12 == -1) {
                int i13 = aVar.f4790b;
                if (i13 < 0) {
                    throw new IllegalStateException("Group stack underflow");
                }
                if (i13 > 0) {
                    throw new IllegalStateException("Unmatched brace");
                }
                iVar.o();
                return;
            }
            if (aVar.f4790b < 0) {
                throw new IllegalStateException("Group stack underflow");
            }
            if (i12 == 9) {
                aVar.a();
                iVar.l(Command.tab, 0, false);
            } else if (i12 != 10 && i12 != 13) {
                boolean z11 = true;
                if (i12 == 92) {
                    StringBuilder sb2 = new StringBuilder();
                    StringBuilder sb3 = new StringBuilder();
                    int i14 = aVar.f4789a.read();
                    if (i14 == -1) {
                        throw new EOFException();
                    }
                    sb2.append((char) i14);
                    if (Character.isLetter(i14)) {
                        do {
                            i10 = aVar.f4789a.read();
                            if (i10 == -1 || !Character.isLetter(i10)) {
                                break;
                            } else {
                                sb2.append((char) i10);
                            }
                        } while (sb2.length() <= 30);
                        if (i10 == -1) {
                            throw new EOFException();
                        }
                        if (sb2.length() > 30) {
                            throw new IllegalArgumentException("Invalid keyword: " + sb2.toString());
                        }
                        if (i10 == 45) {
                            i10 = aVar.f4789a.read();
                            if (i10 == -1) {
                                throw new EOFException();
                            }
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (Character.isDigit(i10)) {
                            sb3.append((char) i10);
                            do {
                                i10 = aVar.f4789a.read();
                                if (i10 == -1 || !Character.isDigit(i10)) {
                                    break;
                                } else {
                                    sb3.append((char) i10);
                                }
                            } while (sb3.length() <= 20);
                            if (sb3.length() > 20) {
                                throw new IllegalArgumentException("Invalid parameter: " + sb3.toString());
                            }
                            i11 = Integer.parseInt(sb3.toString());
                            if (z10) {
                                i11 = -i11;
                            }
                        } else {
                            z11 = false;
                            i11 = 0;
                        }
                        if (i10 != 32) {
                            aVar.f4789a.a(i10);
                        }
                        aVar.b(sb2, i11, z11);
                    } else {
                        aVar.b(sb2, 0, false);
                    }
                } else if (i12 == 123) {
                    aVar.a();
                    aVar.f4790b++;
                    aVar.f4792e.h();
                } else if (i12 == 125) {
                    aVar.f4793f = false;
                    aVar.a();
                    aVar.f4792e.m();
                    aVar.f4790b--;
                } else if (aVar.f4793f) {
                    continue;
                } else if (aVar.f4791c) {
                    int iA2 = df.a.a(i12) << 4;
                    int i15 = aVar.f4789a.read();
                    if (i15 == -1) {
                        throw new IllegalStateException("Unexpected end of file");
                    }
                    if (i15 == 92) {
                        iA = iA2 >> 4;
                        aVar.f4789a.a(i15);
                    } else {
                        iA = iA2 + df.a.a(i15);
                    }
                    aVar.d.b(iA);
                    aVar.f4791c = false;
                } else {
                    aVar.d.b(i12);
                }
            }
        }
    }
}
