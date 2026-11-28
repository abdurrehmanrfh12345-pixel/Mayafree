package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.foundation.selection.b;
import androidx.compose.material3.MinimumInteractiveModifier;
import androidx.security.crypto.MasterKey;

/* renamed from: fD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4013fD {
    public static final float a;
    public static final float b = 20;
    public static final float c;
    public static final float d;

    static {
        float f = 2;
        a = f;
        c = f;
        d = f;
    }

    public static final void a(boolean z, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z2, C3261cD c3261cD, C7121rd1 c7121rd1, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        boolean z3;
        C7121rd1 c7121rd12;
        InterfaceC0439Ef0 interfaceC0439Ef0;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        boolean z4;
        C7121rd1 c7121rd13;
        to.d0(-1406741137);
        if ((i & 6) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        int i3 = i2 | 3456;
        if ((i & 24576) == 0) {
            i3 |= to.g(c3261cD) ? 16384 : 8192;
        }
        int i4 = i3 | 196608;
        if ((74899 & i4) == 74898 && to.F()) {
            to.V();
            interfaceC0216Cb13 = interfaceC0216Cb1;
            z4 = z2;
            c7121rd13 = c7121rd1;
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                interfaceC0216Cb12 = C9113zb1.b;
                z3 = true;
                c7121rd12 = null;
            } else {
                to.V();
                interfaceC0216Cb12 = interfaceC0216Cb1;
                z3 = z2;
                c7121rd12 = c7121rd1;
            }
            to.s();
            EnumC6409om2 enumC6409om2 = z ? EnumC6409om2.N : EnumC6409om2.O;
            to.b0(1046936362);
            if (interfaceC0543Ff0 != null) {
                boolean z5 = ((i4 & 112) == 32) | ((i4 & 14) == 4);
                Object Q = to.Q();
                if (z5 || Q == OO.a) {
                    Q = new C3512dD(interfaceC0543Ff0, z, 0);
                    to.l0(Q);
                }
                interfaceC0439Ef0 = (InterfaceC0439Ef0) Q;
            } else {
                interfaceC0439Ef0 = null;
            }
            to.r(false);
            c(enumC6409om2, interfaceC0439Ef0, interfaceC0216Cb12, z3, c3261cD, c7121rd12, to, i4 & 524160);
            interfaceC0216Cb13 = interfaceC0216Cb12;
            z4 = z3;
            c7121rd13 = c7121rd12;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3762eD(z, interfaceC0543Ff0, interfaceC0216Cb13, z4, c3261cD, c7121rd13, i, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0145 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0218  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(boolean z, EnumC6409om2 enumC6409om2, InterfaceC0216Cb1 interfaceC0216Cb1, C3261cD c3261cD, TO to, int i) {
        int i2;
        float f;
        int ordinal;
        float f2;
        Object a2;
        EnumC6409om2 enumC6409om22;
        float f3;
        InterfaceC6113nb0 o;
        InterfaceC6113nb0 t42;
        int ordinal2;
        float f4;
        int ordinal3;
        InterfaceC1205Lo2 f5;
        int i3;
        int i4;
        S10 q;
        Object Q;
        C0767Hj0 c0767Hj0;
        long j;
        J92 j92;
        Object m;
        long j2;
        Object obj;
        Object m2;
        boolean g;
        Object Q2;
        to.d0(2007131616);
        if ((i & 6) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(enumC6409om2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.g(c3261cD) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && to.F()) {
            to.V();
        } else {
            C1620Po2 c2 = AbstractC2036To2.c(enumC6409om2, null, to, (i2 >> 3) & 14, 2);
            C0897Ip2 c0897Ip2 = AbstractC7936ut2.a;
            EnumC6409om2 enumC6409om23 = (EnumC6409om2) c2.c();
            to.b0(1800065638);
            int ordinal4 = enumC6409om23.ordinal();
            float f6 = 1.0f;
            if (ordinal4 != 0) {
                if (ordinal4 == 1) {
                    f = 0.0f;
                    to.r(false);
                    Float valueOf = Float.valueOf(f);
                    C3419cq1 c3419cq1 = c2.d;
                    EnumC6409om2 enumC6409om24 = (EnumC6409om2) c3419cq1.getValue();
                    to.b0(1800065638);
                    ordinal = enumC6409om24.ordinal();
                    if (ordinal != 0) {
                        if (ordinal == 1) {
                            f2 = 0.0f;
                            to.r(false);
                            Float valueOf2 = Float.valueOf(f2);
                            InterfaceC1205Lo2 f7 = c2.f();
                            to.b0(1373301606);
                            a2 = f7.a();
                            enumC6409om22 = EnumC6409om2.O;
                            if (a2 == enumC6409om22) {
                                t42 = AbstractC4833iT2.q(100, 0, null, 6);
                            } else if (f7.c() == enumC6409om22) {
                                t42 = new T42(100);
                            } else {
                                f3 = 0.0f;
                                o = AbstractC4833iT2.o(0.0f, 0.0f, null, 7);
                                to.r(false);
                                float f8 = f3;
                                C1412No2 b2 = AbstractC2036To2.b(c2, valueOf, valueOf2, o, c0897Ip2, to, 0);
                                EnumC6409om2 enumC6409om25 = (EnumC6409om2) c2.c();
                                to.b0(-1426969489);
                                ordinal2 = enumC6409om25.ordinal();
                                if (ordinal2 != 0 || ordinal2 == 1) {
                                    f4 = f8;
                                } else {
                                    if (ordinal2 != 2) {
                                        throw new RuntimeException();
                                    }
                                    f4 = 1.0f;
                                }
                                to.r(false);
                                Float valueOf3 = Float.valueOf(f4);
                                EnumC6409om2 enumC6409om26 = (EnumC6409om2) c3419cq1.getValue();
                                to.b0(-1426969489);
                                ordinal3 = enumC6409om26.ordinal();
                                if (ordinal3 != 0 || ordinal3 == 1) {
                                    f6 = f8;
                                } else if (ordinal3 != 2) {
                                    throw new RuntimeException();
                                }
                                to.r(false);
                                Float valueOf4 = Float.valueOf(f6);
                                f5 = c2.f();
                                to.b0(-1324481169);
                                if (f5.a() != enumC6409om22) {
                                    q = AbstractC4833iT2.n();
                                    i3 = 6;
                                    i4 = 100;
                                } else if (f5.c() == enumC6409om22) {
                                    i4 = 100;
                                    q = new T42(100);
                                    i3 = 6;
                                } else {
                                    i3 = 6;
                                    i4 = 100;
                                    q = AbstractC4833iT2.q(100, 0, null, 6);
                                }
                                to.r(false);
                                int i5 = i3;
                                int i6 = i4;
                                C1412No2 b3 = AbstractC2036To2.b(c2, valueOf3, valueOf4, q, c0897Ip2, to, 0);
                                Q = to.Q();
                                c0767Hj0 = OO.a;
                                if (Q == c0767Hj0) {
                                    Q = new C3011bD();
                                    to.l0(Q);
                                }
                                C3011bD c3011bD = (C3011bD) Q;
                                J92 a3 = AbstractC4605hZ1.a(enumC6409om2 != enumC6409om22 ? c3261cD.b : c3261cD.a, AbstractC4833iT2.q(enumC6409om2 != enumC6409om22 ? i6 : 50, 0, null, i5), null, to, 0, 12);
                                if (z) {
                                    int ordinal5 = enumC6409om2.ordinal();
                                    if (ordinal5 == 0) {
                                        j = c3261cD.e;
                                    } else if (ordinal5 == 1) {
                                        j = c3261cD.f;
                                    } else {
                                        if (ordinal5 != 2) {
                                            throw new RuntimeException();
                                        }
                                        j = c3261cD.g;
                                    }
                                } else {
                                    int ordinal6 = enumC6409om2.ordinal();
                                    if (ordinal6 != 0) {
                                        if (ordinal6 == 1) {
                                            j = c3261cD.d;
                                        } else if (ordinal6 != 2) {
                                            throw new RuntimeException();
                                        }
                                    }
                                    j = c3261cD.c;
                                }
                                if (z) {
                                    j92 = a3;
                                    to.b0(-392031362);
                                    m = AbstractC6217o03.m(new ZK(j), to);
                                    to.r(false);
                                } else {
                                    to.b0(-392211906);
                                    j92 = a3;
                                    m = AbstractC4605hZ1.a(j, AbstractC4833iT2.q(enumC6409om2 == enumC6409om22 ? i6 : 50, 0, null, i5), null, to, 0, 12);
                                    to.r(false);
                                }
                                Object obj2 = m;
                                if (z) {
                                    int ordinal7 = enumC6409om2.ordinal();
                                    if (ordinal7 == 0) {
                                        j2 = c3261cD.j;
                                    } else if (ordinal7 == 1) {
                                        j2 = c3261cD.k;
                                    } else {
                                        if (ordinal7 != 2) {
                                            throw new RuntimeException();
                                        }
                                        j2 = c3261cD.l;
                                    }
                                } else {
                                    int ordinal8 = enumC6409om2.ordinal();
                                    if (ordinal8 != 0) {
                                        if (ordinal8 == 1) {
                                            j2 = c3261cD.i;
                                        } else if (ordinal8 != 2) {
                                            throw new RuntimeException();
                                        }
                                    }
                                    j2 = c3261cD.h;
                                }
                                if (z) {
                                    obj = obj2;
                                    to.b0(-1725635953);
                                    m2 = AbstractC6217o03.m(new ZK(j2), to);
                                    to.r(false);
                                } else {
                                    to.b0(-1725816497);
                                    int i7 = enumC6409om2 == enumC6409om22 ? i6 : 50;
                                    obj = obj2;
                                    m2 = AbstractC4605hZ1.a(j2, AbstractC4833iT2.q(i7, 0, null, i5), null, to, 0, 12);
                                    to.r(false);
                                }
                                InterfaceC0216Cb1 i8 = d.i(d.s(interfaceC0216Cb1, C7363sb1.S), b);
                                J92 j922 = j92;
                                g = to.g(obj) | to.g(m2) | to.g(j922) | to.g(b2) | to.g(b3);
                                Q2 = to.Q();
                                if (!g || Q2 == c0767Hj0) {
                                    Q2 = new C5926mr(obj, m2, j922, b2, b3, c3011bD, 1);
                                    to.l0(Q2);
                                }
                                FY2.a(i8, (InterfaceC0543Ff0) Q2, to, 0);
                            }
                            o = t42;
                            f3 = 0.0f;
                            to.r(false);
                            float f82 = f3;
                            C1412No2 b22 = AbstractC2036To2.b(c2, valueOf, valueOf2, o, c0897Ip2, to, 0);
                            EnumC6409om2 enumC6409om252 = (EnumC6409om2) c2.c();
                            to.b0(-1426969489);
                            ordinal2 = enumC6409om252.ordinal();
                            if (ordinal2 != 0) {
                            }
                            f4 = f82;
                            to.r(false);
                            Float valueOf32 = Float.valueOf(f4);
                            EnumC6409om2 enumC6409om262 = (EnumC6409om2) c3419cq1.getValue();
                            to.b0(-1426969489);
                            ordinal3 = enumC6409om262.ordinal();
                            if (ordinal3 != 0) {
                            }
                            f6 = f82;
                            to.r(false);
                            Float valueOf42 = Float.valueOf(f6);
                            f5 = c2.f();
                            to.b0(-1324481169);
                            if (f5.a() != enumC6409om22) {
                            }
                            to.r(false);
                            int i52 = i3;
                            int i62 = i4;
                            C1412No2 b32 = AbstractC2036To2.b(c2, valueOf32, valueOf42, q, c0897Ip2, to, 0);
                            Q = to.Q();
                            c0767Hj0 = OO.a;
                            if (Q == c0767Hj0) {
                            }
                            C3011bD c3011bD2 = (C3011bD) Q;
                            J92 a32 = AbstractC4605hZ1.a(enumC6409om2 != enumC6409om22 ? c3261cD.b : c3261cD.a, AbstractC4833iT2.q(enumC6409om2 != enumC6409om22 ? i62 : 50, 0, null, i52), null, to, 0, 12);
                            if (z) {
                            }
                            if (z) {
                            }
                            Object obj22 = m;
                            if (z) {
                            }
                            if (z) {
                            }
                            InterfaceC0216Cb1 i82 = d.i(d.s(interfaceC0216Cb1, C7363sb1.S), b);
                            J92 j9222 = j92;
                            g = to.g(obj) | to.g(m2) | to.g(j9222) | to.g(b22) | to.g(b32);
                            Q2 = to.Q();
                            if (!g) {
                            }
                            Q2 = new C5926mr(obj, m2, j9222, b22, b32, c3011bD2, 1);
                            to.l0(Q2);
                            FY2.a(i82, (InterfaceC0543Ff0) Q2, to, 0);
                        } else if (ordinal != 2) {
                            throw new RuntimeException();
                        }
                    }
                    f2 = 1.0f;
                    to.r(false);
                    Float valueOf22 = Float.valueOf(f2);
                    InterfaceC1205Lo2 f72 = c2.f();
                    to.b0(1373301606);
                    a2 = f72.a();
                    enumC6409om22 = EnumC6409om2.O;
                    if (a2 == enumC6409om22) {
                    }
                    o = t42;
                    f3 = 0.0f;
                    to.r(false);
                    float f822 = f3;
                    C1412No2 b222 = AbstractC2036To2.b(c2, valueOf, valueOf22, o, c0897Ip2, to, 0);
                    EnumC6409om2 enumC6409om2522 = (EnumC6409om2) c2.c();
                    to.b0(-1426969489);
                    ordinal2 = enumC6409om2522.ordinal();
                    if (ordinal2 != 0) {
                    }
                    f4 = f822;
                    to.r(false);
                    Float valueOf322 = Float.valueOf(f4);
                    EnumC6409om2 enumC6409om2622 = (EnumC6409om2) c3419cq1.getValue();
                    to.b0(-1426969489);
                    ordinal3 = enumC6409om2622.ordinal();
                    if (ordinal3 != 0) {
                    }
                    f6 = f822;
                    to.r(false);
                    Float valueOf422 = Float.valueOf(f6);
                    f5 = c2.f();
                    to.b0(-1324481169);
                    if (f5.a() != enumC6409om22) {
                    }
                    to.r(false);
                    int i522 = i3;
                    int i622 = i4;
                    C1412No2 b322 = AbstractC2036To2.b(c2, valueOf322, valueOf422, q, c0897Ip2, to, 0);
                    Q = to.Q();
                    c0767Hj0 = OO.a;
                    if (Q == c0767Hj0) {
                    }
                    C3011bD c3011bD22 = (C3011bD) Q;
                    J92 a322 = AbstractC4605hZ1.a(enumC6409om2 != enumC6409om22 ? c3261cD.b : c3261cD.a, AbstractC4833iT2.q(enumC6409om2 != enumC6409om22 ? i622 : 50, 0, null, i522), null, to, 0, 12);
                    if (z) {
                    }
                    if (z) {
                    }
                    Object obj222 = m;
                    if (z) {
                    }
                    if (z) {
                    }
                    InterfaceC0216Cb1 i822 = d.i(d.s(interfaceC0216Cb1, C7363sb1.S), b);
                    J92 j92222 = j92;
                    g = to.g(obj) | to.g(m2) | to.g(j92222) | to.g(b222) | to.g(b322);
                    Q2 = to.Q();
                    if (!g) {
                    }
                    Q2 = new C5926mr(obj, m2, j92222, b222, b322, c3011bD22, 1);
                    to.l0(Q2);
                    FY2.a(i822, (InterfaceC0543Ff0) Q2, to, 0);
                } else if (ordinal4 != 2) {
                    throw new RuntimeException();
                }
            }
            f = 1.0f;
            to.r(false);
            Float valueOf5 = Float.valueOf(f);
            C3419cq1 c3419cq12 = c2.d;
            EnumC6409om2 enumC6409om242 = (EnumC6409om2) c3419cq12.getValue();
            to.b0(1800065638);
            ordinal = enumC6409om242.ordinal();
            if (ordinal != 0) {
            }
            f2 = 1.0f;
            to.r(false);
            Float valueOf222 = Float.valueOf(f2);
            InterfaceC1205Lo2 f722 = c2.f();
            to.b0(1373301606);
            a2 = f722.a();
            enumC6409om22 = EnumC6409om2.O;
            if (a2 == enumC6409om22) {
            }
            o = t42;
            f3 = 0.0f;
            to.r(false);
            float f8222 = f3;
            C1412No2 b2222 = AbstractC2036To2.b(c2, valueOf5, valueOf222, o, c0897Ip2, to, 0);
            EnumC6409om2 enumC6409om25222 = (EnumC6409om2) c2.c();
            to.b0(-1426969489);
            ordinal2 = enumC6409om25222.ordinal();
            if (ordinal2 != 0) {
            }
            f4 = f8222;
            to.r(false);
            Float valueOf3222 = Float.valueOf(f4);
            EnumC6409om2 enumC6409om26222 = (EnumC6409om2) c3419cq12.getValue();
            to.b0(-1426969489);
            ordinal3 = enumC6409om26222.ordinal();
            if (ordinal3 != 0) {
            }
            f6 = f8222;
            to.r(false);
            Float valueOf4222 = Float.valueOf(f6);
            f5 = c2.f();
            to.b0(-1324481169);
            if (f5.a() != enumC6409om22) {
            }
            to.r(false);
            int i5222 = i3;
            int i6222 = i4;
            C1412No2 b3222 = AbstractC2036To2.b(c2, valueOf3222, valueOf4222, q, c0897Ip2, to, 0);
            Q = to.Q();
            c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
            }
            C3011bD c3011bD222 = (C3011bD) Q;
            J92 a3222 = AbstractC4605hZ1.a(enumC6409om2 != enumC6409om22 ? c3261cD.b : c3261cD.a, AbstractC4833iT2.q(enumC6409om2 != enumC6409om22 ? i6222 : 50, 0, null, i5222), null, to, 0, 12);
            if (z) {
            }
            if (z) {
            }
            Object obj2222 = m;
            if (z) {
            }
            if (z) {
            }
            InterfaceC0216Cb1 i8222 = d.i(d.s(interfaceC0216Cb1, C7363sb1.S), b);
            J92 j922222 = j92;
            g = to.g(obj) | to.g(m2) | to.g(j922222) | to.g(b2222) | to.g(b3222);
            Q2 = to.Q();
            if (!g) {
            }
            Q2 = new C5926mr(obj, m2, j922222, b2222, b3222, c3011bD222, 1);
            to.l0(Q2);
            FY2.a(i8222, (InterfaceC0543Ff0) Q2, to, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6746q8(z, enumC6409om2, interfaceC0216Cb1, c3261cD, i, 3);
        }
    }

    public static final void c(EnumC6409om2 enumC6409om2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, C3261cD c3261cD, C7121rd1 c7121rd1, TO to, int i) {
        int i2;
        to.d0(-1608358065);
        if ((i & 6) == 0) {
            i2 = (to.g(enumC6409om2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.h(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= to.g(c3261cD) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= to.g(c7121rd1) ? 131072 : 65536;
        }
        int i3 = i2;
        if ((i3 & 74899) == 74898 && to.F()) {
            to.V();
        } else {
            to.X();
            if ((i & 1) != 0 && !to.D()) {
                to.V();
            }
            to.s();
            to.b0(-97239746);
            InterfaceC0216Cb1 interfaceC0216Cb12 = C9113zb1.b;
            InterfaceC0216Cb1 c2 = interfaceC0439Ef0 != null ? b.c(enumC6409om2, c7121rd1, AbstractC9049zL1.b(false, AbstractC4264gD.a / 2, 0L, to, 54, 4), z, new JL1(1), interfaceC0439Ef0) : interfaceC0216Cb12;
            to.r(false);
            if (interfaceC0439Ef0 != null) {
                C3356ca2 c3356ca2 = AbstractC1346My0.a;
                interfaceC0216Cb12 = MinimumInteractiveModifier.b;
            }
            b(z, enumC6409om2, a.m(interfaceC0216Cb1.k(interfaceC0216Cb12).k(c2), a), c3261cD, to, ((i3 >> 9) & 14) | ((i3 << 3) & 112) | ((i3 >> 3) & 7168));
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C2920ar(enumC6409om2, interfaceC0439Ef0, interfaceC0216Cb1, z, c3261cD, c7121rd1, i);
        }
    }
}
