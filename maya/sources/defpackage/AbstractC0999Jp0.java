package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* renamed from: Jp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC0999Jp0 {
    static {
        new C2677Zt("\"\\".getBytes(GC.a)).P = "\"\\";
        new C2677Zt("\t ,=".getBytes(GC.a)).P = "\t ,=";
    }

    public static final boolean a(JK1 jk1) {
        if (TX2.b(jk1.N.b, "HEAD")) {
            return false;
        }
        int i = jk1.Q;
        if (((i >= 100 && i < 200) || i == 204 || i == 304) && AbstractC1013Js2.k(jk1) == -1) {
            String d = jk1.S.d("Transfer-Encoding");
            if (d == null) {
                d = null;
            }
            if (!"chunked".equalsIgnoreCase(d)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v2 */
    public static final void b(C1779Rc1 c1779Rc1, C1414Np0 c1414Np0, C0675Gm0 c0675Gm0) {
        int i;
        C1414Np0 c1414Np02;
        long j;
        int i2;
        LS ls;
        String substring;
        if (c1779Rc1 == C1779Rc1.Q) {
            return;
        }
        Pattern pattern = LS.j;
        int size = c0675Gm0.size();
        int i3 = 0;
        int i4 = 0;
        ArrayList arrayList = null;
        while (true) {
            i = 2;
            if (i4 >= size) {
                break;
            }
            if ("Set-Cookie".equalsIgnoreCase(c0675Gm0.e(i4))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(c0675Gm0.h(i4));
            }
            i4++;
        }
        List list = H30.N;
        List unmodifiableList = arrayList != null ? Collections.unmodifiableList(arrayList) : list;
        int size2 = unmodifiableList.size();
        int i5 = 0;
        ArrayList arrayList2 = null;
        while (i5 < size2) {
            String str = (String) unmodifiableList.get(i5);
            long currentTimeMillis = System.currentTimeMillis();
            char c = ';';
            int h = AbstractC1013Js2.h(str, ';', i3, i3, 6);
            char c2 = '=';
            int h2 = AbstractC1013Js2.h(str, '=', i3, h, i);
            if (h2 != h) {
                String z = AbstractC1013Js2.z(i3, str, h2);
                if (z.length() != 0 && AbstractC1013Js2.m(z) == -1) {
                    String z2 = AbstractC1013Js2.z(h2 + 1, str, h);
                    if (AbstractC1013Js2.m(z2) == -1) {
                        int i6 = h + 1;
                        int length = str.length();
                        boolean z3 = true;
                        int i7 = i3;
                        boolean z4 = i7 == true ? 1 : 0;
                        boolean z5 = z4;
                        long j2 = -1;
                        long j3 = 253402300799999L;
                        String str2 = null;
                        String str3 = null;
                        boolean z6 = i7;
                        while (true) {
                            if (i6 < length) {
                                int g = AbstractC1013Js2.g(str, c, i6, length);
                                int g2 = AbstractC1013Js2.g(str, c2, i6, g);
                                String z7 = AbstractC1013Js2.z(i6, str, g2);
                                String z8 = g2 < g ? AbstractC1013Js2.z(g2 + 1, str, g) : "";
                                if (z7.equalsIgnoreCase("expires")) {
                                    try {
                                        j3 = AbstractC6890qi.f(z8.length(), z8);
                                        z5 = true;
                                    } catch (NumberFormatException | IllegalArgumentException unused) {
                                    }
                                    i6 = g + 1;
                                    c = ';';
                                    c2 = '=';
                                    z6 = z6;
                                } else if (z7.equalsIgnoreCase("max-age")) {
                                    try {
                                        long parseLong = Long.parseLong(z8);
                                        j2 = parseLong > 0 ? parseLong : Long.MIN_VALUE;
                                    } catch (NumberFormatException e) {
                                        if (!Pattern.compile("-?\\d+").matcher(z8).matches()) {
                                            throw e;
                                        }
                                        j2 = AbstractC2396Xa2.u(z8, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                                    }
                                    z5 = true;
                                    i6 = g + 1;
                                    c = ';';
                                    c2 = '=';
                                    z6 = z6;
                                } else {
                                    if (z7.equalsIgnoreCase("domain")) {
                                        if (!(!AbstractC2396Xa2.m(z8, ".", false))) {
                                            throw new IllegalArgumentException("Failed requirement.".toString());
                                        }
                                        String e2 = AbstractC3583dU2.e(AbstractC1564Pa2.X(".", z8));
                                        if (e2 == null) {
                                            throw new IllegalArgumentException();
                                        }
                                        str2 = e2;
                                        z3 = false;
                                    } else if (z7.equalsIgnoreCase("path")) {
                                        str3 = z8;
                                    } else if (z7.equalsIgnoreCase("secure")) {
                                        z6 = 1;
                                    } else if (z7.equalsIgnoreCase("httponly")) {
                                        z4 = true;
                                    }
                                    i6 = g + 1;
                                    c = ';';
                                    c2 = '=';
                                    z6 = z6;
                                }
                            } else {
                                if (j2 == Long.MIN_VALUE) {
                                    c1414Np02 = c1414Np0;
                                    j = Long.MIN_VALUE;
                                } else if (j2 != -1) {
                                    long j4 = currentTimeMillis + (j2 <= 9223372036854775L ? j2 * 1000 : Long.MAX_VALUE);
                                    if (j4 < currentTimeMillis || j4 > 253402300799999L) {
                                        c1414Np02 = c1414Np0;
                                        j = 253402300799999L;
                                    } else {
                                        c1414Np02 = c1414Np0;
                                        j = j4;
                                    }
                                } else {
                                    c1414Np02 = c1414Np0;
                                    j = j3;
                                }
                                String str4 = c1414Np02.d;
                                if (str2 == null) {
                                    str2 = str4;
                                } else if (!TX2.b(str4, str2) && (!AbstractC2396Xa2.m(str4, str2, false) || str4.charAt((str4.length() - str2.length()) - 1) != '.' || AbstractC1013Js2.f.e(str4))) {
                                    i2 = 0;
                                    ls = null;
                                }
                                if (str4.length() == str2.length() || PublicSuffixDatabase.g.a(str2) != null) {
                                    i2 = 0;
                                    if (str3 == null || !AbstractC2396Xa2.u(str3, "/", false)) {
                                        String b = c1414Np0.b();
                                        int P = AbstractC1564Pa2.P(b, '/', 0, 6);
                                        substring = P != 0 ? b.substring(0, P) : "/";
                                    } else {
                                        substring = str3;
                                    }
                                    ls = new LS(z, z2, j, str2, substring, z6, z4, z5, z3);
                                } else {
                                    ls = null;
                                    i2 = 0;
                                }
                            }
                        }
                    }
                }
            }
            i2 = i3;
            ls = null;
            if (ls != null) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(ls);
            }
            i5++;
            i3 = i2;
            i = 2;
        }
        if (arrayList2 != null) {
            list = Collections.unmodifiableList(arrayList2);
        }
        list.isEmpty();
    }
}
