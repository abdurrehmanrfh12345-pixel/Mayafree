package defpackage;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: l02, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5466l02 {
    public static final C9169zp1 a;

    static {
        float f = 14;
        float f2 = 8;
        a = new C9169zp1(f, f2, f, f2);
    }

    public static final void a(C8105vZ1 c8105vZ1, KZ1 kz1, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, TO to, int i) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        to.d0(42720681);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        to.b0(964168770);
        Object Q2 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q2 == c0767Hj0) {
            Q2 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(Q2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) Q2;
        Object k = AbstractC2628Zg2.k(964171158, to, false);
        if (k == c0767Hj0) {
            k = AbstractC6217o03.g(C6606pZ1.a, c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(964174186, to, false);
        if (k2 == c0767Hj0) {
            k2 = AbstractC5717m03.i(0);
            to.l0(k2);
        }
        C2663Zp1 c2663Zp1 = (C2663Zp1) k2;
        Object k3 = AbstractC2628Zg2.k(964176011, to, false);
        if (k3 == c0767Hj0) {
            k3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k3;
        Object k4 = AbstractC2628Zg2.k(964177922, to, false);
        if (k4 == c0767Hj0) {
            k4 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k4;
        Object k5 = AbstractC2628Zg2.k(964180395, to, false);
        if (k5 == c0767Hj0) {
            k5 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k5);
        }
        InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k5;
        to.r(false);
        AbstractC6793qJ2.f((C5856mZ1) interfaceC1367Nd13.getValue(), Integer.valueOf(c2663Zp1.h()), new UZ1(context, kz1, c8105vZ1, interfaceC1367Nd14, interfaceC1367Nd13, null), to);
        AS as = (AS) interfaceC7329sT;
        AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(426544113, to, new C5476l3(interfaceC0439Ef0, 22)), null, AbstractC1416Np2.o(-521507853, to, new C7225s3(interfaceC1367Nd13, 27)), null, AbstractC1416Np2.o(-1469559819, to, new C7225s3(interfaceC1367Nd13, 28)), AbstractC1416Np2.o(-1943585802, to, new C7818uQ0(c8105vZ1, interfaceC1367Nd14, c2663Zp1, interfaceC1367Nd13, context, as, interfaceC1367Nd15, kz1, interfaceC1367Nd16)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, ((i >> 6) & 14) | 1772592, 0, 16276);
        C5856mZ1 c5856mZ1 = (C5856mZ1) interfaceC1367Nd16.getValue();
        if (c5856mZ1 != null) {
            to.b0(1367012174);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj0) {
                interfaceC1367Nd1 = interfaceC1367Nd16;
                interfaceC1367Nd12 = interfaceC1367Nd17;
                Q3 = new C3131bh(interfaceC1367Nd12, interfaceC1367Nd1, 13);
                to.l0(Q3);
            } else {
                interfaceC1367Nd1 = interfaceC1367Nd16;
                interfaceC1367Nd12 = interfaceC1367Nd17;
            }
            to.r(false);
            AbstractC7578tS2.a((InterfaceC0439Ef0) Q3, AbstractC1416Np2.o(-12404046, to, new C8044vK0(as, interfaceC1367Nd12, context, kz1, c8105vZ1, c5856mZ1, interfaceC0439Ef02, interfaceC1367Nd1, interfaceC1367Nd13, c2663Zp1, 2)), null, AbstractC1416Np2.o(-260372240, to, new C5976n3(interfaceC1367Nd1, interfaceC1367Nd12, 2)), null, WN.z, AbstractC1416Np2.o(1515159117, to, new RM1(c5856mZ1, 3)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, 1772598, 0, 16276);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new L8((Object) c8105vZ1, (Object) kz1, interfaceC0439Ef0, (InterfaceC0751Hf0) interfaceC0439Ef02, i, 17);
        }
    }

    public static final void b(boolean z, C5802mM c5802mM, TO to, int i, int i2) {
        int i3;
        boolean z2;
        to.d0(1772717603);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (to.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.i(c5802mM) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
            z2 = z;
        } else {
            z2 = i4 != 0 ? false : z;
            C1589Ph.a.a();
            AbstractC6028nG.f(d.d(C9113zb1.b, 1.0f), AbstractC6304oM1.b(16), HY2.a(C1589Ph.c().h, to), null, null, AbstractC1416Np2.o(1199924887, to, new C5115jc(z2, c5802mM, 5)), to, 196614);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8159vn(z2, c5802mM, i, i2, 3);
        }
    }

    public static final void c(C8605xZ1 c8605xZ1, boolean z, GR0 gr0, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        to.d0(-1300728965);
        b(false, AbstractC1416Np2.o(-1435463501, to, new C2665Zq(c8605xZ1.a, c8605xZ1, gr0, z, interfaceC0439Ef0)), to, 48, 1);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6746q8(c8605xZ1, z, gr0, interfaceC0439Ef0, i, 9);
        }
    }

    public static final void d(C8105vZ1 c8105vZ1, YZ1 yz1, YZ1 yz12, VZ1 vz1, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, TO to, int i) {
        int i2;
        to.d0(-1514912153);
        if ((i & 14) == 0) {
            i2 = (to.g(c8105vZ1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(yz1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(yz12) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(vz1) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= to.i(interfaceC0439Ef02) ? 131072 : 65536;
        }
        if ((i2 & 374491) == 74898 && to.F()) {
            to.V();
        } else {
            b(true, AbstractC1416Np2.o(-76812753, to, new C4021fF(c8105vZ1, (Context) to.l(AndroidCompositionLocals_androidKt.b), yz1, interfaceC0439Ef0, yz12, vz1, interfaceC0439Ef02)), to, 54, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5226k3(c8105vZ1, yz1, yz12, vz1, interfaceC0439Ef0, interfaceC0439Ef02, i, 12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0670  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x07ca  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0868  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x08af  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x07d3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0673  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(List list, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        int i2;
        Context context;
        C9113zb1 c9113zb1;
        C2663Zp1 c2663Zp1;
        InterfaceC7329sT interfaceC7329sT;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        InterfaceC1367Nd1 interfaceC1367Nd14;
        Object obj;
        int i3;
        int i4;
        int i5;
        C9113zb1 c9113zb12;
        InterfaceC1367Nd1 interfaceC1367Nd15;
        boolean z;
        boolean z2;
        int i6;
        int i7;
        ArrayList arrayList;
        InterfaceC1367Nd1 interfaceC1367Nd16;
        char c;
        int i8;
        FI fi;
        String str;
        boolean z3;
        String str2;
        String str3;
        boolean z4;
        boolean z5;
        C8105vZ1 c8105vZ1;
        InterfaceC1367Nd1 interfaceC1367Nd17;
        Object obj2;
        int i9;
        TO to2;
        int i10;
        boolean z6;
        C8105vZ1 c8105vZ12;
        C5276kF1 v;
        to.d0(-1975797043);
        Context context2 = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        Object Q = to.Q();
        Object obj3 = OO.a;
        if (Q == obj3) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT2 = ((C3810eP) Q).N;
        to.b0(-837188120);
        Object Q2 = to.Q();
        if (Q2 == obj3) {
            Q2 = new KZ1(context2);
            to.l0(Q2);
        }
        KZ1 kz1 = (KZ1) Q2;
        Object k = AbstractC2628Zg2.k(-837186390, to, false);
        if (k == obj3) {
            k = new JK(context2);
            to.l0(k);
        }
        JK jk = (JK) k;
        Object k2 = AbstractC2628Zg2.k(-837184660, to, false);
        C8855yZ1 c8855yZ1 = C8855yZ1.a;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (k2 == obj3) {
            k2 = AbstractC6217o03.g(c8855yZ1, c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(-837181880, to, false);
        if (k3 == obj3) {
            k3 = AbstractC5717m03.i(0);
            to.l0(k3);
        }
        C2663Zp1 c2663Zp12 = (C2663Zp1) k3;
        Object k4 = AbstractC2628Zg2.k(-837180087, to, false);
        if (k4 == obj3) {
            k4 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) k4;
        to.r(false);
        InterfaceC1367Nd1 b = AbstractC6217o03.b(TZ1.b, to);
        to.b0(-837176746);
        Object Q3 = to.Q();
        if (Q3 == obj3) {
            Q3 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(Q3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) Q3;
        Object k5 = AbstractC2628Zg2.k(-837174502, to, false);
        if (k5 == obj3) {
            k5 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k5);
        }
        InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) k5;
        Object k6 = AbstractC2628Zg2.k(-837172215, to, false);
        if (k6 == obj3) {
            k6 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k6);
        }
        InterfaceC1367Nd1 interfaceC1367Nd112 = (InterfaceC1367Nd1) k6;
        Object k7 = AbstractC2628Zg2.k(-837170406, to, false);
        if (k7 == obj3) {
            k7 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k7);
        }
        InterfaceC1367Nd1 interfaceC1367Nd113 = (InterfaceC1367Nd1) k7;
        to.r(false);
        String g = p13.g(R.string.toolsui_sites_no_browser, to);
        String g2 = p13.g(R.string.toolsui_sites_link_copied, to);
        InterfaceC1367Nd1 interfaceC1367Nd114 = interfaceC1367Nd111;
        AbstractC6793qJ2.e(to, new C2960b02(kz1, interfaceC1367Nd19, interfaceC1367Nd18, null), Integer.valueOf(c2663Zp12.h()));
        OZ1 oz1 = (OZ1) b.getValue();
        to.b0(-837146378);
        boolean g3 = to.g(b) | ((((i & 112) ^ 48) > 32 && to.g(interfaceC0439Ef0)) || (i & 48) == 32);
        Object Q4 = to.Q();
        if (g3 || Q4 == obj3) {
            Q4 = new C3210c02(interfaceC0439Ef0, b, c2663Zp12, null);
            to.l0(Q4);
        }
        to.r(false);
        AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q4, oz1);
        InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) to.l(AbstractC7048rL0.a);
        AbstractC6793qJ2.b(interfaceC9036zI0, new C4466h1(interfaceC9036zI0, c2663Zp12, 3), to);
        String h = p13.h(R.string.toolsui_sites_intro, new Object[]{"getmaya.cloud"}, to);
        C1589Ph c1589Ph = C1589Ph.a;
        c1589Ph.a();
        AbstractC2020Tk2.b(h, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
        C9113zb1 c9113zb13 = C9113zb1.b;
        OZ1 oz12 = (OZ1) AbstractC4244g8.i(c9113zb13, 14, to, b);
        if (oz12 instanceof NZ1) {
            to.b0(-180958196);
            b(false, AbstractC1416Np2.o(-778944131, to, new RM1((NZ1) oz12, 4)), to, 48, 1);
            AbstractC8216w03.a(to, d.f(c9113zb13, 12));
            to.r(false);
            interfaceC1367Nd1 = b;
        } else if (oz12 instanceof LZ1) {
            to.b0(-180390834);
            interfaceC1367Nd1 = b;
            b(false, AbstractC1416Np2.o(-822023578, to, new ZX((LZ1) oz12, context2, g, g2, interfaceC1367Nd18, 7)), to, 48, 1);
            AbstractC8216w03.a(to, d.f(c9113zb13, 12));
            to.r(false);
        } else {
            interfaceC1367Nd1 = b;
            if (TX2.b(oz12, MZ1.a)) {
                to.b0(-837044117);
                to.r(false);
            } else {
                to.b0(-178554053);
                to.r(false);
            }
        }
        BZ1 bz1 = (BZ1) interfaceC1367Nd18.getValue();
        if (TX2.b(bz1, c8855yZ1)) {
            to.b0(-837040325);
            i2 = 0;
            b(false, WN.e, to, 48, 1);
            to.r(false);
        } else {
            i2 = 0;
            if (TX2.b(bz1, C9105zZ1.a)) {
                to.b0(-837034285);
                b(false, WN.f, to, 48, 1);
                to.r(false);
            } else {
                if (bz1 instanceof C8355wZ1) {
                    to.b0(-837021170);
                    b(false, AbstractC1416Np2.o(-1399644164, to, new C3711e02((C8355wZ1) bz1, c2663Zp12, interfaceC1367Nd19, i2)), to, 48, 1);
                    to.r(false);
                } else {
                    int i11 = 1;
                    if (!(bz1 instanceof AZ1)) {
                        if (bz1 instanceof C8605xZ1) {
                            to.b0(-176836808);
                            C8605xZ1 c8605xZ1 = (C8605xZ1) bz1;
                            boolean booleanValue = ((Boolean) interfaceC1367Nd19.getValue()).booleanValue();
                            GR0 gr0 = new GR0(context2, (C8605xZ1) bz1, g, 26);
                            to.b0(-836985549);
                            Object Q5 = to.Q();
                            if (Q5 == obj3) {
                                Q5 = new C3962f02(1, c2663Zp12);
                                to.l0(Q5);
                            }
                            to.r(false);
                            String str4 = g;
                            interfaceC7329sT = interfaceC7329sT2;
                            Context context3 = context2;
                            String str5 = g2;
                            interfaceC1367Nd13 = interfaceC1367Nd110;
                            interfaceC1367Nd12 = interfaceC1367Nd113;
                            c(c8605xZ1, booleanValue, gr0, (InterfaceC0439Ef0) Q5, to, 3080);
                            String h2 = IB0.h(c9113zb13, 16, to, R.string.toolsui_sites_online_now, to);
                            c1589Ph.a();
                            Object obj4 = obj3;
                            InterfaceC1367Nd1 interfaceC1367Nd115 = interfaceC1367Nd114;
                            AbstractC2020Tk2.b(h2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to, 0, 0, 65530);
                            float f = 8;
                            AbstractC8216w03.a(to, d.f(c9113zb13, f));
                            List list2 = c8605xZ1.c;
                            if (list2 == null) {
                                to.b0(-836975245);
                                i5 = 0;
                                b(false, AbstractC1416Np2.o(-216489294, to, new HI(1, interfaceC1367Nd19, c2663Zp12)), to, 48, 1);
                                to.r(false);
                            } else {
                                i5 = 0;
                                if (list2.isEmpty()) {
                                    to.b0(-836960559);
                                    String f2 = TX2.b(c8605xZ1.a.a, "active") ? AT0.f(to, -836959334, R.string.toolsui_sites_nothing_pick, to, false) : AT0.f(to, -836956875, R.string.toolsui_sites_nothing, to, false);
                                    c1589Ph.a();
                                    AbstractC2020Tk2.b(f2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
                                    to.r(false);
                                } else {
                                    int i12 = 1;
                                    to.b0(-175668976);
                                    Iterator it = list2.iterator();
                                    while (it.hasNext()) {
                                        C8105vZ1 c8105vZ13 = (C8105vZ1) it.next();
                                        String str6 = str4;
                                        Context context4 = context3;
                                        YZ1 yz1 = new YZ1(context4, c8105vZ13, str6, i5);
                                        C2663Zp1 c2663Zp13 = c2663Zp12;
                                        String str7 = str5;
                                        YZ1 yz12 = new YZ1(context4, c8105vZ13, str7, i12);
                                        VZ1 vz1 = new VZ1(i12, context4, c8105vZ13);
                                        to.b0(-646056326);
                                        boolean g4 = to.g(c8105vZ13);
                                        Object Q6 = to.Q();
                                        if (g4 || Q6 == obj4) {
                                            c9113zb12 = c9113zb13;
                                            interfaceC1367Nd15 = interfaceC1367Nd12;
                                            z = false;
                                            Q6 = new ZZ1(c8105vZ13, interfaceC1367Nd15, 0);
                                            to.l0(Q6);
                                        } else {
                                            c9113zb12 = c9113zb13;
                                            interfaceC1367Nd15 = interfaceC1367Nd12;
                                            z = false;
                                        }
                                        InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) Q6;
                                        to.r(z);
                                        to.b0(-646054437);
                                        boolean g5 = to.g(c8105vZ13);
                                        InterfaceC1367Nd1 interfaceC1367Nd116 = interfaceC1367Nd15;
                                        Object Q7 = to.Q();
                                        if (g5 || Q7 == obj4) {
                                            Q7 = new ZZ1(c8105vZ13, interfaceC1367Nd115, 1);
                                            to.l0(Q7);
                                        }
                                        to.r(false);
                                        interfaceC1367Nd12 = interfaceC1367Nd116;
                                        C9113zb1 c9113zb14 = c9113zb12;
                                        d(c8105vZ13, yz1, yz12, vz1, interfaceC0439Ef02, (InterfaceC0439Ef0) Q7, to, 0);
                                        AbstractC8216w03.a(to, d.f(c9113zb14, f));
                                        obj4 = obj4;
                                        c9113zb13 = c9113zb14;
                                        context3 = context4;
                                        str4 = str6;
                                        i5 = 0;
                                        str5 = str7;
                                        it = it;
                                        interfaceC1367Nd1 = interfaceC1367Nd1;
                                        c2663Zp12 = c2663Zp13;
                                        interfaceC1367Nd115 = interfaceC1367Nd115;
                                        i12 = 1;
                                    }
                                    interfaceC1367Nd114 = interfaceC1367Nd115;
                                    boolean z7 = i5;
                                    obj = obj4;
                                    c9113zb1 = c9113zb13;
                                    c2663Zp1 = c2663Zp12;
                                    interfaceC1367Nd14 = interfaceC1367Nd1;
                                    context = context3;
                                    to.r(z7);
                                    z2 = z7;
                                    to.r(z2);
                                    i3 = z2;
                                }
                            }
                            interfaceC1367Nd114 = interfaceC1367Nd115;
                            z2 = i5;
                            obj = obj4;
                            c9113zb1 = c9113zb13;
                            c2663Zp1 = c2663Zp12;
                            interfaceC1367Nd14 = interfaceC1367Nd1;
                            context = context3;
                            to.r(z2);
                            i3 = z2;
                        } else {
                            context = context2;
                            c9113zb1 = c9113zb13;
                            c2663Zp1 = c2663Zp12;
                            interfaceC7329sT = interfaceC7329sT2;
                            interfaceC1367Nd12 = interfaceC1367Nd113;
                            interfaceC1367Nd13 = interfaceC1367Nd110;
                            interfaceC1367Nd14 = interfaceC1367Nd1;
                            obj = obj3;
                            i3 = 0;
                            to.b0(-175075109);
                            to.r(false);
                        }
                        i4 = 16;
                        i7 = i3;
                        String h3 = IB0.h(c9113zb1, i4, to, R.string.toolsui_sites_put_online, to);
                        C1589Ph.a.a();
                        C9113zb1 c9113zb15 = c9113zb1;
                        boolean z8 = i7;
                        InterfaceC1367Nd1 interfaceC1367Nd117 = interfaceC1367Nd114;
                        Context context5 = context;
                        AbstractC2020Tk2.b(h3, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to, 0, 0, 65530);
                        float f3 = 8;
                        AbstractC8216w03.a(to, d.f(c9113zb15, f3));
                        arrayList = new ArrayList();
                        for (Object obj5 : list) {
                            if (((FI) obj5).c()) {
                                arrayList.add(obj5);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            to.b0(-174785414);
                            String g6 = p13.g(R.string.toolsui_sites_no_web, to);
                            C1589Ph.a.a();
                            AbstractC2020Tk2.b(g6, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
                            to.r(z8);
                            interfaceC1367Nd16 = interfaceC1367Nd13;
                            i8 = 12;
                            c = '0';
                        } else {
                            to.b0(-174587045);
                            boolean z9 = ((OZ1) interfaceC1367Nd14.getValue()) instanceof NZ1;
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                InterfaceC1367Nd1 interfaceC1367Nd118 = interfaceC1367Nd13;
                                b(z8, AbstractC1416Np2.o(-919233154, to, new C0567Fl0(z9, (FI) it2.next(), interfaceC1367Nd118)), to, 48, 1);
                                AbstractC8216w03.a(to, d.f(c9113zb15, f3));
                                interfaceC1367Nd13 = interfaceC1367Nd118;
                            }
                            interfaceC1367Nd16 = interfaceC1367Nd13;
                            c = '0';
                            to.r(z8);
                            i8 = 12;
                        }
                        fi = (FI) AbstractC4244g8.i(c9113zb15, i8, to, interfaceC1367Nd16);
                        to.b0(-836870809);
                        if (fi == null) {
                            z5 = z8;
                        } else {
                            to.b0(-645990622);
                            boolean g7 = to.g(fi.a);
                            Object Q8 = to.Q();
                            String str8 = fi.j;
                            if (g7 || Q8 == obj) {
                                if (AbstractC2396Xa2.p(str8)) {
                                    C6534pH1 c6534pH1 = CZ1.a;
                                    Set set = W51.a;
                                    str = W51.g(fi.b);
                                } else {
                                    str = str8;
                                }
                                Q8 = AbstractC6217o03.g(str, c7562tO2);
                                to.l0(Q8);
                            }
                            InterfaceC1367Nd1 interfaceC1367Nd119 = (InterfaceC1367Nd1) Q8;
                            to.r(z8);
                            C6534pH1 c6534pH12 = CZ1.a;
                            String g8 = W51.g((String) interfaceC1367Nd119.getValue());
                            if (g8.length() == 0) {
                                str2 = "Use English letters and numbers, like riya-portfolio.";
                                z3 = true;
                            } else {
                                if (g8.length() < 3) {
                                    str3 = "At least 3 characters.";
                                } else if (g8.length() <= 30) {
                                    int i13 = z8;
                                    while (true) {
                                        if (i13 >= g8.length()) {
                                            z3 = true;
                                            str2 = "It needs at least one letter.";
                                            break;
                                        }
                                        char charAt = g8.charAt(i13);
                                        if ((c > charAt || charAt >= ':') && charAt != '-') {
                                            z3 = true;
                                            str2 = null;
                                            break;
                                        }
                                        i13++;
                                    }
                                } else {
                                    str3 = "At most 30 characters.";
                                }
                                str2 = str3;
                                z3 = true;
                            }
                            BZ1 bz12 = (BZ1) interfaceC1367Nd18.getValue();
                            C8605xZ1 c8605xZ12 = bz12 instanceof C8605xZ1 ? (C8605xZ1) bz12 : null;
                            Collection collection = c8605xZ12 != null ? c8605xZ12.c : null;
                            if (collection == null) {
                                collection = H30.N;
                            }
                            if (!g8.equals(str8) && !collection.isEmpty()) {
                                Iterator it3 = collection.iterator();
                                while (it3.hasNext()) {
                                    if (TX2.b(((C8105vZ1) it3.next()).a, g8)) {
                                        z4 = z3;
                                        break;
                                    }
                                }
                            }
                            z4 = z8;
                            to.b0(-645977317);
                            Object Q9 = to.Q();
                            if (Q9 == obj) {
                                Q9 = new C6348oX1(interfaceC1367Nd16, 5);
                                to.l0(Q9);
                            }
                            to.r(z8);
                            InterfaceC1367Nd1 interfaceC1367Nd120 = interfaceC1367Nd16;
                            AbstractC7578tS2.a((InterfaceC0439Ef0) Q9, AbstractC1416Np2.o(-416406780, to, new ZX(str2, context5, fi, g8, interfaceC1367Nd120, 6)), null, AbstractC1416Np2.o(-2141015102, to, new C7225s3(interfaceC1367Nd120, 29)), null, AbstractC1416Np2.o(429343872, to, new SH(fi, 2)), AbstractC1416Np2.o(-432960289, to, new C2561Yq(interfaceC1367Nd119, str2, g8, z4)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, 1772598, 0, 16276);
                            z5 = false;
                        }
                        to.r(z5);
                        c8105vZ1 = (C8105vZ1) interfaceC1367Nd117.getValue();
                        to.b0(-836780278);
                        if (c8105vZ1 == null) {
                            obj2 = obj;
                            to2 = to;
                            z6 = false;
                            i10 = 8;
                            i9 = 3;
                        } else {
                            to.b0(-645898294);
                            Object Q10 = to.Q();
                            if (Q10 == obj) {
                                interfaceC1367Nd17 = interfaceC1367Nd112;
                                Q10 = new C3131bh(interfaceC1367Nd17, interfaceC1367Nd117, 14);
                                to.l0(Q10);
                            } else {
                                interfaceC1367Nd17 = interfaceC1367Nd112;
                            }
                            to.r(false);
                            obj2 = obj;
                            i9 = 3;
                            to2 = to;
                            i10 = 8;
                            AbstractC7578tS2.a((InterfaceC0439Ef0) Q10, AbstractC1416Np2.o(-97474362, to, new C7818uQ0((AS) interfaceC7329sT, interfaceC1367Nd17, context5, kz1, jk, c8105vZ1, interfaceC0439Ef0, interfaceC1367Nd117, c2663Zp1)), null, AbstractC1416Np2.o(247353800, to, new C5976n3(interfaceC1367Nd117, interfaceC1367Nd17, i9)), null, WN.n, AbstractC1416Np2.o(764596043, to, new C0176Br1(6, c8105vZ1, context5)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, 1772598, 0, 16276);
                            z6 = false;
                        }
                        to2.r(z6);
                        c8105vZ12 = (C8105vZ1) interfaceC1367Nd12.getValue();
                        if (c8105vZ12 != null) {
                            to2.b0(-645836390);
                            Object Q11 = to.Q();
                            Object obj6 = obj2;
                            if (Q11 == obj6) {
                                Q11 = new C6348oX1(interfaceC1367Nd12, i10);
                                to2.l0(Q11);
                            }
                            InterfaceC0439Ef0 interfaceC0439Ef03 = (InterfaceC0439Ef0) Q11;
                            Object k8 = AbstractC2628Zg2.k(-645832174, to2, z6);
                            if (k8 == obj6) {
                                k8 = new C4635hh(28, c2663Zp1);
                                to2.l0(k8);
                            }
                            to2.r(z6);
                            a(c8105vZ12, kz1, interfaceC0439Ef03, (InterfaceC0439Ef0) k8, to, 3520);
                        }
                        v = to.v();
                        if (v != null) {
                            v.d = new C5176jr0(list, interfaceC0439Ef0, i, i9);
                            return;
                        }
                        return;
                    }
                    to.b0(-837005368);
                    b(false, AbstractC1416Np2.o(2085835675, to, new C3711e02((AZ1) bz1, c2663Zp12, interfaceC1367Nd19, i11)), to, 48, 1);
                    to.r(false);
                }
                c9113zb1 = c9113zb13;
                c2663Zp1 = c2663Zp12;
                i4 = 16;
                interfaceC7329sT = interfaceC7329sT2;
                interfaceC1367Nd12 = interfaceC1367Nd113;
                interfaceC1367Nd13 = interfaceC1367Nd110;
                interfaceC1367Nd14 = interfaceC1367Nd1;
                obj = obj3;
                i6 = 0;
                context = context2;
                i7 = i6;
                String h32 = IB0.h(c9113zb1, i4, to, R.string.toolsui_sites_put_online, to);
                C1589Ph.a.a();
                C9113zb1 c9113zb152 = c9113zb1;
                boolean z82 = i7;
                InterfaceC1367Nd1 interfaceC1367Nd1172 = interfaceC1367Nd114;
                Context context52 = context;
                AbstractC2020Tk2.b(h32, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to, 0, 0, 65530);
                float f32 = 8;
                AbstractC8216w03.a(to, d.f(c9113zb152, f32));
                arrayList = new ArrayList();
                while (r2.hasNext()) {
                }
                if (arrayList.isEmpty()) {
                }
                fi = (FI) AbstractC4244g8.i(c9113zb152, i8, to, interfaceC1367Nd16);
                to.b0(-836870809);
                if (fi == null) {
                }
                to.r(z5);
                c8105vZ1 = (C8105vZ1) interfaceC1367Nd1172.getValue();
                to.b0(-836780278);
                if (c8105vZ1 == null) {
                }
                to2.r(z6);
                c8105vZ12 = (C8105vZ1) interfaceC1367Nd12.getValue();
                if (c8105vZ12 != null) {
                }
                v = to.v();
                if (v != null) {
                }
            }
        }
        c9113zb1 = c9113zb13;
        c2663Zp1 = c2663Zp12;
        i6 = i2;
        i4 = 16;
        interfaceC7329sT = interfaceC7329sT2;
        interfaceC1367Nd12 = interfaceC1367Nd113;
        interfaceC1367Nd13 = interfaceC1367Nd110;
        interfaceC1367Nd14 = interfaceC1367Nd1;
        obj = obj3;
        context = context2;
        i7 = i6;
        String h322 = IB0.h(c9113zb1, i4, to, R.string.toolsui_sites_put_online, to);
        C1589Ph.a.a();
        C9113zb1 c9113zb1522 = c9113zb1;
        boolean z822 = i7;
        InterfaceC1367Nd1 interfaceC1367Nd11722 = interfaceC1367Nd114;
        Context context522 = context;
        AbstractC2020Tk2.b(h322, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to, 0, 0, 65530);
        float f322 = 8;
        AbstractC8216w03.a(to, d.f(c9113zb1522, f322));
        arrayList = new ArrayList();
        while (r2.hasNext()) {
        }
        if (arrayList.isEmpty()) {
        }
        fi = (FI) AbstractC4244g8.i(c9113zb1522, i8, to, interfaceC1367Nd16);
        to.b0(-836870809);
        if (fi == null) {
        }
        to.r(z5);
        c8105vZ1 = (C8105vZ1) interfaceC1367Nd11722.getValue();
        to.b0(-836780278);
        if (c8105vZ1 == null) {
        }
        to2.r(z6);
        c8105vZ12 = (C8105vZ1) interfaceC1367Nd12.getValue();
        if (c8105vZ12 != null) {
        }
        v = to.v();
        if (v != null) {
        }
    }

    public static final void f(int i, C2663Zp1 c2663Zp1) {
        c2663Zp1.i(i);
    }

    public static final void g(Context context, String str) {
        Toast.makeText(context, str, 0).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable h(Context context, KZ1 kz1, String str, String str2, CS cs) {
        DS ds;
        int i;
        HZ1 hz1;
        if (cs instanceof C4213g02) {
            C4213g02 c4213g02 = (C4213g02) cs;
            int i2 = c4213g02.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4213g02.U = i2 - Integer.MIN_VALUE;
                ds = c4213g02;
                C4213g02 c4213g022 = ds;
                Object obj = c4213g022.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4213g022.U;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str2)) {
                        return new C1727Qp1(Boolean.FALSE, AbstractC8320wQ2.h(context, R.string.toolsui_sites_no_collection, new Object[0]));
                    }
                    c4213g022.Q = context;
                    c4213g022.R = str;
                    c4213g022.S = str2;
                    c4213g022.U = 1;
                    obj = KZ1.b(kz1, str, "clear", str2, c4213g022, 24);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = c4213g022.S;
                    str = c4213g022.R;
                    context = c4213g022.Q;
                    LX2.c(obj);
                }
                hz1 = (HZ1) obj;
                if (!(hz1 instanceof EZ1)) {
                    JSONObject jSONObject = ((EZ1) hz1).a;
                    C6534pH1 c6534pH1 = CZ1.a;
                    Integer valueOf = jSONObject.optBoolean("success", false) ? Integer.valueOf(jSONObject.optInt("removed", 0)) : null;
                    File file = W5.a;
                    String m = m(str2);
                    int intValue = valueOf != null ? valueOf.intValue() : -1;
                    StringBuilder o = AbstractC8195vw.o("SITES ui data name=", str, " op=clear collection=", m, " removed=");
                    o.append(intValue);
                    W5.c(o.toString());
                    return valueOf == null ? new C1727Qp1(Boolean.FALSE, CZ1.b(jSONObject)) : new C1727Qp1(Boolean.TRUE, AbstractC8320wQ2.h(context, R.string.toolsui_sites_deleted_n, AbstractC8320wQ2.g(context, R.plurals.toolsui_sites_entries, valueOf.intValue(), valueOf.toString())));
                }
                if (hz1 instanceof FZ1) {
                    Boolean bool = Boolean.FALSE;
                    C6534pH1 c6534pH12 = CZ1.a;
                    return new C1727Qp1(bool, CZ1.a(AbstractC4244g8.s(((FZ1) hz1).a), false));
                }
                if (hz1 instanceof GZ1) {
                    Boolean bool2 = Boolean.FALSE;
                    C6534pH1 c6534pH13 = CZ1.a;
                    return new C1727Qp1(bool2, ((GZ1) hz1).a ? "The answer could not be trusted because this phone's date or time is wrong. Set the time to automatic and try again." : "Something answered that could not prove it was Maya's server. Try another network.");
                }
                if (TX2.b(hz1, DZ1.a)) {
                    return new C1727Qp1(Boolean.FALSE, AbstractC8320wQ2.h(context, R.string.toolsui_sites_no_key, new Object[0]));
                }
                throw new RuntimeException();
            }
        }
        ds = new DS(cs);
        C4213g02 c4213g0222 = ds;
        Object obj2 = c4213g0222.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4213g0222.U;
        if (i != 0) {
        }
        hz1 = (HZ1) obj2;
        if (!(hz1 instanceof EZ1)) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object i(KZ1 kz1, CS cs) {
        DS ds;
        int i;
        HZ1 hz1;
        ArrayList arrayList;
        ArrayList arrayList2;
        C8105vZ1 c8105vZ1;
        if (cs instanceof C4464h02) {
            C4464h02 c4464h02 = (C4464h02) cs;
            int i2 = c4464h02.R;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4464h02.R = i2 - Integer.MIN_VALUE;
                ds = c4464h02;
                C4464h02 c4464h022 = ds;
                Object obj = c4464h022.Q;
                Object obj2 = EnumC7579tT.N;
                i = c4464h022.R;
                if (i != 0) {
                    LX2.c(obj);
                    c4464h022.R = 1;
                    obj = kz1.a("status", 25000L, RU1.T, c4464h022);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                hz1 = (HZ1) obj;
                if (hz1 instanceof EZ1) {
                    if (TX2.b(hz1, DZ1.a)) {
                        return C9105zZ1.a;
                    }
                    if (hz1 instanceof FZ1) {
                        C6534pH1 c6534pH1 = CZ1.a;
                        return new C8355wZ1(CZ1.a(AbstractC4244g8.s(((FZ1) hz1).a), false));
                    }
                    if (!(hz1 instanceof GZ1)) {
                        throw new RuntimeException();
                    }
                    C6534pH1 c6534pH12 = CZ1.a;
                    return new C8355wZ1(((GZ1) hz1).a ? "The answer could not be trusted because this phone's date or time is wrong. Set the time to automatic and try again." : "Something answered that could not prove it was Maya's server. Try another network.");
                }
                C6534pH1 c6534pH13 = CZ1.a;
                JSONObject jSONObject = ((EZ1) hz1).a;
                if (!jSONObject.optBoolean("success", false)) {
                    return new AZ1(CZ1.d(W51.d(jSONObject)).c);
                }
                JSONObject optJSONObject = jSONObject.optJSONObject("plan");
                U51 c = AbstractC3717e13.c(optJSONObject);
                if (c == null) {
                    return new AZ1("The server's answer had no plan in it.");
                }
                JSONArray optJSONArray = jSONObject.isNull("sites") ? null : jSONObject.optJSONArray("sites");
                if (optJSONArray != null) {
                    C9204zy0 v = BU2.v(0, optJSONArray.length());
                    ArrayList arrayList3 = new ArrayList();
                    C8954yy0 it = v.iterator();
                    while (it.P) {
                        JSONObject optJSONObject2 = optJSONArray.optJSONObject(it.a());
                        if (optJSONObject2 != null) {
                            arrayList3.add(optJSONObject2);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        JSONObject jSONObject2 = (JSONObject) it2.next();
                        String optString = jSONObject2.optString("name");
                        if (AbstractC2396Xa2.p(optString)) {
                            arrayList2 = arrayList4;
                            c8105vZ1 = null;
                        } else {
                            String optString2 = jSONObject2.optString("url");
                            if (AbstractC2396Xa2.p(optString2)) {
                                optString2 = W51.i(optString);
                            }
                            String str = optString2;
                            String optString3 = jSONObject2.optString("title");
                            String optString4 = jSONObject2.optString("status", "live");
                            String optString5 = jSONObject2.optString("status_reason");
                            arrayList2 = arrayList4;
                            long optLong = jSONObject2.optLong("bytes", 0L);
                            C6534pH1 c6534pH14 = CZ1.a;
                            c8105vZ1 = new C8105vZ1(optString, str, optString3, optString4, optString5, optLong, CZ1.e(jSONObject2.optDouble("updated_at", 0.0d)), jSONObject2.optLong("db_bytes", 0L), jSONObject2.optInt("db_docs", 0));
                        }
                        arrayList4 = arrayList2;
                        if (c8105vZ1 != null) {
                            arrayList4.add(c8105vZ1);
                        }
                    }
                    arrayList = arrayList4;
                } else {
                    arrayList = null;
                }
                return new C8605xZ1(c, CZ1.e(optJSONObject != null ? optJSONObject.optDouble("expires_at", 0.0d) : 0.0d), arrayList, jSONObject.optBoolean("blocked", false), jSONObject.optString("blocked_reason"));
            }
        }
        ds = new DS(cs);
        C4464h02 c4464h0222 = ds;
        Object obj3 = c4464h0222.Q;
        Object obj22 = EnumC7579tT.N;
        i = c4464h0222.R;
        if (i != 0) {
        }
        hz1 = (HZ1) obj3;
        if (hz1 instanceof EZ1) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:139:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* JADX WARN: Type inference failed for: r0v35, types: [H30] */
    /* JADX WARN: Type inference failed for: r0v39, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v53, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v3, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [int] */
    /* JADX WARN: Type inference failed for: r14v0, types: [CS, i02, DS] */
    /* JADX WARN: Type inference failed for: r1v32, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r27v0, types: [KZ1, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object j(Context context, KZ1 kz1, String str, String str2, String str3, CS cs) {
        DS ds;
        Object obj;
        int i;
        boolean z;
        boolean z2;
        int i2;
        String str4;
        String str5;
        int i3;
        boolean z3;
        HZ1 hz1;
        ?? r10;
        boolean z4;
        C6356oZ1 c6356oZ1;
        String str6;
        C5856mZ1 c5856mZ1;
        long j;
        Object c6106nZ1;
        Iterator it;
        List singletonList;
        Context context2 = context;
        if (cs instanceof C4715i02) {
            C4715i02 c4715i02 = (C4715i02) cs;
            int i4 = c4715i02.V;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c4715i02.V = i4 - Integer.MIN_VALUE;
                ds = c4715i02;
                ?? r14 = ds;
                Object obj2 = r14.U;
                obj = EnumC7579tT.N;
                i = r14.V;
                if (i != 0) {
                    LX2.c(obj2);
                    int i5 = str2.length() > 0 ? 1 : 0;
                    if (i5 != 0) {
                        r14.Q = context2;
                        r14.R = str;
                        r14.S = str2;
                        r14.T = i5;
                        r14.V = 1;
                        kz1.getClass();
                        z = true;
                        i3 = i5;
                        z3 = false;
                        obj2 = kz1.a("data", 25000L, new C7297sL(str, 30, "list", str2, str3), r14);
                        if (obj2 != obj) {
                            str4 = str;
                            str5 = str2;
                            hz1 = (HZ1) obj2;
                            r10 = z3;
                        }
                    } else {
                        z = true;
                        int i6 = i5;
                        r14.Q = context2;
                        r14.R = str;
                        r14.S = str2;
                        r14.T = i6;
                        r14.V = 2;
                        z2 = false;
                        i2 = i6;
                        obj2 = KZ1.b(kz1, str, "collections", null, r14, 28);
                        if (obj2 != obj) {
                            str4 = str;
                            str5 = str2;
                            hz1 = (HZ1) obj2;
                            i3 = i2;
                            r10 = z2;
                        }
                    }
                    return obj;
                }
                if (i == 1) {
                    int i7 = r14.T;
                    str5 = r14.S;
                    str4 = r14.R;
                    Context context3 = r14.Q;
                    LX2.c(obj2);
                    i3 = i7;
                    context2 = context3;
                    z = true;
                    z3 = false;
                    hz1 = (HZ1) obj2;
                    r10 = z3;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i8 = r14.T;
                    str5 = r14.S;
                    str4 = r14.R;
                    Context context4 = r14.Q;
                    LX2.c(obj2);
                    z = true;
                    z2 = false;
                    i2 = i8;
                    context2 = context4;
                    hz1 = (HZ1) obj2;
                    i3 = i2;
                    r10 = z2;
                }
                if (!(hz1 instanceof EZ1)) {
                    ?? r0 = H30.N;
                    double d = 0.0d;
                    if (i3 != 0) {
                        C6534pH1 c6534pH1 = CZ1.a;
                        ?? r1 = ((EZ1) hz1).a;
                        if (r1.optBoolean("success", r10)) {
                            JSONArray optJSONArray = r1.optJSONArray("items");
                            if (optJSONArray != null) {
                                C9204zy0 v = BU2.v(r10, optJSONArray.length());
                                ArrayList arrayList = new ArrayList();
                                C8954yy0 it2 = v.iterator();
                                while (it2.P) {
                                    JSONObject optJSONObject = optJSONArray.optJSONObject(it2.a());
                                    if (optJSONObject != null) {
                                        arrayList.add(optJSONObject);
                                    }
                                }
                                int i9 = 10;
                                r0 = new ArrayList(UK.t(arrayList, 10));
                                Iterator it3 = arrayList.iterator();
                                while (it3.hasNext()) {
                                    JSONObject jSONObject = (JSONObject) it3.next();
                                    String optString = jSONObject.optString("id");
                                    C6534pH1 c6534pH12 = CZ1.a;
                                    long e = CZ1.e(jSONObject.optDouble("created", d));
                                    Object opt = jSONObject.opt("data");
                                    if (opt == null || opt.equals(JSONObject.NULL)) {
                                        it = it3;
                                        singletonList = Collections.singletonList("(empty)");
                                    } else {
                                        if (opt instanceof JSONObject) {
                                            JSONObject jSONObject2 = (JSONObject) opt;
                                            List j0 = SK.j0(XT1.m(XT1.d(jSONObject2.keys())));
                                            if (j0.isEmpty()) {
                                                singletonList = Collections.singletonList("(empty)");
                                            } else {
                                                List<String> l0 = SK.l0(j0, 12);
                                                it = it3;
                                                ArrayList arrayList2 = new ArrayList(UK.t(l0, i9));
                                                for (String str7 : l0) {
                                                    arrayList2.add(CZ1.f(60, str7) + ": " + CZ1.f(240, jSONObject2.opt(str7)));
                                                    jSONObject2 = jSONObject2;
                                                }
                                                singletonList = j0.size() > 12 ? SK.e0("+ " + (j0.size() - 12) + " more fields", arrayList2) : arrayList2;
                                            }
                                        } else {
                                            singletonList = Collections.singletonList(CZ1.f(240, opt));
                                        }
                                        it = it3;
                                    }
                                    r0.add(new C7855uZ1(e, optString, singletonList));
                                    it3 = it;
                                    i9 = 10;
                                    d = 0.0d;
                                }
                            }
                            c6106nZ1 = new C7105rZ1(str5, r1.optString("next"), r0);
                        } else {
                            c6106nZ1 = new C6856qZ1(CZ1.b(r1));
                        }
                    } else {
                        C6534pH1 c6534pH13 = CZ1.a;
                        JSONObject jSONObject3 = ((EZ1) hz1).a;
                        if (jSONObject3.optBoolean("success", false)) {
                            JSONArray optJSONArray2 = jSONObject3.optJSONArray("collections");
                            long j2 = 0;
                            if (optJSONArray2 != null) {
                                C9204zy0 v2 = BU2.v(0, optJSONArray2.length());
                                ArrayList arrayList3 = new ArrayList();
                                C8954yy0 it4 = v2.iterator();
                                while (it4.P) {
                                    JSONObject optJSONObject2 = optJSONArray2.optJSONObject(it4.a());
                                    if (optJSONObject2 != null) {
                                        arrayList3.add(optJSONObject2);
                                    }
                                }
                                r0 = new ArrayList();
                                Iterator it5 = arrayList3.iterator();
                                while (it5.hasNext()) {
                                    JSONObject jSONObject4 = (JSONObject) it5.next();
                                    String optString2 = jSONObject4.optString("name");
                                    if (AbstractC2396Xa2.p(optString2)) {
                                        c5856mZ1 = null;
                                    } else {
                                        int optInt = jSONObject4.optInt("docs", 0);
                                        long optLong = jSONObject4.optLong("bytes", j2);
                                        C6534pH1 c6534pH14 = CZ1.a;
                                        c5856mZ1 = new C5856mZ1(optInt, optLong, CZ1.e(jSONObject4.optDouble("last", 0.0d)), optString2, jSONObject4.optBoolean("private", AbstractC2396Xa2.u(optString2, "private_", false)));
                                    }
                                    if (c5856mZ1 != null) {
                                        r0.add(c5856mZ1);
                                    }
                                    j2 = 0;
                                }
                            }
                            List list = r0;
                            JSONObject optJSONObject3 = jSONObject3.optJSONObject("usage");
                            if (optJSONObject3 != null) {
                                j = optJSONObject3.optLong("bytes", 0L);
                            } else {
                                Iterator it6 = list.iterator();
                                long j3 = 0;
                                while (it6.hasNext()) {
                                    j3 += ((C5856mZ1) it6.next()).c;
                                }
                                j = j3;
                            }
                            c6106nZ1 = new C6106nZ1(list, j, jSONObject3.optLong("quota_bytes", 0L));
                        } else {
                            c6106nZ1 = new C6856qZ1(CZ1.b(jSONObject3));
                        }
                    }
                    obj = c6106nZ1;
                } else {
                    if (!TX2.b(hz1, DZ1.a)) {
                        if (hz1 instanceof FZ1) {
                            C6534pH1 c6534pH15 = CZ1.a;
                            z4 = false;
                            c6356oZ1 = new C6356oZ1(CZ1.a(AbstractC4244g8.s(((FZ1) hz1).a), false));
                        } else {
                            z4 = false;
                            if (!(hz1 instanceof GZ1)) {
                                throw new RuntimeException();
                            }
                            C6534pH1 c6534pH16 = CZ1.a;
                            c6356oZ1 = new C6356oZ1(((GZ1) hz1).a ? "The answer could not be trusted because this phone's date or time is wrong. Set the time to automatic and try again." : "Something answered that could not prove it was Maya's server. Try another network.");
                        }
                        obj = c6356oZ1;
                        File file = W5.a;
                        String concat = i3 != 0 ? "list collection=".concat(m(str5)) : "collections";
                        if (obj instanceof C6106nZ1) {
                            List list2 = ((C6106nZ1) obj).a;
                            int size = list2.size();
                            Iterator it7 = list2.iterator();
                            ?? r13 = z4;
                            while (it7.hasNext()) {
                                r13 += ((C5856mZ1) it7.next()).b;
                            }
                            str6 = AbstractC3637di0.k(size, r13, "collections=", " entries=");
                        } else if (obj instanceof C7105rZ1) {
                            C7105rZ1 c7105rZ1 = (C7105rZ1) obj;
                            str6 = "rows=" + c7105rZ1.b.size() + " more=" + (c7105rZ1.c.length() > 0 ? z : z4);
                        } else if (obj instanceof C6356oZ1) {
                            str6 = "result=could_not_ask";
                        } else if (obj instanceof C6856qZ1) {
                            str6 = "result=refused";
                        } else {
                            if (!obj.equals(C6606pZ1.a)) {
                                throw new RuntimeException();
                            }
                            str6 = "result=none";
                        }
                        AbstractC8195vw.y(AbstractC8195vw.o("SITES ui data name=", str4, " op=", concat, " "), str6);
                        return obj;
                    }
                    obj = new C6856qZ1(AbstractC8320wQ2.h(context2, R.string.toolsui_sites_no_key, new Object[0]));
                }
                z4 = false;
                File file2 = W5.a;
                if (i3 != 0) {
                }
                if (obj instanceof C6106nZ1) {
                }
                AbstractC8195vw.y(AbstractC8195vw.o("SITES ui data name=", str4, " op=", concat, " "), str6);
                return obj;
            }
        }
        ds = new DS(cs);
        ?? r142 = ds;
        Object obj22 = r142.U;
        obj = EnumC7579tT.N;
        i = r142.V;
        if (i != 0) {
        }
        if (!(hz1 instanceof EZ1)) {
        }
        z4 = false;
        File file22 = W5.a;
        if (i3 != 0) {
        }
        if (obj instanceof C6106nZ1) {
        }
        AbstractC8195vw.y(AbstractC8195vw.o("SITES ui data name=", str4, " op=", concat, " "), str6);
        return obj;
    }

    public static final boolean k(Context context, String str) {
        Object rk1;
        try {
            MV0 mv0 = MV0.a;
            MV0.k(context, str);
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return !(rk1 instanceof RK1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object l(Context context, KZ1 kz1, JK jk, String str, CS cs) {
        C4964j02 c4964j02;
        int i;
        HZ1 hz1;
        String str2;
        if (cs instanceof C4964j02) {
            C4964j02 c4964j022 = (C4964j02) cs;
            int i2 = c4964j022.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4964j022.U = i2 - Integer.MIN_VALUE;
                c4964j02 = c4964j022;
                Object obj = c4964j02.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4964j02.U;
                if (i != 0) {
                    LX2.c(obj);
                    c4964j02.Q = context;
                    c4964j02.R = jk;
                    c4964j02.S = str;
                    c4964j02.U = 1;
                    kz1.getClass();
                    obj = kz1.a("delete", 25000L, new C3334cV0(str, 26), c4964j02);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        context = c4964j02.Q;
                        LX2.c(obj);
                        return AbstractC8320wQ2.h(context, R.string.toolsui_sites_taken_offline, new Object[0]);
                    }
                    str = c4964j02.S;
                    jk = c4964j02.R;
                    context = c4964j02.Q;
                    LX2.c(obj);
                }
                hz1 = (HZ1) obj;
                if (!(hz1 instanceof EZ1)) {
                    JSONObject jSONObject = ((EZ1) hz1).a;
                    boolean optBoolean = jSONObject.optBoolean("success", false);
                    File file = W5.a;
                    String optString = jSONObject.optString("error");
                    if (AbstractC2396Xa2.p(optString)) {
                        optString = "-";
                    }
                    W5.c("SITES ui offline name=" + str + " done=" + optBoolean + " error=" + ((Object) optString));
                    if (optBoolean) {
                        LV lv = AbstractC7349sY.b;
                        C5215k02 c5215k02 = new C5215k02(jk, str, null);
                        c4964j02.Q = context;
                        c4964j02.R = null;
                        c4964j02.S = null;
                        c4964j02.U = 2;
                        if (KX2.h(lv, c5215k02, c4964j02) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        return AbstractC8320wQ2.h(context, R.string.toolsui_sites_taken_offline, new Object[0]);
                    }
                    if (TX2.b(jSONObject.optString("error"), "not_found")) {
                        str2 = AbstractC8320wQ2.h(context, R.string.toolsui_sites_gone, new Object[0]);
                    } else {
                        C6534pH1 c6534pH1 = CZ1.a;
                        str2 = CZ1.d(W51.d(jSONObject)).b;
                    }
                } else {
                    if (hz1 instanceof FZ1) {
                        C6534pH1 c6534pH12 = CZ1.a;
                        return CZ1.a(AbstractC4244g8.s(((FZ1) hz1).a), false);
                    }
                    if (!(hz1 instanceof GZ1)) {
                        if (TX2.b(hz1, DZ1.a)) {
                            return AbstractC8320wQ2.h(context, R.string.toolsui_sites_no_key, new Object[0]);
                        }
                        throw new RuntimeException();
                    }
                    C6534pH1 c6534pH13 = CZ1.a;
                    str2 = ((GZ1) hz1).a ? "The answer could not be trusted because this phone's date or time is wrong. Set the time to automatic and try again." : "Something answered that could not prove it was Maya's server. Try another network.";
                }
                return str2;
            }
        }
        c4964j02 = new DS(cs);
        Object obj2 = c4964j02.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4964j02.U;
        if (i != 0) {
        }
        hz1 = (HZ1) obj2;
        if (!(hz1 instanceof EZ1)) {
        }
        return str2;
    }

    public static final String m(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (('a' <= charAt && charAt < '{') || (('A' <= charAt && charAt < '[') || (('0' <= charAt && charAt < ':') || charAt == '_' || charAt == '-'))) {
                sb.append(charAt);
            }
        }
        return AbstractC1564Pa2.p0(40, sb.toString());
    }
}
