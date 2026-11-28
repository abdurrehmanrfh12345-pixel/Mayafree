package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: Lp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1207Lp0 {
    public String a;
    public String d;
    public final ArrayList f;
    public ArrayList g;
    public String h;
    public String b = "";
    public String c = "";
    public int e = -1;

    public C1207Lp0() {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        arrayList.add("");
    }

    public final C1414Np0 a() {
        ArrayList arrayList;
        String str = this.a;
        if (str == null) {
            throw new IllegalStateException("scheme == null");
        }
        String F = C1310Mp0.F(this.b, 0, 0, false, 7);
        String F2 = C1310Mp0.F(this.c, 0, 0, false, 7);
        String str2 = this.d;
        if (str2 == null) {
            throw new IllegalStateException("host == null");
        }
        int b = b();
        ArrayList arrayList2 = this.f;
        ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(C1310Mp0.F((String) it.next(), 0, 0, false, 7));
        }
        ArrayList<String> arrayList4 = this.g;
        if (arrayList4 != null) {
            arrayList = new ArrayList(UK.t(arrayList4, 10));
            for (String str3 : arrayList4) {
                arrayList.add(str3 != null ? C1310Mp0.F(str3, 0, 0, true, 3) : null);
            }
        } else {
            arrayList = null;
        }
        String str4 = this.h;
        return new C1414Np0(str, F, F2, str2, b, arrayList3, arrayList, str4 != null ? C1310Mp0.F(str4, 0, 0, false, 7) : null, toString());
    }

    public final int b() {
        int i = this.e;
        if (i != -1) {
            return i;
        }
        String str = this.a;
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x0285, code lost:
    
        if (r2 < 65536) goto L130;
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x024b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0169  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(C1414Np0 c1414Np0, String str) {
        int i;
        int i2;
        String str2;
        String str3;
        int i3;
        int i4;
        char c;
        char c2;
        int i5;
        int f;
        char charAt;
        int i6;
        ArrayList arrayList;
        int i7;
        int i8;
        int i9;
        int i10;
        char c3;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        ArrayList arrayList2;
        int i16;
        int f2;
        char c4;
        ArrayList arrayList3;
        ArrayList arrayList4;
        char charAt2;
        byte[] bArr = AbstractC1013Js2.a;
        int n = AbstractC1013Js2.n(0, str, str.length());
        int o = AbstractC1013Js2.o(n, str, str.length());
        if (o - n >= 2) {
            char charAt3 = str.charAt(n);
            if ((TX2.c(charAt3, 97) >= 0 && TX2.c(charAt3, 122) <= 0) || (TX2.c(charAt3, 65) >= 0 && TX2.c(charAt3, 90) <= 0)) {
                int i17 = n + 1;
                while (i17 < o) {
                    char charAt4 = str.charAt(i17);
                    if (('a' > charAt4 || charAt4 >= '{') && (('A' > charAt4 || charAt4 >= '[') && !(('0' <= charAt4 && charAt4 < ':') || charAt4 == '+' || charAt4 == '-' || charAt4 == '.'))) {
                        if (charAt4 != ':') {
                            i17 = -1;
                        }
                        i = i17;
                        if (i == -1) {
                            i2 = 1;
                            str2 = "https";
                            str3 = "http";
                            int i18 = i;
                            if (AbstractC2396Xa2.q(n, 0, 6, str, "https:", true)) {
                                this.a = str2;
                                n += 6;
                            } else {
                                if (!AbstractC2396Xa2.q(n, 0, 5, str, "http:", true)) {
                                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, i18) + '\'');
                                }
                                this.a = str3;
                                n += 5;
                            }
                        } else {
                            i2 = 1;
                            str2 = "https";
                            str3 = "http";
                            if (c1414Np0 == null) {
                                throw new IllegalArgumentException(AbstractC5894mj.s("Expected URL scheme 'http' or 'https' but no scheme was found for ", str.length() > 6 ? AbstractC1564Pa2.p0(6, str).concat("...") : str));
                            }
                            this.a = c1414Np0.a;
                        }
                        i3 = n;
                        i4 = 0;
                        while (true) {
                            c = '/';
                            c2 = '\\';
                            if (i3 >= o || !((charAt2 = str.charAt(i3)) == '\\' || charAt2 == '/')) {
                                break;
                            }
                            i4++;
                            i3++;
                        }
                        ArrayList arrayList5 = this.f;
                        char c5 = '?';
                        char c6 = '#';
                        if (i4 < 2 && c1414Np0 != null) {
                            if (TX2.b(c1414Np0.a, this.a)) {
                                this.b = c1414Np0.e();
                                this.c = c1414Np0.a();
                                this.d = c1414Np0.d;
                                this.e = c1414Np0.e;
                                arrayList5.clear();
                                arrayList5.addAll(c1414Np0.c());
                                if (n == o || str.charAt(n) == '#') {
                                    String d = c1414Np0.d();
                                    this.g = d != null ? C1310Mp0.M(C1310Mp0.l(d, 0, 0, " \"'<>#", true, false, true, false, 211)) : null;
                                }
                                arrayList = arrayList5;
                                i8 = i2;
                                i6 = n;
                                i13 = 0;
                                f2 = AbstractC1013Js2.f(i6, o, str, "?#");
                                if (i6 != f2) {
                                    char charAt5 = str.charAt(i6);
                                    if (charAt5 == '/' || charAt5 == '\\') {
                                        arrayList3 = arrayList;
                                        arrayList3.clear();
                                        arrayList3.add("");
                                        i6++;
                                    } else {
                                        arrayList3 = arrayList;
                                        arrayList3.set(arrayList.size() - i8, "");
                                    }
                                    int i19 = i6;
                                    while (i19 < f2) {
                                        int f3 = AbstractC1013Js2.f(i19, f2, str, "/\\");
                                        int i20 = f3 < f2 ? i8 : i13;
                                        ArrayList arrayList6 = arrayList3;
                                        int i21 = i13;
                                        String l = C1310Mp0.l(str, i19, f3, " \"<>^`{}|/\\?#", true, false, false, false, 240);
                                        if (l.equals(".") || l.equalsIgnoreCase("%2e")) {
                                            arrayList4 = arrayList6;
                                        } else if (l.equals("..") || l.equalsIgnoreCase("%2e.") || l.equalsIgnoreCase(".%2e") || l.equalsIgnoreCase("%2e%2e")) {
                                            arrayList4 = arrayList6;
                                            if (((String) arrayList4.remove(arrayList4.size() - i8)).length() != 0 || ((arrayList4.isEmpty() ? 1 : 0) ^ i8) == 0) {
                                                arrayList4.add("");
                                            } else {
                                                arrayList4.set(arrayList4.size() - i8, "");
                                            }
                                        } else {
                                            arrayList4 = arrayList6;
                                            if (((CharSequence) AbstractC6454oy.d(arrayList4, i8)).length() == 0) {
                                                arrayList4.set(arrayList4.size() - i8, l);
                                            } else {
                                                arrayList4.add(l);
                                            }
                                            if (i20 != 0) {
                                                arrayList4.add("");
                                            }
                                        }
                                        if (i20 != 0) {
                                            arrayList3 = arrayList4;
                                            i13 = i21;
                                            i19 = f3 + 1;
                                        } else {
                                            arrayList3 = arrayList4;
                                            i19 = f3;
                                            i13 = i21;
                                        }
                                    }
                                }
                                if (f2 < o || str.charAt(f2) != '?') {
                                    c4 = '#';
                                } else {
                                    c4 = '#';
                                    int g = AbstractC1013Js2.g(str, '#', f2, o);
                                    this.g = C1310Mp0.M(C1310Mp0.l(str, f2 + 1, g, " \"'<>#", true, false, true, false, 208));
                                    f2 = g;
                                }
                                if (f2 >= o || str.charAt(f2) != c4) {
                                    return;
                                }
                                this.h = C1310Mp0.l(str, f2 + 1, o, "", true, false, false, true, 176);
                                return;
                            }
                        }
                        i5 = n + i4;
                        int i22 = 0;
                        int i23 = 0;
                        while (true) {
                            f = AbstractC1013Js2.f(i5, o, str, "@/\\?#");
                            charAt = f == o ? str.charAt(f) : (char) 65535;
                            if (charAt == 65535 || charAt == c6 || charAt == c || charAt == c2 || charAt == c5) {
                                break;
                            }
                            if (charAt == '@') {
                                if (i22 == 0) {
                                    int g2 = AbstractC1013Js2.g(str, ':', i5, f);
                                    i15 = f;
                                    arrayList2 = arrayList5;
                                    String l2 = C1310Mp0.l(str, i5, g2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 240);
                                    if (i23 != 0) {
                                        l2 = AbstractC5894mj.k(this.b, "%40", l2, new StringBuilder());
                                    }
                                    this.b = l2;
                                    if (g2 != i15) {
                                        this.c = C1310Mp0.l(str, g2 + 1, i15, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 240);
                                        i16 = i2;
                                    } else {
                                        i16 = i22;
                                    }
                                    i22 = i16;
                                    i23 = i2;
                                } else {
                                    i15 = f;
                                    arrayList2 = arrayList5;
                                    this.c += "%40" + C1310Mp0.l(str, i5, i15, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 240);
                                }
                                i5 = i15 + 1;
                                arrayList5 = arrayList2;
                                c6 = '#';
                                c5 = '?';
                                c2 = '\\';
                                c = '/';
                            }
                        }
                        i6 = f;
                        arrayList = arrayList5;
                        i7 = i5;
                        while (true) {
                            if (i7 >= i6) {
                                i8 = i2;
                                i9 = i6;
                                break;
                            }
                            char charAt6 = str.charAt(i7);
                            if (charAt6 == '[') {
                                i8 = i2;
                                do {
                                    i7 += i8;
                                    if (i7 >= i6) {
                                        break;
                                    }
                                } while (str.charAt(i7) != ']');
                            } else {
                                i8 = i2;
                                if (charAt6 == ':') {
                                    i9 = i7;
                                    break;
                                }
                            }
                            i7 += i8;
                            i2 = i8;
                        }
                        i10 = i9 + 1;
                        if (i10 >= i6) {
                            this.d = AbstractC3583dU2.e(C1310Mp0.F(str, i5, i9, false, 4));
                            int i24 = i9;
                            int i25 = i5;
                            try {
                                i14 = Integer.parseInt(C1310Mp0.l(str, i10, i6, "", false, false, false, false, 248));
                                if (i8 <= i14) {
                                }
                            } catch (NumberFormatException unused) {
                            }
                            i14 = -1;
                            this.e = i14;
                            if (i14 == -1) {
                                throw new IllegalArgumentException(("Invalid URL port: \"" + str.substring(i10, i6) + '\"').toString());
                            }
                            i11 = i24;
                            i12 = i25;
                            c3 = '\"';
                            i13 = 0;
                        } else {
                            c3 = '\"';
                            i11 = i9;
                            i12 = i5;
                            i13 = 0;
                            this.d = AbstractC3583dU2.e(C1310Mp0.F(str, i12, i11, false, 4));
                            String str4 = this.a;
                            this.e = str4.equals(str3) ? 80 : str4.equals(str2) ? 443 : -1;
                        }
                        if (this.d == null) {
                            throw new IllegalArgumentException(("Invalid URL host: \"" + str.substring(i12, i11) + c3).toString());
                        }
                        f2 = AbstractC1013Js2.f(i6, o, str, "?#");
                        if (i6 != f2) {
                        }
                        if (f2 < o) {
                        }
                        c4 = '#';
                        if (f2 >= o) {
                            return;
                        } else {
                            return;
                        }
                    }
                    i17++;
                }
            }
        }
        i = -1;
        if (i == -1) {
        }
        i3 = n;
        i4 = 0;
        while (true) {
            c = '/';
            c2 = '\\';
            if (i3 >= o) {
                break;
            } else {
                break;
            }
            i4++;
            i3++;
        }
        ArrayList arrayList52 = this.f;
        char c52 = '?';
        char c62 = '#';
        if (i4 < 2) {
            if (TX2.b(c1414Np0.a, this.a)) {
            }
        }
        i5 = n + i4;
        int i222 = 0;
        int i232 = 0;
        while (true) {
            f = AbstractC1013Js2.f(i5, o, str, "@/\\?#");
            if (f == o) {
            }
            if (charAt == 65535) {
                break;
            } else {
                break;
            }
        }
        i6 = f;
        arrayList = arrayList52;
        i7 = i5;
        while (true) {
            if (i7 >= i6) {
            }
            i7 += i8;
            i2 = i8;
        }
        i10 = i9 + 1;
        if (i10 >= i6) {
        }
        if (this.d == null) {
        }
        f2 = AbstractC1013Js2.f(i6, o, str, "?#");
        if (i6 != f2) {
        }
        if (f2 < o) {
        }
        c4 = '#';
        if (f2 >= o) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0089, code lost:
    
        if (r1 != r3) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.a;
        if (str != null) {
            sb.append(str);
            sb.append("://");
        } else {
            sb.append("//");
        }
        if (this.b.length() > 0 || this.c.length() > 0) {
            sb.append(this.b);
            if (this.c.length() > 0) {
                sb.append(':');
                sb.append(this.c);
            }
            sb.append('@');
        }
        String str2 = this.d;
        if (str2 != null) {
            if (AbstractC1564Pa2.y(str2, ':')) {
                sb.append('[');
                sb.append(this.d);
                sb.append(']');
            } else {
                sb.append(this.d);
            }
        }
        int i = -1;
        if (this.e != -1 || this.a != null) {
            int b = b();
            String str3 = this.a;
            if (str3 != null) {
                if (str3.equals("http")) {
                    i = 80;
                } else if (str3.equals("https")) {
                    i = 443;
                }
            }
            sb.append(':');
            sb.append(b);
        }
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append('/');
            sb.append((String) arrayList.get(i2));
        }
        if (this.g != null) {
            sb.append('?');
            ArrayList arrayList2 = this.g;
            C8704xy0 u = BU2.u(BU2.v(0, arrayList2.size()), 2);
            int i3 = u.N;
            int i4 = u.O;
            int i5 = u.P;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    String str4 = (String) arrayList2.get(i3);
                    String str5 = (String) arrayList2.get(i3 + 1);
                    if (i3 > 0) {
                        sb.append('&');
                    }
                    sb.append(str4);
                    if (str5 != null) {
                        sb.append('=');
                        sb.append(str5);
                    }
                    if (i3 == i4) {
                        break;
                    }
                    i3 += i5;
                }
            }
        }
        if (this.h != null) {
            sb.append('#');
            sb.append(this.h);
        }
        return sb.toString();
    }
}
