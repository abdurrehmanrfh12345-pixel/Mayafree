package defpackage;

import androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextStringSimpleElement;
import androidx.compose.ui.graphics.a;
import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class ZU2 {
    public static C1854Rv0 a;

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0149, code lost:
    
        if (r3 == r2) goto L84;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(C9119zd c9119zd, InterfaceC0216Cb1 interfaceC0216Cb1, C6655pl2 c6655pl2, InterfaceC0543Ff0 interfaceC0543Ff0, int i, boolean z, int i2, int i3, Map map, InterfaceC4296gL interfaceC4296gL, TO to, int i4) {
        int i5;
        Object obj;
        C3824eS1 c3824eS1;
        boolean z2;
        boolean z3;
        boolean z4;
        InterfaceC4296gL interfaceC4296gL2;
        boolean z5;
        to.d0(-1064305212);
        if ((i4 & 6) == 0) {
            i5 = (to.g(c9119zd) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= to.g(c6655pl2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= to.i(interfaceC0543Ff0) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= to.e(i) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= to.h(z) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i5 |= to.e(i2) ? 1048576 : 524288;
        }
        if ((12582912 & i4) == 0) {
            i5 |= to.e(i3) ? 8388608 : 4194304;
        }
        if ((100663296 & i4) == 0) {
            i5 |= to.i(map) ? 67108864 : 33554432;
        }
        int i6 = i5 | 805306368;
        if ((i6 & 306783379) == 306783378 && to.F()) {
            to.V();
            interfaceC4296gL2 = interfaceC4296gL;
        } else {
            TT2.f(i3, i2);
            CS1 cs1 = (CS1) to.l(ES1.a);
            Object obj2 = OO.a;
            if (cs1 != null) {
                to.b0(-1584983428);
                long j = ((C5405kl2) to.l(AbstractC5655ll2.a)).b;
                Object[] objArr = {cs1};
                K k = new K(cs1, 7);
                C2908ao c2908ao = C2908ao.R;
                C4275gF2 c4275gF2 = AbstractC8057vN1.a;
                C4275gF2 c4275gF22 = new C4275gF2(15, k, c2908ao);
                boolean i7 = to.i(cs1);
                Object Q = to.Q();
                if (i7 || Q == obj2) {
                    Q = new C0578Fo(cs1, 1);
                    to.l0(Q);
                }
                long longValue = ((Number) AbstractC9098zX2.b(objArr, c4275gF22, (InterfaceC0439Ef0) Q, to, 0, 4)).longValue();
                boolean f = to.f(longValue) | to.g(cs1) | to.f(j);
                Object Q2 = to.Q();
                if (f) {
                    obj = obj2;
                } else {
                    obj = obj2;
                }
                Q2 = new C3824eS1(longValue, cs1, j);
                to.l0(Q2);
                to.r(false);
                c3824eS1 = (C3824eS1) Q2;
            } else {
                obj = obj2;
                to.b0(-1584467526);
                to.r(false);
                c3824eS1 = null;
            }
            C1727Qp1 c1727Qp1 = AbstractC0118Bd.a;
            int length = c9119zd.N.length();
            List list = c9119zd.Q;
            if (list != null) {
                int size = list.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size) {
                        z2 = true;
                        z3 = false;
                        z5 = false;
                        break;
                    }
                    C8869yd c8869yd = (C8869yd) list.get(i8);
                    if ((c8869yd.a instanceof String) && "androidx.compose.foundation.text.inlineContent".equals(c8869yd.d)) {
                        z3 = false;
                        if (AbstractC0014Ad.c(0, length, c8869yd.b, c8869yd.c)) {
                            z5 = true;
                            z2 = true;
                            break;
                        }
                    }
                    i8++;
                }
                z4 = z5;
            } else {
                z2 = true;
                z3 = false;
                z4 = false;
            }
            boolean c = AbstractC4044fK2.c(c9119zd);
            if (z4 || c) {
                boolean z6 = z2;
                boolean z7 = z3;
                to.b0(-1583391888);
                boolean z8 = (i6 & 14) == 4 ? z6 : z7;
                Object Q3 = to.Q();
                if (z8 || Q3 == obj) {
                    Q3 = AbstractC6217o03.g(c9119zd, C7562tO2.d0);
                    to.l0(Q3);
                }
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q3;
                C9119zd c9119zd2 = (C9119zd) interfaceC1367Nd1.getValue();
                InterfaceC0119Bd0 interfaceC0119Bd0 = (InterfaceC0119Bd0) to.l(AbstractC3560dP.i);
                boolean g = to.g(interfaceC1367Nd1);
                Object Q4 = to.Q();
                if (g || Q4 == obj) {
                    Q4 = new C6975r3(interfaceC1367Nd1, 6);
                    to.l0(Q4);
                }
                int i9 = i6 << 6;
                c(interfaceC0216Cb1, c9119zd2, interfaceC0543Ff0, z4, map, c6655pl2, i, z, i2, i3, interfaceC0119Bd0, c3824eS1, null, (InterfaceC0543Ff0) Q4, to, ((i6 >> 3) & 910) | ((i6 >> 12) & 57344) | ((i6 << 9) & 458752) | (3670016 & i9) | (29360128 & i9) | (234881024 & i9) | (i9 & 1879048192), (i6 >> 21) & 896);
                to.r(z7);
            } else {
                to.b0(-1584294453);
                boolean z9 = z3;
                InterfaceC0216Cb1 k2 = k(a.b(interfaceC0216Cb1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), c9119zd, c6655pl2, interfaceC0543Ff0, i, z, i2, i3, (InterfaceC0119Bd0) to.l(AbstractC3560dP.i), null, null, c3824eS1, null, null);
                C1561Pa c1561Pa = C1561Pa.g;
                int i10 = to.P;
                InterfaceC0216Cb1 h = CP0.h(to, k2);
                InterfaceC3431ct1 n = to.n();
                KO.f.getClass();
                InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
                if (!(to.a instanceof InterfaceC1693Qh)) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(interfaceC0439Ef0);
                } else {
                    to.o0();
                }
                YQ2.c(to, JO.f, c1561Pa);
                YQ2.c(to, JO.e, n);
                YQ2.c(to, JO.d, h);
                C6060nO c6060nO = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i10))) {
                    AbstractC4244g8.n(i10, to, i10, c6060nO);
                }
                to.r(true);
                to.r(z9);
            }
            interfaceC4296gL2 = null;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0474Eo(c9119zd, interfaceC0216Cb1, c6655pl2, interfaceC0543Ff0, i, z, i2, i3, map, interfaceC4296gL2, i4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(String str, InterfaceC0216Cb1 interfaceC0216Cb1, C6655pl2 c6655pl2, InterfaceC0543Ff0 interfaceC0543Ff0, int i, boolean z, int i2, int i3, InterfaceC4296gL interfaceC4296gL, TO to, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z2;
        int i10;
        int i11;
        InterfaceC4296gL interfaceC4296gL2;
        InterfaceC0543Ff0 interfaceC0543Ff02;
        int i12;
        boolean z3;
        CS1 cs1;
        C3824eS1 c3824eS1;
        int i13;
        TO to2;
        Throwable th;
        InterfaceC0216Cb1 k;
        int i14;
        InterfaceC0543Ff0 interfaceC0543Ff03;
        int i15;
        to.d0(-1186827822);
        if ((i4 & 6) == 0) {
            i6 = (to.g(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= to.g(c6655pl2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i16 = i5 & 8;
        if (i16 != 0) {
            i6 |= 3072;
        } else if ((i4 & 3072) == 0) {
            i6 |= to.i(interfaceC0543Ff0) ? 2048 : 1024;
            i7 = 16 & i5;
            if (i7 == 0) {
                i6 |= 24576;
            } else if ((i4 & 24576) == 0) {
                i8 = i;
                i6 |= to.e(i8) ? 16384 : 8192;
                i9 = 32 & i5;
                if (i9 != 0) {
                    i6 |= 196608;
                    z2 = z;
                } else {
                    z2 = z;
                    if ((i4 & 196608) == 0) {
                        i6 |= to.h(z2) ? 131072 : 65536;
                    }
                }
                if ((i4 & 1572864) == 0) {
                    i6 |= to.e(i2) ? 1048576 : 524288;
                }
                i10 = 128 & i5;
                if (i10 != 0) {
                    i6 |= 12582912;
                    i11 = i3;
                } else {
                    i11 = i3;
                    if ((i4 & 12582912) == 0) {
                        i6 |= to.e(i11) ? 8388608 : 4194304;
                    }
                }
                if (((i6 | 100663296) & 38347923) == 38347922 || !to.F()) {
                    interfaceC4296gL2 = null;
                    interfaceC0543Ff02 = i16 != 0 ? null : interfaceC0543Ff0;
                    i12 = i7 != 0 ? 1 : i8;
                    z3 = i9 != 0 ? true : z2;
                    if (i10 != 0) {
                        i11 = 1;
                    }
                    TT2.f(i11, i2);
                    cs1 = (CS1) to.l(ES1.a);
                    if (cs1 != null) {
                        to.b0(-1589202404);
                        long j = ((C5405kl2) to.l(AbstractC5655ll2.a)).b;
                        Object[] objArr = {cs1};
                        K k2 = new K(cs1, 7);
                        C2908ao c2908ao = C2908ao.R;
                        C4275gF2 c4275gF2 = AbstractC8057vN1.a;
                        C4275gF2 c4275gF22 = new C4275gF2(15, k2, c2908ao);
                        boolean i17 = to.i(cs1);
                        Object Q = to.Q();
                        C0767Hj0 c0767Hj0 = OO.a;
                        if (i17 || Q == c0767Hj0) {
                            Q = new C0578Fo(cs1, 0);
                            to.l0(Q);
                        }
                        long longValue = ((Number) AbstractC9098zX2.b(objArr, c4275gF22, (InterfaceC0439Ef0) Q, to, 0, 4)).longValue();
                        boolean f = to.f(longValue) | to.g(cs1) | to.f(j);
                        Object Q2 = to.Q();
                        if (f || Q2 == c0767Hj0) {
                            Q2 = new C3824eS1(longValue, cs1, j);
                            to.l0(Q2);
                        }
                        c3824eS1 = (C3824eS1) Q2;
                        to.r(false);
                    } else {
                        to.b0(-1588686502);
                        to.r(false);
                        c3824eS1 = null;
                    }
                    if (c3824eS1 == null || interfaceC0543Ff02 != null) {
                        to.b0(-1588564052);
                        i13 = i11;
                        to2 = to;
                        th = null;
                        k = k(a.b(interfaceC0216Cb1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), new C9119zd(6, str, null), c6655pl2, interfaceC0543Ff02, i12, z3, i2, i13, (InterfaceC0119Bd0) to.l(AbstractC3560dP.i), null, null, c3824eS1, null, null);
                        to2.r(false);
                    } else {
                        to.b0(-1587866335);
                        InterfaceC0216Cb1 k3 = a.b(interfaceC0216Cb1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071).k(new TextStringSimpleElement(str, c6655pl2, (InterfaceC0119Bd0) to.l(AbstractC3560dP.i), i12, z3, i2, i11, null));
                        to.r(false);
                        k = k3;
                        i13 = i11;
                        to2 = to;
                        th = null;
                    }
                    C1561Pa c1561Pa = C1561Pa.g;
                    int i18 = to2.P;
                    InterfaceC0216Cb1 h = CP0.h(to2, k);
                    InterfaceC3431ct1 n = to.n();
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to2.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw th;
                    }
                    to.f0();
                    if (to2.O) {
                        to2.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to2, JO.f, c1561Pa);
                    YQ2.c(to2, JO.e, n);
                    YQ2.c(to2, JO.d, h);
                    C6060nO c6060nO = JO.g;
                    if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i18))) {
                        AbstractC4244g8.n(i18, to2, i18, c6060nO);
                    }
                    to2.r(true);
                    i14 = i13;
                    interfaceC0543Ff03 = interfaceC0543Ff02;
                    i15 = i12;
                    z2 = z3;
                } else {
                    to.V();
                    interfaceC0543Ff03 = interfaceC0543Ff0;
                    interfaceC4296gL2 = interfaceC4296gL;
                    i15 = i8;
                    i14 = i11;
                }
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C0370Do(str, interfaceC0216Cb1, c6655pl2, interfaceC0543Ff03, i15, z2, i2, i14, interfaceC4296gL2, i4, i5);
                    return;
                }
                return;
            }
            i8 = i;
            i9 = 32 & i5;
            if (i9 != 0) {
            }
            if ((i4 & 1572864) == 0) {
            }
            i10 = 128 & i5;
            if (i10 != 0) {
            }
            if (((i6 | 100663296) & 38347923) == 38347922) {
            }
            interfaceC4296gL2 = null;
            if (i16 != 0) {
            }
            if (i7 != 0) {
            }
            if (i9 != 0) {
            }
            if (i10 != 0) {
            }
            TT2.f(i11, i2);
            cs1 = (CS1) to.l(ES1.a);
            if (cs1 != null) {
            }
            if (c3824eS1 == null) {
            }
            to.b0(-1588564052);
            i13 = i11;
            to2 = to;
            th = null;
            k = k(a.b(interfaceC0216Cb1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), new C9119zd(6, str, null), c6655pl2, interfaceC0543Ff02, i12, z3, i2, i13, (InterfaceC0119Bd0) to.l(AbstractC3560dP.i), null, null, c3824eS1, null, null);
            to2.r(false);
            C1561Pa c1561Pa2 = C1561Pa.g;
            int i182 = to2.P;
            InterfaceC0216Cb1 h2 = CP0.h(to2, k);
            InterfaceC3431ct1 n2 = to.n();
            KO.f.getClass();
            C0995Jo0 c0995Jo02 = JO.b;
            if (!(to2.a instanceof InterfaceC1693Qh)) {
            }
        }
        i7 = 16 & i5;
        if (i7 == 0) {
        }
        i8 = i;
        i9 = 32 & i5;
        if (i9 != 0) {
        }
        if ((i4 & 1572864) == 0) {
        }
        i10 = 128 & i5;
        if (i10 != 0) {
        }
        if (((i6 | 100663296) & 38347923) == 38347922) {
        }
        interfaceC4296gL2 = null;
        if (i16 != 0) {
        }
        if (i7 != 0) {
        }
        if (i9 != 0) {
        }
        if (i10 != 0) {
        }
        TT2.f(i11, i2);
        cs1 = (CS1) to.l(ES1.a);
        if (cs1 != null) {
        }
        if (c3824eS1 == null) {
        }
        to.b0(-1588564052);
        i13 = i11;
        to2 = to;
        th = null;
        k = k(a.b(interfaceC0216Cb1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), new C9119zd(6, str, null), c6655pl2, interfaceC0543Ff02, i12, z3, i2, i13, (InterfaceC0119Bd0) to.l(AbstractC3560dP.i), null, null, c3824eS1, null, null);
        to2.r(false);
        C1561Pa c1561Pa22 = C1561Pa.g;
        int i1822 = to2.P;
        InterfaceC0216Cb1 h22 = CP0.h(to2, k);
        InterfaceC3431ct1 n22 = to.n();
        KO.f.getClass();
        C0995Jo0 c0995Jo022 = JO.b;
        if (!(to2.a instanceof InterfaceC1693Qh)) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v37, types: [H30] */
    /* JADX WARN: Type inference failed for: r11v38, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v40, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r50v0, types: [TO] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r7v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.lang.Object] */
    public static final void c(InterfaceC0216Cb1 interfaceC0216Cb1, C9119zd c9119zd, InterfaceC0543Ff0 interfaceC0543Ff0, boolean z, Map map, C6655pl2 c6655pl2, int i, boolean z2, int i2, int i3, InterfaceC0119Bd0 interfaceC0119Bd0, C3824eS1 c3824eS1, InterfaceC4296gL interfaceC4296gL, InterfaceC0543Ff0 interfaceC0543Ff02, TO to, int i4, int i5) {
        C3150bl2 c3150bl2;
        D1 d1;
        C1727Qp1 c1727Qp1;
        C3419cq1 c3419cq1;
        InterfaceC0543Ff0 interfaceC0543Ff03;
        Object c1877Sb;
        boolean z3;
        ?? r6;
        Object obj;
        ?? r11;
        to.d0(645129368);
        int i6 = (i4 & 6) == 0 ? (to.g(interfaceC0216Cb1) ? 4 : 2) | i4 : i4;
        if ((i4 & 48) == 0) {
            i6 |= to.g(c9119zd) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= to.i(interfaceC0543Ff0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= to.h(z) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= to.i(map) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i6 |= to.g(c6655pl2) ? 131072 : 65536;
        }
        if ((i4 & 1572864) == 0) {
            i6 |= to.e(i) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i6 |= to.h(z2) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i6 |= to.e(i2) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i6 |= to.e(i3) ? 536870912 : 268435456;
        }
        int i7 = (i5 & 6) == 0 ? i5 | (to.i(interfaceC0119Bd0) ? 4 : 2) : i5;
        if ((i5 & 48) == 0) {
            i7 |= to.i(c3824eS1) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i7 |= to.i(interfaceC4296gL) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= to.i(interfaceC0543Ff02) ? 2048 : 1024;
        }
        int i8 = i7;
        if ((i6 & 306783379) == 306783378 && (i8 & 1171) == 1170 && to.F()) {
            to.V();
        } else {
            boolean c = AbstractC4044fK2.c(c9119zd);
            C0767Hj0 c0767Hj0 = OO.a;
            if (c) {
                to.b0(-619323167);
                boolean z4 = (i6 & 112) == 32;
                ?? Q = to.Q();
                C3150bl2 c3150bl22 = Q;
                if (z4 || Q == c0767Hj0) {
                    C3150bl2 c3150bl23 = new C3150bl2(c9119zd);
                    to.l0(c3150bl23);
                    c3150bl22 = c3150bl23;
                }
                c3150bl2 = c3150bl22;
                to.r(false);
            } else {
                to.b0(-619265198);
                to.r(false);
                c3150bl2 = null;
            }
            if (AbstractC4044fK2.c(c9119zd)) {
                to.b0(-619074547);
                boolean g = ((i6 & 112) == 32) | to.g(c3150bl2);
                ?? Q2 = to.Q();
                D1 d12 = Q2;
                if (g || Q2 == c0767Hj0) {
                    D1 d13 = new D1(11, c3150bl2, c9119zd);
                    to.l0(d13);
                    d12 = d13;
                }
                d1 = d12;
                to.r(false);
            } else {
                to.b0(-618966357);
                boolean z5 = (i6 & 112) == 32;
                Object Q3 = to.Q();
                Object obj2 = Q3;
                if (z5 || Q3 == c0767Hj0) {
                    C8461x c8461x = new C8461x(c9119zd, 8);
                    to.l0(c8461x);
                    obj2 = c8461x;
                }
                d1 = (InterfaceC0439Ef0) obj2;
                to.r(false);
            }
            if (z) {
                if (map != null) {
                    C1727Qp1 c1727Qp12 = AbstractC0118Bd.a;
                    if (!map.isEmpty()) {
                        int length = c9119zd.N.length();
                        List list = c9119zd.Q;
                        if (list != null) {
                            r11 = new ArrayList(list.size());
                            int size = list.size();
                            int i9 = 0;
                            while (i9 < size) {
                                int i10 = size;
                                Object obj3 = list.get(i9);
                                List list2 = list;
                                C8869yd c8869yd = (C8869yd) obj3;
                                if ((c8869yd.a instanceof String) && "androidx.compose.foundation.text.inlineContent".equals(c8869yd.d) && AbstractC0014Ad.c(0, length, c8869yd.b, c8869yd.c)) {
                                    r11.add(obj3);
                                }
                                i9++;
                                size = i10;
                                list = list2;
                            }
                        } else {
                            r11 = H30.N;
                        }
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = r11.size();
                        for (int i11 = 0; i11 < size2; i11++) {
                            AbstractC8232w42.l(map.get(((C8869yd) r11.get(i11)).a));
                        }
                        c1727Qp1 = new C1727Qp1(arrayList, arrayList2);
                    }
                }
                c1727Qp1 = AbstractC0118Bd.a;
            } else {
                c1727Qp1 = new C1727Qp1(null, null);
            }
            List list3 = (List) c1727Qp1.N;
            List list4 = (List) c1727Qp1.O;
            if (z) {
                to.b0(-618671702);
                ?? Q4 = to.Q();
                C3419cq1 c3419cq12 = Q4;
                if (Q4 == c0767Hj0) {
                    C3419cq1 g2 = AbstractC6217o03.g(null, C7562tO2.d0);
                    to.l0(g2);
                    c3419cq12 = g2;
                }
                c3419cq1 = c3419cq12;
                to.r(false);
            } else {
                to.b0(-618591630);
                to.r(false);
                c3419cq1 = null;
            }
            if (z) {
                to.b0(-618506565);
                boolean g3 = to.g(c3419cq1);
                ?? Q5 = to.Q();
                C6975r3 c6975r3 = Q5;
                if (g3 || Q5 == c0767Hj0) {
                    C6975r3 c6975r32 = new C6975r3(c3419cq1, 7);
                    to.l0(c6975r32);
                    c6975r3 = c6975r32;
                }
                to.r(false);
                interfaceC0543Ff03 = c6975r3;
            } else {
                to.b0(-618442830);
                to.r(false);
                interfaceC0543Ff03 = null;
            }
            InterfaceC0216Cb1 b = a.b(interfaceC0216Cb1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071);
            C9119zd c9119zd2 = (C9119zd) d1.a();
            boolean i12 = to.i(c3150bl2) | ((i6 & 896) == 256);
            Object Q6 = to.Q();
            Object obj4 = Q6;
            if (i12 || Q6 == c0767Hj0) {
                C0682Go c0682Go = new C0682Go(c3150bl2, interfaceC0543Ff0, 0);
                to.l0(c0682Go);
                obj4 = c0682Go;
            }
            InterfaceC0216Cb1 k = k(b, c9119zd2, c6655pl2, (InterfaceC0543Ff0) obj4, i, z2, i2, i3, interfaceC0119Bd0, list3, interfaceC0543Ff03, c3824eS1, interfaceC4296gL, interfaceC0543Ff02);
            if (z) {
                to.b0(-617202116);
                boolean i13 = to.i(c3150bl2);
                Object Q7 = to.Q();
                Object obj5 = Q7;
                if (i13 || Q7 == c0767Hj0) {
                    C0786Ho c0786Ho = new C0786Ho(c3150bl2, 1);
                    to.l0(c0786Ho);
                    obj5 = c0786Ho;
                }
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) obj5;
                boolean g4 = to.g(c3419cq1);
                Object Q8 = to.Q();
                Object obj6 = Q8;
                if (g4 || Q8 == c0767Hj0) {
                    r rVar = new r(c3419cq1, 20);
                    to.l0(rVar);
                    obj6 = rVar;
                }
                c1877Sb = new C1877Sb(2, interfaceC0439Ef0, (InterfaceC0439Ef0) obj6);
                to.r(false);
            } else {
                to.b0(-617362851);
                boolean i14 = to.i(c3150bl2);
                Object Q9 = to.Q();
                if (i14 || Q9 == c0767Hj0) {
                    r6 = 0;
                    C0786Ho c0786Ho2 = new C0786Ho(c3150bl2, false ? 1 : 0);
                    to.l0(c0786Ho2);
                    obj = c0786Ho2;
                } else {
                    r6 = 0;
                    obj = Q9;
                }
                c1877Sb = new C4540hJ0((InterfaceC0439Ef0) obj, r6);
                to.r(r6);
            }
            int i15 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, k);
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
            YQ2.c(to, JO.f, c1877Sb);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i15))) {
                AbstractC4244g8.n(i15, to, i15, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            if (c3150bl2 == null) {
                to.b0(-515480539);
                z3 = false;
            } else {
                z3 = false;
                to.b0(537560924);
                c3150bl2.a(0, to);
            }
            to.r(z3);
            if (list4 == null) {
                to.b0(-515428893);
            } else {
                to.b0(-515428892);
                AbstractC0118Bd.a(c9119zd, list4, to, (i6 >> 3) & 14);
            }
            to.r(z3);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0890Io(interfaceC0216Cb1, c9119zd, interfaceC0543Ff0, z, map, c6655pl2, i, z2, i2, i3, interfaceC0119Bd0, c3824eS1, interfaceC4296gL, interfaceC0543Ff02, i4, i5);
        }
    }

    public static final ArrayList d(List list, InterfaceC0439Ef0 interfaceC0439Ef0) {
        C1265Me c1265Me;
        if (!((Boolean) interfaceC0439Ef0.a()).booleanValue()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            F61 f61 = (F61) list.get(i);
            YV yv = ((C5154jl2) f61.i()).b;
            C2332Wk2 c2332Wk2 = (C2332Wk2) ((C3150bl2) yv.P).b.getValue();
            if (c2332Wk2 == null) {
                c1265Me = new C1265Me(0, 0, C5253k92.Z);
            } else {
                C0099Ay0 f = NX2.f(c2332Wk2.k(yv.N, yv.O).g());
                c1265Me = new C1265Me(f.c - f.a, f.b(), new C5776mF1(f, 25));
            }
            int i2 = c1265Me.N;
            int min = Math.min(i2, 262142);
            int i3 = Reader.READ_DONE;
            int min2 = i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i2, 262142);
            int d = I03.d(min2 == Integer.MAX_VALUE ? min : min2);
            int i4 = c1265Me.O;
            if (i4 != Integer.MAX_VALUE) {
                i3 = Math.min(d, i4);
            }
            arrayList.add(new C1727Qp1(f61.b(I03.a(min, min2, Math.min(d, i4), i3)), (InterfaceC0439Ef0) c1265Me.P));
        }
        return arrayList;
    }

    public static String e(JSONObject jSONObject) {
        Object opt = jSONObject.opt("error");
        if (opt instanceof JSONObject) {
            String j = j("message", (JSONObject) opt);
            if (!(!AbstractC2396Xa2.p(j))) {
                j = null;
            }
            if (j != null) {
                return j;
            }
        } else if ((opt instanceof String) && (!AbstractC2396Xa2.p((CharSequence) opt))) {
            return (String) opt;
        }
        String j2 = j("message", jSONObject);
        if (!AbstractC2396Xa2.p(j2)) {
            return j2;
        }
        return null;
    }

    public static String f(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (!AbstractC2396Xa2.u(obj, "data:", true)) {
            return null;
        }
        int K = AbstractC1564Pa2.K(obj, ',', 0, false, 6);
        if (K < 0 || !AbstractC1564Pa2.x(obj.substring(0, K), ";base64", true)) {
            return null;
        }
        String substring = obj.substring(K + 1);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < substring.length(); i++) {
            char charAt = substring.charAt(i);
            if (!AbstractC5857mZ2.c(charAt)) {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        if (sb2.length() > 0) {
            return sb2;
        }
        return null;
    }

    public static XU2 g(String str) {
        String f = f(str);
        if (f != null) {
            return new C7184rt0(f);
        }
        String obj = AbstractC1564Pa2.s0(str).toString();
        return (AbstractC2396Xa2.u(obj, "http://", false) || AbstractC2396Xa2.u(obj, "https://", false)) ? new C7434st0(obj) : new C6935qt0("image ka address samajh nahi aaya");
    }

    public static XU2 h(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String j = j("b64_json", jSONObject);
        if (!(!AbstractC2396Xa2.p(j))) {
            j = null;
        }
        if (j != null) {
            return new C7184rt0(i(j));
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("image_url");
        if (optJSONObject == null) {
            optJSONObject = jSONObject.optJSONObject("imageUrl");
        }
        String j2 = optJSONObject != null ? j("url", optJSONObject) : null;
        if (j2 == null) {
            j2 = "";
        }
        if (AbstractC2396Xa2.p(j2)) {
            j2 = j("image_url", jSONObject);
        }
        if (AbstractC2396Xa2.p(j2)) {
            j2 = AbstractC2396Xa2.u(j("type", jSONObject), "image", false) ? j("url", jSONObject) : "";
        }
        if (!AbstractC2396Xa2.p(j2)) {
            return g(j2);
        }
        return null;
    }

    public static String i(String str) {
        String f = f(str);
        if (f != null) {
            return f;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (!AbstractC5857mZ2.c(charAt)) {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    public static String j(String str, JSONObject jSONObject) {
        Object opt = jSONObject.opt(str);
        String str2 = opt instanceof String ? (String) opt : null;
        return str2 == null ? "" : str2;
    }

    public static final InterfaceC0216Cb1 k(InterfaceC0216Cb1 interfaceC0216Cb1, C9119zd c9119zd, C6655pl2 c6655pl2, InterfaceC0543Ff0 interfaceC0543Ff0, int i, boolean z, int i2, int i3, InterfaceC0119Bd0 interfaceC0119Bd0, List list, InterfaceC0543Ff0 interfaceC0543Ff02, C3824eS1 c3824eS1, InterfaceC4296gL interfaceC4296gL, InterfaceC0543Ff0 interfaceC0543Ff03) {
        if (c3824eS1 == null) {
            return interfaceC0216Cb1.k(C9113zb1.b).k(new TextAnnotatedStringElement(c9119zd, c6655pl2, interfaceC0119Bd0, interfaceC0543Ff0, i, z, i2, i3, list, interfaceC0543Ff02, interfaceC4296gL, interfaceC0543Ff03));
        }
        return interfaceC0216Cb1.k(c3824eS1.S).k(new SelectableTextAnnotatedStringElement(c9119zd, c6655pl2, interfaceC0119Bd0, interfaceC0543Ff0, i, z, i2, i3, list, interfaceC0543Ff02, c3824eS1, interfaceC4296gL));
    }
}
