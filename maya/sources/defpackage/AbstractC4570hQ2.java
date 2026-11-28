package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONObject;

/* renamed from: hQ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4570hQ2 {
    public static C1854Rv0 a;

    public static String a(C0481Ep2 c0481Ep2, String str) {
        return "early_end=" + c0481Ep2.a + " sure=" + String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c0481Ep2.b)}, 1)) + " early_ms=" + c0481Ep2.c + " quiet_ms=" + c0481Ep2.d + " hold_ms=" + c0481Ep2.e + " whole_turn=" + c0481Ep2.f + " from=" + str;
    }

    public static JSONObject b(C0481Ep2 c0481Ep2) {
        return new JSONObject().put("earlyEnd", c0481Ep2.a).put("sure", c0481Ep2.b).put("earlyMs", c0481Ep2.c).put("quietMs", c0481Ep2.d).put("holdMs", c0481Ep2.e).put("wholeTurn", c0481Ep2.f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
    
        if (r1 <= 0.99f) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0481Ep2 c(JSONObject jSONObject) {
        float f;
        C0481Ep2 c0481Ep2 = new C0481Ep2();
        if (jSONObject == null) {
            return c0481Ep2;
        }
        double optDouble = jSONObject.optDouble("sure", Double.NaN);
        long optLong = jSONObject.optLong("earlyMs", -1L);
        long optLong2 = jSONObject.optLong("quietMs", -1L);
        long optLong3 = jSONObject.optLong("holdMs", -1L);
        boolean optBoolean = jSONObject.has("earlyEnd") ? jSONObject.optBoolean("earlyEnd", true) : true;
        if (!Double.isNaN(optDouble)) {
            f = (float) optDouble;
            if (f >= 0.8f) {
            }
        }
        f = 0.92f;
        if (250 > optLong || optLong >= 801) {
            optLong = 400;
        }
        long j = optLong;
        if (200 > optLong2 || optLong2 >= 701) {
            optLong2 = 300;
        }
        long j2 = optLong2;
        if (1500 > optLong3 || optLong3 >= 8001) {
            optLong3 = 3000;
        }
        return new C0481Ep2(optBoolean, f, j, j2, optLong3, jSONObject.has("wholeTurn") && jSONObject.optBoolean("wholeTurn", false));
    }

    public static final int d(int i, int i2) {
        return (i & 16777215) | (BU2.l(i2, 0, 255) << 24);
    }

    public static int e(byte[] bArr, int i, C7050rL2 c7050rL2) {
        int m = m(bArr, i, c7050rL2);
        int i2 = c7050rL2.a;
        if (i2 < 0) {
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 > bArr.length - m) {
            throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i2 == 0) {
            c7050rL2.c = JL2.O;
            return m;
        }
        c7050rL2.c = JL2.s(bArr, m, i2);
        return m + i2;
    }

    public static int f(int i, byte[] bArr, int i2, int i3, BM2 bm2, FM2 fm2, C7050rL2 c7050rL2) {
        C6305oM2 c6305oM2 = bm2.zzb;
        fm2.getClass();
        throw null;
    }

    public static int g(int i, byte[] bArr) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static int h(FO2 fo2, byte[] bArr, int i, int i2, int i3, C7050rL2 c7050rL2) {
        Object e = fo2.e();
        int q = q(e, fo2, bArr, i, i2, i3, c7050rL2);
        fo2.a(e);
        c7050rL2.c = e;
        return q;
    }

    public static int i(FO2 fo2, int i, byte[] bArr, int i2, int i3, VM2 vm2, C7050rL2 c7050rL2) {
        Object e = fo2.e();
        int r = r(e, fo2, bArr, i2, i3, c7050rL2);
        fo2.a(e);
        c7050rL2.c = e;
        vm2.add(e);
        while (r < i3) {
            int m = m(bArr, r, c7050rL2);
            if (i != c7050rL2.a) {
                break;
            }
            Object e2 = fo2.e();
            int r2 = r(e2, fo2, bArr, m, i3, c7050rL2);
            fo2.a(e2);
            c7050rL2.c = e2;
            vm2.add(e2);
            r = r2;
        }
        return r;
    }

    public static int j(byte[] bArr, int i, VM2 vm2, C7050rL2 c7050rL2) {
        KM2 km2 = (KM2) vm2;
        int m = m(bArr, i, c7050rL2);
        int i2 = c7050rL2.a + m;
        while (m < i2) {
            m = m(bArr, m, c7050rL2);
            km2.h(c7050rL2.a);
        }
        if (m == i2) {
            return m;
        }
        throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int k(byte[] bArr, int i, C7050rL2 c7050rL2) {
        int m = m(bArr, i, c7050rL2);
        int i2 = c7050rL2.a;
        if (i2 < 0) {
            throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 == 0) {
            c7050rL2.c = "";
            return m;
        }
        c7050rL2.c = new String(bArr, m, i2, XM2.a);
        return m + i2;
    }

    public static int l(int i, byte[] bArr, int i2, int i3, C6317oP2 c6317oP2, C7050rL2 c7050rL2) {
        if ((i >>> 3) == 0) {
            throw new IOException("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int p = p(bArr, i2, c7050rL2);
            c6317oP2.c(i, Long.valueOf(c7050rL2.b));
            return p;
        }
        if (i4 == 1) {
            c6317oP2.c(i, Long.valueOf(t(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int m = m(bArr, i2, c7050rL2);
            int i5 = c7050rL2.a;
            if (i5 < 0) {
                throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i5 > bArr.length - m) {
                throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i5 == 0) {
                c6317oP2.c(i, JL2.O);
            } else {
                c6317oP2.c(i, JL2.s(bArr, m, i5));
            }
            return m + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new IOException("Protocol message contained an invalid tag (zero).");
            }
            c6317oP2.c(i, Integer.valueOf(g(i2, bArr)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        C6317oP2 b = C6317oP2.b();
        int i7 = c7050rL2.e + 1;
        c7050rL2.e = i7;
        if (i7 >= 100) {
            throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i8 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int m2 = m(bArr, i2, c7050rL2);
            i8 = c7050rL2.a;
            if (i8 == i6) {
                i2 = m2;
                break;
            }
            i2 = l(i8, bArr, m2, i3, b, c7050rL2);
        }
        c7050rL2.e--;
        if (i2 > i3 || i8 != i6) {
            throw new IOException("Failed to parse the message.");
        }
        c6317oP2.c(i, b);
        return i2;
    }

    public static int m(byte[] bArr, int i, C7050rL2 c7050rL2) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return n(b, bArr, i2, c7050rL2);
        }
        c7050rL2.a = b;
        return i2;
    }

    public static int n(int i, byte[] bArr, int i2, C7050rL2 c7050rL2) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            c7050rL2.a = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & Byte.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            c7050rL2.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & Byte.MAX_VALUE) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            c7050rL2.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & Byte.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            c7050rL2.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                c7050rL2.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int o(int i, byte[] bArr, int i2, int i3, VM2 vm2, C7050rL2 c7050rL2) {
        KM2 km2 = (KM2) vm2;
        int m = m(bArr, i2, c7050rL2);
        km2.h(c7050rL2.a);
        while (m < i3) {
            int m2 = m(bArr, m, c7050rL2);
            if (i != c7050rL2.a) {
                break;
            }
            m = m(bArr, m2, c7050rL2);
            km2.h(c7050rL2.a);
        }
        return m;
    }

    public static int p(byte[] bArr, int i, C7050rL2 c7050rL2) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            c7050rL2.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | ((b & Byte.MAX_VALUE) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            i4 += 7;
            j2 |= (r10 & Byte.MAX_VALUE) << i4;
            b = bArr[i3];
            i3 = i5;
        }
        c7050rL2.b = j2;
        return i3;
    }

    public static int q(Object obj, FO2 fo2, byte[] bArr, int i, int i2, int i3, C7050rL2 c7050rL2) {
        TN2 tn2 = (TN2) fo2;
        int i4 = c7050rL2.e + 1;
        c7050rL2.e = i4;
        if (i4 >= 100) {
            throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int t = tn2.t(obj, bArr, i, i2, i3, c7050rL2);
        c7050rL2.e--;
        c7050rL2.c = obj;
        return t;
    }

    public static int r(Object obj, FO2 fo2, byte[] bArr, int i, int i2, C7050rL2 c7050rL2) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = n(i4, bArr, i3, c7050rL2);
            i4 = c7050rL2.a;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i6 = c7050rL2.e + 1;
        c7050rL2.e = i6;
        if (i6 >= 100) {
            throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i7 = i4 + i5;
        fo2.f(obj, bArr, i5, i7, c7050rL2);
        c7050rL2.e--;
        c7050rL2.c = obj;
        return i7;
    }

    public static int s(int i, byte[] bArr, int i2, int i3, C7050rL2 c7050rL2) {
        if ((i >>> 3) == 0) {
            throw new IOException("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return p(bArr, i2, c7050rL2);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return m(bArr, i2, c7050rL2) + c7050rL2.a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw new IOException("Protocol message contained an invalid tag (zero).");
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = m(bArr, i2, c7050rL2);
            i6 = c7050rL2.a;
            if (i6 == i5) {
                break;
            }
            i2 = s(i6, bArr, i2, i3, c7050rL2);
        }
        if (i2 > i3 || i6 != i5) {
            throw new IOException("Failed to parse the message.");
        }
        return i2;
    }

    public static long t(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }
}
