package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.foundation.lazy.layout.c;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: jZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5106jZ2 {
    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(String str, InterfaceC0216Cb1 interfaceC0216Cb1, EnumC2685Zv enumC2685Zv, TO to, int i, int i2) {
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i4;
        EnumC2685Zv enumC2685Zv2;
        int i5;
        boolean i6;
        C1727Qp1 c1727Qp1;
        EnumC2685Zv enumC2685Zv3;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        to.d0(-806982730);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 |= to.g(interfaceC0216Cb12) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 896) == 0) {
                enumC2685Zv2 = enumC2685Zv;
                i3 |= to.g(enumC2685Zv2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                i5 = i3;
                if ((i5 & 731) == 146 || !to.F()) {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    InterfaceC0216Cb1 interfaceC0216Cb14 = i7 != 0 ? c9113zb1 : interfaceC0216Cb12;
                    EnumC2685Zv enumC2685Zv4 = EnumC2685Zv.N;
                    EnumC2685Zv enumC2685Zv5 = i4 != 0 ? enumC2685Zv4 : enumC2685Zv2;
                    to.b0(-430723303);
                    i6 = JZ2.i();
                    InterfaceC1693Qh interfaceC1693Qh = to.a;
                    if (i6) {
                        float f = 9;
                        InterfaceC0216Cb1 p = a.p(JZ2.g(interfaceC0216Cb14, EnumC6528pG.Q, str.length() <= 48 ? 999 : 22), 12, f, 16, f);
                        C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                        int i8 = to.P;
                        InterfaceC3431ct1 n = to.n();
                        InterfaceC0216Cb1 h = CP0.h(to, p);
                        KO.f.getClass();
                        C0995Jo0 c0995Jo0 = JO.b;
                        if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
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
                        YQ2.c(to, JO.e, n);
                        C6060nO c6060nO = JO.g;
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                            AbstractC4244g8.n(i8, to, i8, c6060nO);
                        }
                        YQ2.c(to, JO.d, h);
                        FG.e(0, to, enumC2685Zv5 == enumC2685Zv4);
                        AbstractC8216w03.a(to, d.p(c9113zb1, f));
                        EnumC2685Zv enumC2685Zv6 = enumC2685Zv5;
                        InterfaceC0216Cb1 interfaceC0216Cb15 = interfaceC0216Cb14;
                        AbstractC2020Tk2.b(str, null, AbstractC2772aG.d(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7562tO2.M(13.0f, C3370ce0.V, 0.0f), to, i5 & 14, 0, 65530);
                        C5276kF1 f2 = AbstractC4244g8.f(to, true, false);
                        if (f2 != null) {
                            f2.d = new HU1(str, interfaceC0216Cb15, enumC2685Zv6, i, i2, 0);
                            return;
                        }
                        return;
                    }
                    EnumC2685Zv enumC2685Zv7 = enumC2685Zv5;
                    InterfaceC0216Cb1 interfaceC0216Cb16 = interfaceC0216Cb14;
                    to.r(false);
                    int ordinal = enumC2685Zv7.ordinal();
                    if (ordinal == 0) {
                        C1589Ph.a.a();
                        c1727Qp1 = new C1727Qp1(new ZK(C1589Ph.c().l), AbstractC7606tZ2.b());
                    } else if (ordinal == 1) {
                        C1589Ph.a.a();
                        c1727Qp1 = new C1727Qp1(new ZK(C1589Ph.c().m), VS2.o());
                    } else {
                        if (ordinal != 2) {
                            throw new RuntimeException();
                        }
                        C1589Ph.a.a();
                        c1727Qp1 = new C1727Qp1(new ZK(C1589Ph.c().o), M03.D());
                    }
                    long j = ((ZK) c1727Qp1.N).a;
                    C1854Rv0 c1854Rv0 = (C1854Rv0) c1727Qp1.O;
                    InterfaceC0216Cb1 d = d.d(interfaceC0216Cb16, 1.0f);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    InterfaceC0216Cb1 b2 = androidx.compose.foundation.a.b(LZ2.f(d, AbstractC6304oM1.b(C1589Ph.b().O * 14)), ZK.b(0.1f, j), PO2.a);
                    float f3 = X51.c;
                    InterfaceC0216Cb1 n2 = a.n(b2, f3, f3);
                    C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to, 48);
                    int i9 = to.P;
                    InterfaceC3431ct1 n3 = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to, n2);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo02);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, JO.f, b3);
                    YQ2.c(to, JO.e, n3);
                    C6060nO c6060nO2 = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                        AbstractC4244g8.n(i9, to, i9, c6060nO2);
                    }
                    YQ2.c(to, JO.d, h2);
                    AbstractC0699Gs0.a(c1854Rv0, null, d.l(c9113zb1, 16), j, to, 432, 0);
                    AbstractC8216w03.a(to, d.p(c9113zb1, X51.b));
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(str, null, ZK.b(0.92f, C1589Ph.c().p), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, i5 & 14, 0, 65530);
                    to.r(true);
                    enumC2685Zv3 = enumC2685Zv7;
                    interfaceC0216Cb13 = interfaceC0216Cb16;
                } else {
                    to.V();
                    interfaceC0216Cb13 = interfaceC0216Cb12;
                    enumC2685Zv3 = enumC2685Zv2;
                }
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new HU1(str, interfaceC0216Cb13, enumC2685Zv3, i, i2, 1);
                    return;
                }
                return;
            }
            enumC2685Zv2 = enumC2685Zv;
            i5 = i3;
            if ((i5 & 731) == 146) {
            }
            C9113zb1 c9113zb12 = C9113zb1.b;
            if (i7 != 0) {
            }
            EnumC2685Zv enumC2685Zv42 = EnumC2685Zv.N;
            if (i4 != 0) {
            }
            to.b0(-430723303);
            i6 = JZ2.i();
            InterfaceC1693Qh interfaceC1693Qh2 = to.a;
            if (i6) {
            }
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        enumC2685Zv2 = enumC2685Zv;
        i5 = i3;
        if ((i5 & 731) == 146) {
        }
        C9113zb1 c9113zb122 = C9113zb1.b;
        if (i7 != 0) {
        }
        EnumC2685Zv enumC2685Zv422 = EnumC2685Zv.N;
        if (i4 != 0) {
        }
        to.b0(-430723303);
        i6 = JZ2.i();
        InterfaceC1693Qh interfaceC1693Qh22 = to.a;
        if (i6) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(String str, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i, int i2) {
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        to.d0(788706342);
        if ((i & 14) == 0) {
            i3 = i | (to.g(str) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 |= to.g(interfaceC0216Cb12) ? 32 : 16;
            if ((i3 & 91) == 18 || !to.F()) {
                InterfaceC0216Cb1 interfaceC0216Cb14 = i4 == 0 ? C9113zb1.b : interfaceC0216Cb12;
                to.b0(-1184601798);
                if (!JZ2.i()) {
                    float f = 6;
                    AbstractC2020Tk2.b(str, a.q(interfaceC0216Cb14, f, 0.0f, f, 8, 2), AbstractC2772aG.e(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7562tO2.M(13.0f, C3370ce0.V, 0.0f), to, i3 & 14, 0, 65528);
                    to.r(false);
                    C5276kF1 v = to.v();
                    if (v != null) {
                        v.d = new C3398cl0(str, interfaceC0216Cb14, i, i2, 1);
                        return;
                    }
                    return;
                }
                to.r(false);
                C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                C1589Ph.a.a();
                AbstractC2020Tk2.b(str, a.q(interfaceC0216Cb14, 0.0f, 0.0f, 0.0f, X51.b, 7), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, i3 & 14, 0, 65528);
                interfaceC0216Cb13 = interfaceC0216Cb14;
            } else {
                to.V();
                interfaceC0216Cb13 = interfaceC0216Cb12;
            }
            C5276kF1 v2 = to.v();
            if (v2 != null) {
                v2.d = new C3398cl0(str, interfaceC0216Cb13, i, i2, 2);
                return;
            }
            return;
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        if ((i3 & 91) == 18) {
        }
        if (i4 == 0) {
        }
        to.b0(-1184601798);
        if (!JZ2.i()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(C1854Rv0 c1854Rv0, long j, float f, TO to, int i, int i2) {
        int i3;
        float f2;
        float f3;
        to.d0(-1255665184);
        if ((i & 14) == 0) {
            i3 = (to.g(c1854Rv0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.f(j) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            f2 = f;
            i3 |= to.d(f2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            if ((i3 & 731) == 146 || !to.F()) {
                float f4 = i4 == 0 ? 38 : f2;
                C9113zb1 c9113zb1 = C9113zb1.b;
                InterfaceC0216Cb1 f5 = LZ2.f(d.l(c9113zb1, f4), AbstractC6304oM1.b(X51.c));
                C1589Ph.a.a();
                InterfaceC0216Cb1 b = androidx.compose.foundation.a.b(f5, C1589Ph.c().i, PO2.a);
                I61 e = AbstractC5426kr.e(C7363sb1.S, false);
                int i5 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, b);
                KO.f.getClass();
                C0995Jo0 c0995Jo0 = JO.b;
                if (to.a instanceof InterfaceC1693Qh) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo0);
                } else {
                    to.o0();
                }
                YQ2.c(to, JO.f, e);
                YQ2.c(to, JO.e, n);
                C6060nO c6060nO = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                    AbstractC4244g8.n(i5, to, i5, c6060nO);
                }
                YQ2.c(to, JO.d, h);
                AbstractC0699Gs0.a(c1854Rv0, null, d.l(c9113zb1, 0.5f * f4), j, to, (i3 & 14) | 48 | ((i3 << 6) & 7168), 0);
                to.r(true);
                f3 = f4;
            } else {
                to.V();
                f3 = f2;
            }
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new JY(c1854Rv0, j, f3, i, i2);
                return;
            }
            return;
        }
        f2 = f;
        if ((i3 & 731) == 146) {
        }
        if (i4 == 0) {
        }
        C9113zb1 c9113zb12 = C9113zb1.b;
        InterfaceC0216Cb1 f52 = LZ2.f(d.l(c9113zb12, f4), AbstractC6304oM1.b(X51.c));
        C1589Ph.a.a();
        InterfaceC0216Cb1 b2 = androidx.compose.foundation.a.b(f52, C1589Ph.c().i, PO2.a);
        I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
        int i52 = to.P;
        InterfaceC3431ct1 n2 = to.n();
        InterfaceC0216Cb1 h2 = CP0.h(to, b2);
        KO.f.getClass();
        C0995Jo0 c0995Jo02 = JO.b;
        if (to.a instanceof InterfaceC1693Qh) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:154:0x033c, code lost:
    
        if (r54.g(r3) == false) goto L224;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x035c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x016b  */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.lang.Object, TE0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(InterfaceC0216Cb1 interfaceC0216Cb1, JF0 jf0, InterfaceC8669xp1 interfaceC8669xp1, boolean z, boolean z2, GV gv, boolean z3, int i, O8 o8, InterfaceC2629Zh interfaceC2629Zh, C2553Yo c2553Yo, InterfaceC2421Xh interfaceC2421Xh, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        InterfaceC2629Zh interfaceC2629Zh2;
        boolean z4;
        Object Q;
        Object obj;
        InterfaceC2629Zh interfaceC2629Zh3;
        boolean z5;
        Object Q2;
        Object Q3;
        int i12;
        InterfaceC2629Zh interfaceC2629Zh4;
        boolean z6;
        boolean g;
        Object Q4;
        InterfaceC2629Zh interfaceC2629Zh5;
        int i13;
        InterfaceC2421Xh interfaceC2421Xh2;
        O8 o82;
        C2553Yo c2553Yo2;
        Object obj2;
        int i14;
        int i15;
        TO to2;
        int i16;
        int i17;
        boolean z7;
        Object Q5;
        int i18;
        InterfaceC2629Zh interfaceC2629Zh6;
        InterfaceC2421Xh interfaceC2421Xh3;
        O8 o83;
        C5276kF1 v;
        to.d0(620764179);
        if ((i2 & 6) == 0) {
            i5 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= to.g(jf0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= to.g(interfaceC8669xp1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= to.h(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= to.h(z2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= to.g(gv) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= to.h(z3) ? 1048576 : 524288;
        }
        int i19 = i5 | 12582912;
        int i20 = i4 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        if (i20 != 0) {
            i19 = i5 | 113246208;
        } else if ((i2 & 100663296) == 0) {
            i19 |= to.g(o8) ? 67108864 : 33554432;
            i6 = i4 & 512;
            if (i6 == 0) {
                i19 |= 805306368;
            } else if ((i2 & 805306368) == 0) {
                i19 |= to.g(interfaceC2629Zh) ? 536870912 : 268435456;
            }
            i7 = i19;
            i8 = i4 & 1024;
            if (i8 == 0) {
                i9 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                i9 = i3 | (to.g(c2553Yo) ? 4 : 2);
            } else {
                i9 = i3;
            }
            i10 = i4 & 2048;
            if (i10 == 0) {
                i9 |= 48;
            } else if ((i3 & 48) == 0) {
                i9 |= to.g(interfaceC2421Xh) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                i9 |= to.i(interfaceC0543Ff0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            i11 = i9;
            if ((i7 & 306783379) != 306783378 && (i11 & 147) == 146 && to.F()) {
                to.V();
                i18 = i;
                o83 = o8;
                interfaceC2629Zh6 = interfaceC2629Zh;
                c2553Yo2 = c2553Yo;
                interfaceC2421Xh3 = interfaceC2421Xh;
            } else {
                O8 o84 = i20 == 0 ? null : o8;
                interfaceC2629Zh2 = i6 == 0 ? null : interfaceC2629Zh;
                C2553Yo c2553Yo3 = i8 == 0 ? null : c2553Yo;
                InterfaceC2421Xh interfaceC2421Xh4 = i10 == 0 ? interfaceC2421Xh : null;
                int i21 = (i7 >> 3) & 14;
                int i22 = i21 | ((i11 >> 3) & 112);
                InterfaceC1367Nd1 m = AbstractC6217o03.m(interfaceC0543Ff0, to);
                boolean z8 = false;
                z4 = (((i22 & 14) ^ 6) <= 4 && to.g(jf0)) || (i22 & 6) == 4;
                Q = to.Q();
                obj = OO.a;
                if (!z4 || Q == obj) {
                    ?? obj3 = new Object();
                    obj3.a = AbstractC5717m03.i(Reader.READ_DONE);
                    obj3.b = AbstractC5717m03.i(Reader.READ_DONE);
                    C8356wZ2 c8356wZ2 = C8356wZ2.a0;
                    interfaceC2629Zh3 = interfaceC2629Zh2;
                    Q = new C8770yE0(0, 1, J92.class, AbstractC6217o03.f(new C4224g3(AbstractC6217o03.f(new C8179vs(m, 4), c8356wZ2), jf0, (Object) obj3, 22), c8356wZ2), "value", "getValue()Ljava/lang/Object;");
                    to.l0(Q);
                } else {
                    interfaceC2629Zh3 = interfaceC2629Zh2;
                }
                VA0 va0 = (VA0) Q;
                int i23 = i21 | ((i7 >> 9) & 112);
                z5 = ((((i23 & 112) ^ 48) <= 32 && to.h(z2)) || (i23 & 48) == 32) | ((((i23 & 14) ^ 6) <= 4 && to.g(jf0)) || (i23 & 6) == 4);
                Q2 = to.Q();
                if (!z5 || Q2 == obj) {
                    Q2 = new C7274sF0(jf0, z2);
                    to.l0(Q2);
                }
                InterfaceC7024rF0 interfaceC7024rF0 = (InterfaceC7024rF0) Q2;
                Q3 = to.Q();
                if (Q3 == obj) {
                    Q3 = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
                }
                InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q3).N;
                InterfaceC1079Kj0 interfaceC1079Kj0 = (InterfaceC1079Kj0) to.l(AbstractC3560dP.e);
                boolean z9 = !((Boolean) to.l(AbstractC3560dP.t)).booleanValue();
                int i24 = i7 & 7168;
                int i25 = i7 >> 6;
                int i26 = i11 << 21;
                i12 = (i7 & 65520) | (i25 & 458752) | (i25 & 3670016) | (i26 & 29360128) | (i26 & 234881024) | (i7 & 1879048192);
                boolean z10 = ((((i12 & 896) ^ 384) <= 256 && to.g(interfaceC8669xp1)) || (i12 & 384) == 256) | ((((i12 & 112) ^ 48) <= 32 && to.g(jf0)) || (i12 & 48) == 32) | ((((i12 & 7168) ^ 3072) <= 2048 && to.h(z)) || (i12 & 3072) == 2048) | ((((57344 & i12) ^ 24576) <= 16384 && to.h(z2)) || (i12 & 24576) == 16384) | ((((i12 & 3670016) ^ 1572864) <= 1048576 && to.g(o84)) || (i12 & 1572864) == 1048576) | ((((i12 & 29360128) ^ 12582912) <= 8388608 && to.g(c2553Yo3)) || (i12 & 12582912) == 8388608) | ((((i12 & 234881024) ^ 100663296) <= 67108864 && to.g(interfaceC2421Xh4)) || (i12 & 100663296) == 67108864);
                if (((i12 & 1879048192) ^ 805306368) <= 536870912) {
                    interfaceC2629Zh4 = interfaceC2629Zh3;
                } else {
                    interfaceC2629Zh4 = interfaceC2629Zh3;
                }
                if ((i12 & 805306368) != 536870912) {
                    z6 = false;
                    g = z10 | z6 | to.g(interfaceC1079Kj0) | to.h(z9);
                    Q4 = to.Q();
                    if (!g || Q4 == obj) {
                        interfaceC2629Zh5 = interfaceC2629Zh4;
                        i13 = i24;
                        interfaceC2421Xh2 = interfaceC2421Xh4;
                        o82 = o84;
                        c2553Yo2 = c2553Yo3;
                        obj2 = obj;
                        i14 = 0;
                        i15 = i7;
                        Object c7520tE0 = new C7520tE0(jf0, z2, interfaceC8669xp1, z, va0, interfaceC2629Zh5, interfaceC2421Xh2, z9, 0, (AS) interfaceC7329sT, interfaceC1079Kj0, o82, c2553Yo2);
                        to2 = to;
                        to2.l0(c7520tE0);
                        Q4 = c7520tE0;
                    } else {
                        interfaceC2629Zh5 = interfaceC2629Zh4;
                        interfaceC2421Xh2 = interfaceC2421Xh4;
                        o82 = o84;
                        c2553Yo2 = c2553Yo3;
                        obj2 = obj;
                        i14 = 0;
                        to2 = to;
                        i15 = i7;
                        i13 = i24;
                    }
                    InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) Q4;
                    EnumC2135Un1 enumC2135Un1 = z2 ? EnumC2135Un1.N : EnumC2135Un1.O;
                    InterfaceC0216Cb1 a = c.a(interfaceC0216Cb1.k(jf0.l).k(jf0.m), va0, interfaceC7024rF0, enumC2135Un1, z3, z);
                    i16 = i21 | ((i15 >> 18) & 112);
                    boolean z11 = (((i16 & 14) ^ 6) <= 4 && to2.g(jf0)) || (i16 & 6) == 4;
                    i17 = i14;
                    if (((i16 & 112) ^ 48) > 32 && to2.e(i17)) {
                        z8 = true;
                    }
                    z7 = z11 | z8;
                    Q5 = to.Q();
                    if (!z7 || Q5 == obj2) {
                        Q5 = new C8524xF0(jf0, i17);
                        to2.l0(Q5);
                    }
                    AbstractC4606hZ2.a(va0, HY2.c(AbstractC3352cZ2.h(a, (C8524xF0) Q5, jf0.o, z, (HD0) to2.l(AbstractC3560dP.l), enumC2135Un1, z3, to, 512 | i13 | (i15 & 3670016)).k(jf0.n.i), jf0, enumC2135Un1, z3, z, gv, jf0.g, to), jf0.p, interfaceC0959Jf0, to, 0);
                    i18 = i17;
                    interfaceC2629Zh6 = interfaceC2629Zh5;
                    interfaceC2421Xh3 = interfaceC2421Xh2;
                    o83 = o82;
                }
                z6 = true;
                g = z10 | z6 | to.g(interfaceC1079Kj0) | to.h(z9);
                Q4 = to.Q();
                if (g) {
                }
                interfaceC2629Zh5 = interfaceC2629Zh4;
                i13 = i24;
                interfaceC2421Xh2 = interfaceC2421Xh4;
                o82 = o84;
                c2553Yo2 = c2553Yo3;
                obj2 = obj;
                i14 = 0;
                i15 = i7;
                Object c7520tE02 = new C7520tE0(jf0, z2, interfaceC8669xp1, z, va0, interfaceC2629Zh5, interfaceC2421Xh2, z9, 0, (AS) interfaceC7329sT, interfaceC1079Kj0, o82, c2553Yo2);
                to2 = to;
                to2.l0(c7520tE02);
                Q4 = c7520tE02;
                InterfaceC0959Jf0 interfaceC0959Jf02 = (InterfaceC0959Jf0) Q4;
                EnumC2135Un1 enumC2135Un12 = z2 ? EnumC2135Un1.N : EnumC2135Un1.O;
                InterfaceC0216Cb1 a2 = c.a(interfaceC0216Cb1.k(jf0.l).k(jf0.m), va0, interfaceC7024rF0, enumC2135Un12, z3, z);
                i16 = i21 | ((i15 >> 18) & 112);
                if (((i16 & 14) ^ 6) <= 4) {
                }
                i17 = i14;
                if (((i16 & 112) ^ 48) > 32) {
                    z8 = true;
                }
                z7 = z11 | z8;
                Q5 = to.Q();
                if (!z7) {
                }
                Q5 = new C8524xF0(jf0, i17);
                to2.l0(Q5);
                AbstractC4606hZ2.a(va0, HY2.c(AbstractC3352cZ2.h(a2, (C8524xF0) Q5, jf0.o, z, (HD0) to2.l(AbstractC3560dP.l), enumC2135Un12, z3, to, 512 | i13 | (i15 & 3670016)).k(jf0.n.i), jf0, enumC2135Un12, z3, z, gv, jf0.g, to), jf0.p, interfaceC0959Jf02, to, 0);
                i18 = i17;
                interfaceC2629Zh6 = interfaceC2629Zh5;
                interfaceC2421Xh3 = interfaceC2421Xh2;
                o83 = o82;
            }
            v = to.v();
            if (v == null) {
                v.d = new BF0(interfaceC0216Cb1, jf0, interfaceC8669xp1, z, z2, gv, z3, i18, o83, interfaceC2629Zh6, c2553Yo2, interfaceC2421Xh3, interfaceC0543Ff0, i2, i3, i4);
                return;
            }
            return;
        }
        i6 = i4 & 512;
        if (i6 == 0) {
        }
        i7 = i19;
        i8 = i4 & 1024;
        if (i8 == 0) {
        }
        i10 = i4 & 2048;
        if (i10 == 0) {
        }
        if ((i3 & 384) == 0) {
        }
        i11 = i9;
        if ((i7 & 306783379) != 306783378) {
        }
        if (i20 == 0) {
        }
        if (i6 == 0) {
        }
        if (i8 == 0) {
        }
        if (i10 == 0) {
        }
        int i212 = (i7 >> 3) & 14;
        int i222 = i212 | ((i11 >> 3) & 112);
        InterfaceC1367Nd1 m2 = AbstractC6217o03.m(interfaceC0543Ff0, to);
        boolean z82 = false;
        if (((i222 & 14) ^ 6) <= 4) {
        }
        Q = to.Q();
        obj = OO.a;
        if (z4) {
        }
        ?? obj32 = new Object();
        obj32.a = AbstractC5717m03.i(Reader.READ_DONE);
        obj32.b = AbstractC5717m03.i(Reader.READ_DONE);
        C8356wZ2 c8356wZ22 = C8356wZ2.a0;
        interfaceC2629Zh3 = interfaceC2629Zh2;
        Q = new C8770yE0(0, 1, J92.class, AbstractC6217o03.f(new C4224g3(AbstractC6217o03.f(new C8179vs(m2, 4), c8356wZ22), jf0, (Object) obj32, 22), c8356wZ22), "value", "getValue()Ljava/lang/Object;");
        to.l0(Q);
        VA0 va02 = (VA0) Q;
        int i232 = i212 | ((i7 >> 9) & 112);
        if (((i232 & 14) ^ 6) <= 4) {
        }
        z5 = ((((i232 & 112) ^ 48) <= 32 && to.h(z2)) || (i232 & 48) == 32) | ((((i232 & 14) ^ 6) <= 4 && to.g(jf0)) || (i232 & 6) == 4);
        Q2 = to.Q();
        if (!z5) {
        }
        Q2 = new C7274sF0(jf0, z2);
        to.l0(Q2);
        InterfaceC7024rF0 interfaceC7024rF02 = (InterfaceC7024rF0) Q2;
        Q3 = to.Q();
        if (Q3 == obj) {
        }
        InterfaceC7329sT interfaceC7329sT2 = ((C3810eP) Q3).N;
        InterfaceC1079Kj0 interfaceC1079Kj02 = (InterfaceC1079Kj0) to.l(AbstractC3560dP.e);
        boolean z92 = !((Boolean) to.l(AbstractC3560dP.t)).booleanValue();
        int i242 = i7 & 7168;
        int i252 = i7 >> 6;
        int i262 = i11 << 21;
        i12 = (i7 & 65520) | (i252 & 458752) | (i252 & 3670016) | (i262 & 29360128) | (i262 & 234881024) | (i7 & 1879048192);
        if (((i12 & 112) ^ 48) <= 32) {
        }
        boolean z102 = ((((i12 & 896) ^ 384) <= 256 && to.g(interfaceC8669xp1)) || (i12 & 384) == 256) | ((((i12 & 112) ^ 48) <= 32 && to.g(jf0)) || (i12 & 48) == 32) | ((((i12 & 7168) ^ 3072) <= 2048 && to.h(z)) || (i12 & 3072) == 2048) | ((((57344 & i12) ^ 24576) <= 16384 && to.h(z2)) || (i12 & 24576) == 16384) | ((((i12 & 3670016) ^ 1572864) <= 1048576 && to.g(o84)) || (i12 & 1572864) == 1048576) | ((((i12 & 29360128) ^ 12582912) <= 8388608 && to.g(c2553Yo3)) || (i12 & 12582912) == 8388608) | ((((i12 & 234881024) ^ 100663296) <= 67108864 && to.g(interfaceC2421Xh4)) || (i12 & 100663296) == 67108864);
        if (((i12 & 1879048192) ^ 805306368) <= 536870912) {
        }
        if ((i12 & 805306368) != 536870912) {
        }
        z6 = true;
        g = z102 | z6 | to.g(interfaceC1079Kj02) | to.h(z92);
        Q4 = to.Q();
        if (g) {
        }
        interfaceC2629Zh5 = interfaceC2629Zh4;
        i13 = i242;
        interfaceC2421Xh2 = interfaceC2421Xh4;
        o82 = o84;
        c2553Yo2 = c2553Yo3;
        obj2 = obj;
        i14 = 0;
        i15 = i7;
        Object c7520tE022 = new C7520tE0(jf0, z2, interfaceC8669xp1, z, va02, interfaceC2629Zh5, interfaceC2421Xh2, z92, 0, (AS) interfaceC7329sT2, interfaceC1079Kj02, o82, c2553Yo2);
        to2 = to;
        to2.l0(c7520tE022);
        Q4 = c7520tE022;
        InterfaceC0959Jf0 interfaceC0959Jf022 = (InterfaceC0959Jf0) Q4;
        EnumC2135Un1 enumC2135Un122 = z2 ? EnumC2135Un1.N : EnumC2135Un1.O;
        InterfaceC0216Cb1 a22 = c.a(interfaceC0216Cb1.k(jf0.l).k(jf0.m), va02, interfaceC7024rF02, enumC2135Un122, z3, z);
        i16 = i212 | ((i15 >> 18) & 112);
        if (((i16 & 14) ^ 6) <= 4) {
        }
        i17 = i14;
        if (((i16 & 112) ^ 48) > 32) {
        }
        z7 = z11 | z82;
        Q5 = to.Q();
        if (!z7) {
        }
        Q5 = new C8524xF0(jf0, i17);
        to2.l0(Q5);
        AbstractC4606hZ2.a(va02, HY2.c(AbstractC3352cZ2.h(a22, (C8524xF0) Q5, jf0.o, z, (HD0) to2.l(AbstractC3560dP.l), enumC2135Un122, z3, to, 512 | i13 | (i15 & 3670016)).k(jf0.n.i), jf0, enumC2135Un122, z3, z, gv, jf0.g, to), jf0.p, interfaceC0959Jf022, to, 0);
        i18 = i17;
        interfaceC2629Zh6 = interfaceC2629Zh5;
        interfaceC2421Xh3 = interfaceC2421Xh2;
        o83 = o82;
        v = to.v();
        if (v == null) {
        }
    }

    public static final void e(String str, String str2, C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(644217287);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(c5802mM) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 c = AbstractC4606hZ2.c(d.d(C9113zb1.b, 1.0f), str2, to);
            float f = X51.d;
            HR2.b(c, null, null, 0L, null, 0.0f, new C9169zp1(f, f, f, f), AbstractC1416Np2.o(1548010871, to, new C3726e4(20, str, c5802mM)), to, 14155776, 62);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0(str, str2, c5802mM, i, 13);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x023f, code lost:
    
        if (defpackage.TX2.b(r71.Q(), java.lang.Integer.valueOf(r5)) == false) goto L162;
     */
    /* JADX WARN: Removed duplicated region for block: B:192:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0193  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(String str, String str2, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z2, C1854Rv0 c1854Rv0, String str3, boolean z3, String str4, String str5, TO to, int i, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        String str6;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean i12;
        String str7;
        long j;
        long j2;
        long j3;
        C9113zb1 c9113zb1;
        String str8;
        C9113zb1 c9113zb12;
        C9113zb1 c9113zb13;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        boolean z4;
        boolean z5;
        String str9;
        C1854Rv0 c1854Rv02;
        float f;
        boolean z6;
        String str10;
        C2553Yo c2553Yo;
        C6060nO c6060nO;
        String str11;
        C6060nO c6060nO2;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        C7562tO2 c7562tO2;
        C6060nO c6060nO3;
        C0995Jo0 c0995Jo0;
        C9113zb1 c9113zb14;
        String str12;
        boolean z7;
        String str13;
        boolean z8;
        TO to2;
        C9113zb1 c9113zb15;
        to.d0(45979612);
        if ((i & 14) == 0) {
            i4 = (to.g(str) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 112) == 0) {
            i4 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i4 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i4 |= to.i(interfaceC0439Ef0) ? 2048 : 1024;
        }
        int i13 = i3 & 16;
        if (i13 != 0) {
            i4 |= 24576;
        } else if ((57344 & i) == 0) {
            i4 |= to.g(interfaceC0216Cb1) ? 16384 : 8192;
            i5 = i3 & 32;
            if (i5 == 0) {
                i4 |= 196608;
            } else if ((458752 & i) == 0) {
                i4 |= to.h(z2) ? 131072 : 65536;
                i6 = i3 & 64;
                if (i6 != 0) {
                    i4 |= 1572864;
                } else if ((i & 3670016) == 0) {
                    i4 |= to.g(c1854Rv0) ? 1048576 : 524288;
                }
                i7 = i3 & 128;
                if (i7 != 0) {
                    i4 |= 12582912;
                    str6 = str3;
                } else {
                    str6 = str3;
                    if ((i & 29360128) == 0) {
                        i4 |= to.g(str6) ? 8388608 : 4194304;
                    }
                }
                i8 = i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                if (i8 != 0) {
                    i4 |= 100663296;
                } else if ((i & 234881024) == 0) {
                    i4 |= to.h(z3) ? 67108864 : 33554432;
                }
                i9 = i3 & 512;
                if (i9 != 0) {
                    i4 |= 805306368;
                } else if ((i & 1879048192) == 0) {
                    i4 |= to.g(str4) ? 536870912 : 268435456;
                }
                i10 = i4;
                if ((i2 & 14) == 0) {
                    i11 = i2 | (to.g(str5) ? 4 : 2);
                } else {
                    i11 = i2;
                }
                if ((i10 & 1533916891) != 306783378 && (i11 & 11) == 2 && to.F()) {
                    to.V();
                    interfaceC0216Cb12 = interfaceC0216Cb1;
                    z5 = z2;
                    c1854Rv02 = c1854Rv0;
                    z4 = z3;
                    str9 = str4;
                    str7 = str6;
                } else {
                    C9113zb1 c9113zb16 = C9113zb1.b;
                    InterfaceC0216Cb1 interfaceC0216Cb14 = i13 != 0 ? c9113zb16 : interfaceC0216Cb1;
                    boolean z9 = i5 != 0 ? true : z2;
                    C1854Rv0 c1854Rv03 = i6 != 0 ? null : c1854Rv0;
                    if (i7 != 0) {
                        str6 = null;
                    }
                    boolean z10 = i8 != 0 ? false : z3;
                    String str14 = i9 != 0 ? null : str4;
                    to.b0(-1656146193);
                    i12 = JZ2.i();
                    C2553Yo c2553Yo2 = C7363sb1.Y;
                    C2449Xo c2449Xo = C7363sb1.a0;
                    InterfaceC1693Qh interfaceC1693Qh = to.a;
                    boolean z11 = z10;
                    if (i12) {
                        if ((str2 == null || AbstractC2396Xa2.p(str2)) && str6 == null) {
                            f = 1.0f;
                            z6 = true;
                        } else {
                            f = 1.0f;
                            z6 = false;
                        }
                        InterfaceC0216Cb1 n = a.n(androidx.compose.foundation.a.e(JZ2.g(d.h(AbstractC4606hZ2.c(d.d(interfaceC0216Cb14, f), str5, to), z6 ? 64 : 72, 0.0f, 2), z ? EnumC6528pG.R : EnumC6528pG.Q, 24), z9, null, null, interfaceC0439Ef0, 6), 14, z6 ? 10 : 12);
                        C7562tO2 c7562tO22 = AbstractC3385ci.a;
                        C8803yM1 b = AbstractC8553xM1.b(c7562tO22, c2553Yo2, to, 48);
                        int i14 = to.P;
                        InterfaceC3431ct1 n2 = to.n();
                        InterfaceC0216Cb1 h = CP0.h(to, n);
                        KO.f.getClass();
                        String str15 = str6;
                        C0995Jo0 c0995Jo02 = JO.b;
                        if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                            AbstractC7216s03.c();
                            throw null;
                        }
                        to.f0();
                        if (to.O) {
                            to.m(c0995Jo02);
                        } else {
                            to.o0();
                        }
                        C6060nO c6060nO4 = JO.f;
                        YQ2.c(to, c6060nO4, b);
                        C6060nO c6060nO5 = JO.e;
                        YQ2.c(to, c6060nO5, n2);
                        C6060nO c6060nO6 = JO.g;
                        if (to.O) {
                            str10 = str14;
                        } else {
                            str10 = str14;
                        }
                        AbstractC4244g8.n(i14, to, i14, c6060nO6);
                        C6060nO c6060nO7 = JO.d;
                        YQ2.c(to, c6060nO7, h);
                        to.b0(-92706198);
                        if (c1854Rv03 != null) {
                            c2553Yo = c2553Yo2;
                            c6060nO = c6060nO4;
                            str11 = str10;
                            c6060nO2 = c6060nO7;
                            interfaceC0216Cb13 = interfaceC0216Cb14;
                            c7562tO2 = c7562tO22;
                            c6060nO3 = c6060nO5;
                            c9113zb14 = c9113zb16;
                            c0995Jo0 = c0995Jo02;
                            FG.c(c1854Rv03, 44, 16, z, !z9, 22, to, ((i10 >> 18) & 14) | 197040 | ((i10 << 3) & 7168), 0);
                            AbstractC8216w03.a(to, d.p(c9113zb14, 12));
                        } else {
                            c2553Yo = c2553Yo2;
                            c6060nO = c6060nO4;
                            str11 = str10;
                            c6060nO2 = c6060nO7;
                            interfaceC0216Cb13 = interfaceC0216Cb14;
                            c7562tO2 = c7562tO22;
                            c6060nO3 = c6060nO5;
                            c0995Jo0 = c0995Jo02;
                            c9113zb14 = c9113zb16;
                        }
                        to.r(false);
                        long d = z ? EnumC6528pG.R.a().d : AbstractC2772aG.d();
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                        C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo, to, 0);
                        int i15 = to.P;
                        InterfaceC3431ct1 n3 = to.n();
                        InterfaceC0216Cb1 h2 = CP0.h(to, layoutWeightElement);
                        if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                            AbstractC7216s03.c();
                            throw null;
                        }
                        to.f0();
                        if (to.O) {
                            to.m(c0995Jo0);
                        } else {
                            to.o0();
                        }
                        C6060nO c6060nO8 = c6060nO;
                        YQ2.c(to, c6060nO8, a);
                        C6060nO c6060nO9 = c6060nO3;
                        YQ2.c(to, c6060nO9, n3);
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i15))) {
                            AbstractC4244g8.n(i15, to, i15, c6060nO6);
                        }
                        C6060nO c6060nO10 = c6060nO2;
                        YQ2.c(to, c6060nO10, h2);
                        C8803yM1 b2 = AbstractC8553xM1.b(c7562tO2, c2553Yo, to, 48);
                        int i16 = to.P;
                        InterfaceC3431ct1 n4 = to.n();
                        InterfaceC0216Cb1 h3 = CP0.h(to, c9113zb14);
                        if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                            AbstractC7216s03.c();
                            throw null;
                        }
                        to.f0();
                        if (to.O) {
                            to.m(c0995Jo0);
                        } else {
                            to.o0();
                        }
                        YQ2.c(to, c6060nO8, b2);
                        YQ2.c(to, c6060nO9, n4);
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i16))) {
                            AbstractC4244g8.n(i16, to, i16, c6060nO6);
                        }
                        YQ2.c(to, c6060nO10, h3);
                        AbstractC2020Tk2.b(str, AbstractC6829qS2.a(c9113zb14, z9 ? 1.0f : 0.5f), d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7562tO2.M(16.0f, C3370ce0.W, 0.0f), to, i10 & 14, 0, 65528);
                        to.b0(-222768551);
                        String str16 = str11;
                        if (str16 != null) {
                            AbstractC8216w03.a(to, d.p(c9113zb14, 6));
                            FG.k((i10 >> 27) & 14, to, str16);
                        }
                        to.r(false);
                        to.r(true);
                        if (str15 != null) {
                            to.b0(2110689163);
                            AbstractC8216w03.a(to, d.f(c9113zb14, 5));
                            FG.a((i10 >> 21) & 126, to, str15, z11);
                            z7 = false;
                            to.r(false);
                            str13 = str16;
                            z8 = z11;
                            str12 = str15;
                            to2 = to;
                            c9113zb15 = c9113zb14;
                        } else {
                            str12 = str15;
                            z7 = false;
                            if (str2 == null || AbstractC2396Xa2.p(str2)) {
                                str13 = str16;
                                z8 = z11;
                                to2 = to;
                                c9113zb15 = c9113zb14;
                                to2.b0(2111130727);
                                to2.r(false);
                            } else {
                                to.b0(2110850115);
                                z8 = z11;
                                c9113zb15 = c9113zb14;
                                str13 = str16;
                                AbstractC2020Tk2.b(str2, a.q(c9113zb14, 0.0f, 1, 0.0f, 0.0f, 13), z ? EnumC6528pG.R.a().d : AbstractC2772aG.e(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7562tO2.M(13.0f, C3370ce0.U, 0.0f), to, ((i10 >> 3) & 14) | 48, 0, 65528);
                                to2 = to;
                                z7 = false;
                                to2.r(false);
                            }
                        }
                        to2.r(true);
                        AbstractC8216w03.a(to2, d.p(c9113zb15, 12));
                        FG.h(z, 0.0f, !z9 ? new ZK(AbstractC2772aG.b()) : null, to, (i10 >> 6) & 14, 2);
                        C5276kF1 f2 = AbstractC4244g8.f(to2, true, z7);
                        if (f2 != null) {
                            f2.d = new IU1(str, str2, z, interfaceC0439Ef0, interfaceC0216Cb13, z9, c1854Rv03, str12, z8, str13, str5, i, i2, i3, 0);
                            return;
                        }
                        return;
                    }
                    String str17 = str14;
                    InterfaceC0216Cb1 interfaceC0216Cb15 = interfaceC0216Cb14;
                    str7 = str6;
                    to.r(false);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    C6054nM1 b3 = AbstractC6304oM1.b(C1589Ph.b().O * 14);
                    InterfaceC0216Cb1 f3 = LZ2.f(AbstractC4606hZ2.c(d.d(interfaceC0216Cb15, 1.0f), str5, to), b3);
                    if (z) {
                        c1589Ph.a();
                        j = ZK.b(0.1f, C1589Ph.c().k);
                    } else {
                        j = ZK.g;
                    }
                    InterfaceC0216Cb1 b4 = androidx.compose.foundation.a.b(f3, j, PO2.a);
                    float f4 = 1;
                    if (z) {
                        c1589Ph.a();
                        j2 = C1589Ph.c().k;
                    } else {
                        c1589Ph.a();
                        j2 = C1589Ph.c().j;
                    }
                    InterfaceC0216Cb1 m = a.m(androidx.compose.foundation.a.e(BX2.c(f4, j2, b4, b3), z9, null, null, interfaceC0439Ef0, 6), X51.c);
                    C7562tO2 c7562tO23 = AbstractC3385ci.a;
                    C8803yM1 b5 = AbstractC8553xM1.b(c7562tO23, c2553Yo2, to, 48);
                    int i17 = to.P;
                    InterfaceC3431ct1 n5 = to.n();
                    InterfaceC0216Cb1 h4 = CP0.h(to, m);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo03 = JO.b;
                    if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo03);
                    } else {
                        to.o0();
                    }
                    C6060nO c6060nO11 = JO.f;
                    YQ2.c(to, c6060nO11, b5);
                    C6060nO c6060nO12 = JO.e;
                    YQ2.c(to, c6060nO12, n5);
                    C6060nO c6060nO13 = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i17))) {
                        AbstractC4244g8.n(i17, to, i17, c6060nO13);
                    }
                    C6060nO c6060nO14 = JO.d;
                    YQ2.c(to, c6060nO14, h4);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo, to, 0);
                    int i18 = to.P;
                    InterfaceC3431ct1 n6 = to.n();
                    InterfaceC0216Cb1 h5 = CP0.h(to, layoutWeightElement2);
                    if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo03);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, c6060nO11, a2);
                    YQ2.c(to, c6060nO12, n6);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i18))) {
                        AbstractC4244g8.n(i18, to, i18, c6060nO13);
                    }
                    YQ2.c(to, c6060nO14, h5);
                    C8803yM1 b6 = AbstractC8553xM1.b(c7562tO23, c2553Yo2, to, 48);
                    int i19 = to.P;
                    InterfaceC3431ct1 n7 = to.n();
                    InterfaceC0216Cb1 h6 = CP0.h(to, c9113zb16);
                    if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo03);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, c6060nO11, b6);
                    YQ2.c(to, c6060nO12, n7);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i19))) {
                        AbstractC4244g8.n(i19, to, i19, c6060nO13);
                    }
                    YQ2.c(to, c6060nO14, h6);
                    C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                    if (z9) {
                        c1589Ph.a();
                        j3 = C1589Ph.c().p;
                    } else {
                        c1589Ph.a();
                        j3 = C1589Ph.c().q;
                    }
                    AbstractC2020Tk2.b(str, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, i10 & 14, 0, 65530);
                    to.b0(-222713779);
                    if (str17 != null) {
                        c9113zb1 = c9113zb16;
                        AbstractC8216w03.a(to, d.p(c9113zb1, 6));
                        FG.k((i10 >> 27) & 14, to, str17);
                    } else {
                        c9113zb1 = c9113zb16;
                    }
                    to.r(false);
                    to.r(true);
                    to.b0(-70406905);
                    if (str2 == null || AbstractC2396Xa2.p(str2)) {
                        str8 = str17;
                        c9113zb12 = c9113zb1;
                    } else {
                        C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        c1589Ph.a();
                        c9113zb12 = c9113zb1;
                        str8 = str17;
                        AbstractC2020Tk2.b(str2, a.q(c9113zb1, 0.0f, 2, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, ((i10 >> 3) & 14) | 48, 0, 65528);
                    }
                    to.r(false);
                    to.r(true);
                    to.b0(-92620556);
                    if (z9) {
                        c9113zb13 = c9113zb12;
                    } else {
                        c9113zb13 = c9113zb12;
                        AbstractC8216w03.a(to, d.p(c9113zb13, X51.b));
                        C1854Rv0 b7 = TZ2.b();
                        c1589Ph.a();
                        AbstractC0699Gs0.a(b7, null, d.l(c9113zb13, 18), C1589Ph.c().q, to, 432, 0);
                    }
                    to.r(false);
                    to.b0(-92611272);
                    if (z) {
                        AbstractC8216w03.a(to, d.p(c9113zb13, X51.b));
                        C1854Rv0 q = M03.q();
                        String g = p13.g(R.string.settings_core_selected, to);
                        c1589Ph.a();
                        AbstractC0699Gs0.a(q, g, d.l(c9113zb13, 20), C1589Ph.c().k, to, 384, 0);
                    }
                    to.r(false);
                    to.r(true);
                    interfaceC0216Cb12 = interfaceC0216Cb15;
                    z4 = z11;
                    z5 = z9;
                    str9 = str8;
                    c1854Rv02 = c1854Rv03;
                }
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new IU1(str, str2, z, interfaceC0439Ef0, interfaceC0216Cb12, z5, c1854Rv02, str7, z4, str9, str5, i, i2, i3, 1);
                    return;
                }
                return;
            }
            i6 = i3 & 64;
            if (i6 != 0) {
            }
            i7 = i3 & 128;
            if (i7 != 0) {
            }
            i8 = i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
            if (i8 != 0) {
            }
            i9 = i3 & 512;
            if (i9 != 0) {
            }
            i10 = i4;
            if ((i2 & 14) == 0) {
            }
            if ((i10 & 1533916891) != 306783378) {
            }
            C9113zb1 c9113zb162 = C9113zb1.b;
            if (i13 != 0) {
            }
            if (i5 != 0) {
            }
            if (i6 != 0) {
            }
            if (i7 != 0) {
            }
            if (i8 != 0) {
            }
            if (i9 != 0) {
            }
            to.b0(-1656146193);
            i12 = JZ2.i();
            C2553Yo c2553Yo22 = C7363sb1.Y;
            C2449Xo c2449Xo2 = C7363sb1.a0;
            InterfaceC1693Qh interfaceC1693Qh2 = to.a;
            boolean z112 = z10;
            if (i12) {
            }
        }
        i5 = i3 & 32;
        if (i5 == 0) {
        }
        i6 = i3 & 64;
        if (i6 != 0) {
        }
        i7 = i3 & 128;
        if (i7 != 0) {
        }
        i8 = i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        if (i8 != 0) {
        }
        i9 = i3 & 512;
        if (i9 != 0) {
        }
        i10 = i4;
        if ((i2 & 14) == 0) {
        }
        if ((i10 & 1533916891) != 306783378) {
        }
        C9113zb1 c9113zb1622 = C9113zb1.b;
        if (i13 != 0) {
        }
        if (i5 != 0) {
        }
        if (i6 != 0) {
        }
        if (i7 != 0) {
        }
        if (i8 != 0) {
        }
        if (i9 != 0) {
        }
        to.b0(-1656146193);
        i12 = JZ2.i();
        C2553Yo c2553Yo222 = C7363sb1.Y;
        C2449Xo c2449Xo22 = C7363sb1.a0;
        InterfaceC1693Qh interfaceC1693Qh22 = to.a;
        boolean z1122 = z10;
        if (i12) {
        }
    }

    public static final void g(InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        to.d0(-1466994847);
        if (((i | 6) & 11) == 2 && to.F()) {
            to.V();
        } else {
            interfaceC0216Cb1 = C9113zb1.b;
            to.b0(1316199718);
            if (JZ2.i()) {
                AbstractC8216w03.a(to, d.f(interfaceC0216Cb1, 14));
                to.r(false);
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C5175jr(interfaceC0216Cb1, i, 8);
                    return;
                }
                return;
            }
            to.r(false);
            C1589Ph.a.a();
            MJ2.a(1, 48, 0, C1589Ph.c().j, to, a.o(interfaceC0216Cb1, 0.0f, X51.c, 1));
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C5175jr(interfaceC0216Cb1, i, 9);
        }
    }

    public static final void h(String str, InterfaceC0216Cb1 interfaceC0216Cb1, C5802mM c5802mM, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(815054227);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 896) == 0) {
            i3 |= to.i(c5802mM) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, d);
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
            YQ2.c(to, JO.f, a);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            String upperCase = str.toUpperCase(Locale.ROOT);
            C6655pl2 B = C1779Rc1.B();
            C1589Ph.a.a();
            int i5 = i3;
            AbstractC2020Tk2.b(upperCase, a.q(c9113zb1, X51.a, 0.0f, 0.0f, X51.c, 6), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to, 48, 0, 65528);
            float f = 0;
            HR2.b(null, null, null, 0L, null, 0.0f, new C9169zp1(f, f, f, f), c5802mM, to, ((i5 << 15) & 29360128) | 1572864, 63);
            to.r(true);
            interfaceC0216Cb12 = c9113zb1;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0(str, interfaceC0216Cb12, c5802mM, i, 14);
        }
    }

    public static final void i(C1854Rv0 c1854Rv0, String str, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, long j, String str3, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i3;
        long j2;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        to.d0(-429495285);
        if ((i & 14) == 0) {
            i2 = (to.g(c1854Rv0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 2048 : 1024;
        }
        int i4 = i2 | 24576;
        if ((458752 & i) == 0) {
            i4 = 90112 | i2;
        }
        if ((3670016 & i) == 0) {
            i4 |= to.g(str3) ? 1048576 : 524288;
        }
        if ((2995931 & i4) == 599186 && to.F()) {
            to.V();
            interfaceC0216Cb13 = interfaceC0216Cb1;
            j2 = j;
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                interfaceC0216Cb12 = C9113zb1.b;
                C1589Ph.a.a();
                i3 = i4 & (-458753);
                j2 = C1589Ph.c().k;
            } else {
                to.V();
                j2 = j;
                i3 = i4 & (-458753);
                interfaceC0216Cb12 = interfaceC0216Cb1;
            }
            to.s();
            InterfaceC0216Cb1 c = AbstractC4606hZ2.c(d.d(interfaceC0216Cb12, 1.0f), str3, to);
            float f = X51.d;
            HR2.b(c, interfaceC0439Ef0, null, 0L, null, 0.0f, new C9169zp1(f, f, f, f), AbstractC1416Np2.o(-1654841413, to, new C5653ll0(c1854Rv0, j2, str, str2)), to, ((i3 >> 6) & 112) | 14155776, 60);
            interfaceC0216Cb13 = interfaceC0216Cb12;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new JU1(c1854Rv0, str, str2, interfaceC0439Ef0, interfaceC0216Cb13, j2, str3, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(C1854Rv0 c1854Rv0, String str, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, String str2, String str3, long j, boolean z, String str4, TO to, int i, int i2) {
        int i3;
        String str5;
        int i4;
        boolean z2;
        int i5;
        C9113zb1 c9113zb1;
        int i6;
        String str6;
        boolean z3;
        long j2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        boolean z4;
        C6060nO c6060nO;
        C9113zb1 c9113zb12;
        TO to2;
        boolean z5;
        String str7;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        to.d0(445921927);
        if ((i & 14) == 0) {
            i3 = (to.g(c1854Rv0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i7 = i3 | 3072;
        if ((57344 & i) == 0) {
            i7 |= to.g(str2) ? 16384 : 8192;
        }
        int i8 = i2 & 32;
        if (i8 != 0) {
            i7 |= 196608;
        } else if ((458752 & i) == 0) {
            str5 = str3;
            i7 |= to.g(str5) ? 131072 : 65536;
            if ((3670016 & i) == 0) {
                i7 |= 524288;
            }
            i4 = i2 & 128;
            if (i4 == 0) {
                i7 |= 12582912;
            } else if ((29360128 & i) == 0) {
                z2 = z;
                i7 |= to.h(z2) ? 8388608 : 4194304;
                if ((234881024 & i) == 0) {
                    i7 |= to.g(str4) ? 67108864 : 33554432;
                }
                if ((191739611 & i7) == 38347922 || !to.F()) {
                    to.X();
                    i5 = i & 1;
                    c9113zb1 = C9113zb1.b;
                    if (i5 != 0 || to.D()) {
                        if (i8 != 0) {
                            str5 = null;
                        }
                        C1589Ph.a.a();
                        long j3 = C1589Ph.c().k;
                        i6 = i7 & (-3670017);
                        str6 = str5;
                        if (i4 != 0) {
                            j2 = j3;
                            z3 = true;
                        } else {
                            z3 = z2;
                            j2 = j3;
                        }
                        interfaceC0216Cb12 = c9113zb1;
                    } else {
                        to.V();
                        interfaceC0216Cb12 = interfaceC0216Cb1;
                        j2 = j;
                        i6 = i7 & (-3670017);
                        str6 = str5;
                        z3 = z2;
                    }
                    to.s();
                    InterfaceC0216Cb1 c = AbstractC4606hZ2.c(d.d(interfaceC0216Cb12, 1.0f), str4, to);
                    C3841eW2 c3841eW2 = AbstractC3385ci.c;
                    C2449Xo c2449Xo = C7363sb1.a0;
                    C7547tL a = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
                    int i9 = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, c);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    z4 = to.a instanceof InterfaceC1693Qh;
                    if (!z4) {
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
                    YQ2.c(to, c6060nO2, a);
                    C6060nO c6060nO3 = JO.e;
                    YQ2.c(to, c6060nO3, n);
                    C6060nO c6060nO4 = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                        AbstractC4244g8.n(i9, to, i9, c6060nO4);
                    }
                    C6060nO c6060nO5 = JO.d;
                    YQ2.c(to, c6060nO5, h);
                    InterfaceC0216Cb1 interfaceC0216Cb14 = interfaceC0216Cb12;
                    InterfaceC0216Cb1 e = androidx.compose.foundation.a.e(d.d(c9113zb1, 1.0f), false, null, null, interfaceC0439Ef0, 7);
                    float f = X51.d;
                    float f2 = X51.c;
                    InterfaceC0216Cb1 n2 = a.n(e, f, f2);
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                    int i10 = to.P;
                    InterfaceC3431ct1 n3 = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to, n2);
                    if (!z4) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, c6060nO2, b);
                    YQ2.c(to, c6060nO3, n3);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i10))) {
                        c6060nO = c6060nO4;
                        AbstractC4244g8.n(i10, to, i10, c6060nO);
                    } else {
                        c6060nO = c6060nO4;
                    }
                    YQ2.c(to, c6060nO5, h2);
                    int i11 = i6 >> 15;
                    C6060nO c6060nO6 = c6060nO;
                    c(c1854Rv0, j2, 0.0f, to, i6 & 14, 4);
                    AbstractC8216w03.a(to, d.p(c9113zb1, f2));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    C7547tL a2 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
                    int i12 = to.P;
                    InterfaceC3431ct1 n4 = to.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to, layoutWeightElement);
                    if (!z4) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, c6060nO2, a2);
                    YQ2.c(to, c6060nO3, n4);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i12))) {
                        AbstractC4244g8.n(i12, to, i12, c6060nO6);
                    }
                    YQ2.c(to, c6060nO5, h3);
                    C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, (i6 >> 3) & 14, 0, 65530);
                    to.b0(680940994);
                    if (str2 != null) {
                        C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        c1589Ph.a();
                        AbstractC2020Tk2.b(str2, a.q(c9113zb1, 0.0f, 2, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, ((i6 >> 12) & 14) | 48, 0, 65528);
                    }
                    to.r(false);
                    to.r(true);
                    to.b0(452728217);
                    if (str6 != null) {
                        AbstractC8216w03.a(to, d.p(c9113zb1, X51.b));
                        C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        c1589Ph.a();
                        c9113zb12 = c9113zb1;
                        AbstractC2020Tk2.b(str6, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, I3, to, i11 & 14, 3072, 57338);
                        to2 = to;
                        z5 = false;
                    } else {
                        c9113zb12 = c9113zb1;
                        to2 = to;
                        z5 = false;
                    }
                    to2.r(z5);
                    C9113zb1 c9113zb13 = c9113zb12;
                    AbstractC8216w03.a(to2, d.p(c9113zb13, X51.b));
                    C1854Rv0 w = M03.w();
                    c1589Ph.a();
                    AbstractC0699Gs0.a(w, null, d.l(c9113zb13, 20), C1589Ph.c().r, to, 432, 0);
                    to2.r(true);
                    to2.b0(2098012302);
                    if (z3) {
                        c1589Ph.a();
                        MJ2.a(1, 54, 0, C1589Ph.c().j, to, a.q(c9113zb13, 66, 0.0f, 0.0f, 0.0f, 14));
                    }
                    to2.r(z5);
                    to2.r(true);
                    str7 = str6;
                    z2 = z3;
                    interfaceC0216Cb13 = interfaceC0216Cb14;
                } else {
                    to.V();
                    interfaceC0216Cb13 = interfaceC0216Cb1;
                    j2 = j;
                    str7 = str5;
                }
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new KU1(c1854Rv0, str, interfaceC0439Ef0, interfaceC0216Cb13, str2, str7, j2, z2, str4, i, i2);
                    return;
                }
                return;
            }
            z2 = z;
            if ((234881024 & i) == 0) {
            }
            if ((191739611 & i7) == 38347922) {
            }
            to.X();
            i5 = i & 1;
            c9113zb1 = C9113zb1.b;
            if (i5 != 0) {
            }
            if (i8 != 0) {
            }
            C1589Ph.a.a();
            long j32 = C1589Ph.c().k;
            i6 = i7 & (-3670017);
            str6 = str5;
            if (i4 != 0) {
            }
            interfaceC0216Cb12 = c9113zb1;
            to.s();
            InterfaceC0216Cb1 c2 = AbstractC4606hZ2.c(d.d(interfaceC0216Cb12, 1.0f), str4, to);
            C3841eW2 c3841eW22 = AbstractC3385ci.c;
            C2449Xo c2449Xo2 = C7363sb1.a0;
            C7547tL a3 = AbstractC7047rL.a(c3841eW22, c2449Xo2, to, 0);
            int i92 = to.P;
            InterfaceC3431ct1 n5 = to.n();
            InterfaceC0216Cb1 h4 = CP0.h(to, c2);
            KO.f.getClass();
            C0995Jo0 c0995Jo02 = JO.b;
            z4 = to.a instanceof InterfaceC1693Qh;
            if (!z4) {
            }
        }
        str5 = str3;
        if ((3670016 & i) == 0) {
        }
        i4 = i2 & 128;
        if (i4 == 0) {
        }
        z2 = z;
        if ((234881024 & i) == 0) {
        }
        if ((191739611 & i7) == 38347922) {
        }
        to.X();
        i5 = i & 1;
        c9113zb1 = C9113zb1.b;
        if (i5 != 0) {
        }
        if (i8 != 0) {
        }
        C1589Ph.a.a();
        long j322 = C1589Ph.c().k;
        i6 = i7 & (-3670017);
        str6 = str5;
        if (i4 != 0) {
        }
        interfaceC0216Cb12 = c9113zb1;
        to.s();
        InterfaceC0216Cb1 c22 = AbstractC4606hZ2.c(d.d(interfaceC0216Cb12, 1.0f), str4, to);
        C3841eW2 c3841eW222 = AbstractC3385ci.c;
        C2449Xo c2449Xo22 = C7363sb1.a0;
        C7547tL a32 = AbstractC7047rL.a(c3841eW222, c2449Xo22, to, 0);
        int i922 = to.P;
        InterfaceC3431ct1 n52 = to.n();
        InterfaceC0216Cb1 h42 = CP0.h(to, c22);
        KO.f.getClass();
        C0995Jo0 c0995Jo022 = JO.b;
        z4 = to.a instanceof InterfaceC1693Qh;
        if (!z4) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(C1854Rv0 c1854Rv0, String str, InterfaceC0216Cb1 interfaceC0216Cb1, String str2, long j, InterfaceC0439Ef0 interfaceC0439Ef0, boolean z, String str3, C5802mM c5802mM, TO to, int i, int i2) {
        int i3;
        String str4;
        long j2;
        int i4;
        InterfaceC0439Ef0 interfaceC0439Ef02;
        int i5;
        boolean z2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        long j3;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        boolean z3;
        String str5;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        String str6;
        long j4;
        InterfaceC0439Ef0 interfaceC0439Ef04;
        boolean z4;
        int i6;
        to.d0(-1775643046);
        if ((i & 14) == 0) {
            i3 = (to.g(c1854Rv0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.g(str) ? 32 : 16;
        }
        int i7 = i3 | 384;
        int i8 = i2 & 8;
        if (i8 != 0) {
            i7 = i3 | 3456;
        } else if ((i & 7168) == 0) {
            str4 = str2;
            i7 |= to.g(str4) ? 2048 : 1024;
            if ((57344 & i) != 0) {
                if ((i2 & 16) == 0) {
                    j2 = j;
                    if (to.f(j2)) {
                        i6 = 16384;
                        i7 |= i6;
                    }
                } else {
                    j2 = j;
                }
                i6 = 8192;
                i7 |= i6;
            } else {
                j2 = j;
            }
            i4 = i2 & 32;
            if (i4 == 0) {
                i7 |= 196608;
            } else if ((458752 & i) == 0) {
                interfaceC0439Ef02 = interfaceC0439Ef0;
                i7 |= to.i(interfaceC0439Ef02) ? 131072 : 65536;
                i5 = i2 & 64;
                if (i5 != 0) {
                    i7 |= 1572864;
                } else if ((3670016 & i) == 0) {
                    z2 = z;
                    i7 |= to.h(z2) ? 1048576 : 524288;
                    if ((29360128 & i) == 0) {
                        i7 |= to.g(str3) ? 8388608 : 4194304;
                    }
                    if ((234881024 & i) == 0) {
                        i7 |= to.i(c5802mM) ? 67108864 : 33554432;
                    }
                    if ((i7 & 191739611) == 38347922 || !to.F()) {
                        to.X();
                        if ((i & 1) != 0 || to.D()) {
                            interfaceC0216Cb12 = C9113zb1.b;
                            if (i8 != 0) {
                                str4 = null;
                            }
                            if ((i2 & 16) == 0) {
                                C1589Ph.a.a();
                                j3 = C1589Ph.c().k;
                            } else {
                                j3 = j2;
                            }
                            if (i4 != 0) {
                                interfaceC0439Ef02 = null;
                            }
                            if (i5 == 0) {
                                z3 = true;
                                interfaceC0439Ef03 = interfaceC0439Ef02;
                                j2 = j3;
                            } else {
                                j2 = j3;
                                interfaceC0439Ef03 = interfaceC0439Ef02;
                                z3 = z2;
                            }
                            str5 = str4;
                        } else {
                            to.V();
                            interfaceC0216Cb12 = interfaceC0216Cb1;
                            str5 = str4;
                            interfaceC0439Ef03 = interfaceC0439Ef02;
                            z3 = z2;
                        }
                        to.s();
                        to.b0(-2065054127);
                        if (!JZ2.i()) {
                            float f = 18;
                            HR2.b(AbstractC4606hZ2.c(d.d(interfaceC0216Cb12, 1.0f), str3, to), null, null, 0L, null, 0.0f, new C9169zp1(f, f, f, f), AbstractC1416Np2.o(-1386348561, to, new C5258kB(interfaceC0439Ef03, z3, c5802mM, c1854Rv0, str, str5)), to, 14155776, 62);
                            to.r(false);
                            C5276kF1 v = to.v();
                            if (v != null) {
                                v.d = new KU1(c1854Rv0, str, interfaceC0216Cb12, str5, j2, interfaceC0439Ef03, z3, str3, c5802mM, i, i2, 0);
                                return;
                            }
                            return;
                        }
                        to.r(false);
                        InterfaceC0216Cb1 c = AbstractC4606hZ2.c(d.d(interfaceC0216Cb12, 1.0f), str3, to);
                        float f2 = X51.d;
                        HR2.b(c, null, null, 0L, null, 0.0f, new C9169zp1(f2, f2, f2, f2), AbstractC1416Np2.o(-2019842902, to, new LU1(interfaceC0439Ef03, z3, c5802mM, c1854Rv0, j2, str, str5)), to, 14155776, 62);
                        interfaceC0216Cb13 = interfaceC0216Cb12;
                        str6 = str5;
                        j4 = j2;
                        interfaceC0439Ef04 = interfaceC0439Ef03;
                        z4 = z3;
                    } else {
                        to.V();
                        interfaceC0216Cb13 = interfaceC0216Cb1;
                        str6 = str4;
                        j4 = j2;
                        interfaceC0439Ef04 = interfaceC0439Ef02;
                        z4 = z2;
                    }
                    C5276kF1 v2 = to.v();
                    if (v2 != null) {
                        v2.d = new KU1(c1854Rv0, str, interfaceC0216Cb13, str6, j4, interfaceC0439Ef04, z4, str3, c5802mM, i, i2, 1);
                        return;
                    }
                    return;
                }
                z2 = z;
                if ((29360128 & i) == 0) {
                }
                if ((234881024 & i) == 0) {
                }
                if ((i7 & 191739611) == 38347922) {
                }
                to.X();
                if ((i & 1) != 0) {
                }
                interfaceC0216Cb12 = C9113zb1.b;
                if (i8 != 0) {
                }
                if ((i2 & 16) == 0) {
                }
                if (i4 != 0) {
                }
                if (i5 == 0) {
                }
                str5 = str4;
                to.s();
                to.b0(-2065054127);
                if (!JZ2.i()) {
                }
            }
            interfaceC0439Ef02 = interfaceC0439Ef0;
            i5 = i2 & 64;
            if (i5 != 0) {
            }
            z2 = z;
            if ((29360128 & i) == 0) {
            }
            if ((234881024 & i) == 0) {
            }
            if ((i7 & 191739611) == 38347922) {
            }
            to.X();
            if ((i & 1) != 0) {
            }
            interfaceC0216Cb12 = C9113zb1.b;
            if (i8 != 0) {
            }
            if ((i2 & 16) == 0) {
            }
            if (i4 != 0) {
            }
            if (i5 == 0) {
            }
            str5 = str4;
            to.s();
            to.b0(-2065054127);
            if (!JZ2.i()) {
            }
        }
        str4 = str2;
        if ((57344 & i) != 0) {
        }
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        interfaceC0439Ef02 = interfaceC0439Ef0;
        i5 = i2 & 64;
        if (i5 != 0) {
        }
        z2 = z;
        if ((29360128 & i) == 0) {
        }
        if ((234881024 & i) == 0) {
        }
        if ((i7 & 191739611) == 38347922) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        interfaceC0216Cb12 = C9113zb1.b;
        if (i8 != 0) {
        }
        if ((i2 & 16) == 0) {
        }
        if (i4 != 0) {
        }
        if (i5 == 0) {
        }
        str5 = str4;
        to.s();
        to.b0(-2065054127);
        if (!JZ2.i()) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x02f4, code lost:
    
        if (defpackage.TX2.b(r48.Q(), java.lang.Integer.valueOf(r5)) == false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014f, code lost:
    
        if (defpackage.TX2.b(r48.Q(), java.lang.Integer.valueOf(r7)) == false) goto L93;
     */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0297  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(String str, boolean z, InterfaceC0543Ff0 interfaceC0543Ff0, String str2, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z2, String str3, TO to, int i, int i2) {
        int i3;
        String str4;
        int i4;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i5;
        boolean z3;
        boolean i6;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        InterfaceC0216Cb1 interfaceC0216Cb14;
        boolean z4;
        InterfaceC0216Cb1 interfaceC0216Cb15;
        to.d0(-380314310);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.i(interfaceC0543Ff0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            str4 = str2;
            i3 |= to.g(str4) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((57344 & i) == 0) {
                interfaceC0216Cb12 = interfaceC0216Cb1;
                i3 |= to.g(interfaceC0216Cb12) ? 16384 : 8192;
                i5 = i2 & 32;
                if (i5 != 0) {
                    i3 |= 196608;
                } else if ((458752 & i) == 0) {
                    z3 = z2;
                    i3 |= to.h(z3) ? 131072 : 65536;
                    if ((3670016 & i) == 0) {
                        i3 |= to.g(str3) ? 1048576 : 524288;
                    }
                    if ((2995931 & i3) == 599186 || !to.F()) {
                        String str5 = i7 == 0 ? null : str4;
                        C9113zb1 c9113zb1 = C9113zb1.b;
                        if (i4 != 0) {
                            interfaceC0216Cb12 = c9113zb1;
                        }
                        boolean z5 = i5 == 0 ? true : z3;
                        to.b0(1371596439);
                        i6 = JZ2.i();
                        C2449Xo c2449Xo = C7363sb1.a0;
                        C2553Yo c2553Yo = C7363sb1.Y;
                        InterfaceC1693Qh interfaceC1693Qh = to.a;
                        if (!i6) {
                            float f = 12;
                            InterfaceC0216Cb1 p = a.p(JZ2.g(AbstractC4606hZ2.c(d.d(interfaceC0216Cb12, 1.0f), str3, to), EnumC6528pG.Q, 22), 16, f, f, f);
                            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
                            int i8 = to.P;
                            InterfaceC3431ct1 n = to.n();
                            InterfaceC0216Cb1 h = CP0.h(to, p);
                            KO.f.getClass();
                            C0995Jo0 c0995Jo0 = JO.b;
                            boolean z6 = interfaceC1693Qh instanceof InterfaceC1693Qh;
                            if (!z6) {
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
                            YQ2.c(to, c6060nO, b);
                            C6060nO c6060nO2 = JO.e;
                            YQ2.c(to, c6060nO2, n);
                            C6060nO c6060nO3 = JO.g;
                            if (to.O) {
                                interfaceC0216Cb15 = interfaceC0216Cb12;
                            } else {
                                interfaceC0216Cb15 = interfaceC0216Cb12;
                            }
                            AbstractC4244g8.n(i8, to, i8, c6060nO3);
                            C6060nO c6060nO4 = JO.d;
                            YQ2.c(to, c6060nO4, h);
                            if (1.0f <= 0.0d) {
                                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                            }
                            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo, to, 0);
                            int i9 = to.P;
                            InterfaceC3431ct1 n2 = to.n();
                            InterfaceC0216Cb1 h2 = CP0.h(to, layoutWeightElement);
                            if (!z6) {
                                AbstractC7216s03.c();
                                throw null;
                            }
                            to.f0();
                            if (to.O) {
                                to.m(c0995Jo0);
                            } else {
                                to.o0();
                            }
                            YQ2.c(to, c6060nO, a);
                            YQ2.c(to, c6060nO2, n2);
                            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                                AbstractC4244g8.n(i9, to, i9, c6060nO3);
                            }
                            YQ2.c(to, c6060nO4, h2);
                            AbstractC2020Tk2.b(str, null, AbstractC2772aG.d(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7562tO2.M(16.0f, C3370ce0.W, 0.0f), to, i3 & 14, 0, 65530);
                            to.b0(-1226699418);
                            if (str5 != null) {
                                AbstractC2020Tk2.b(str5, a.q(c9113zb1, 0.0f, 1, 0.0f, 0.0f, 13), AbstractC2772aG.e(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7562tO2.M(13.0f, C3370ce0.U, 0.0f), to, ((i3 >> 9) & 14) | 48, 0, 65528);
                            }
                            to.r(false);
                            to.r(true);
                            AbstractC8216w03.a(to, d.p(c9113zb1, f));
                            FG.j(z, interfaceC0543Ff0, z5, to, ((i3 >> 9) & 896) | ((i3 >> 3) & 126));
                            C5276kF1 f2 = AbstractC4244g8.f(to, true, false);
                            if (f2 != null) {
                                f2.d = new MU1(str, z, interfaceC0543Ff0, str5, interfaceC0216Cb15, z5, str3, i, i2, 0);
                                return;
                            }
                            return;
                        }
                        boolean z7 = z5;
                        to.r(false);
                        InterfaceC0216Cb1 c = AbstractC4606hZ2.c(d.d(interfaceC0216Cb12, 1.0f), str3, to);
                        C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
                        int i10 = to.P;
                        InterfaceC3431ct1 n3 = to.n();
                        InterfaceC0216Cb1 h3 = CP0.h(to, c);
                        KO.f.getClass();
                        C0995Jo0 c0995Jo02 = JO.b;
                        boolean z8 = interfaceC1693Qh instanceof InterfaceC1693Qh;
                        if (!z8) {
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
                        YQ2.c(to, c6060nO5, b2);
                        C6060nO c6060nO6 = JO.e;
                        YQ2.c(to, c6060nO6, n3);
                        C6060nO c6060nO7 = JO.g;
                        if (to.O) {
                            interfaceC0216Cb13 = interfaceC0216Cb12;
                        } else {
                            interfaceC0216Cb13 = interfaceC0216Cb12;
                        }
                        AbstractC4244g8.n(i10, to, i10, c6060nO7);
                        C6060nO c6060nO8 = JO.d;
                        YQ2.c(to, c6060nO8, h3);
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                        C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo, to, 0);
                        int i11 = to.P;
                        InterfaceC3431ct1 n4 = to.n();
                        InterfaceC0216Cb1 h4 = CP0.h(to, layoutWeightElement2);
                        if (!z8) {
                            AbstractC7216s03.c();
                            throw null;
                        }
                        to.f0();
                        if (to.O) {
                            to.m(c0995Jo02);
                        } else {
                            to.o0();
                        }
                        YQ2.c(to, c6060nO5, a2);
                        YQ2.c(to, c6060nO6, n4);
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i11))) {
                            AbstractC4244g8.n(i11, to, i11, c6060nO7);
                        }
                        YQ2.c(to, c6060nO8, h4);
                        C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                        C1589Ph c1589Ph = C1589Ph.a;
                        c1589Ph.a();
                        AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, i3 & 14, 0, 65530);
                        to.b0(-1226683143);
                        if (str5 != null) {
                            C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                            c1589Ph.a();
                            AbstractC2020Tk2.b(str5, a.q(c9113zb1, 0.0f, 2, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, ((i3 >> 9) & 14) | 48, 0, 65528);
                        }
                        to.r(false);
                        to.r(true);
                        AbstractC8216w03.a(to, d.p(c9113zb1, X51.c));
                        long j = ZK.d;
                        c1589Ph.a();
                        long j2 = C1589Ph.c().k;
                        c1589Ph.a();
                        long j3 = C1589Ph.c().k;
                        c1589Ph.a();
                        long j4 = C1589Ph.c().r;
                        c1589Ph.a();
                        long j5 = C1589Ph.c().i;
                        c1589Ph.a();
                        AbstractC6028nG.h(z, interfaceC0543Ff0, null, null, z7, AbstractC5285kH2.e(j, j2, j3, j4, j5, C1589Ph.c().j, to, 65416), null, to, (i3 >> 3) & 57470, 76);
                        to.r(true);
                        interfaceC0216Cb14 = interfaceC0216Cb13;
                        str4 = str5;
                        z4 = z7;
                    } else {
                        to.V();
                        interfaceC0216Cb14 = interfaceC0216Cb12;
                        z4 = z3;
                    }
                    C5276kF1 v = to.v();
                    if (v != null) {
                        v.d = new MU1(str, z, interfaceC0543Ff0, str4, interfaceC0216Cb14, z4, str3, i, i2, 1);
                        return;
                    }
                    return;
                }
                z3 = z2;
                if ((3670016 & i) == 0) {
                }
                if ((2995931 & i3) == 599186) {
                }
                if (i7 == 0) {
                }
                C9113zb1 c9113zb12 = C9113zb1.b;
                if (i4 != 0) {
                }
                if (i5 == 0) {
                }
                to.b0(1371596439);
                i6 = JZ2.i();
                C2449Xo c2449Xo2 = C7363sb1.a0;
                C2553Yo c2553Yo2 = C7363sb1.Y;
                InterfaceC1693Qh interfaceC1693Qh2 = to.a;
                if (!i6) {
                }
            }
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i5 = i2 & 32;
            if (i5 != 0) {
            }
            z3 = z2;
            if ((3670016 & i) == 0) {
            }
            if ((2995931 & i3) == 599186) {
            }
            if (i7 == 0) {
            }
            C9113zb1 c9113zb122 = C9113zb1.b;
            if (i4 != 0) {
            }
            if (i5 == 0) {
            }
            to.b0(1371596439);
            i6 = JZ2.i();
            C2449Xo c2449Xo22 = C7363sb1.a0;
            C2553Yo c2553Yo22 = C7363sb1.Y;
            InterfaceC1693Qh interfaceC1693Qh22 = to.a;
            if (!i6) {
            }
        }
        str4 = str2;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        z3 = z2;
        if ((3670016 & i) == 0) {
        }
        if ((2995931 & i3) == 599186) {
        }
        if (i7 == 0) {
        }
        C9113zb1 c9113zb1222 = C9113zb1.b;
        if (i4 != 0) {
        }
        if (i5 == 0) {
        }
        to.b0(1371596439);
        i6 = JZ2.i();
        C2449Xo c2449Xo222 = C7363sb1.a0;
        C2553Yo c2553Yo222 = C7363sb1.Y;
        InterfaceC1693Qh interfaceC1693Qh222 = to.a;
        if (!i6) {
        }
    }

    public static EnumC3257cC m(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return EnumC3257cC.V;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((EnumC3257cC) obj) != EnumC3257cC.W) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return EnumC3257cC.W;
        }
        if (!arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                if (!((EnumC3257cC) it.next()).a()) {
                    if (!arrayList2.isEmpty()) {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            EnumC3257cC enumC3257cC = (EnumC3257cC) it2.next();
                            enumC3257cC.getClass();
                            if (enumC3257cC != EnumC3257cC.U && enumC3257cC != EnumC3257cC.V) {
                                ArrayList arrayList3 = new ArrayList();
                                Iterator it3 = arrayList2.iterator();
                                while (it3.hasNext()) {
                                    Object next = it3.next();
                                    EnumC3257cC enumC3257cC2 = (EnumC3257cC) next;
                                    if (!enumC3257cC2.a() && enumC3257cC2 != EnumC3257cC.U && enumC3257cC2 != EnumC3257cC.V) {
                                        arrayList3.add(next);
                                    }
                                }
                                if (arrayList3.isEmpty()) {
                                    ArrayList arrayList4 = new ArrayList();
                                    Iterator it4 = arrayList2.iterator();
                                    while (it4.hasNext()) {
                                        Object next2 = it4.next();
                                        if (((EnumC3257cC) next2).a()) {
                                            arrayList4.add(next2);
                                        }
                                    }
                                    return p(arrayList4);
                                }
                                Map n = VS2.n(new C3007bC(0, arrayList3));
                                int intValue = ((Number) SK.X(n.values())).intValue();
                                for (EnumC3257cC enumC3257cC3 : EnumC3257cC.N) {
                                    Integer num = (Integer) n.get(enumC3257cC3);
                                    if (num != null && num.intValue() == intValue) {
                                        return enumC3257cC3;
                                    }
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                        }
                    }
                    EnumC3257cC enumC3257cC4 = EnumC3257cC.U;
                    return arrayList2.contains(enumC3257cC4) ? enumC3257cC4 : EnumC3257cC.V;
                }
            }
        }
        return p(arrayList2);
    }

    public static EnumC3257cC n(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        int hashCode = str.hashCode();
        if (hashCode != -482028676) {
            if (hashCode != -455626134) {
                if (hashCode == 2020776 && str.equals("AUTH")) {
                    return EnumC3257cC.U;
                }
            } else if (str.equals("TRANSIENT")) {
                return (AbstractC1564Pa2.x(lowerCase, "timeout", false) || AbstractC1564Pa2.x(lowerCase, "timed out", false) || AbstractC1564Pa2.x(lowerCase, "too slow", false)) ? EnumC3257cC.T : (AbstractC1564Pa2.x(lowerCase, "http 5", false) || AbstractC1564Pa2.x(lowerCase, "(5", false) || AbstractC1564Pa2.x(lowerCase, "overloaded", false) || AbstractC1564Pa2.x(lowerCase, "unavailable", false) || AbstractC1564Pa2.x(lowerCase, "busy", false)) ? EnumC3257cC.S : (AbstractC1564Pa2.x(lowerCase, "exception", false) || AbstractC1564Pa2.x(lowerCase, "no response", false)) ? EnumC3257cC.Y : EnumC3257cC.a0;
            }
        } else if (str.equals("RATE_LIMIT")) {
            return EnumC3257cC.R;
        }
        return (AbstractC1564Pa2.x(lowerCase, "plan refused", false) || AbstractC2396Xa2.u(lowerCase, "relay ", false)) ? EnumC3257cC.Z : AbstractC1564Pa2.x(lowerCase, "no key", false) ? EnumC3257cC.V : (AbstractC1564Pa2.x(lowerCase, "blocked:", false) || AbstractC1564Pa2.x(lowerCase, "safety", false) || AbstractC1564Pa2.x(lowerCase, "refused by", false)) ? EnumC3257cC.X : EnumC3257cC.a0;
    }

    public static final C2895ak2 o(TO to) {
        to.b0(-506942553);
        C5165jo1 c5165jo1 = C5165jo1.a;
        C1589Ph c1589Ph = C1589Ph.a;
        c1589Ph.a();
        long j = C1589Ph.c().k;
        c1589Ph.a();
        long j2 = C1589Ph.c().j;
        c1589Ph.a();
        long j3 = C1589Ph.c().p;
        c1589Ph.a();
        long j4 = C1589Ph.c().p;
        c1589Ph.a();
        long j5 = C1589Ph.c().i;
        c1589Ph.a();
        long j6 = C1589Ph.c().i;
        c1589Ph.a();
        C2895ak2 c = C5165jo1.c(j3, j4, j5, j6, C1589Ph.c().k, j, j2, to, 2147477196);
        to.r(false);
        return c;
    }

    public static EnumC3257cC p(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((EnumC3257cC) it.next()) == EnumC3257cC.O) {
                    }
                }
            }
            return EnumC3257cC.O;
        }
        EnumC3257cC enumC3257cC = EnumC3257cC.P;
        if (!arrayList.contains(enumC3257cC)) {
            enumC3257cC = EnumC3257cC.Q;
            if (!arrayList.contains(enumC3257cC)) {
                return EnumC3257cC.R;
            }
        }
        return enumC3257cC;
    }
}
