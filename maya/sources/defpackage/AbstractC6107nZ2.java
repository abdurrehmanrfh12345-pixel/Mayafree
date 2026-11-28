package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.Map;

/* renamed from: nZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6107nZ2 {
    public static final void a(C1854Rv0 c1854Rv0, String str, long j, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(-461968858);
        if ((i & 14) == 0) {
            i2 = (to.g(c1854Rv0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            to.X();
            if ((i & 1) != 0 && !to.D()) {
                to.V();
            }
            to.s();
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 4;
            InterfaceC0216Cb1 n = a.n(androidx.compose.foundation.a.e(LZ2.f(c9113zb1, AbstractC6304oM1.a), false, null, null, interfaceC0439Ef0, 7), f, 2);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
            int i4 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, n);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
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
            YQ2.c(to, JO.f, b);
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            C1589Ph.a.a();
            AbstractC0699Gs0.a(c1854Rv0, str, d.l(c9113zb1, 13), C1589Ph.c().q, to, (i3 & 14) | 384 | (i3 & 112), 0);
            AbstractC8216w03.a(to, d.p(c9113zb1, f));
            AbstractC2020Tk2.b(str, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, ((i3 >> 3) & 14) | (i3 & 896), 0, 65530);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new HC(c1854Rv0, str, j, interfaceC0439Ef0, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x01a4, code lost:
    
        if (defpackage.TX2.b(r58.Q(), java.lang.Integer.valueOf(r11)) == false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0176  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(boolean z, String str, long j, String str2, boolean z2, InterfaceC1063Kf0 interfaceC1063Kf0, TO to, int i, int i2) {
        int i3;
        String str3;
        boolean z3;
        int i4;
        InterfaceC1063Kf0 interfaceC1063Kf02;
        int i5;
        String str4;
        InterfaceC1063Kf0 interfaceC1063Kf03;
        boolean z4;
        Object Q;
        C0767Hj0 c0767Hj0;
        Object Q2;
        boolean z5;
        InterfaceC1063Kf0 interfaceC1063Kf04;
        float f;
        long j2;
        C9113zb1 c9113zb1;
        long b;
        InterfaceC0216Cb1 b2;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        boolean z6;
        C6060nO c6060nO;
        C6060nO c6060nO2;
        C6060nO c6060nO3;
        C6060nO c6060nO4;
        C0995Jo0 c0995Jo0;
        C9113zb1 c9113zb12;
        TG tg;
        InterfaceC1063Kf0 interfaceC1063Kf05;
        int i6;
        Throwable th;
        InterfaceC1063Kf0 interfaceC1063Kf06;
        boolean z7;
        InterfaceC1063Kf0 interfaceC1063Kf07;
        String str5;
        boolean z8;
        long j3;
        int i7;
        to.d0(-1944150192);
        if ((i & 14) == 0) {
            i3 = (to.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i8 = i2 & 8;
        if (i8 != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            str3 = str2;
            i3 |= to.g(str3) ? 2048 : 1024;
            if ((57344 & i) != 0) {
                if ((i2 & 16) == 0) {
                    z3 = z2;
                    if (to.h(z3)) {
                        i7 = 16384;
                        i3 |= i7;
                    }
                } else {
                    z3 = z2;
                }
                i7 = 8192;
                i3 |= i7;
            } else {
                z3 = z2;
            }
            i4 = i2 & 32;
            if (i4 == 0) {
                i3 |= 196608;
            } else if ((458752 & i) == 0) {
                interfaceC1063Kf02 = interfaceC1063Kf0;
                i3 |= to.i(interfaceC1063Kf02) ? 131072 : 65536;
                if ((374491 & i3) == 74898 || !to.F()) {
                    to.X();
                    if ((i & 1) != 0 || to.D()) {
                        String str6 = i8 != 0 ? "" : str3;
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            z3 = z;
                        }
                        if (i4 != 0) {
                            interfaceC1063Kf03 = HM.a;
                            i5 = i3;
                            str4 = str6;
                            z4 = z3;
                            to.s();
                            TG tg2 = (TG) to.l(AbstractC3560dP.d);
                            to.b0(-476842324);
                            Q = to.Q();
                            c0767Hj0 = OO.a;
                            if (Q == c0767Hj0) {
                                Q = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
                                to.l0(Q);
                            }
                            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q;
                            to.r(false);
                            Boolean bool = (Boolean) interfaceC1367Nd12.getValue();
                            bool.getClass();
                            to.b0(-476840315);
                            Q2 = to.Q();
                            if (Q2 == c0767Hj0) {
                                Q2 = new IC(interfaceC1367Nd12, null);
                                to.l0(Q2);
                            }
                            to.r(false);
                            AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q2, bool);
                            C9113zb1 c9113zb13 = C9113zb1.b;
                            float f2 = 3;
                            InterfaceC0216Cb1 o = a.o(d.d(c9113zb13, 1.0f), 0.0f, f2, 1);
                            C8803yM1 b3 = AbstractC8553xM1.b(!z ? AbstractC3385ci.a : AbstractC3385ci.b, C7363sb1.X, to, 0);
                            int i9 = to.P;
                            InterfaceC3431ct1 n = to.n();
                            InterfaceC0216Cb1 h = CP0.h(to, o);
                            KO.f.getClass();
                            C0995Jo0 c0995Jo02 = JO.b;
                            z5 = to.a instanceof InterfaceC1693Qh;
                            if (z5) {
                                AbstractC7216s03.c();
                                throw null;
                            }
                            to.f0();
                            if (to.O) {
                                to.m(c0995Jo02);
                            } else {
                                to.o0();
                            }
                            C6060nO c6060nO5 = JO.f;
                            YQ2.c(to, c6060nO5, b3);
                            C6060nO c6060nO6 = JO.e;
                            YQ2.c(to, c6060nO6, n);
                            C6060nO c6060nO7 = JO.g;
                            if (to.O) {
                                interfaceC1063Kf04 = interfaceC1063Kf03;
                            } else {
                                interfaceC1063Kf04 = interfaceC1063Kf03;
                            }
                            AbstractC4244g8.n(i9, to, i9, c6060nO7);
                            C6060nO c6060nO8 = JO.d;
                            YQ2.c(to, c6060nO8, h);
                            boolean i10 = JZ2.i();
                            if (!i10 || z) {
                                f = f2;
                                C1589Ph.a.a();
                                j2 = C1589Ph.c().p;
                            } else {
                                f = f2;
                                j2 = EnumC6528pG.R.a().d;
                            }
                            long j4 = j2;
                            InterfaceC0216Cb1 q = d.q(c9113zb13, 300);
                            if (i10) {
                                b2 = JZ2.g(c9113zb13, z ? EnumC6528pG.Q : EnumC6528pG.R, 20);
                                c9113zb1 = c9113zb13;
                            } else {
                                float f3 = 20;
                                InterfaceC0216Cb1 f4 = LZ2.f(c9113zb13, AbstractC6304oM1.c(f3, f3, z ? f3 : 6, z ? 6 : f3));
                                if (z) {
                                    C1589Ph.a.a();
                                    c9113zb1 = c9113zb13;
                                    b = C1589Ph.c().h;
                                } else {
                                    c9113zb1 = c9113zb13;
                                    b = ZK.b(0.18f, j);
                                }
                                b2 = androidx.compose.foundation.a.b(f4, b, PO2.a);
                            }
                            InterfaceC0216Cb1 n2 = a.n(q.k(b2), 14, 10);
                            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
                            int i11 = to.P;
                            InterfaceC3431ct1 n3 = to.n();
                            InterfaceC0216Cb1 h2 = CP0.h(to, n2);
                            if (!z5) {
                                AbstractC7216s03.c();
                                throw null;
                            }
                            to.f0();
                            if (to.O) {
                                to.m(c0995Jo02);
                            } else {
                                to.o0();
                            }
                            YQ2.c(to, c6060nO5, a);
                            YQ2.c(to, c6060nO6, n3);
                            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i11))) {
                                AbstractC4244g8.n(i11, to, i11, c6060nO7);
                            }
                            YQ2.c(to, c6060nO8, h2);
                            to.b0(925544151);
                            if (!AbstractC2396Xa2.p(str4)) {
                                C6655pl2 D = C1779Rc1.D();
                                C1589Ph.a.a();
                                i6 = 6;
                                z6 = z5;
                                c9113zb12 = c9113zb1;
                                c6060nO3 = c6060nO7;
                                th = null;
                                c6060nO4 = c6060nO5;
                                interfaceC1367Nd1 = interfaceC1367Nd12;
                                c0995Jo0 = c0995Jo02;
                                tg = tg2;
                                c6060nO = c6060nO6;
                                c6060nO2 = c6060nO8;
                                interfaceC1063Kf05 = interfaceC1063Kf04;
                                AbstractC2020Tk2.b(str4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D, to, (i5 >> 9) & 14, 0, 65530);
                                AbstractC8216w03.a(to, d.f(c9113zb12, f));
                            } else {
                                interfaceC1367Nd1 = interfaceC1367Nd12;
                                z6 = z5;
                                c6060nO = c6060nO6;
                                c6060nO2 = c6060nO8;
                                c6060nO3 = c6060nO7;
                                c6060nO4 = c6060nO5;
                                c0995Jo0 = c0995Jo02;
                                c9113zb12 = c9113zb1;
                                tg = tg2;
                                interfaceC1063Kf05 = interfaceC1063Kf04;
                                i6 = 6;
                                th = null;
                            }
                            to.r(false);
                            boolean z9 = z6;
                            C9113zb1 c9113zb14 = c9113zb12;
                            AbstractC2020Tk2.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f), to, (i5 >> 3) & 14, 0, 65530);
                            to.b0(925552553);
                            if (z4) {
                                AbstractC8216w03.a(to, d.f(c9113zb14, 4));
                                C8803yM1 b4 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                                int i12 = to.P;
                                InterfaceC3431ct1 n4 = to.n();
                                InterfaceC0216Cb1 h3 = CP0.h(to, c9113zb14);
                                if (!z9) {
                                    AbstractC7216s03.c();
                                    throw th;
                                }
                                to.f0();
                                if (to.O) {
                                    to.m(c0995Jo0);
                                } else {
                                    to.o0();
                                }
                                YQ2.c(to, c6060nO4, b4);
                                YQ2.c(to, c6060nO, n4);
                                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i12))) {
                                    AbstractC4244g8.n(i12, to, i12, c6060nO3);
                                }
                                YQ2.c(to, c6060nO2, h3);
                                AM1 am1 = AM1.a;
                                C1854Rv0 C = M03.C();
                                String f5 = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue() ? AT0.f(to, -2026609837, R.string.shell_common_copied, to, false) : AT0.f(to, -2026607471, R.string.shell_common_copy, to, false);
                                if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                                    C1589Ph.a.a();
                                    j3 = C1589Ph.c().n;
                                } else {
                                    C1589Ph.a.a();
                                    j3 = C1589Ph.c().r;
                                }
                                a(C, f5, j3, new C6967r1(tg, str, interfaceC1367Nd1, 1), to, 0);
                                interfaceC1063Kf06 = interfaceC1063Kf05;
                                interfaceC1063Kf06.i(am1, to, Integer.valueOf(i6 | ((i5 >> 12) & 112)));
                                z7 = true;
                                to.r(true);
                            } else {
                                interfaceC1063Kf06 = interfaceC1063Kf05;
                                z7 = true;
                            }
                            AbstractC8232w42.k(to, false, z7, z7);
                            interfaceC1063Kf07 = interfaceC1063Kf06;
                            str5 = str4;
                            z8 = z4;
                        } else {
                            i5 = i3;
                            str4 = str6;
                        }
                    } else {
                        to.V();
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                        }
                        i5 = i3;
                        str4 = str3;
                    }
                    z4 = z3;
                    interfaceC1063Kf03 = interfaceC1063Kf02;
                    to.s();
                    TG tg22 = (TG) to.l(AbstractC3560dP.d);
                    to.b0(-476842324);
                    Q = to.Q();
                    c0767Hj0 = OO.a;
                    if (Q == c0767Hj0) {
                    }
                    InterfaceC1367Nd1 interfaceC1367Nd122 = (InterfaceC1367Nd1) Q;
                    to.r(false);
                    Boolean bool2 = (Boolean) interfaceC1367Nd122.getValue();
                    bool2.getClass();
                    to.b0(-476840315);
                    Q2 = to.Q();
                    if (Q2 == c0767Hj0) {
                    }
                    to.r(false);
                    AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q2, bool2);
                    C9113zb1 c9113zb132 = C9113zb1.b;
                    float f22 = 3;
                    InterfaceC0216Cb1 o2 = a.o(d.d(c9113zb132, 1.0f), 0.0f, f22, 1);
                    C8803yM1 b32 = AbstractC8553xM1.b(!z ? AbstractC3385ci.a : AbstractC3385ci.b, C7363sb1.X, to, 0);
                    int i92 = to.P;
                    InterfaceC3431ct1 n5 = to.n();
                    InterfaceC0216Cb1 h4 = CP0.h(to, o2);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo022 = JO.b;
                    z5 = to.a instanceof InterfaceC1693Qh;
                    if (z5) {
                    }
                } else {
                    to.V();
                    str5 = str3;
                    z8 = z3;
                    interfaceC1063Kf07 = interfaceC1063Kf02;
                }
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new JC(z, str, j, str5, z8, interfaceC1063Kf07, i, i2);
                    return;
                }
                return;
            }
            interfaceC1063Kf02 = interfaceC1063Kf0;
            if ((374491 & i3) == 74898) {
            }
            to.X();
            if ((i & 1) != 0) {
            }
            if (i8 != 0) {
            }
            if ((i2 & 16) != 0) {
            }
            if (i4 != 0) {
            }
        }
        str3 = str2;
        if ((57344 & i) != 0) {
        }
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        interfaceC1063Kf02 = interfaceC1063Kf0;
        if ((374491 & i3) == 74898) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        if (i8 != 0) {
        }
        if ((i2 & 16) != 0) {
        }
        if (i4 != 0) {
        }
    }

    public static final void c(IW1 iw1, InterfaceC0439Ef0 interfaceC0439Ef0, C9084zU0 c9084zU0, C9084zU0 c9084zU02, InterfaceC0439Ef0 interfaceC0439Ef02, C9084zU0 c9084zU03, C9084zU0 c9084zU04, C9084zU0 c9084zU05, C9084zU0 c9084zU06, C9084zU0 c9084zU07, YT0 yt0, InterfaceC0439Ef0 interfaceC0439Ef03, InterfaceC0439Ef0 interfaceC0439Ef04, C9084zU0 c9084zU08, C9084zU0 c9084zU09, C9084zU0 c9084zU010, InterfaceC0439Ef0 interfaceC0439Ef05, TO to, int i, int i2) {
        int i3;
        int i4;
        to.d0(-1939479988);
        if ((i & 112) == 0) {
            i3 = (to.i(interfaceC0439Ef0) ? 32 : 16) | i;
        } else {
            i3 = i;
        }
        if ((i & 896) == 0) {
            i3 |= to.i(c9084zU0) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= to.i(c9084zU02) ? 2048 : 1024;
        }
        if ((i & 57344) == 0) {
            i3 |= to.i(interfaceC0439Ef02) ? 16384 : 8192;
        }
        if ((i & 458752) == 0) {
            i3 |= to.i(c9084zU03) ? 131072 : 65536;
        }
        if ((i & 3670016) == 0) {
            i3 |= to.i(c9084zU04) ? 1048576 : 524288;
        }
        if ((i & 29360128) == 0) {
            i3 |= to.i(c9084zU05) ? 8388608 : 4194304;
        }
        if ((i & 234881024) == 0) {
            i3 |= to.i(c9084zU06) ? 67108864 : 33554432;
        }
        if ((i & 1879048192) == 0) {
            i3 |= to.i(c9084zU07) ? 536870912 : 268435456;
        }
        if ((i2 & 14) == 0) {
            i4 = i2 | (to.i(yt0) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 112) == 0) {
            i4 |= to.i(interfaceC0439Ef03) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i4 |= to.i(interfaceC0439Ef04) ? 256 : 128;
        }
        if ((i2 & 7168) == 0) {
            i4 |= to.i(c9084zU08) ? 2048 : 1024;
        }
        if ((i2 & 57344) == 0) {
            i4 |= to.i(c9084zU09) ? 16384 : 8192;
        }
        if ((i2 & 458752) == 0) {
            i4 |= to.i(c9084zU010) ? 131072 : 65536;
        }
        if ((i2 & 3670016) == 0) {
            i4 |= to.i(interfaceC0439Ef05) ? 1048576 : 524288;
        }
        if ((i3 & 1533916881) == 306783376 && (i4 & 2995931) == 599186 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(-2118836238);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = WP.c.k(context);
                to.l0(Q);
            }
            to.r(false);
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(-2095502314, to, new KW1(interfaceC0439Ef0, c9084zU0, c9084zU02, interfaceC0439Ef04, interfaceC0439Ef02, c9084zU04, c9084zU03, c9084zU05, c9084zU06, c9084zU08, ((Map) AbstractC6571pQ2.d(((WP) Q).a.d, to).getValue()).size(), c9084zU07, interfaceC0439Ef05, c9084zU09, c9084zU010, yt0, interfaceC0439Ef03)), to, 196608, 31);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new LW1(iw1, interfaceC0439Ef0, c9084zU0, c9084zU02, interfaceC0439Ef02, c9084zU03, c9084zU04, c9084zU05, c9084zU06, c9084zU07, yt0, interfaceC0439Ef03, interfaceC0439Ef04, c9084zU08, c9084zU09, c9084zU010, interfaceC0439Ef05, i, i2);
        }
    }

    public static final void d(long j, TO to, int i) {
        int i2;
        C2945ax0 c2945ax0;
        InterfaceC0216Cb1 b;
        long j2;
        to.d0(-590714792);
        if ((i & 14) == 0) {
            i2 = (to.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
            j2 = j;
        } else {
            C2945ax0 a = BX2.a(BX2.e(0, to, "typing"), 0.0f, 3.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(900, 0, AbstractC5473l20.d, 2), 0, 6), "phase", to, 29112, 0);
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 3;
            InterfaceC0216Cb1 o = a.o(d.d(c9113zb1, 1.0f), 0.0f, f, 1);
            C7562tO2 c7562tO2 = AbstractC3385ci.a;
            C8803yM1 b2 = AbstractC8553xM1.b(c7562tO2, C7363sb1.X, to, 6);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, o);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z = to.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, b2);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            C2553Yo c2553Yo = C7363sb1.Y;
            boolean i4 = JZ2.i();
            C2366Wt0 c2366Wt0 = PO2.a;
            if (i4) {
                b = JZ2.g(c9113zb1, EnumC6528pG.Q, 20);
                c2945ax0 = a;
            } else {
                float f2 = 20;
                InterfaceC0216Cb1 f3 = LZ2.f(c9113zb1, AbstractC6304oM1.c(f2, f2, f2, 6));
                C1589Ph.a.a();
                c2945ax0 = a;
                b = androidx.compose.foundation.a.b(f3, C1589Ph.c().h, c2366Wt0);
            }
            InterfaceC0216Cb1 n2 = a.n(b, 14, 12);
            C8803yM1 b3 = AbstractC8553xM1.b(c7562tO2, c2553Yo, to, 48);
            int i5 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, n2);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, b3);
            YQ2.c(to, c6060nO2, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            to.b0(-34863766);
            int i6 = 0;
            while (i6 < 3) {
                C2945ax0 c2945ax02 = c2945ax0;
                float k = 1.0f - BU2.k(((((Number) c2945ax02.Q.getValue()).floatValue() - i6) + 3.0f) % 3.0f, 0.0f, 1.0f);
                AbstractC5426kr.a(androidx.compose.foundation.a.b(LZ2.f(d.l(a.o(c9113zb1, f, 0.0f, 2), (f * k) + 6), AbstractC6304oM1.a), ZK.b((k * 0.65f) + 0.35f, j), c2366Wt0), to, 0);
                i6++;
                c2945ax0 = c2945ax02;
            }
            j2 = j;
            AbstractC8232w42.k(to, false, true, true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new KC(j2, i, 0);
        }
    }

    public static final boolean e(WF1 wf1, float f, float f2) {
        return f <= wf1.c && wf1.a <= f && f2 <= wf1.d && wf1.b <= f2;
    }
}
