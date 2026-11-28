package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import androidx.compose.foundation.a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: pQ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6571pQ2 {
    public AbstractC6571pQ2() {
        new ConcurrentHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v50, types: [java.lang.Object, zn1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(EnumC0576Fn1 enumC0576Fn1, String str, EnumC5732m41 enumC5732m41, float f, long j, long j2, boolean z, EnumC1719Qn1 enumC1719Qn1, boolean z2, C1823Rn1 c1823Rn1, C0795Hq0 c0795Hq0, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i, int i2, int i3) {
        int i4;
        C1823Rn1 c1823Rn12;
        int i5;
        C1823Rn1 c1823Rn13;
        InterfaceC0439Ef0 interfaceC0439Ef02;
        boolean z3;
        C1823Rn1 c1823Rn14;
        boolean g;
        Object Q;
        Object obj;
        boolean z4;
        Object Q2;
        Object k;
        Object k2;
        boolean z5;
        Object Q3;
        boolean g2;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        Object Q4;
        boolean z6;
        Object Q5;
        Object k3;
        Object k4;
        InterfaceC0439Ef0 interfaceC0439Ef04;
        InterfaceC0216Cb1 d;
        InterfaceC0439Ef0 interfaceC0439Ef05;
        boolean z7;
        C1823Rn1 c1823Rn15;
        C5276kF1 v;
        int i6;
        to.d0(-154541079);
        if ((i & 14) == 0) {
            i4 = (to.g(enumC0576Fn1) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 112) == 0) {
            i4 |= to.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i4 |= to.g(enumC5732m41) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i4 |= to.d(f) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i4 |= to.f(j) ? 16384 : 8192;
        }
        if ((i & 458752) == 0) {
            i4 |= to.f(j2) ? 131072 : 65536;
        }
        int i7 = i3 & 64;
        if (i7 != 0) {
            i4 |= 1572864;
        } else if ((i & 3670016) == 0) {
            i4 |= to.h(z) ? 1048576 : 524288;
        }
        if ((i & 29360128) == 0) {
            i4 |= to.g(enumC1719Qn1) ? 8388608 : 4194304;
        }
        if ((i & 234881024) == 0) {
            i4 |= to.h(z2) ? 67108864 : 33554432;
        }
        if ((1879048192 & i) == 0) {
            if ((i3 & 512) == 0) {
                c1823Rn12 = c1823Rn1;
                if (to.g(c1823Rn12)) {
                    i6 = 536870912;
                    i4 |= i6;
                }
            } else {
                c1823Rn12 = c1823Rn1;
            }
            i6 = 268435456;
            i4 |= i6;
        } else {
            c1823Rn12 = c1823Rn1;
        }
        if ((i2 & 14) == 0) {
            i5 = i2 | (to.g(c0795Hq0) ? 4 : 2);
        } else {
            i5 = i2;
        }
        if ((i2 & 112) == 0) {
            i5 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        int i8 = i5;
        int i9 = i3 & 4096;
        if (i9 != 0) {
            i8 |= 384;
        } else if ((i2 & 896) == 0) {
            i8 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            if ((i4 & 1533916891) != 306783378 && (i8 & 731) == 146 && to.F()) {
                to.V();
                z7 = z;
                c1823Rn15 = c1823Rn12;
                interfaceC0439Ef05 = interfaceC0439Ef0;
            } else {
                to.X();
                if ((i & 1) != 0 || to.D()) {
                    boolean z8 = i7 == 0 ? false : z;
                    if ((i3 & 512) == 0) {
                        c1823Rn13 = C1823Rn1.c;
                        i4 &= -1879048193;
                    } else {
                        c1823Rn13 = c1823Rn12;
                    }
                    if (i9 == 0) {
                        z3 = z8;
                        c1823Rn14 = c1823Rn13;
                        interfaceC0439Ef02 = null;
                    } else {
                        interfaceC0439Ef02 = interfaceC0439Ef0;
                        z3 = z8;
                        c1823Rn14 = c1823Rn13;
                    }
                } else {
                    to.V();
                    if ((i3 & 512) != 0) {
                        i4 &= -1879048193;
                    }
                    z3 = z;
                    c1823Rn14 = c1823Rn12;
                    interfaceC0439Ef02 = interfaceC0439Ef0;
                }
                to.s();
                Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
                to.b0(1596423927);
                g = to.g(context);
                Q = to.Q();
                obj = OO.a;
                if (!g || Q == obj) {
                    Q = new C0160Bn1(context);
                    to.l0(Q);
                }
                C0160Bn1 c0160Bn1 = (C0160Bn1) Q;
                to.r(false);
                to.b0(1596438177);
                int i10 = i4 & 14;
                z4 = i10 != 4;
                Q2 = to.Q();
                if (!z4 || Q2 == obj) {
                    Q2 = AbstractC5321kQ2.i(enumC0576Fn1.b(YP2.a(context)), YP2.b(context));
                    to.l0(Q2);
                }
                AbstractC0472En1 abstractC0472En1 = (AbstractC0472En1) Q2;
                k = AbstractC2628Zg2.k(1596442278, to, false);
                if (k == obj) {
                    k = new C0056An1();
                    to.l0(k);
                }
                C0056An1 c0056An1 = (C0056An1) k;
                k2 = AbstractC2628Zg2.k(1596443597, to, false);
                if (k2 == obj) {
                    k2 = new C0264Cn1();
                    to.l0(k2);
                }
                C0264Cn1 c0264Cn1 = (C0264Cn1) k2;
                to.r(false);
                to.b0(1596445236);
                z5 = (i4 & 112) != 32;
                Q3 = to.Q();
                if (!z5 || Q3 == obj) {
                    Q3 = AbstractC6140ni.z(str.toUpperCase(Locale.ROOT).toCharArray());
                    to.l0(Q3);
                }
                String str2 = (String) Q3;
                to.r(false);
                to.b0(-331360201);
                String g3 = p13.g(R.string.shell_orb_mic_muted, to);
                String g4 = p13.g(R.string.shell_orb_connecting, to);
                String g5 = p13.g(R.string.shell_orb_listening, to);
                String g6 = p13.g(R.string.shell_orb_speaking, to);
                String g7 = p13.g(R.string.shell_orb_tap_to_retry, to);
                String g8 = p13.g(R.string.shell_orb_idle, to);
                String g9 = p13.g(R.string.shell_orb_mic_off, to);
                String g10 = p13.g(R.string.shell_orb_kicker, to);
                int i11 = i8;
                to.b0(-1622855959);
                g2 = to.g(g3) | to.g(g4) | to.g(g5) | to.g(g6) | to.g(g7) | to.g(g8) | to.g(g9) | to.g(g10);
                interfaceC0439Ef03 = interfaceC0439Ef02;
                Q4 = to.Q();
                if (!g2 || Q4 == obj) {
                    Q4 = new C8911yn1(g3, g4, g5, g6, g7, g8, g9, g10);
                    to.l0(Q4);
                }
                C8911yn1 c8911yn1 = (C8911yn1) Q4;
                to.r(false);
                to.r(false);
                to.b0(1596462601);
                z6 = i10 != 4;
                Q5 = to.Q();
                if (!z6 || Q5 == obj) {
                    Q5 = enumC0576Fn1.b(YP2.a(context));
                    to.l0(Q5);
                }
                EnumC0576Fn1 enumC0576Fn12 = (EnumC0576Fn1) Q5;
                k3 = AbstractC2628Zg2.k(1596464966, to, false);
                Object obj2 = k3;
                if (k3 == obj) {
                    ?? obj3 = new Object();
                    obj3.a = -1L;
                    obj3.b = -1L;
                    to.l0(obj3);
                    obj2 = obj3;
                }
                C9161zn1 c9161zn1 = (C9161zn1) obj2;
                k4 = AbstractC2628Zg2.k(1596466419, to, false);
                if (k4 == obj) {
                    k4 = JT2.k(0.0f);
                    to.l0(k4);
                }
                C2559Yp1 c2559Yp1 = (C2559Yp1) k4;
                to.r(false);
                int i12 = ((enumC0576Fn12.R < 0 && enumC0576Fn12 != EnumC0576Fn1.HUD_RED) || !(enumC5732m41 == EnumC5732m41.N || enumC5732m41 == EnumC5732m41.R)) ? 16 : 33;
                AbstractC6793qJ2.f(Integer.valueOf(enumC0576Fn12.O), Integer.valueOf(i12), new C1407Nn1(c9161zn1, i12, c2559Yp1, enumC0576Fn12, null), to);
                to.b0(1596485172);
                if (interfaceC0439Ef03 == null) {
                    d = interfaceC0216Cb1;
                    interfaceC0439Ef04 = interfaceC0439Ef03;
                } else {
                    to.b0(1596487638);
                    Object Q6 = to.Q();
                    if (Q6 == obj) {
                        Q6 = AbstractC6454oy.b(to);
                    }
                    C7121rd1 c7121rd1 = (C7121rd1) Q6;
                    to.r(false);
                    to.b0(1596489946);
                    boolean z9 = (i11 & 896) == 256;
                    Object Q7 = to.Q();
                    if (z9 || Q7 == obj) {
                        interfaceC0439Ef04 = interfaceC0439Ef03;
                        Q7 = new D4(interfaceC0439Ef04, 12);
                        to.l0(Q7);
                    } else {
                        interfaceC0439Ef04 = interfaceC0439Ef03;
                    }
                    to.r(false);
                    d = a.d(interfaceC0216Cb1, c7121rd1, null, false, null, null, (InterfaceC0439Ef0) Q7, 28);
                }
                to.r(false);
                FY2.a(d, new C1511On1(c0056An1, f, z3, enumC5732m41, j, j2, enumC1719Qn1, str2, c8911yn1, z2, c1823Rn14, c0795Hq0, c0264Cn1, c2559Yp1, abstractC0472En1, c0160Bn1), to, 0);
                interfaceC0439Ef05 = interfaceC0439Ef04;
                z7 = z3;
                c1823Rn15 = c1823Rn14;
            }
            v = to.v();
            if (v != null) {
                v.d = new C1615Pn1(enumC0576Fn1, str, enumC5732m41, f, j, j2, z7, enumC1719Qn1, z2, c1823Rn15, c0795Hq0, interfaceC0216Cb1, interfaceC0439Ef05, i, i2, i3);
                return;
            }
            return;
        }
        if ((i4 & 1533916891) != 306783378) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        if (i7 == 0) {
        }
        if ((i3 & 512) == 0) {
        }
        if (i9 == 0) {
        }
        to.s();
        Context context2 = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(1596423927);
        g = to.g(context2);
        Q = to.Q();
        obj = OO.a;
        if (!g) {
        }
        Q = new C0160Bn1(context2);
        to.l0(Q);
        C0160Bn1 c0160Bn12 = (C0160Bn1) Q;
        to.r(false);
        to.b0(1596438177);
        int i102 = i4 & 14;
        if (i102 != 4) {
        }
        Q2 = to.Q();
        if (!z4) {
        }
        Q2 = AbstractC5321kQ2.i(enumC0576Fn1.b(YP2.a(context2)), YP2.b(context2));
        to.l0(Q2);
        AbstractC0472En1 abstractC0472En12 = (AbstractC0472En1) Q2;
        k = AbstractC2628Zg2.k(1596442278, to, false);
        if (k == obj) {
        }
        C0056An1 c0056An12 = (C0056An1) k;
        k2 = AbstractC2628Zg2.k(1596443597, to, false);
        if (k2 == obj) {
        }
        C0264Cn1 c0264Cn12 = (C0264Cn1) k2;
        to.r(false);
        to.b0(1596445236);
        if ((i4 & 112) != 32) {
        }
        Q3 = to.Q();
        if (!z5) {
        }
        Q3 = AbstractC6140ni.z(str.toUpperCase(Locale.ROOT).toCharArray());
        to.l0(Q3);
        String str22 = (String) Q3;
        to.r(false);
        to.b0(-331360201);
        String g32 = p13.g(R.string.shell_orb_mic_muted, to);
        String g42 = p13.g(R.string.shell_orb_connecting, to);
        String g52 = p13.g(R.string.shell_orb_listening, to);
        String g62 = p13.g(R.string.shell_orb_speaking, to);
        String g72 = p13.g(R.string.shell_orb_tap_to_retry, to);
        String g82 = p13.g(R.string.shell_orb_idle, to);
        String g92 = p13.g(R.string.shell_orb_mic_off, to);
        String g102 = p13.g(R.string.shell_orb_kicker, to);
        int i112 = i8;
        to.b0(-1622855959);
        g2 = to.g(g32) | to.g(g42) | to.g(g52) | to.g(g62) | to.g(g72) | to.g(g82) | to.g(g92) | to.g(g102);
        interfaceC0439Ef03 = interfaceC0439Ef02;
        Q4 = to.Q();
        if (!g2) {
        }
        Q4 = new C8911yn1(g32, g42, g52, g62, g72, g82, g92, g102);
        to.l0(Q4);
        C8911yn1 c8911yn12 = (C8911yn1) Q4;
        to.r(false);
        to.r(false);
        to.b0(1596462601);
        if (i102 != 4) {
        }
        Q5 = to.Q();
        if (!z6) {
        }
        Q5 = enumC0576Fn1.b(YP2.a(context2));
        to.l0(Q5);
        EnumC0576Fn1 enumC0576Fn122 = (EnumC0576Fn1) Q5;
        k3 = AbstractC2628Zg2.k(1596464966, to, false);
        Object obj22 = k3;
        if (k3 == obj) {
        }
        C9161zn1 c9161zn12 = (C9161zn1) obj22;
        k4 = AbstractC2628Zg2.k(1596466419, to, false);
        if (k4 == obj) {
        }
        C2559Yp1 c2559Yp12 = (C2559Yp1) k4;
        to.r(false);
        if (enumC0576Fn122.R < 0) {
            AbstractC6793qJ2.f(Integer.valueOf(enumC0576Fn122.O), Integer.valueOf(i12), new C1407Nn1(c9161zn12, i12, c2559Yp12, enumC0576Fn122, null), to);
            to.b0(1596485172);
            if (interfaceC0439Ef03 == null) {
            }
            to.r(false);
            FY2.a(d, new C1511On1(c0056An12, f, z3, enumC5732m41, j, j2, enumC1719Qn1, str22, c8911yn12, z2, c1823Rn14, c0795Hq0, c0264Cn12, c2559Yp12, abstractC0472En12, c0160Bn12), to, 0);
            interfaceC0439Ef05 = interfaceC0439Ef04;
            z7 = z3;
            c1823Rn15 = c1823Rn14;
            v = to.v();
            if (v != null) {
            }
        }
        AbstractC6793qJ2.f(Integer.valueOf(enumC0576Fn122.O), Integer.valueOf(i12), new C1407Nn1(c9161zn12, i12, c2559Yp12, enumC0576Fn122, null), to);
        to.b0(1596485172);
        if (interfaceC0439Ef03 == null) {
        }
        to.r(false);
        FY2.a(d, new C1511On1(c0056An12, f, z3, enumC5732m41, j, j2, enumC1719Qn1, str22, c8911yn12, z2, c1823Rn14, c0795Hq0, c0264Cn12, c2559Yp12, abstractC0472En12, c0160Bn12), to, 0);
        interfaceC0439Ef05 = interfaceC0439Ef04;
        z7 = z3;
        c1823Rn15 = c1823Rn14;
        v = to.v();
        if (v != null) {
        }
    }

    public static final InterfaceC1367Nd1 b(InterfaceC1047Kb0 interfaceC1047Kb0, Object obj, TO to, int i) {
        InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) to.l(AbstractC7048rL0.a);
        return c(interfaceC1047Kb0, obj, interfaceC9036zI0.f(), EnumC6037nI0.Q, F30.N, to, 8 | (i & 112));
    }

    public static final InterfaceC1367Nd1 c(InterfaceC1047Kb0 interfaceC1047Kb0, Object obj, BI0 bi0, EnumC6037nI0 enumC6037nI0, InterfaceC5580lT interfaceC5580lT, TO to, int i) {
        Object[] objArr = {interfaceC1047Kb0, bi0, enumC6037nI0, interfaceC5580lT};
        boolean i2 = ((((i & 7168) ^ 3072) > 2048 && to.g(enumC6037nI0)) || (i & 3072) == 2048) | to.i(bi0) | to.i(interfaceC5580lT) | to.i(interfaceC1047Kb0);
        Object Q = to.Q();
        if (i2 || Q == OO.a) {
            Q = new C1670Qb0(bi0, enumC6037nI0, interfaceC5580lT, interfaceC1047Kb0, null);
            to.l0(Q);
        }
        return AbstractC6217o03.l(obj, objArr, (InterfaceC0959Jf0) Q, to);
    }

    public static final InterfaceC1367Nd1 d(K92 k92, TO to) {
        InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) to.l(AbstractC7048rL0.a);
        return c(k92, k92.getValue(), interfaceC9036zI0.f(), EnumC6037nI0.Q, F30.N, to, 8);
    }

    public static ArrayList h(String str) {
        if (str == null) {
            str = "";
        }
        List d0 = AbstractC1564Pa2.d0(str, new char[]{':'}, 0, 6);
        ArrayList arrayList = new ArrayList(UK.t(d0, 10));
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            AbstractC8195vw.w((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    public static final C8911yn1 j(Context context) {
        return new C8911yn1(AbstractC8320wQ2.h(context, R.string.shell_orb_mic_muted, new Object[0]), AbstractC8320wQ2.h(context, R.string.shell_orb_connecting, new Object[0]), AbstractC8320wQ2.h(context, R.string.shell_orb_listening, new Object[0]), AbstractC8320wQ2.h(context, R.string.shell_orb_speaking, new Object[0]), AbstractC8320wQ2.h(context, R.string.shell_orb_tap_to_retry, new Object[0]), AbstractC8320wQ2.h(context, R.string.shell_orb_idle, new Object[0]), AbstractC8320wQ2.h(context, R.string.shell_orb_mic_off, new Object[0]), AbstractC8320wQ2.h(context, R.string.shell_orb_kicker, new Object[0]));
    }

    public static String k(String str, String str2, String str3) {
        ArrayList h = h(str);
        ArrayList arrayList = new ArrayList();
        Iterator it = h.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str4 = (String) next;
            if (!AbstractC2396Xa2.o(str4, str2) && !AbstractC2396Xa2.o(str4, str3)) {
                arrayList.add(next);
            }
        }
        return SK.R(SK.e0(str2, arrayList), ":", null, null, null, 62);
    }

    public static String l(String str, String str2, String str3) {
        ArrayList h = h(str);
        ArrayList arrayList = new ArrayList();
        Iterator it = h.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str4 = (String) next;
            if (!AbstractC2396Xa2.o(str4, str2) && !AbstractC2396Xa2.o(str4, str3)) {
                arrayList.add(next);
            }
        }
        return SK.R(arrayList, ":", null, null, null, 62);
    }

    public abstract Typeface e(Context context, C1886Sd0 c1886Sd0, Resources resources, int i);

    public abstract Typeface f(Context context, C3871ee0[] c3871ee0Arr, int i);

    public Typeface g(Context context, Resources resources, int i, String str, int i2) {
        File k = AbstractC7070rQ2.k(context);
        if (k == null) {
            return null;
        }
        try {
            if (AbstractC7070rQ2.g(k, resources, i)) {
                return Typeface.createFromFile(k.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            k.delete();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Yr0, java.lang.Object] */
    public C3871ee0 i(C3871ee0[] c3871ee0Arr, int i) {
        ?? obj = new Object();
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        C3871ee0 c3871ee0 = null;
        int i3 = Reader.READ_DONE;
        for (C3871ee0 c3871ee02 : c3871ee0Arr) {
            int abs = (Math.abs(obj.t(c3871ee02) - i2) * 2) + (obj.v(c3871ee02) == z ? 0 : 1);
            if (c3871ee0 == null || i3 > abs) {
                c3871ee0 = c3871ee02;
                i3 = abs;
            }
        }
        return c3871ee0;
    }
}
