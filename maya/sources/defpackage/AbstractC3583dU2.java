package defpackage;

import java.net.IDN;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* renamed from: dU2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3583dU2 {
    public static C0554Fi a() {
        C0554Fi c0554Fi = C0554Fi.l.f;
        if (c0554Fi == null) {
            long nanoTime = System.nanoTime();
            C0554Fi.i.await(C0554Fi.j, TimeUnit.MILLISECONDS);
            if (C0554Fi.l.f != null || System.nanoTime() - nanoTime < C0554Fi.k) {
                return null;
            }
            return C0554Fi.l;
        }
        long nanoTime2 = c0554Fi.g - System.nanoTime();
        if (nanoTime2 > 0) {
            C0554Fi.i.await(nanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        C0554Fi.l.f = c0554Fi.f;
        c0554Fi.f = null;
        return c0554Fi;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00cf, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InetAddress b(int i, String str, int i2) {
        int i3;
        int i4;
        int i5 = 16;
        byte[] bArr = new byte[16];
        int i6 = 0;
        int i7 = i;
        int i8 = -1;
        int i9 = -1;
        while (true) {
            if (i7 >= i2) {
                i3 = i5;
                break;
            }
            if (i6 != i5) {
                int i10 = i7 + 2;
                if (i10 <= i2 && str.startsWith("::", i7)) {
                    if (i8 == -1) {
                        i6 += 2;
                        if (i10 != i2) {
                            i8 = i6;
                            i9 = i10;
                            i7 = i9;
                            int i11 = 0;
                            while (i7 < i2) {
                            }
                            i4 = i7 - i9;
                            if (i4 == 0) {
                                break;
                            }
                            break;
                        }
                        i3 = i5;
                        i8 = i6;
                        break;
                    }
                    return null;
                }
                if (i6 != 0) {
                    if (!str.startsWith(":", i7)) {
                        if (str.startsWith(".", i7)) {
                            int i12 = i6 - 2;
                            int i13 = i12;
                            loop2: while (true) {
                                if (i9 < i2) {
                                    if (i13 == i5) {
                                        break;
                                    }
                                    if (i13 != i12) {
                                        if (str.charAt(i9) != '.') {
                                            break;
                                        }
                                        i9++;
                                    }
                                    int i14 = i9;
                                    int i15 = 0;
                                    while (i14 < i2) {
                                        char charAt = str.charAt(i14);
                                        if (TX2.c(charAt, 48) < 0 || TX2.c(charAt, 57) > 0) {
                                            break;
                                        }
                                        if ((i15 == 0 && i9 != i14) || (i15 = ((i15 * 10) + charAt) - 48) > 255) {
                                            break loop2;
                                        }
                                        i14++;
                                    }
                                    if (i14 - i9 == 0) {
                                        break;
                                    }
                                    bArr[i13] = (byte) i15;
                                    i13++;
                                    i9 = i14;
                                    i5 = 16;
                                } else if (i13 == i6 + 2) {
                                    i6 += 2;
                                    i3 = 16;
                                }
                            }
                        }
                        return null;
                    }
                    i7++;
                }
                i9 = i7;
                i7 = i9;
                int i112 = 0;
                while (i7 < i2) {
                    int r = AbstractC1013Js2.r(str.charAt(i7));
                    if (r == -1) {
                        break;
                    }
                    i112 = (i112 << 4) + r;
                    i7++;
                }
                i4 = i7 - i9;
                if (i4 == 0 || i4 > 4) {
                    break;
                }
                int i16 = i6 + 1;
                bArr[i6] = (byte) ((i112 >>> 8) & 255);
                i6 += 2;
                bArr[i16] = (byte) (i112 & 255);
                i5 = 16;
            } else {
                return null;
            }
        }
        if (i6 != i3) {
            if (i8 == -1) {
                return null;
            }
            int i17 = i6 - i8;
            System.arraycopy(bArr, i8, bArr, 16 - i17, i17);
            Arrays.fill(bArr, i8, (16 - i6) + i8, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    public static boolean c(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static String d(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(8);
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (!AbstractC5857mZ2.c(charAt) && charAt != '-') {
                char upperCase = Character.toUpperCase(charAt);
                if (AbstractC1564Pa2.K("23456789ABCDEFGHJKLMNPQRSTUVWXYZ", upperCase, 0, false, 6) < 0) {
                    return null;
                }
                sb.append(upperCase);
                if (sb.length() > 8) {
                    return null;
                }
            }
        }
        if (sb.length() != 8) {
            return null;
        }
        String sb2 = sb.toString();
        return AbstractC3830eU.j(sb2.substring(0, 4), "-", sb2.substring(4));
    }

    /* JADX WARN: Type inference failed for: r9v8, types: [Ss, java.lang.Object] */
    public static final String e(String str) {
        int i = 0;
        int i2 = -1;
        if (!AbstractC1564Pa2.x(str, ":", false)) {
            try {
                String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i3 = 0; i3 < length; i3++) {
                    char charAt = lowerCase.charAt(i3);
                    if (TX2.c(charAt, 31) <= 0 || TX2.c(charAt, 127) >= 0 || AbstractC1564Pa2.K(" #%/:?@[\\]", charAt, 0, false, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress b = (AbstractC2396Xa2.u(str, "[", false) && AbstractC2396Xa2.m(str, "]", false)) ? b(1, str, str.length() - 1) : b(0, str, str.length());
        if (b == null) {
            return null;
        }
        byte[] address = b.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return b.getHostAddress();
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < address.length) {
            int i6 = i4;
            while (i6 < 16 && address[i6] == 0 && address[i6 + 1] == 0) {
                i6 += 2;
            }
            int i7 = i6 - i4;
            if (i7 > i5 && i7 >= 4) {
                i2 = i4;
                i5 = i7;
            }
            i4 = i6 + 2;
        }
        ?? obj = new Object();
        while (i < address.length) {
            if (i == i2) {
                obj.f0(58);
                i += i5;
                if (i == 16) {
                    obj.f0(58);
                }
            } else {
                if (i > 0) {
                    obj.f0(58);
                }
                byte b2 = address[i];
                byte[] bArr = AbstractC1013Js2.a;
                obj.r0(((b2 & 255) << 8) | (address[i + 1] & 255));
                i += 2;
            }
        }
        return obj.P();
    }
}
