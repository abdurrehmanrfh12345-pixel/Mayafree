package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class RP2 {
    public static final C0569Fl2 a = new C0569Fl2(0, new long[0], new Object[0]);
    public static C1854Rv0 b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [Ss, java.lang.Object, r72] */
    public static void a(long j, C1945Ss c1945Ss, int i, ArrayList arrayList, int i2, int i3, ArrayList arrayList2) {
        int i4;
        int i5;
        int i6;
        int i7;
        Object obj;
        int i8 = i;
        if (i2 >= i3) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        for (int i9 = i2; i9 < i3; i9++) {
            if (((C2677Zt) arrayList.get(i9)).d() < i8) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        }
        C2677Zt c2677Zt = (C2677Zt) arrayList.get(i2);
        C2677Zt c2677Zt2 = (C2677Zt) arrayList.get(i3 - 1);
        int i10 = -1;
        if (i8 == c2677Zt.d()) {
            int intValue = ((Number) arrayList2.get(i2)).intValue();
            int i11 = i2 + 1;
            C2677Zt c2677Zt3 = (C2677Zt) arrayList.get(i11);
            i4 = i11;
            i5 = intValue;
            c2677Zt = c2677Zt3;
        } else {
            i4 = i2;
            i5 = -1;
        }
        if (c2677Zt.i(i8) == c2677Zt2.i(i8)) {
            int min = Math.min(c2677Zt.d(), c2677Zt2.d());
            int i12 = 0;
            for (int i13 = i8; i13 < min && c2677Zt.i(i13) == c2677Zt2.i(i13); i13++) {
                i12++;
            }
            long j2 = 4;
            long j3 = (c1945Ss.O / j2) + j + 2 + i12 + 1;
            c1945Ss.s0(-i12);
            c1945Ss.s0(i5);
            int i14 = i12 + i8;
            while (i8 < i14) {
                c1945Ss.s0(c2677Zt.i(i8) & 255);
                i8++;
            }
            if (i4 + 1 == i3) {
                if (i14 != ((C2677Zt) arrayList.get(i4)).d()) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                c1945Ss.s0(((Number) arrayList2.get(i4)).intValue());
                return;
            } else {
                ?? obj2 = new Object();
                c1945Ss.s0(((int) ((obj2.O / j2) + j3)) * (-1));
                a(j3, obj2, i14, arrayList, i4, i3, arrayList2);
                c1945Ss.T(obj2);
                return;
            }
        }
        int i15 = 1;
        for (int i16 = i4 + 1; i16 < i3; i16++) {
            if (((C2677Zt) arrayList.get(i16 - 1)).i(i8) != ((C2677Zt) arrayList.get(i16)).i(i8)) {
                i15++;
            }
        }
        long j4 = 4;
        long j5 = (c1945Ss.O / j4) + j + 2 + (i15 * 2);
        c1945Ss.s0(i15);
        c1945Ss.s0(i5);
        for (int i17 = i4; i17 < i3; i17++) {
            byte i18 = ((C2677Zt) arrayList.get(i17)).i(i8);
            if (i17 == i4 || i18 != ((C2677Zt) arrayList.get(i17 - 1)).i(i8)) {
                c1945Ss.s0(i18 & 255);
            }
        }
        int i19 = i4;
        C1945Ss c1945Ss2 = new Object();
        while (i19 < i3) {
            byte i20 = ((C2677Zt) arrayList.get(i19)).i(i8);
            int i21 = i19 + 1;
            int i22 = i21;
            while (true) {
                if (i22 >= i3) {
                    i6 = i3;
                    break;
                } else {
                    if (i20 != ((C2677Zt) arrayList.get(i22)).i(i8)) {
                        i6 = i22;
                        break;
                    }
                    i22++;
                }
            }
            if (i21 == i6 && i8 + 1 == ((C2677Zt) arrayList.get(i19)).d()) {
                c1945Ss.s0(((Number) arrayList2.get(i19)).intValue());
                i7 = i6;
                obj = c1945Ss2;
            } else {
                c1945Ss.s0(((int) ((c1945Ss2.O / j4) + j5)) * i10);
                i7 = i6;
                obj = c1945Ss2;
                a(j5, c1945Ss2, i8 + 1, arrayList, i19, i6, arrayList2);
            }
            c1945Ss2 = obj;
            i19 = i7;
            i10 = -1;
        }
        c1945Ss.T(c1945Ss2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static final InterfaceC2915ap2 b(InterfaceC8341wW interfaceC8341wW, Object obj) {
        XO xo;
        AbstractC0112Bb1 abstractC0112Bb1 = ((AbstractC0112Bb1) interfaceC8341wW).N;
        if (!abstractC0112Bb1.Z) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.R;
        UD0 g = AbstractC4793iJ2.g(interfaceC8341wW);
        while (g != null) {
            if ((((AbstractC0112Bb1) g.j0.f).Q & 262144) != 0) {
                while (abstractC0112Bb12 != null) {
                    if ((abstractC0112Bb12.P & 262144) != 0) {
                        AbstractC9091zW abstractC9091zW = abstractC0112Bb12;
                        ?? r4 = 0;
                        while (abstractC9091zW != 0) {
                            if (abstractC9091zW instanceof InterfaceC2915ap2) {
                                InterfaceC2915ap2 interfaceC2915ap2 = (InterfaceC2915ap2) abstractC9091zW;
                                if (obj.equals(interfaceC2915ap2.q())) {
                                    return interfaceC2915ap2;
                                }
                            } else if ((abstractC9091zW.P & 262144) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                                AbstractC0112Bb1 abstractC0112Bb13 = abstractC9091zW.b0;
                                int i = 0;
                                abstractC9091zW = abstractC9091zW;
                                r4 = r4;
                                while (abstractC0112Bb13 != null) {
                                    if ((abstractC0112Bb13.P & 262144) != 0) {
                                        i++;
                                        r4 = r4;
                                        if (i == 1) {
                                            abstractC9091zW = abstractC0112Bb13;
                                        } else {
                                            if (r4 == 0) {
                                                r4 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                            }
                                            if (abstractC9091zW != 0) {
                                                r4.c(abstractC9091zW);
                                                abstractC9091zW = 0;
                                            }
                                            r4.c(abstractC0112Bb13);
                                        }
                                    }
                                    abstractC0112Bb13 = abstractC0112Bb13.S;
                                    abstractC9091zW = abstractC9091zW;
                                    r4 = r4;
                                }
                                if (i == 1) {
                                }
                            }
                            abstractC9091zW = AbstractC4793iJ2.b(r4);
                        }
                    }
                    abstractC0112Bb12 = abstractC0112Bb12.R;
                }
            }
            g = g.s();
            abstractC0112Bb12 = (g == null || (xo = g.j0) == null) ? null : (C8630xf2) xo.e;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [wW, ap2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static final InterfaceC2915ap2 c(InterfaceC2915ap2 interfaceC2915ap2) {
        XO xo;
        AbstractC0112Bb1 abstractC0112Bb1 = ((AbstractC0112Bb1) interfaceC2915ap2).N;
        if (!abstractC0112Bb1.Z) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.R;
        UD0 g = AbstractC4793iJ2.g(interfaceC2915ap2);
        while (g != null) {
            if ((((AbstractC0112Bb1) g.j0.f).Q & 262144) != 0) {
                while (abstractC0112Bb12 != null) {
                    if ((abstractC0112Bb12.P & 262144) != 0) {
                        AbstractC9091zW abstractC9091zW = abstractC0112Bb12;
                        ?? r5 = 0;
                        while (abstractC9091zW != 0) {
                            if (abstractC9091zW instanceof InterfaceC2915ap2) {
                                InterfaceC2915ap2 interfaceC2915ap22 = (InterfaceC2915ap2) abstractC9091zW;
                                if (TX2.b(interfaceC2915ap2.q(), interfaceC2915ap22.q()) && AbstractC4072fR2.b(interfaceC2915ap2, interfaceC2915ap22)) {
                                    return interfaceC2915ap22;
                                }
                            } else if ((abstractC9091zW.P & 262144) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                                AbstractC0112Bb1 abstractC0112Bb13 = abstractC9091zW.b0;
                                int i = 0;
                                abstractC9091zW = abstractC9091zW;
                                r5 = r5;
                                while (abstractC0112Bb13 != null) {
                                    if ((abstractC0112Bb13.P & 262144) != 0) {
                                        i++;
                                        r5 = r5;
                                        if (i == 1) {
                                            abstractC9091zW = abstractC0112Bb13;
                                        } else {
                                            if (r5 == 0) {
                                                r5 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                            }
                                            if (abstractC9091zW != 0) {
                                                r5.c(abstractC9091zW);
                                                abstractC9091zW = 0;
                                            }
                                            r5.c(abstractC0112Bb13);
                                        }
                                    }
                                    abstractC0112Bb13 = abstractC0112Bb13.S;
                                    abstractC9091zW = abstractC9091zW;
                                    r5 = r5;
                                }
                                if (i == 1) {
                                }
                            }
                            abstractC9091zW = AbstractC4793iJ2.b(r5);
                        }
                    }
                    abstractC0112Bb12 = abstractC0112Bb12.R;
                }
            }
            g = g.s();
            abstractC0112Bb12 = (g == null || (xo = g.j0) == null) ? null : (C8630xf2) xo.e;
        }
        return null;
    }

    public static final C1854Rv0 d() {
        C1854Rv0 c1854Rv0 = b;
        if (c1854Rv0 != null) {
            return c1854Rv0;
        }
        C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Favorite", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = AbstractC8936yt2.a;
        L62 l62 = new L62(ZK.b);
        C0622Fz a2 = AbstractC6454oy.a(13.35f, 20.13f);
        a2.g(-0.76f, 0.69f, -1.93f, 0.69f, -2.69f, -0.01f);
        a2.k(-0.11f, -0.1f);
        a2.f(5.3f, 15.27f, 1.87f, 12.16f, 2.0f, 8.28f);
        a2.g(0.06f, -1.7f, 0.93f, -3.33f, 2.34f, -4.29f);
        a2.g(2.64f, -1.8f, 5.9f, -0.96f, 7.66f, 1.1f);
        a2.g(1.76f, -2.06f, 5.02f, -2.91f, 7.66f, -1.1f);
        a2.g(1.41f, 0.96f, 2.28f, 2.59f, 2.34f, 4.29f);
        a2.g(0.14f, 3.88f, -3.3f, 6.99f, -8.55f, 11.76f);
        a2.k(-0.1f, 0.09f);
        a2.e();
        C1750Qv0.a(c1750Qv0, a2.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C1854Rv0 b2 = c1750Qv0.b();
        b = b2;
        return b2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [wW, ap2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v0, types: [Ff0] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static final void e(InterfaceC2915ap2 interfaceC2915ap2, InterfaceC0543Ff0 interfaceC0543Ff0) {
        XO xo;
        AbstractC0112Bb1 abstractC0112Bb1 = ((AbstractC0112Bb1) interfaceC2915ap2).N;
        if (!abstractC0112Bb1.Z) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.R;
        UD0 g = AbstractC4793iJ2.g(interfaceC2915ap2);
        while (g != null) {
            if ((((AbstractC0112Bb1) g.j0.f).Q & 262144) != 0) {
                while (abstractC0112Bb12 != null) {
                    if ((abstractC0112Bb12.P & 262144) != 0) {
                        AbstractC9091zW abstractC9091zW = abstractC0112Bb12;
                        ?? r5 = 0;
                        while (abstractC9091zW != 0) {
                            boolean z = true;
                            if (abstractC9091zW instanceof InterfaceC2915ap2) {
                                InterfaceC2915ap2 interfaceC2915ap22 = (InterfaceC2915ap2) abstractC9091zW;
                                if (TX2.b(interfaceC2915ap2.q(), interfaceC2915ap22.q()) && AbstractC4072fR2.b(interfaceC2915ap2, interfaceC2915ap22)) {
                                    z = ((Boolean) interfaceC0543Ff0.l(interfaceC2915ap22)).booleanValue();
                                }
                                if (!z) {
                                    return;
                                }
                            } else {
                                if (((abstractC9091zW.P & 262144) != 0) && (abstractC9091zW instanceof AbstractC9091zW)) {
                                    AbstractC0112Bb1 abstractC0112Bb13 = abstractC9091zW.b0;
                                    int i = 0;
                                    abstractC9091zW = abstractC9091zW;
                                    r5 = r5;
                                    while (abstractC0112Bb13 != null) {
                                        if ((abstractC0112Bb13.P & 262144) != 0) {
                                            i++;
                                            r5 = r5;
                                            if (i == 1) {
                                                abstractC9091zW = abstractC0112Bb13;
                                            } else {
                                                if (r5 == 0) {
                                                    r5 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                }
                                                if (abstractC9091zW != 0) {
                                                    r5.c(abstractC9091zW);
                                                    abstractC9091zW = 0;
                                                }
                                                r5.c(abstractC0112Bb13);
                                            }
                                        }
                                        abstractC0112Bb13 = abstractC0112Bb13.S;
                                        abstractC9091zW = abstractC9091zW;
                                        r5 = r5;
                                    }
                                    if (i == 1) {
                                    }
                                }
                            }
                            abstractC9091zW = AbstractC4793iJ2.b(r5);
                        }
                    }
                    abstractC0112Bb12 = abstractC0112Bb12.R;
                }
            }
            g = g.s();
            abstractC0112Bb12 = (g == null || (xo = g.j0) == null) ? null : (C8630xf2) xo.e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [ap2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [Ff0] */
    /* JADX WARN: Type inference failed for: r7v10, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static final void f(InterfaceC2915ap2 interfaceC2915ap2, InterfaceC0543Ff0 interfaceC0543Ff0) {
        AbstractC0112Bb1 abstractC0112Bb1 = ((AbstractC0112Bb1) interfaceC2915ap2).N;
        if (!abstractC0112Bb1.Z) {
            EX2.e("visitSubtreeIf called on an unattached node");
            throw null;
        }
        C2199Vd1 c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
        AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.S;
        if (abstractC0112Bb12 == null) {
            AbstractC4793iJ2.a(c2199Vd1, abstractC0112Bb1);
        } else {
            c2199Vd1.c(abstractC0112Bb12);
        }
        while (c2199Vd1.m()) {
            AbstractC0112Bb1 abstractC0112Bb13 = (AbstractC0112Bb1) c2199Vd1.o(c2199Vd1.P - 1);
            if ((abstractC0112Bb13.Q & 262144) != 0) {
                for (AbstractC0112Bb1 abstractC0112Bb14 = abstractC0112Bb13; abstractC0112Bb14 != null; abstractC0112Bb14 = abstractC0112Bb14.S) {
                    if ((abstractC0112Bb14.P & 262144) != 0) {
                        ?? r8 = 0;
                        AbstractC9091zW abstractC9091zW = abstractC0112Bb14;
                        while (abstractC9091zW != 0) {
                            if (abstractC9091zW instanceof InterfaceC2915ap2) {
                                InterfaceC2915ap2 interfaceC2915ap22 = (InterfaceC2915ap2) abstractC9091zW;
                                EnumC2660Zo2 enumC2660Zo2 = (TX2.b(interfaceC2915ap2.q(), interfaceC2915ap22.q()) && AbstractC4072fR2.b(interfaceC2915ap2, interfaceC2915ap22)) ? (EnumC2660Zo2) interfaceC0543Ff0.l(interfaceC2915ap22) : EnumC2660Zo2.N;
                                if (enumC2660Zo2 == EnumC2660Zo2.P) {
                                    return;
                                }
                                if (enumC2660Zo2 == EnumC2660Zo2.O) {
                                    break;
                                }
                            } else if ((abstractC9091zW.P & 262144) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                                AbstractC0112Bb1 abstractC0112Bb15 = abstractC9091zW.b0;
                                int i = 0;
                                abstractC9091zW = abstractC9091zW;
                                r8 = r8;
                                while (abstractC0112Bb15 != null) {
                                    if ((abstractC0112Bb15.P & 262144) != 0) {
                                        i++;
                                        r8 = r8;
                                        if (i == 1) {
                                            abstractC9091zW = abstractC0112Bb15;
                                        } else {
                                            if (r8 == 0) {
                                                r8 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                            }
                                            if (abstractC9091zW != 0) {
                                                r8.c(abstractC9091zW);
                                                abstractC9091zW = 0;
                                            }
                                            r8.c(abstractC0112Bb15);
                                        }
                                    }
                                    abstractC0112Bb15 = abstractC0112Bb15.S;
                                    abstractC9091zW = abstractC9091zW;
                                    r8 = r8;
                                }
                                if (i == 1) {
                                }
                            }
                            abstractC9091zW = AbstractC4793iJ2.b(r8);
                        }
                    }
                }
            }
            AbstractC4793iJ2.a(c2199Vd1, abstractC0112Bb13);
        }
    }
}
