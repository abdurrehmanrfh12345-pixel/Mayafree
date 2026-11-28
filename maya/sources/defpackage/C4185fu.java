package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: fu, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C4185fu implements InterfaceC1450Ny0 {
    public static final C4185fu b = new C4185fu(1);
    public final /* synthetic */ int a;

    public /* synthetic */ C4185fu(int i) {
        this.a = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x0345, code lost:
    
        if (defpackage.AbstractC2396Xa2.u(r14, "1", false) != false) goto L171;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0109  */
    @Override // defpackage.InterfaceC1450Ny0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JK1 a(ME0 me0) {
        C0675Gm0 c0675Gm0;
        int i;
        int i2;
        String str;
        int i3;
        int i4 = 2;
        Object obj = null;
        int i5 = 0;
        int i6 = 1;
        switch (this.a) {
            case 0:
                System.currentTimeMillis();
                PJ1 pj1 = (PJ1) me0.i;
                C4275gF2 c4275gF2 = new C4275gF2(i4, pj1, obj);
                if (pj1 != null) {
                    C3183bu c3183bu = pj1.f;
                    if (c3183bu == null) {
                        int i7 = C3183bu.n;
                        C0675Gm0 c0675Gm02 = pj1.c;
                        int size = c0675Gm02.size();
                        String str2 = null;
                        int i8 = 0;
                        boolean z = false;
                        boolean z2 = false;
                        boolean z3 = false;
                        boolean z4 = false;
                        boolean z5 = false;
                        boolean z6 = false;
                        boolean z7 = false;
                        boolean z8 = false;
                        int i9 = 1;
                        int i10 = -1;
                        int i11 = -1;
                        int i12 = -1;
                        int i13 = -1;
                        while (i8 < size) {
                            String e = c0675Gm02.e(i8);
                            String h = c0675Gm02.h(i8);
                            if (AbstractC2396Xa2.o(e, "Cache-Control")) {
                                if (str2 == null) {
                                    str2 = h;
                                    i = i5;
                                    while (i < h.length()) {
                                        int length = h.length();
                                        int i14 = i;
                                        while (true) {
                                            if (i14 >= length) {
                                                i14 = h.length();
                                            } else if (!AbstractC1564Pa2.y("=,;", h.charAt(i14))) {
                                                i14++;
                                            }
                                        }
                                        String obj2 = AbstractC1564Pa2.s0(h.substring(i, i14)).toString();
                                        if (i14 == h.length() || h.charAt(i14) == ',' || h.charAt(i14) == ';') {
                                            i2 = i14 + 1;
                                            str = null;
                                        } else {
                                            int i15 = i14 + 1;
                                            byte[] bArr = AbstractC1013Js2.a;
                                            int length2 = h.length();
                                            while (true) {
                                                if (i15 >= length2) {
                                                    i3 = 1;
                                                    i15 = h.length();
                                                } else {
                                                    char charAt = h.charAt(i15);
                                                    if (charAt == ' ' || charAt == '\t') {
                                                        i15++;
                                                    } else {
                                                        i3 = 1;
                                                    }
                                                }
                                            }
                                            if (i15 >= h.length() || h.charAt(i15) != '\"') {
                                                int length3 = h.length();
                                                int i16 = i15;
                                                while (true) {
                                                    if (i16 < length3) {
                                                        int i17 = length3;
                                                        if (!AbstractC1564Pa2.y(",;", h.charAt(i16))) {
                                                            i16++;
                                                            length3 = i17;
                                                        }
                                                    } else {
                                                        i16 = h.length();
                                                    }
                                                }
                                                str = AbstractC1564Pa2.s0(h.substring(i15, i16)).toString();
                                                i2 = i16;
                                            } else {
                                                int i18 = i15 + i3;
                                                int K = AbstractC1564Pa2.K(h, '\"', i18, false, 4);
                                                String substring = h.substring(i18, K);
                                                int i19 = K + 1;
                                                str = substring;
                                                i2 = i19;
                                            }
                                        }
                                        if ("no-cache".equalsIgnoreCase(obj2)) {
                                            i = i2;
                                            i6 = 1;
                                            z = true;
                                        } else if ("no-store".equalsIgnoreCase(obj2)) {
                                            i = i2;
                                            i6 = 1;
                                            z2 = true;
                                        } else {
                                            if ("max-age".equalsIgnoreCase(obj2)) {
                                                i10 = AbstractC1013Js2.y(-1, str);
                                            } else if ("s-maxage".equalsIgnoreCase(obj2)) {
                                                i11 = AbstractC1013Js2.y(-1, str);
                                            } else if ("private".equalsIgnoreCase(obj2)) {
                                                i = i2;
                                                i6 = 1;
                                                z3 = true;
                                            } else if ("public".equalsIgnoreCase(obj2)) {
                                                i = i2;
                                                i6 = 1;
                                                z4 = true;
                                            } else if ("must-revalidate".equalsIgnoreCase(obj2)) {
                                                i = i2;
                                                i6 = 1;
                                                z5 = true;
                                            } else if ("max-stale".equalsIgnoreCase(obj2)) {
                                                i12 = AbstractC1013Js2.y(Reader.READ_DONE, str);
                                            } else if ("min-fresh".equalsIgnoreCase(obj2)) {
                                                i13 = AbstractC1013Js2.y(-1, str);
                                            } else if ("only-if-cached".equalsIgnoreCase(obj2)) {
                                                i = i2;
                                                i6 = 1;
                                                z6 = true;
                                            } else if ("no-transform".equalsIgnoreCase(obj2)) {
                                                i = i2;
                                                i6 = 1;
                                                z7 = true;
                                            } else if ("immutable".equalsIgnoreCase(obj2)) {
                                                i = i2;
                                                i6 = 1;
                                                z8 = true;
                                            } else {
                                                i = i2;
                                                i6 = 1;
                                            }
                                            i = i2;
                                            i6 = 1;
                                        }
                                    }
                                    int i20 = i6;
                                    i8 += i20;
                                    i6 = i20;
                                    i5 = 0;
                                }
                            } else if (!AbstractC2396Xa2.o(e, "Pragma")) {
                                int i202 = i6;
                                i8 += i202;
                                i6 = i202;
                                i5 = 0;
                            }
                            i9 = i5;
                            i = i5;
                            while (i < h.length()) {
                            }
                            int i2022 = i6;
                            i8 += i2022;
                            i6 = i2022;
                            i5 = 0;
                        }
                        c3183bu = new C3183bu(z, z2, i10, i11, z3, z4, z5, i12, i13, z6, z7, z8, i9 == 0 ? null : str2);
                        pj1.f = c3183bu;
                    }
                    if (c3183bu.j) {
                        Object obj3 = null;
                        c4275gF2 = new C4275gF2(2, obj3, obj3);
                    }
                }
                TE1 te1 = (TE1) me0.g;
                if (!(te1 instanceof TE1)) {
                    te1 = null;
                }
                if (te1 != null) {
                    C3841eW2 c3841eW2 = te1.R;
                }
                PJ1 pj12 = (PJ1) c4275gF2.O;
                JK1 jk1 = (JK1) c4275gF2.P;
                if (pj12 == null && jk1 == null) {
                    IK1 ik1 = new IK1();
                    ik1.a = pj1;
                    ik1.b = OD1.HTTP_1_1;
                    ik1.c = 504;
                    ik1.d = "Unsatisfiable Request (only-if-cached)";
                    ik1.g = AbstractC1013Js2.c;
                    ik1.k = -1L;
                    ik1.l = System.currentTimeMillis();
                    return ik1.a();
                }
                if (pj12 == null) {
                    IK1 d = jk1.d();
                    JK1 i21 = C3841eW2.i(jk1);
                    IK1.b("cacheResponse", i21);
                    d.i = i21;
                    return d.a();
                }
                JK1 f = me0.f(pj12);
                if (jk1 != null) {
                    if (f.Q == 304) {
                        IK1 d2 = jk1.d();
                        ArrayList arrayList = new ArrayList(20);
                        C0675Gm0 c0675Gm03 = jk1.S;
                        int size2 = c0675Gm03.size();
                        int i22 = 0;
                        while (true) {
                            C0675Gm0 c0675Gm04 = f.S;
                            if (i22 >= size2) {
                                int size3 = c0675Gm04.size();
                                for (int i23 = 0; i23 < size3; i23++) {
                                    String e2 = c0675Gm04.e(i23);
                                    if (!"Content-Length".equalsIgnoreCase(e2) && !"Content-Encoding".equalsIgnoreCase(e2) && !"Content-Type".equalsIgnoreCase(e2) && C3841eW2.z(e2)) {
                                        String h2 = c0675Gm04.h(i23);
                                        arrayList.add(e2);
                                        arrayList.add(AbstractC1564Pa2.s0(h2).toString());
                                    }
                                }
                                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                                C0622Fz c0622Fz = new C0622Fz(2, false);
                                c0622Fz.a.addAll(Arrays.asList(strArr));
                                d2.f = c0622Fz;
                                d2.k = f.X;
                                d2.l = f.Y;
                                JK1 i24 = C3841eW2.i(jk1);
                                IK1.b("cacheResponse", i24);
                                d2.i = i24;
                                JK1 i25 = C3841eW2.i(f);
                                IK1.b("networkResponse", i25);
                                d2.h = i25;
                                d2.a();
                                f.T.close();
                                throw null;
                            }
                            String e3 = c0675Gm03.e(i22);
                            String h3 = c0675Gm03.h(i22);
                            if ("Warning".equalsIgnoreCase(e3)) {
                                c0675Gm0 = c0675Gm03;
                                break;
                            } else {
                                c0675Gm0 = c0675Gm03;
                            }
                            if ("Content-Length".equalsIgnoreCase(e3) || "Content-Encoding".equalsIgnoreCase(e3) || "Content-Type".equalsIgnoreCase(e3) || !C3841eW2.z(e3) || c0675Gm04.d(e3) == null) {
                                arrayList.add(e3);
                                arrayList.add(AbstractC1564Pa2.s0(h3).toString());
                            }
                            i22++;
                            c0675Gm03 = c0675Gm0;
                        }
                    } else {
                        YE1 ye1 = jk1.T;
                        if (ye1 != null) {
                            AbstractC1013Js2.d(ye1);
                        }
                    }
                }
                IK1 d3 = f.d();
                JK1 i26 = C3841eW2.i(jk1);
                IK1.b("cacheResponse", i26);
                d3.i = i26;
                JK1 i27 = C3841eW2.i(f);
                IK1.b("networkResponse", i27);
                d3.h = i27;
                return d3.a();
            default:
                TE1 te12 = (TE1) me0.g;
                synchronized (te12) {
                    try {
                        if (!te12.b0) {
                            throw new IllegalStateException("released".toString());
                        }
                        if (!(!te12.a0)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        if (!(!te12.Z)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                O50 o50 = te12.V;
                C0868Ii1 c0868Ii1 = te12.N;
                try {
                    M50 m50 = new M50(te12, o50, o50.a(me0.c, me0.d, me0.e, c0868Ii1.n0, c0868Ii1.S, !TX2.b(((PJ1) me0.i).b, "GET")).j(c0868Ii1, me0));
                    te12.Y = m50;
                    te12.d0 = m50;
                    synchronized (te12) {
                        te12.Z = true;
                        te12.a0 = true;
                    }
                    if (te12.c0) {
                        throw new IOException("Canceled");
                    }
                    return ME0.a(me0, 0, m50, null, 61).f((PJ1) me0.i);
                } catch (IOException e4) {
                    o50.b(e4);
                    throw new C7303sM1(e4);
                } catch (C7303sM1 e5) {
                    o50.b(e5.O);
                    throw e5;
                }
        }
    }
}
