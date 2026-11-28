package defpackage;

import com.google.crypto.tink.subtle.Base64;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* renamed from: Es2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0493Es2 {
    public final /* synthetic */ int a;

    public /* synthetic */ C0493Es2(int i) {
        this.a = i;
    }

    public static EnumC2202Ve0 a(AbstractC5032jH0 abstractC5032jH0) {
        if (abstractC5032jH0 instanceof ZG0 ? true : abstractC5032jH0 instanceof C4281gH0) {
            return EnumC2202Ve0.N;
        }
        if (abstractC5032jH0 instanceof C3278cH0) {
            return EnumC2202Ve0.O;
        }
        if (abstractC5032jH0 instanceof C4030fH0) {
            return EnumC2202Ve0.P;
        }
        if (abstractC5032jH0 instanceof C2777aH0) {
            return EnumC2202Ve0.Q;
        }
        if (abstractC5032jH0 instanceof C3028bH0) {
            return EnumC2202Ve0.R;
        }
        if (abstractC5032jH0 instanceof C3779eH0 ? true : abstractC5032jH0 instanceof C3529dH0) {
            return EnumC2202Ve0.S;
        }
        if (abstractC5032jH0 instanceof C4783iH0) {
            return EnumC2202Ve0.T;
        }
        if (abstractC5032jH0 instanceof C4532hH0) {
            return EnumC2202Ve0.U;
        }
        throw new RuntimeException();
    }

    public static String d(String str, List list) {
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC2396Xa2.o(AbstractC1564Pa2.s0((String) it.next()).toString(), "Maya")) {
                    return str;
                }
            }
        }
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(AbstractC1564Pa2.s0((String) it2.next()).toString().toLowerCase(Locale.ROOT));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        Set t0 = SK.t0(arrayList2);
        if (t0.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (AbstractC1489Oi.c(charAt)) {
                e(sb2, sb, t0);
                sb.append(charAt);
            } else {
                sb2.append(charAt);
            }
        }
        e(sb2, sb, t0);
        return sb.toString();
    }

    public static final void e(StringBuilder sb, StringBuilder sb2, Set set) {
        if (sb.length() == 0) {
            return;
        }
        sb2.append(set.contains(sb.toString().toLowerCase(Locale.ROOT)) ? "maya" : sb);
        sb.setLength(0);
    }

    public static C6510pB1 g(String str) {
        JSONObject jSONObject = new JSONObject(str);
        Y2 y2 = new Y2(jSONObject.optInt("max_ctx_turns", 6), jSONObject.optInt("max_ctx_pieces", 24), jSONObject.optInt("max_cur_pieces", 64));
        JSONObject optJSONObject = jSONObject.optJSONObject("runtime");
        if (optJSONObject == null) {
            return new C6510pB1(1, new X2(), y2);
        }
        return new C6510pB1(1, new X2((float) optJSONObject.optDouble("low", 0.0f), (float) optJSONObject.optDouble("high", 2.0f)), y2);
    }

    public static String h(EnumC6109na0 enumC6109na0) {
        switch (enumC6109na0 == null ? -1 : AbstractC6182ns1.a[enumC6109na0.ordinal()]) {
            case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                return "wajah pata nahi chali.";
            case 0:
            default:
                throw new RuntimeException();
            case 1:
                return "phone Maya account se link nahi hai.";
            case 2:
                return "server ne is phone ka login nahi maana; PC hub me dobara link karna padega.";
            case 3:
                return "server tak net nahi pahunch raha; net aate hi Retry dabana.";
            case 4:
                return "file bhejne wala server abhi chalu nahi hai.";
            case 5:
                return "server ne file ki seema nahi batayi; thodi der me dobara.";
            case 6:
                return "file server ki seema se badi hai.";
            case 7:
                return "pehle bheji files abhi doosri taraf li nahi gayi, jagah bhari hai; wo le li jaayein to dobara.";
            case 8:
                return "file server abhi bhara hua hai; thodi der me dobara.";
            case 9:
                return "server ne beech me mana kar diya; Retry karke dekho.";
            case 10:
                return "file raaste me kharab ho gayi (hash nahi mila); dobara bhejni padegi.";
            case 11:
                return "file ab server pe nahi hai (24 ghante me hat jaati hai); dobara bhejni padegi.";
            case 12:
                return "file ki jaankari adhuri aayi thi.";
            case TYPE_UINT32_VALUE:
                return "phone pe wo file padhi nahi ja saki (hat gayi ya permission nahi).";
            case TYPE_ENUM_VALUE:
                return "file khaali hai.";
            case 15:
                return "phone me jagah nahi bachi.";
            case 16:
                return "file aa gayi par Downloads me save nahi ho payi; Retry karke dekho.";
            case TYPE_SINT32_VALUE:
                return "cancel kar diya gaya.";
            case TYPE_SINT64_VALUE:
                return "PC tak khabar bhejne wala relay band hai.";
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return "PC ne file nahi li.";
            case 20:
                return "app beech me band ho gayi thi; Retry se wahin se aage chalegi.";
            case 21:
                return "Boss ke doosre device ne ye file pehle hi le li.";
        }
    }

    public static int i(byte[] bArr, int i, long j, int i2) {
        if (i2 == 0) {
            C0493Es2 c0493Es2 = AbstractC0701Gs2.a;
            if (i > -12) {
                return -1;
            }
            return i;
        }
        if (i2 == 1) {
            return AbstractC0701Gs2.c(i, AbstractC9178zr2.g(bArr, j));
        }
        if (i2 == 2) {
            return AbstractC0701Gs2.d(i, AbstractC9178zr2.g(bArr, j), AbstractC9178zr2.g(bArr, j + 1));
        }
        throw new AssertionError();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b(byte[] bArr, int i, int i2) {
        switch (this.a) {
            case 0:
                if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
                }
                int i3 = i + i2;
                char[] cArr = new char[i2];
                int i4 = 0;
                while (i < i3) {
                    byte b = bArr[i];
                    if (b < 0) {
                        while (i < i3) {
                            int i5 = i + 1;
                            byte b2 = bArr[i];
                            if (b2 >= 0) {
                                int i6 = i4 + 1;
                                cArr[i4] = (char) b2;
                                while (i5 < i3) {
                                    byte b3 = bArr[i5];
                                    if (b3 >= 0) {
                                        i5++;
                                        cArr[i6] = (char) b3;
                                        i6++;
                                    } else {
                                        i4 = i6;
                                        i = i5;
                                    }
                                }
                                i4 = i6;
                                i = i5;
                            } else if (b2 < -32) {
                                if (i5 >= i3) {
                                    throw C8958yz0.a();
                                }
                                i += 2;
                                byte b4 = bArr[i5];
                                int i7 = i4 + 1;
                                if (b2 < -62 || AbstractC4574hR2.c(b4)) {
                                    throw C8958yz0.a();
                                }
                                cArr[i4] = (char) ((b4 & 63) | ((b2 & 31) << 6));
                                i4 = i7;
                            } else {
                                if (b2 >= -16) {
                                    if (i5 >= i3 - 2) {
                                        throw C8958yz0.a();
                                    }
                                    byte b5 = bArr[i5];
                                    int i8 = i + 3;
                                    byte b6 = bArr[i + 2];
                                    i += 4;
                                    byte b7 = bArr[i8];
                                    int i9 = i4 + 1;
                                    if (!AbstractC4574hR2.c(b5)) {
                                        if ((((b5 + 112) + (b2 << 28)) >> 30) == 0 && !AbstractC4574hR2.c(b6) && !AbstractC4574hR2.c(b7)) {
                                            int i10 = ((b5 & 63) << 12) | ((b2 & 7) << 18) | ((b6 & 63) << 6) | (b7 & 63);
                                            cArr[i4] = (char) ((i10 >>> 10) + 55232);
                                            cArr[i9] = (char) ((i10 & 1023) + 56320);
                                            i4 += 2;
                                        }
                                    }
                                    throw C8958yz0.a();
                                }
                                if (i5 >= i3 - 1) {
                                    throw C8958yz0.a();
                                }
                                int i11 = i + 2;
                                byte b8 = bArr[i5];
                                i += 3;
                                byte b9 = bArr[i11];
                                int i12 = i4 + 1;
                                if (AbstractC4574hR2.c(b8) || ((b2 == -32 && b8 < -96) || ((b2 == -19 && b8 >= -96) || AbstractC4574hR2.c(b9)))) {
                                    throw C8958yz0.a();
                                }
                                cArr[i4] = (char) (((b8 & 63) << 6) | ((b2 & 15) << 12) | (b9 & 63));
                                i4 = i12;
                            }
                        }
                        return new String(cArr, 0, i4);
                    }
                    i++;
                    cArr[i4] = (char) b;
                    i4++;
                }
                while (i < i3) {
                }
                return new String(cArr, 0, i4);
            default:
                Charset charset = AbstractC1866Ry0.a;
                String str = new String(bArr, i, i2, charset);
                if (str.contains("�") && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i, i2 + i))) {
                    throw C8958yz0.a();
                }
                return str;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:?, code lost:
    
        return r26 + r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(CharSequence charSequence, byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        char charAt;
        long j;
        String str;
        String str2;
        int i5;
        char charAt2;
        switch (this.a) {
            case 0:
                int length = charSequence.length();
                int i6 = i2 + i;
                int i7 = 0;
                while (i7 < length && (i4 = i7 + i) < i6 && (charAt = charSequence.charAt(i7)) < 128) {
                    bArr[i4] = (byte) charAt;
                    i7++;
                }
                int i8 = i + i7;
                while (i7 < length) {
                    char charAt3 = charSequence.charAt(i7);
                    if (charAt3 < 128 && i8 < i6) {
                        bArr[i8] = (byte) charAt3;
                        i8++;
                    } else if (charAt3 < 2048 && i8 <= i6 - 2) {
                        int i9 = i8 + 1;
                        bArr[i8] = (byte) ((charAt3 >>> 6) | 960);
                        i8 += 2;
                        bArr[i9] = (byte) ((charAt3 & '?') | 128);
                    } else {
                        if ((charAt3 >= 55296 && 57343 >= charAt3) || i8 > i6 - 3) {
                            if (i8 > i6 - 4) {
                                if (55296 <= charAt3 && charAt3 <= 57343 && ((i3 = i7 + 1) == charSequence.length() || !Character.isSurrogatePair(charAt3, charSequence.charAt(i3)))) {
                                    throw new C0597Fs2(i7, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt3 + " at index " + i8);
                            }
                            int i10 = i7 + 1;
                            if (i10 != charSequence.length()) {
                                char charAt4 = charSequence.charAt(i10);
                                if (Character.isSurrogatePair(charAt3, charAt4)) {
                                    int codePoint = Character.toCodePoint(charAt3, charAt4);
                                    bArr[i8] = (byte) ((codePoint >>> 18) | 240);
                                    bArr[i8 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i11 = i8 + 3;
                                    bArr[i8 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i8 += 4;
                                    bArr[i11] = (byte) ((codePoint & 63) | 128);
                                    i7 = i10;
                                } else {
                                    i7 = i10;
                                }
                            }
                            throw new C0597Fs2(i7 - 1, length);
                        }
                        bArr[i8] = (byte) ((charAt3 >>> '\f') | 480);
                        int i12 = i8 + 2;
                        bArr[i8 + 1] = (byte) (((charAt3 >>> 6) & 63) | 128);
                        i8 += 3;
                        bArr[i12] = (byte) ((charAt3 & '?') | 128);
                    }
                    i7++;
                }
                return i8;
            default:
                long j2 = i;
                long j3 = i2 + j2;
                int length2 = charSequence.length();
                String str3 = " at index ";
                String str4 = "Failed writing ";
                if (length2 > i2 || bArr.length - i2 < i) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length2 - 1) + " at index " + (i + i2));
                }
                int i13 = 0;
                while (true) {
                    j = 1;
                    if (i13 < length2 && (charAt2 = charSequence.charAt(i13)) < 128) {
                        AbstractC9178zr2.n(bArr, j2, (byte) charAt2);
                        i13++;
                        j2 = 1 + j2;
                    }
                }
                if (i13 != length2) {
                    while (i13 < length2) {
                        char charAt5 = charSequence.charAt(i13);
                        if (charAt5 < 128 && j2 < j3) {
                            AbstractC9178zr2.n(bArr, j2, (byte) charAt5);
                            str2 = str4;
                            j2 += j;
                            str = str3;
                        } else if (charAt5 >= 2048 || j2 > j3 - 2) {
                            str = str3;
                            str2 = str4;
                            if ((charAt5 >= 55296 && 57343 >= charAt5) || j2 > j3 - 3) {
                                if (j2 > j3 - 4) {
                                    if (55296 <= charAt5 && charAt5 <= 57343 && ((i5 = i13 + 1) == length2 || !Character.isSurrogatePair(charAt5, charSequence.charAt(i5)))) {
                                        throw new C0597Fs2(i13, length2);
                                    }
                                    throw new ArrayIndexOutOfBoundsException(str2 + charAt5 + str + j2);
                                }
                                int i14 = i13 + 1;
                                if (i14 != length2) {
                                    char charAt6 = charSequence.charAt(i14);
                                    if (Character.isSurrogatePair(charAt5, charAt6)) {
                                        int codePoint2 = Character.toCodePoint(charAt5, charAt6);
                                        AbstractC9178zr2.n(bArr, j2, (byte) ((codePoint2 >>> 18) | 240));
                                        AbstractC9178zr2.n(bArr, j2 + 1, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                        long j4 = 3 + j2;
                                        AbstractC9178zr2.n(bArr, j2 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                        j2 += 4;
                                        AbstractC9178zr2.n(bArr, j4, (byte) ((codePoint2 & 63) | 128));
                                        i13 = i14;
                                    } else {
                                        i13 = i14;
                                    }
                                }
                                throw new C0597Fs2(i13 - 1, length2);
                            }
                            AbstractC9178zr2.n(bArr, j2, (byte) ((charAt5 >>> '\f') | 480));
                            long j5 = j2 + 2;
                            AbstractC9178zr2.n(bArr, j2 + 1, (byte) (((charAt5 >>> 6) & 63) | 128));
                            j2 += 3;
                            AbstractC9178zr2.n(bArr, j5, (byte) ((charAt5 & '?') | 128));
                        } else {
                            str = str3;
                            str2 = str4;
                            long j6 = j2 + j;
                            AbstractC9178zr2.n(bArr, j2, (byte) ((charAt5 >>> 6) | 960));
                            j2 += 2;
                            AbstractC9178zr2.n(bArr, j6, (byte) ((charAt5 & '?') | 128));
                        }
                        i13++;
                        str3 = str;
                        str4 = str2;
                        j = 1;
                    }
                }
                return (int) j2;
        }
    }

    public final int f(byte[] bArr, int i, int i2) {
        int i3;
        int i4 = i;
        switch (this.a) {
            case 0:
                break;
            default:
                if ((i4 | i2 | (bArr.length - i2)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
                }
                long j = i4;
                int i5 = (int) (i2 - j);
                long j2 = 1;
                if (i5 < 16) {
                    i3 = 0;
                } else {
                    int i6 = 8 - (((int) j) & 7);
                    long j3 = j;
                    i3 = 0;
                    while (true) {
                        if (i3 < i6) {
                            long j4 = j3 + 1;
                            if (AbstractC9178zr2.g(bArr, j3) >= 0) {
                                i3++;
                                j3 = j4;
                            }
                        } else {
                            while (true) {
                                int i7 = i3 + 8;
                                if (i7 <= i5) {
                                    if ((AbstractC9178zr2.c.h(bArr, AbstractC9178zr2.f + j3) & (-9187201950435737472L)) == 0) {
                                        j3 += 8;
                                        i3 = i7;
                                    }
                                }
                            }
                            while (true) {
                                if (i3 < i5) {
                                    long j5 = j3 + 1;
                                    if (AbstractC9178zr2.g(bArr, j3) >= 0) {
                                        i3++;
                                        j3 = j5;
                                    }
                                } else {
                                    i3 = i5;
                                }
                            }
                        }
                    }
                }
                int i8 = i5 - i3;
                long j6 = j + i3;
                while (true) {
                    byte b = 0;
                    while (true) {
                        if (i8 > 0) {
                            long j7 = j6 + j2;
                            b = AbstractC9178zr2.g(bArr, j6);
                            if (b >= 0) {
                                i8--;
                                j6 = j7;
                            } else {
                                j6 = j7;
                            }
                        }
                    }
                    if (i8 == 0) {
                        return 0;
                    }
                    int i9 = i8 - 1;
                    if (b < -32) {
                        if (i9 == 0) {
                            return b;
                        }
                        i8 -= 2;
                        if (b >= -62) {
                            long j8 = j6 + j2;
                            if (AbstractC9178zr2.g(bArr, j6) <= -65) {
                                j6 = j8;
                                j2 = 1;
                            }
                        }
                    } else if (b < -16) {
                        if (i9 < 2) {
                            return i(bArr, b, j6, i9);
                        }
                        i8 -= 3;
                        long j9 = j6 + j2;
                        byte g = AbstractC9178zr2.g(bArr, j6);
                        if (g <= -65 && ((b != -32 || g >= -96) && (b != -19 || g < -96))) {
                            j6 += 2;
                            if (AbstractC9178zr2.g(bArr, j9) <= -65) {
                                j2 = 1;
                            }
                        }
                    } else {
                        if (i9 < 3) {
                            return i(bArr, b, j6, i9);
                        }
                        i8 -= 4;
                        long j10 = j6 + j2;
                        byte g2 = AbstractC9178zr2.g(bArr, j6);
                        if (g2 <= -65) {
                            if ((((g2 + 112) + (b << 28)) >> 30) == 0) {
                                long j11 = j6 + 2;
                                if (AbstractC9178zr2.g(bArr, j10) <= -65) {
                                    j6 += 3;
                                    if (AbstractC9178zr2.g(bArr, j11) <= -65) {
                                        j2 = 1;
                                    }
                                }
                            }
                        }
                    }
                }
                return -1;
        }
        while (i4 < i2 && bArr[i4] >= 0) {
            i4++;
        }
        if (i4 >= i2) {
            return 0;
        }
        while (i4 < i2) {
            int i10 = i4 + 1;
            byte b2 = bArr[i4];
            if (b2 < 0) {
                if (b2 < -32) {
                    if (i10 >= i2) {
                        return b2;
                    }
                    if (b2 >= -62) {
                        i4 += 2;
                        if (bArr[i10] > -65) {
                        }
                    }
                    return -1;
                }
                if (b2 < -16) {
                    if (i10 >= i2 - 1) {
                        return AbstractC0701Gs2.a(bArr, i10, i2);
                    }
                    int i11 = i4 + 2;
                    byte b3 = bArr[i10];
                    if (b3 <= -65 && ((b2 != -32 || b3 >= -96) && (b2 != -19 || b3 < -96))) {
                        i4 += 3;
                        if (bArr[i11] > -65) {
                        }
                    }
                    return -1;
                }
                if (i10 >= i2 - 2) {
                    return AbstractC0701Gs2.a(bArr, i10, i2);
                }
                int i12 = i4 + 2;
                byte b4 = bArr[i10];
                if (b4 <= -65) {
                    if ((((b4 + 112) + (b2 << 28)) >> 30) == 0) {
                        int i13 = i4 + 3;
                        if (bArr[i12] <= -65) {
                            i4 += 4;
                            if (bArr[i13] > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
            i4 = i10;
        }
        return 0;
    }
}
