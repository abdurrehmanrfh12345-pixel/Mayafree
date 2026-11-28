package androidx.compose.material3;

import androidx.compose.foundation.e;
import androidx.compose.foundation.layout.d;
import androidx.compose.foundation.selection.b;
import androidx.security.crypto.MasterKey;
import defpackage.AbstractC1346My0;
import defpackage.AbstractC4244g8;
import defpackage.AbstractC5126je2;
import defpackage.AbstractC5426kr;
import defpackage.AbstractC6072nR;
import defpackage.AbstractC6352oY1;
import defpackage.AbstractC6454oy;
import defpackage.AbstractC7216s03;
import defpackage.AbstractC8232w42;
import defpackage.AbstractC8466x03;
import defpackage.AbstractC9049zL1;
import defpackage.BX2;
import defpackage.C0745Hd2;
import defpackage.C0793Hp2;
import defpackage.C0995Jo0;
import defpackage.C3356ca2;
import defpackage.C3421cr;
import defpackage.C5276kF1;
import defpackage.C5278kG;
import defpackage.C6060nO;
import defpackage.C7121rd1;
import defpackage.C7363sb1;
import defpackage.C9113zb1;
import defpackage.CP0;
import defpackage.I61;
import defpackage.InterfaceC0216Cb1;
import defpackage.InterfaceC0543Ff0;
import defpackage.InterfaceC0959Jf0;
import defpackage.InterfaceC1693Qh;
import defpackage.InterfaceC3431ct1;
import defpackage.InterfaceC5223k20;
import defpackage.InterfaceC5352kY1;
import defpackage.JL1;
import defpackage.JO;
import defpackage.KO;
import defpackage.OO;
import defpackage.T42;
import defpackage.TO;
import defpackage.TX2;
import defpackage.YQ2;

/* loaded from: classes.dex */
public abstract class a {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final T42 f;
    public static final C0793Hp2 g;

    static {
        float f2 = AbstractC5126je2.b;
        a = f2;
        b = AbstractC5126je2.g;
        c = AbstractC5126je2.f;
        float f3 = AbstractC5126je2.d;
        d = f3;
        e = (f3 - f2) / 2;
        f = new T42(0);
        g = new C0793Hp2(100, (InterfaceC5223k20) null, 6);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(boolean z, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0959Jf0 interfaceC0959Jf0, boolean z2, C0745Hd2 c0745Hd2, C7121rd1 c7121rd1, TO to, int i, int i2) {
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i4;
        InterfaceC0959Jf0 interfaceC0959Jf02;
        int i5;
        boolean z3;
        int i6;
        C7121rd1 c7121rd12;
        int i7;
        int i8;
        C7121rd1 c7121rd13;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        InterfaceC0959Jf0 interfaceC0959Jf03;
        boolean z4;
        C7121rd1 c7121rd14;
        InterfaceC0216Cb1 interfaceC0216Cb14;
        InterfaceC0959Jf0 interfaceC0959Jf04;
        boolean z5;
        C7121rd1 c7121rd15;
        C5276kF1 v;
        to.d0(1580463220);
        if ((i & 6) == 0) {
            i3 = (to.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 |= to.g(interfaceC0216Cb12) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                interfaceC0959Jf02 = interfaceC0959Jf0;
                i3 |= to.i(interfaceC0959Jf02) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    z3 = z2;
                    i3 |= to.h(z3) ? 16384 : 8192;
                    if ((196608 & i) == 0) {
                        i3 |= to.g(c0745Hd2) ? 131072 : 65536;
                    }
                    i6 = i2 & 64;
                    if (i6 == 0) {
                        i3 |= 1572864;
                    } else if ((1572864 & i) == 0) {
                        c7121rd12 = c7121rd1;
                        i3 |= to.g(c7121rd12) ? 1048576 : 524288;
                        i7 = i3;
                        if ((i7 & 599187) == 599186 || !to.F()) {
                            to.X();
                            i8 = i & 1;
                            InterfaceC0216Cb1 interfaceC0216Cb15 = C9113zb1.b;
                            if (i8 != 0 || to.D()) {
                                if (i9 != 0) {
                                    interfaceC0216Cb12 = interfaceC0216Cb15;
                                }
                                if (i4 != 0) {
                                    interfaceC0959Jf02 = null;
                                }
                                if (i5 != 0) {
                                    z3 = true;
                                }
                                if (i6 != 0) {
                                    c7121rd13 = null;
                                    interfaceC0216Cb13 = interfaceC0216Cb12;
                                    interfaceC0959Jf03 = interfaceC0959Jf02;
                                    z4 = z3;
                                    to.s();
                                    to.b0(783532531);
                                    if (c7121rd13 != null) {
                                        Object Q = to.Q();
                                        if (Q == OO.a) {
                                            Q = AbstractC6454oy.b(to);
                                        }
                                        c7121rd14 = (C7121rd1) Q;
                                    } else {
                                        c7121rd14 = c7121rd13;
                                    }
                                    to.r(false);
                                    if (interfaceC0543Ff0 != null) {
                                        C3356ca2 c3356ca2 = AbstractC1346My0.a;
                                        interfaceC0216Cb15 = b.b(MinimumInteractiveModifier.b, z, c7121rd14, z4, new JL1(2), interfaceC0543Ff0);
                                    }
                                    InterfaceC0216Cb1 j = d.j(d.s(interfaceC0216Cb13.k(interfaceC0216Cb15), C7363sb1.S), c, d);
                                    float f2 = AbstractC5126je2.a;
                                    int i10 = i7 << 3;
                                    int i11 = i7 >> 6;
                                    b(j, z, z4, c0745Hd2, interfaceC0959Jf03, c7121rd14, AbstractC6352oY1.a(5, to), to, (i10 & 57344) | (i10 & 112) | (i11 & 896) | (i11 & 7168));
                                    interfaceC0216Cb14 = interfaceC0216Cb13;
                                    interfaceC0959Jf04 = interfaceC0959Jf03;
                                    z5 = z4;
                                    c7121rd15 = c7121rd13;
                                }
                            } else {
                                to.V();
                            }
                            interfaceC0959Jf03 = interfaceC0959Jf02;
                            z4 = z3;
                            c7121rd13 = c7121rd12;
                            interfaceC0216Cb13 = interfaceC0216Cb12;
                            to.s();
                            to.b0(783532531);
                            if (c7121rd13 != null) {
                            }
                            to.r(false);
                            if (interfaceC0543Ff0 != null) {
                            }
                            InterfaceC0216Cb1 j2 = d.j(d.s(interfaceC0216Cb13.k(interfaceC0216Cb15), C7363sb1.S), c, d);
                            float f22 = AbstractC5126je2.a;
                            int i102 = i7 << 3;
                            int i112 = i7 >> 6;
                            b(j2, z, z4, c0745Hd2, interfaceC0959Jf03, c7121rd14, AbstractC6352oY1.a(5, to), to, (i102 & 57344) | (i102 & 112) | (i112 & 896) | (i112 & 7168));
                            interfaceC0216Cb14 = interfaceC0216Cb13;
                            interfaceC0959Jf04 = interfaceC0959Jf03;
                            z5 = z4;
                            c7121rd15 = c7121rd13;
                        } else {
                            to.V();
                            interfaceC0216Cb14 = interfaceC0216Cb12;
                            interfaceC0959Jf04 = interfaceC0959Jf02;
                            z5 = z3;
                            c7121rd15 = c7121rd12;
                        }
                        v = to.v();
                        if (v != null) {
                            v.d = new C5278kG(z, interfaceC0543Ff0, interfaceC0216Cb14, interfaceC0959Jf04, z5, c0745Hd2, c7121rd15, i, i2, 2);
                            return;
                        }
                        return;
                    }
                    c7121rd12 = c7121rd1;
                    i7 = i3;
                    if ((i7 & 599187) == 599186) {
                    }
                    to.X();
                    i8 = i & 1;
                    InterfaceC0216Cb1 interfaceC0216Cb152 = C9113zb1.b;
                    if (i8 != 0) {
                    }
                    if (i9 != 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    interfaceC0959Jf03 = interfaceC0959Jf02;
                    z4 = z3;
                    c7121rd13 = c7121rd12;
                    interfaceC0216Cb13 = interfaceC0216Cb12;
                    to.s();
                    to.b0(783532531);
                    if (c7121rd13 != null) {
                    }
                    to.r(false);
                    if (interfaceC0543Ff0 != null) {
                    }
                    InterfaceC0216Cb1 j22 = d.j(d.s(interfaceC0216Cb13.k(interfaceC0216Cb152), C7363sb1.S), c, d);
                    float f222 = AbstractC5126je2.a;
                    int i1022 = i7 << 3;
                    int i1122 = i7 >> 6;
                    b(j22, z, z4, c0745Hd2, interfaceC0959Jf03, c7121rd14, AbstractC6352oY1.a(5, to), to, (i1022 & 57344) | (i1022 & 112) | (i1122 & 896) | (i1122 & 7168));
                    interfaceC0216Cb14 = interfaceC0216Cb13;
                    interfaceC0959Jf04 = interfaceC0959Jf03;
                    z5 = z4;
                    c7121rd15 = c7121rd13;
                    v = to.v();
                    if (v != null) {
                    }
                }
                z3 = z2;
                if ((196608 & i) == 0) {
                }
                i6 = i2 & 64;
                if (i6 == 0) {
                }
                c7121rd12 = c7121rd1;
                i7 = i3;
                if ((i7 & 599187) == 599186) {
                }
                to.X();
                i8 = i & 1;
                InterfaceC0216Cb1 interfaceC0216Cb1522 = C9113zb1.b;
                if (i8 != 0) {
                }
                if (i9 != 0) {
                }
                if (i4 != 0) {
                }
                if (i5 != 0) {
                }
                if (i6 != 0) {
                }
                interfaceC0959Jf03 = interfaceC0959Jf02;
                z4 = z3;
                c7121rd13 = c7121rd12;
                interfaceC0216Cb13 = interfaceC0216Cb12;
                to.s();
                to.b0(783532531);
                if (c7121rd13 != null) {
                }
                to.r(false);
                if (interfaceC0543Ff0 != null) {
                }
                InterfaceC0216Cb1 j222 = d.j(d.s(interfaceC0216Cb13.k(interfaceC0216Cb1522), C7363sb1.S), c, d);
                float f2222 = AbstractC5126je2.a;
                int i10222 = i7 << 3;
                int i11222 = i7 >> 6;
                b(j222, z, z4, c0745Hd2, interfaceC0959Jf03, c7121rd14, AbstractC6352oY1.a(5, to), to, (i10222 & 57344) | (i10222 & 112) | (i11222 & 896) | (i11222 & 7168));
                interfaceC0216Cb14 = interfaceC0216Cb13;
                interfaceC0959Jf04 = interfaceC0959Jf03;
                z5 = z4;
                c7121rd15 = c7121rd13;
                v = to.v();
                if (v != null) {
                }
            }
            interfaceC0959Jf02 = interfaceC0959Jf0;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            z3 = z2;
            if ((196608 & i) == 0) {
            }
            i6 = i2 & 64;
            if (i6 == 0) {
            }
            c7121rd12 = c7121rd1;
            i7 = i3;
            if ((i7 & 599187) == 599186) {
            }
            to.X();
            i8 = i & 1;
            InterfaceC0216Cb1 interfaceC0216Cb15222 = C9113zb1.b;
            if (i8 != 0) {
            }
            if (i9 != 0) {
            }
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            if (i6 != 0) {
            }
            interfaceC0959Jf03 = interfaceC0959Jf02;
            z4 = z3;
            c7121rd13 = c7121rd12;
            interfaceC0216Cb13 = interfaceC0216Cb12;
            to.s();
            to.b0(783532531);
            if (c7121rd13 != null) {
            }
            to.r(false);
            if (interfaceC0543Ff0 != null) {
            }
            InterfaceC0216Cb1 j2222 = d.j(d.s(interfaceC0216Cb13.k(interfaceC0216Cb15222), C7363sb1.S), c, d);
            float f22222 = AbstractC5126je2.a;
            int i102222 = i7 << 3;
            int i112222 = i7 >> 6;
            b(j2222, z, z4, c0745Hd2, interfaceC0959Jf03, c7121rd14, AbstractC6352oY1.a(5, to), to, (i102222 & 57344) | (i102222 & 112) | (i112222 & 896) | (i112222 & 7168));
            interfaceC0216Cb14 = interfaceC0216Cb13;
            interfaceC0959Jf04 = interfaceC0959Jf03;
            z5 = z4;
            c7121rd15 = c7121rd13;
            v = to.v();
            if (v != null) {
            }
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        interfaceC0959Jf02 = interfaceC0959Jf0;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        z3 = z2;
        if ((196608 & i) == 0) {
        }
        i6 = i2 & 64;
        if (i6 == 0) {
        }
        c7121rd12 = c7121rd1;
        i7 = i3;
        if ((i7 & 599187) == 599186) {
        }
        to.X();
        i8 = i & 1;
        InterfaceC0216Cb1 interfaceC0216Cb152222 = C9113zb1.b;
        if (i8 != 0) {
        }
        if (i9 != 0) {
        }
        if (i4 != 0) {
        }
        if (i5 != 0) {
        }
        if (i6 != 0) {
        }
        interfaceC0959Jf03 = interfaceC0959Jf02;
        z4 = z3;
        c7121rd13 = c7121rd12;
        interfaceC0216Cb13 = interfaceC0216Cb12;
        to.s();
        to.b0(783532531);
        if (c7121rd13 != null) {
        }
        to.r(false);
        if (interfaceC0543Ff0 != null) {
        }
        InterfaceC0216Cb1 j22222 = d.j(d.s(interfaceC0216Cb13.k(interfaceC0216Cb152222), C7363sb1.S), c, d);
        float f222222 = AbstractC5126je2.a;
        int i1022222 = i7 << 3;
        int i1122222 = i7 >> 6;
        b(j22222, z, z4, c0745Hd2, interfaceC0959Jf03, c7121rd14, AbstractC6352oY1.a(5, to), to, (i1022222 & 57344) | (i1022222 & 112) | (i1122222 & 896) | (i1122222 & 7168));
        interfaceC0216Cb14 = interfaceC0216Cb13;
        interfaceC0959Jf04 = interfaceC0959Jf03;
        z5 = z4;
        c7121rd15 = c7121rd13;
        v = to.v();
        if (v != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x013c, code lost:
    
        if (defpackage.TX2.b(r38.Q(), java.lang.Integer.valueOf(r10)) == false) goto L95;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, boolean z2, C0745Hd2 c0745Hd2, InterfaceC0959Jf0 interfaceC0959Jf0, C7121rd1 c7121rd1, InterfaceC5352kY1 interfaceC5352kY1, TO to, int i) {
        int i2;
        long j;
        long j2;
        C6060nO c6060nO;
        to.d0(-1594099146);
        if ((i & 6) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.h(z2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.g(c0745Hd2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= to.i(interfaceC0959Jf0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= to.g(c7121rd1) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= to.g(interfaceC5352kY1) ? 1048576 : 524288;
        }
        int i3 = i2;
        if ((i3 & 599187) == 599186 && to.F()) {
            to.V();
        } else {
            long j3 = z2 ? z ? c0745Hd2.b : c0745Hd2.f : z ? c0745Hd2.j : c0745Hd2.n;
            long j4 = z2 ? z ? c0745Hd2.a : c0745Hd2.e : z ? c0745Hd2.i : c0745Hd2.m;
            float f2 = AbstractC5126je2.a;
            InterfaceC5352kY1 a2 = AbstractC6352oY1.a(5, to);
            float f3 = AbstractC5126je2.e;
            if (z2) {
                j = j3;
                j2 = z ? c0745Hd2.c : c0745Hd2.g;
            } else {
                j = j3;
                j2 = z ? c0745Hd2.k : c0745Hd2.o;
            }
            InterfaceC0216Cb1 b2 = androidx.compose.foundation.a.b(BX2.c(f3, j2, interfaceC0216Cb1, a2), j, a2);
            I61 e2 = AbstractC5426kr.e(C7363sb1.O, false);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, b2);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z3 = to.a instanceof InterfaceC1693Qh;
            if (!z3) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO2 = JO.f;
            YQ2.c(to, c6060nO2, e2);
            C6060nO c6060nO3 = JO.e;
            YQ2.c(to, c6060nO3, n);
            C6060nO c6060nO4 = JO.g;
            if (to.O) {
                c6060nO = c6060nO3;
            } else {
                c6060nO = c6060nO3;
            }
            AbstractC4244g8.n(i4, to, i4, c6060nO4);
            C6060nO c6060nO5 = JO.d;
            YQ2.c(to, c6060nO5, h);
            C6060nO c6060nO6 = c6060nO;
            InterfaceC0216Cb1 b3 = androidx.compose.foundation.a.b(e.a(androidx.compose.foundation.layout.b.a.b(C9113zb1.b, C7363sb1.R).k(new ThumbElement(c7121rd1, z)), c7121rd1, AbstractC9049zL1.b(false, AbstractC5126je2.c / 2, 0L, to, 54, 4)), j4, interfaceC5352kY1);
            I61 e3 = AbstractC5426kr.e(C7363sb1.S, false);
            int i5 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, b3);
            if (!z3) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO2, e3);
            YQ2.c(to, c6060nO6, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO4);
            }
            YQ2.c(to, c6060nO5, h2);
            to.b0(1163457794);
            if (interfaceC0959Jf0 != null) {
                AbstractC8466x03.a(AbstractC4244g8.e(z2 ? z ? c0745Hd2.d : c0745Hd2.h : z ? c0745Hd2.l : c0745Hd2.p, AbstractC6072nR.a), interfaceC0959Jf0, to, ((i3 >> 9) & 112) | 8);
            }
            AbstractC8232w42.k(to, false, true, true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3421cr(interfaceC0216Cb1, z, z2, c0745Hd2, interfaceC0959Jf0, c7121rd1, interfaceC5352kY1, i);
        }
    }
}
