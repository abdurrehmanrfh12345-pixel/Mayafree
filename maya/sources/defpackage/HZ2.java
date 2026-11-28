package defpackage;

import java.security.MessageDigest;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class HZ2 {
    public static final void a(InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        to.d0(1463178302);
        if (((i | 6) & 11) == 2 && to.F()) {
            to.V();
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C5175jr(interfaceC0216Cb1, i, 6);
                return;
            }
            return;
        }
        C9113zb1 c9113zb1 = C9113zb1.b;
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C5175jr(c9113zb1, i, 5);
        }
    }

    public static final void b(InterfaceC0216Cb1 interfaceC0216Cb1, C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(-2105228848);
        if ((i & 6) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(c5802mM) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && to.F()) {
            to.V();
        } else {
            C1561Pa c1561Pa = C1561Pa.i;
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, interfaceC0216Cb1);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            int i4 = (((((i2 << 3) & 112) | (((i2 >> 3) & 14) | 384)) << 6) & 896) | 6;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, c1561Pa);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC3830eU.m((i4 >> 6) & 14, c5802mM, to, true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1665Qa(interfaceC0216Cb1, c5802mM, i, 2);
        }
    }

    public static Integer c(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (TX2.b(obj, "0")) {
            return 0;
        }
        return TX2.b(obj, "1") ? 1 : null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0102, code lost:
    
        if (r3[(r7 * 8) + (r11 - 1)] != r14) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x010d, code lost:
    
        r4 = java.lang.Integer.valueOf(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x010b, code lost:
    
        if (r3[(r7 * 8) + (r11 + 1)] == r14) goto L86;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String d(C4007fB1 c4007fB1) {
        int[] iArr;
        int i;
        StringBuilder sb = new StringBuilder();
        int i2 = 7;
        while (true) {
            iArr = c4007fB1.a;
            i = 0;
            if (-1 >= i2) {
                break;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < 8; i4++) {
                int i5 = iArr[(i2 * 8) + i4];
                if (i5 == 0) {
                    i3++;
                } else {
                    if (i3 > 0) {
                        sb.append(i3);
                        i3 = 0;
                    }
                    char charAt = " pnbrqk".charAt(i5 & 7);
                    if ((i5 >> 3) == 0) {
                        charAt = Character.toUpperCase(charAt);
                    }
                    sb.append(charAt);
                }
            }
            if (i3 > 0) {
                sb.append(i3);
            }
            if (i2 > 0) {
                sb.append('/');
            }
            i2--;
        }
        sb.append(' ');
        sb.append(c4007fB1.b == 0 ? 'w' : 'b');
        sb.append(' ');
        int i6 = c4007fB1.c;
        StringBuilder sb2 = new StringBuilder();
        if ((i6 & 1) != 0 && iArr[4] == 6 && iArr[7] == 4) {
            sb2.append('K');
        }
        if ((i6 & 2) != 0 && iArr[4] == 6 && iArr[0] == 4) {
            sb2.append('Q');
        }
        if ((i6 & 4) != 0 && iArr[60] == 14 && iArr[63] == 12) {
            sb2.append('k');
        }
        if ((i6 & 8) != 0 && iArr[60] == 14 && iArr[56] == 12) {
            sb2.append('q');
        }
        String sb3 = sb2.toString();
        String str = "-";
        if (sb3.length() == 0) {
            sb3 = "-";
        }
        sb.append(sb3);
        sb.append(' ');
        int i7 = c4007fB1.d;
        Integer num = null;
        if (i7 >= 0) {
            int i8 = c4007fB1.b;
            int i9 = i7 >> 3;
            if ((i8 != 0 || i9 == 5) && (i8 != 1 || i9 == 2)) {
                int i10 = i8 == 0 ? i7 - 8 : i7 + 8;
                if (iArr[i10] == (((i8 ^ 1) << 3) | 1) && iArr[i7] == 0) {
                    int i11 = (i8 << 3) | 1;
                    int i12 = i7 & 7;
                    int i13 = i10 >> 3;
                    if (i12 > 0) {
                    }
                    if (i12 < 7) {
                    }
                }
            }
        }
        if (num != null) {
            int intValue = num.intValue();
            StringBuilder sb4 = new StringBuilder();
            sb4.append((char) ((intValue & 7) + 97));
            sb4.append((char) ((intValue >> 3) + 49));
            String sb5 = sb4.toString();
            if (sb5 != null) {
                str = sb5;
            }
        }
        sb.append(str);
        byte[] digest = MessageDigest.getInstance("SHA-256").digest(sb.toString().getBytes(GC.a));
        StringBuilder sb6 = new StringBuilder(16);
        while (i < 8) {
            byte b = digest[i];
            sb6.append("0123456789abcdef".charAt((b & 255) >> 4));
            i = AbstractC5894mj.c("0123456789abcdef", b & 15, sb6, i, 1);
        }
        return sb6.toString();
    }

    public static String e(String str) {
        Object rk1;
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null) {
            return null;
        }
        String lowerCase = AbstractC8195vw.k("uci", jSONObject).toLowerCase(Locale.ROOT);
        if ((lowerCase.length() != 4 && lowerCase.length() != 5) || H03.b(lowerCase.substring(0, 2)) < 0 || H03.b(lowerCase.substring(2, 4)) < 0) {
            return null;
        }
        if (lowerCase.length() != 5 || AbstractC1564Pa2.y("qrbn", lowerCase.charAt(4))) {
            return lowerCase;
        }
        return null;
    }
}
