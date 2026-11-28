package defpackage;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: iK0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4795iK0 {
    public final String a;
    public final boolean b;
    public long c;
    public KJ0 d;
    public long e;
    public final CharsetDecoder f;
    public byte[] g;
    public final StringBuilder h;
    public boolean i;
    public final String j;

    public C4795iK0(String str, boolean z) {
        this.a = str;
        this.b = z;
        CharsetDecoder newDecoder = GC.a.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        this.f = newDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        this.g = new byte[0];
        this.h = new StringBuilder();
        this.i = !z;
        this.j = AbstractC1815Rl1.g("#MAYA_LIVE1 end ", str, " ");
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x024c, code lost:
    
        if (r5 < 604800000001L) goto L116;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a(byte[] bArr, long j) {
        byte[] bArr2;
        Long l;
        KJ0 kj0;
        JJ0 jj0;
        Object obj;
        byte[] bArr3 = bArr;
        if (this.d != null) {
            return "";
        }
        long j2 = this.c;
        if (j < j2) {
            bArr3 = AbstractC6140ni.m(bArr3, (int) BU2.i(j2 - j, bArr3.length), bArr3.length);
        } else if (j > j2) {
            b(j);
        }
        this.c += bArr3.length;
        if (bArr3.length == 0) {
            return "";
        }
        byte[] bArr4 = this.g;
        if (bArr4.length != 0) {
            bArr3 = AbstractC6140ni.D(bArr4, bArr3);
        }
        ByteBuffer wrap = ByteBuffer.wrap(bArr3);
        CharBuffer allocate = CharBuffer.allocate(bArr3.length + 8);
        this.f.decode(wrap, allocate, false);
        if (wrap.hasRemaining()) {
            bArr2 = new byte[wrap.remaining()];
            wrap.get(bArr2);
        } else {
            bArr2 = new byte[0];
        }
        this.g = bArr2;
        allocate.flip();
        String charBuffer = allocate.toString();
        StringBuilder sb = this.h;
        sb.append(charBuffer);
        if (!this.i) {
            int indexOf = sb.indexOf("\n");
            if (indexOf >= 0) {
                List d0 = AbstractC1564Pa2.d0(AbstractC1564Pa2.s0(sb.substring(0, indexOf)).toString(), new char[]{' '}, 0, 6);
                if (d0.size() >= 6 && TX2.b(d0.get(0), "#MAYA_LIVE1") && TX2.b(d0.get(1), "begin")) {
                    List<String> F = SK.F(d0, 4);
                    ArrayList arrayList = new ArrayList();
                    for (String str : F) {
                        int K = AbstractC1564Pa2.K(str, '=', 0, false, 6);
                        C1727Qp1 c1727Qp1 = K > 0 ? new C1727Qp1(str.substring(0, K), str.substring(K + 1)) : null;
                        if (c1727Qp1 != null) {
                            arrayList.add(c1727Qp1);
                        }
                    }
                    Map l2 = CP0.l(arrayList);
                    String str2 = (String) d0.get(2);
                    C3180bt0 c3180bt0 = MJ0.O;
                    String str3 = (String) d0.get(3);
                    c3180bt0.getClass();
                    Iterator it = MJ0.S.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (TX2.b(((MJ0) obj).N, str3)) {
                            break;
                        }
                    }
                    MJ0 mj0 = (MJ0) obj;
                    MJ0 mj02 = mj0 == null ? MJ0.P : mj0;
                    String str4 = (String) l2.get("wd");
                    String B = str4 != null ? GZ2.B(str4) : null;
                    String str5 = B == null ? "" : B;
                    String str6 = (String) l2.get("cmd");
                    String B2 = str6 != null ? GZ2.B(str6) : null;
                    jj0 = new JJ0(str2, mj02, str5, B2 == null ? "" : B2, TX2.b(l2.get("cut"), "1"));
                } else {
                    jj0 = null;
                }
                if (jj0 != null) {
                    sb.delete(0, indexOf + 1);
                }
                this.i = true;
            } else {
                if (sb.length() < 8192 && AbstractC1564Pa2.g0(sb, AbstractC1564Pa2.p0(sb.length(), "#MAYA_LIVE1"))) {
                    return "";
                }
                this.i = true;
            }
        }
        if (!this.b) {
            int length = sb.length();
            if (length <= 0) {
                return "";
            }
            String substring = sb.substring(0, length);
            sb.delete(0, length);
            return substring;
        }
        String str7 = this.j;
        int indexOf2 = sb.indexOf(str7);
        if (indexOf2 < 0) {
            int length2 = sb.length();
            int min = Math.min(str7.length() - 1, sb.length());
            loop3: while (true) {
                if (min <= 0) {
                    min = 0;
                    break;
                }
                int length3 = sb.length() - min;
                for (int i = 0; i < min; i++) {
                    if (sb.charAt(length3 + i) != str7.charAt(i)) {
                        break;
                    }
                }
                break loop3;
                min--;
            }
            int i2 = length2 - min;
            if (i2 <= 0) {
                return "";
            }
            String substring2 = sb.substring(0, i2);
            sb.delete(0, i2);
            return substring2;
        }
        int indexOf3 = sb.indexOf("\n", indexOf2);
        if (indexOf3 < 0) {
            if (indexOf2 <= 0) {
                return "";
            }
            String substring3 = sb.substring(0, indexOf2);
            sb.delete(0, indexOf2);
            return substring3;
        }
        String substring4 = sb.substring(indexOf2, indexOf3);
        StringBuilder sb2 = new StringBuilder("#MAYA_LIVE1 end ");
        String str8 = this.a;
        String g = AbstractC6454oy.g(sb2, str8, " ");
        int L = AbstractC1564Pa2.L(substring4, g, 0, false, 6);
        if (L < 0) {
            kj0 = null;
        } else {
            List<String> d02 = AbstractC1564Pa2.d0(AbstractC1564Pa2.s0(substring4.substring(g.length() + L)).toString(), new char[]{' '}, 0, 6);
            ArrayList arrayList2 = new ArrayList();
            for (String str9 : d02) {
                int K2 = AbstractC1564Pa2.K(str9, '=', 0, false, 6);
                C1727Qp1 c1727Qp12 = K2 > 0 ? new C1727Qp1(str9.substring(0, K2), str9.substring(K2 + 1)) : null;
                if (c1727Qp12 != null) {
                    arrayList2.add(c1727Qp12);
                }
            }
            Map l3 = CP0.l(arrayList2);
            String str10 = (String) l3.get("us");
            if (str10 != null && (l = AbstractC2292Wa2.l(str10)) != null) {
                long longValue = l.longValue();
                if (1 <= longValue) {
                }
            }
            l = null;
            String str11 = (String) l3.get("rc");
            kj0 = new KJ0(str8, str11 != null ? AbstractC2292Wa2.k(10, str11) : null, l);
        }
        this.d = kj0;
        String substring5 = sb.substring(0, indexOf2);
        sb.setLength(0);
        return substring5;
    }

    public final void b(long j) {
        long j2 = this.c;
        if (j <= j2) {
            return;
        }
        this.e = (j - j2) + this.e;
        this.c = j;
        this.g = new byte[0];
        this.f.reset();
        this.i = true;
    }
}
