package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.util.DisplayMetrics;
import android.view.Display;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaNotificationListener;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class FU2 {
    public static volatile boolean a;

    public static final void a(int i, TO to) {
        boolean z;
        boolean z2;
        Object valueOf;
        C2356Wq2 c2356Wq2;
        W7 w7;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        C9113zb1 c9113zb1;
        Object rk1;
        to.d0(-188483465);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(-507318860);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = C6648pk.b.G(context);
                to.l0(Q);
            }
            C6648pk c6648pk = (C6648pk) Q;
            Object k = AbstractC2628Zg2.k(-507317028, to, false);
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(Boolean.valueOf(c6648pk.f()), c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(-507314877, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(Boolean.valueOf(c6648pk.a.getBoolean("only_asleep", true)), c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(-507312645, to, false);
            if (k3 == c0767Hj0) {
                k3 = AbstractC6217o03.g(c6648pk.p(), c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(-507310463, to, false);
            if (k4 == c0767Hj0) {
                k4 = AbstractC6217o03.g(c6648pk.h(), c7562tO2);
                to.l0(k4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
            Object k5 = AbstractC2628Zg2.k(-507308351, to, false);
            if (k5 == c0767Hj0) {
                k5 = AbstractC6217o03.g(c6648pk.g(), c7562tO2);
                to.l0(k5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k5;
            Object k6 = AbstractC2628Zg2.k(-507306191, to, false);
            if (k6 == c0767Hj0) {
                k6 = AbstractC6217o03.g(SK.R(C6648pk.d(c6648pk.a.getString("allow", null)), ", ", null, null, null, 62), c7562tO2);
                to.l0(k6);
            }
            InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k6;
            Object k7 = AbstractC2628Zg2.k(-507303535, to, false);
            if (k7 == c0767Hj0) {
                k7 = AbstractC6217o03.g(SK.R(c6648pk.a(), ", ", null, null, null, 62), c7562tO2);
                to.l0(k7);
            }
            InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k7;
            Object k8 = AbstractC2628Zg2.k(-507300968, to, false);
            if (k8 == c0767Hj0) {
                k8 = AbstractC6217o03.g(c6648pk.i(), c7562tO2);
                to.l0(k8);
            }
            InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) k8;
            Object k9 = AbstractC2628Zg2.k(-507293858, to, false);
            if (k9 == c0767Hj0) {
                c6648pk.m();
                k9 = AbstractC6217o03.g(Integer.valueOf(c6648pk.a.getInt("total_today", 0)), c7562tO2);
                to.l0(k9);
            }
            InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) k9;
            Object k10 = AbstractC2628Zg2.k(-507289483, to, false);
            if (k10 == c0767Hj0) {
                C0562Fk c0562Fk = C0562Fk.a;
                C5496l8 c5496l8 = C5496l8.a;
                C5496l8.i(context);
                try {
                    rk1 = C0767Hj0.s(6, context, false);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                Z5 z5 = rk1 instanceof Z5 ? (Z5) rk1 : null;
                k10 = z5 != null ? new C8147vk(EnumC7647tk.AGENTIC, z5.a.a.c) : new C8147vk(EnumC7647tk.HELPER, "");
                to.l0(k10);
            }
            C8147vk c8147vk = (C8147vk) k10;
            to.r(false);
            InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
            boolean z3 = C1310Mp0.z(context);
            InterfaceC1367Nd1 b = AbstractC6217o03.b(C5496l8.c, to);
            AbstractC3925er2 abstractC3925er2 = (AbstractC3925er2) b.getValue();
            to.b0(-507272792);
            boolean g = to.g(abstractC3925er2);
            Object Q2 = to.Q();
            if (g || Q2 == c0767Hj0) {
                AbstractC3925er2 abstractC3925er22 = (AbstractC3925er2) b.getValue();
                C3424cr2 c3424cr2 = abstractC3925er22 instanceof C3424cr2 ? (C3424cr2) abstractC3925er22 : null;
                if (c3424cr2 == null || (c2356Wq2 = c3424cr2.a) == null || (w7 = c2356Wq2.a) == null) {
                    z = false;
                    z2 = c6648pk.a.getBoolean("support_granted", false);
                } else {
                    z2 = w7.e;
                    z = false;
                }
                valueOf = Boolean.valueOf(z2);
                to.l0(valueOf);
            } else {
                valueOf = Q2;
                z = false;
            }
            boolean booleanValue = ((Boolean) valueOf).booleanValue();
            to.r(z);
            AbstractC6793qJ2.e(to, new C4396gk(context, null), C0589Fq2.a);
            AbstractC5106jZ2.a(p13.g(R.string.settings_safety_autoreply_disclosure, to), null, EnumC2685Zv.O, to, 384, 2);
            C9113zb1 c9113zb12 = C9113zb1.b;
            float f = X51.d;
            AbstractC8216w03.a(to, d.f(c9113zb12, f));
            to.b0(-507261474);
            if (z3) {
                interfaceC1367Nd1 = interfaceC1367Nd18;
            } else {
                interfaceC1367Nd1 = interfaceC1367Nd18;
                AbstractC5106jZ2.a(p13.g(R.string.settings_safety_autoreply_notif_off, to), null, EnumC2685Zv.P, to, 384, 2);
                AbstractC8216w03.a(to, d.f(c9113zb12, f));
            }
            to.r(false);
            InterfaceC1367Nd1 interfaceC1367Nd111 = interfaceC1367Nd1;
            AbstractC5106jZ2.k(M03.p(), p13.g(R.string.settings_safety_autoreply_title, to), null, p13.g(R.string.settings_safety_autoreply_subtitle, to), 0L, null, false, "messages.autoreply", AbstractC1416Np2.o(-1917536010, to, new C8225w3(interfaceC1367Nd12, c6648pk, interfaceC1367Nd13, interfaceC1367Nd14, 3)), to, 113246208, 116);
            to.b0(-507172860);
            if (booleanValue) {
                c9113zb1 = c9113zb12;
                g(c6648pk, c8147vk, (AbstractC3925er2) AbstractC4244g8.i(c9113zb1, 20, to, b), to, 56);
            } else {
                c9113zb1 = c9113zb12;
            }
            to.r(false);
            float f2 = 20;
            AbstractC8216w03.a(to, d.f(c9113zb1, f2));
            C9113zb1 c9113zb13 = c9113zb1;
            AbstractC5106jZ2.k(MN2.b(), p13.g(R.string.settings_safety_autoreply_how_title, to), null, p13.g(R.string.settings_safety_autoreply_how_subtitle, to), 0L, null, false, "autoreply.how", AbstractC1416Np2.o(622192557, to, new C8225w3(c8147vk, interfaceC1367Nd15, c6648pk, interfaceC1367Nd16, 4)), to, 113246208, 116);
            AbstractC8216w03.a(to, d.f(c9113zb13, f2));
            AbstractC5106jZ2.k(M03.O(), p13.g(R.string.settings_safety_autoreply_chats_title, to), null, p13.g(R.string.settings_safety_autoreply_chats_subtitle, to), 0L, null, false, "autoreply.chats", AbstractC1416Np2.o(236825774, to, new C4897ik(interfaceC1367Nd17, c6648pk, interfaceC1367Nd111, 0)), to, 113246208, 116);
            AbstractC8216w03.a(to, d.f(c9113zb13, f2));
            AbstractC5106jZ2.k(M03.P(), p13.g(R.string.settings_safety_autoreply_log_title, to), null, p13.h(R.string.settings_safety_autoreply_log_subtitle, new Object[]{String.valueOf(((Number) interfaceC1367Nd110.getValue()).intValue()), String.valueOf(((EnumC6148nk) interfaceC1367Nd14.getValue()).O), String.valueOf(((EnumC6148nk) interfaceC1367Nd14.getValue()).P)}, to), 0L, null, false, "autoreply.log", AbstractC1416Np2.o(-148541009, to, new C4897ik(interfaceC1367Nd19, c6648pk, interfaceC1367Nd110, 1)), to, 113246208, 116);
            AbstractC5106jZ2.a(IB0.h(c9113zb13, f2, to, R.string.settings_safety_autoreply_built_in_note, to), null, null, to, 0, 6);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7211s(i, 9);
        }
    }

    public static final void b(long j, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(68759823);
        if ((i & 14) == 0) {
            i2 = i | (to.f(j) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            float f = 14;
            HR2.a(a.e(d.d(C9113zb1.b, 1.0f), false, null, null, interfaceC0439Ef0, 7), j, 18, new C9169zp1(f, f, f, f), AbstractC8059vO.s, to, ((i2 << 3) & 112) | 28032, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new L40(i, 2, j, interfaceC0439Ef0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x07a4  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x092e  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0952  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0991  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0980  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x067b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(IW1 iw1, C3233c6 c3233c6, int i, C8758yB0 c8758yB0, TO to, int i2) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        int i3;
        Context context;
        EnumC2336Wl2 enumC2336Wl2;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        String str;
        Object obj;
        String str2;
        String j;
        Object obj2;
        C9113zb1 c9113zb1;
        Object obj3;
        IW1 iw12;
        boolean z;
        int i4;
        Object obj4;
        C7266sD0 g;
        char c;
        boolean z2;
        boolean z3;
        C9113zb1 c9113zb12;
        C1727Qp1 c1727Qp1;
        boolean e;
        List list;
        Object obj5;
        int i5;
        int i6;
        C1727Qp1 c1727Qp12;
        Object obj6;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        Object obj7;
        InterfaceC1367Nd1 interfaceC1367Nd14;
        C9113zb1 c9113zb13;
        boolean z4;
        int i7;
        InterfaceC1367Nd1 interfaceC1367Nd15;
        to.d0(-497705363);
        int i8 = (i2 & 14) == 0 ? (to.g(iw1) ? 4 : 2) | i2 : i2;
        if ((i2 & 112) == 0) {
            i8 |= to.g(c3233c6) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i8 |= to.e(i) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((57344 & i2) == 0) {
            i8 |= to.i(c8758yB0) ? 16384 : 8192;
        }
        int i9 = i8;
        if ((41691 & i9) == 8338 && to.F()) {
            to.V();
        } else {
            Context context2 = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Object Q = to.Q();
            Object obj8 = OO.a;
            Object obj9 = Q;
            if (Q == obj8) {
                obj9 = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) obj9).N;
            C6675pq2 g2 = AbstractC4817iP2.g(to);
            EnumC2336Wl2 f = AbstractC4817iP2.f(to);
            Set set = AbstractC1508Om2.a;
            boolean a2 = AbstractC1508Om2.a(f, EnumC8263wC1.R);
            boolean a3 = AbstractC1508Om2.a(f, EnumC8263wC1.S);
            InterfaceC1367Nd1 b = AbstractC6217o03.b(C0048Al1.f, to);
            InterfaceC1367Nd1 b2 = AbstractC6217o03.b(C5496l8.c, to);
            Object obj10 = (C5197jw1) AbstractC6217o03.b(C1543Ov1.c, to).getValue();
            to.b0(984504994);
            boolean g3 = to.g(obj10);
            String str3 = c3233c6.b;
            int i10 = i9 & 896;
            boolean g4 = (i10 == 256) | g3 | to.g(str3);
            Object Q2 = to.Q();
            Object obj11 = Q2;
            if (g4 || Q2 == obj8) {
                C1080Kj1 c1080Kj1 = C1080Kj1.a;
                Object f2 = C1080Kj1.f(System.currentTimeMillis(), context2, str3);
                to.l0(f2);
                obj11 = f2;
            }
            EnumC2046Tr0 enumC2046Tr0 = (EnumC2046Tr0) obj11;
            Object k = AbstractC2628Zg2.k(984508638, to, false);
            C7562tO2 c7562tO2 = C7562tO2.d0;
            Object obj12 = k;
            if (k == obj8) {
                obj12 = IB0.f(0, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) obj12;
            Object k2 = AbstractC2628Zg2.k(984510274, to, false);
            Object obj13 = k2;
            if (k2 == obj8) {
                Object g5 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(g5);
                obj13 = g5;
            }
            InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) obj13;
            Object k3 = AbstractC2628Zg2.k(984512039, to, false);
            Object obj14 = k3;
            if (k3 == obj8) {
                Object g6 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(g6);
                obj14 = g6;
            }
            InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) obj14;
            Object k4 = AbstractC2628Zg2.k(984514009, to, false);
            Object obj15 = k4;
            if (k4 == obj8) {
                Object g7 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(g7);
                obj15 = g7;
            }
            InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) obj15;
            Object k5 = AbstractC2628Zg2.k(984516578, to, false);
            Object obj16 = k5;
            if (k5 == obj8) {
                Object g8 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(g8);
                obj16 = g8;
            }
            InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) obj16;
            Object k6 = AbstractC2628Zg2.k(984518274, to, false);
            Object obj17 = k6;
            if (k6 == obj8) {
                Object g9 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(g9);
                obj17 = g9;
            }
            InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) obj17;
            Object k7 = AbstractC2628Zg2.k(984520066, to, false);
            Object obj18 = k7;
            if (k7 == obj8) {
                Object g10 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(g10);
                obj18 = g10;
            }
            InterfaceC1367Nd1 interfaceC1367Nd112 = (InterfaceC1367Nd1) obj18;
            Object k8 = AbstractC2628Zg2.k(984521986, to, false);
            Object obj19 = k8;
            if (k8 == obj8) {
                Object g11 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(g11);
                obj19 = g11;
            }
            InterfaceC1367Nd1 interfaceC1367Nd113 = (InterfaceC1367Nd1) obj19;
            Object k9 = AbstractC2628Zg2.k(984523714, to, false);
            Object obj20 = k9;
            if (k9 == obj8) {
                Object g12 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(g12);
                obj20 = g12;
            }
            InterfaceC1367Nd1 interfaceC1367Nd114 = (InterfaceC1367Nd1) obj20;
            Object k10 = AbstractC2628Zg2.k(984525529, to, false);
            Object obj21 = k10;
            if (k10 == obj8) {
                Object g13 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(g13);
                obj21 = g13;
            }
            InterfaceC1367Nd1 interfaceC1367Nd115 = (InterfaceC1367Nd1) obj21;
            Object k11 = AbstractC2628Zg2.k(984528108, to, false);
            Object obj22 = k11;
            if (k11 == obj8) {
                Object g14 = AbstractC6217o03.g(H30.N, c7562tO2);
                to.l0(g14);
                obj22 = g14;
            }
            InterfaceC1367Nd1 interfaceC1367Nd116 = (InterfaceC1367Nd1) obj22;
            Object k12 = AbstractC2628Zg2.k(984531202, to, false);
            Object obj23 = k12;
            if (k12 == obj8) {
                Object g15 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(g15);
                obj23 = g15;
            }
            InterfaceC1367Nd1 interfaceC1367Nd117 = (InterfaceC1367Nd1) obj23;
            Object k13 = AbstractC2628Zg2.k(984533049, to, false);
            Object obj24 = k13;
            if (k13 == obj8) {
                Object g16 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(g16);
                obj24 = g16;
            }
            InterfaceC1367Nd1 interfaceC1367Nd118 = (InterfaceC1367Nd1) obj24;
            Object k14 = AbstractC2628Zg2.k(984538655, to, false);
            Object obj25 = k14;
            if (k14 == obj8) {
                Object g17 = AbstractC6217o03.g("", c7562tO2);
                to.l0(g17);
                obj25 = g17;
            }
            InterfaceC1367Nd1 interfaceC1367Nd119 = (InterfaceC1367Nd1) obj25;
            Object k15 = AbstractC2628Zg2.k(984540322, to, false);
            Object obj26 = k15;
            if (k15 == obj8) {
                Object g18 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(g18);
                obj26 = g18;
            }
            InterfaceC1367Nd1 interfaceC1367Nd120 = (InterfaceC1367Nd1) obj26;
            Object k16 = AbstractC2628Zg2.k(984541938, to, false);
            if (k16 == obj8) {
                k16 = new Object();
                to.l0(k16);
            }
            Object obj27 = k16;
            to.r(false);
            AbstractC6793qJ2.e(to, new C0591Fr0(a2, enumC2046Tr0, context2, interfaceC1367Nd116, interfaceC1367Nd16, interfaceC1367Nd111, null), C0589Fq2.a);
            int[] D = AbstractC8195vw.D(6);
            int length = D.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    interfaceC1367Nd1 = interfaceC1367Nd116;
                    i3 = 0;
                    break;
                }
                i3 = D[i11];
                int[] iArr = D;
                interfaceC1367Nd1 = interfaceC1367Nd116;
                if (AbstractC4244g8.a(i3).equals(c3233c6.h)) {
                    break;
                }
                i11++;
                D = iArr;
                interfaceC1367Nd116 = interfaceC1367Nd1;
            }
            int i12 = i3 == 0 ? 1 : i3;
            boolean z5 = i12 == 2 || i12 == 3;
            int d = d(interfaceC1367Nd16);
            Object obj28 = (InterfaceC7403sl1) b.getValue();
            Object obj29 = (AbstractC3925er2) b2.getValue();
            Object obj30 = (InterfaceC2639Zj1) interfaceC1367Nd19.getValue();
            to.b0(984568415);
            boolean e2 = to.e(d) | to.g(obj28) | to.g(obj29) | (i10 == 256) | to.g(f) | to.g(obj30) | to.g(enumC2046Tr0);
            Object Q3 = to.Q();
            if (e2 || Q3 == obj8) {
                C1080Kj1 c1080Kj12 = C1080Kj1.a;
                String E = iw1.E("hunter_tts_api_key");
                if (E == null) {
                    E = "";
                }
                C1942Sr0 d2 = C1080Kj1.d(context2, c3233c6.h, a2, !AbstractC2396Xa2.p(E), a3, enumC2046Tr0, 16);
                if (d2.f == null && (((InterfaceC2639Zj1) interfaceC1367Nd19.getValue()) instanceof C2327Wj1)) {
                    enumC2336Wl2 = f;
                    context = context2;
                    Q3 = new C1942Sr0(d2.a, d2.b, d2.c, d2.d, d2.e, (InterfaceC2639Zj1) interfaceC1367Nd19.getValue(), d2.g, d2.h, d2.i, d2.j, d2.k, d2.l, d2.m);
                } else {
                    context = context2;
                    enumC2336Wl2 = f;
                    Q3 = d2;
                }
                to.l0(Q3);
            } else {
                context = context2;
                enumC2336Wl2 = f;
            }
            C1942Sr0 c1942Sr0 = (C1942Sr0) Q3;
            to.r(false);
            C2150Ur0 c2 = HU2.c(c1942Sr0);
            Boolean valueOf = Boolean.valueOf(c1942Sr0.j);
            to.b0(984623031);
            Object Q4 = to.Q();
            if (Q4 == obj8) {
                interfaceC1367Nd12 = interfaceC1367Nd110;
                str = null;
                Object c0695Gr0 = new C0695Gr0(interfaceC1367Nd12, null);
                to.l0(c0695Gr0);
                obj = c0695Gr0;
            } else {
                interfaceC1367Nd12 = interfaceC1367Nd110;
                str = null;
                obj = Q4;
            }
            to.r(false);
            AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) obj, valueOf);
            AS as = (AS) interfaceC7329sT;
            C0799Hr0 c0799Hr0 = new C0799Hr0(c2, interfaceC1367Nd12, interfaceC1367Nd17, as, interfaceC1367Nd115, z5, c8758yB0, context, obj27, interfaceC1367Nd19, interfaceC1367Nd16, interfaceC1367Nd18, null);
            EnumC2254Vr0 enumC2254Vr0 = c2.a;
            AbstractC6793qJ2.e(to, c0799Hr0, enumC2254Vr0);
            boolean i13 = JZ2.i();
            to.b0(984635853);
            boolean e3 = e(interfaceC1367Nd17);
            EnumC2254Vr0 enumC2254Vr02 = EnumC2254Vr0.N;
            String g19 = e3 ? p13.g(R.string.settings_voice_common_checking, to) : enumC2254Vr0 == enumC2254Vr02 ? str : c2.b;
            to.r(false);
            to.b0(984653146);
            if (i13) {
                j = g19;
            } else {
                String g20 = p13.g(R.string.settings_voice_fastest, to);
                if (g19 == null || (str2 = " · ".concat(g19)) == null) {
                    str2 = "";
                }
                j = AbstractC5894mj.j(g20, str2);
            }
            to.r(false);
            C1854Rv0 d3 = NU2.d();
            to.b0(984659608);
            String g21 = (i13 && g19 == null) ? p13.g(R.string.settings_voice_fastest, to) : str;
            to.r(false);
            InterfaceC1367Nd1 interfaceC1367Nd121 = interfaceC1367Nd1;
            EnumC2336Wl2 enumC2336Wl22 = enumC2336Wl2;
            InterfaceC1367Nd1 interfaceC1367Nd122 = interfaceC1367Nd12;
            InterfaceC1367Nd1 interfaceC1367Nd123 = interfaceC1367Nd117;
            AbstractC5106jZ2.f("Hunter TTS", j, z5, new C6246o8((Object) c2, context, (Object) c8758yB0, interfaceC1367Nd112, 18), null, false, d3, g21, false, null, "voice_engine.mouth", to, 6, 6, 816);
            to.b0(984678112);
            Float f3 = c2.e;
            C9113zb1 c9113zb14 = C9113zb1.b;
            if (f3 == null) {
                c9113zb1 = c9113zb14;
                obj3 = obj8;
            } else {
                float floatValue = f3.floatValue();
                to.b0(444652484);
                boolean d4 = to.d(floatValue);
                Object Q5 = to.Q();
                if (d4 || Q5 == obj8) {
                    Object c6403ol0 = new C6403ol0(floatValue, 1);
                    to.l0(c6403ol0);
                    obj2 = c6403ol0;
                } else {
                    obj2 = Q5;
                }
                to.r(false);
                InterfaceC0216Cb1 q = androidx.compose.foundation.layout.a.q(d.d(c9113zb14, 1.0f), 0.0f, 6, 0.0f, 0.0f, 13);
                C1589Ph.a.a();
                c9113zb1 = c9113zb14;
                obj3 = obj8;
                AbstractC7517tD1.b((InterfaceC0439Ef0) obj2, q, C1589Ph.c().k, 0L, 0, 0.0f, null, to, 48, 120);
            }
            boolean z6 = false;
            to.r(false);
            to.b0(984694196);
            if ((i9 & 14) != 4) {
                iw12 = iw1;
                if ((i9 & 8) == 0 || !to.g(iw12)) {
                    z = false;
                    Object Q6 = to.Q();
                    if (!z || Q6 == obj3) {
                        i4 = 3;
                        Object c4987j6 = new C4987j6(iw12.f, 3);
                        to.l0(c4987j6);
                        obj4 = c4987j6;
                    } else {
                        i4 = 3;
                        obj4 = Q6;
                    }
                    to.r(false);
                    InterfaceC1367Nd1 a4 = AbstractC6217o03.a((InterfaceC1047Kb0) obj4, "hinglish", null, to, 56, 2);
                    UU1 uu1 = IW1.g;
                    String str4 = (String) a4.getValue();
                    uu1.getClass();
                    g = UU1.g(str4);
                    to.b0(984700660);
                    Set set2 = AbstractC7016rD0.a;
                    if (!AbstractC7016rD0.a.contains(g.a)) {
                        f(0, to, p13.h(z5 ? R.string.settings_voice_hunter_language_chosen : R.string.settings_voice_hunter_language, new Object[]{g.d}, to), !z5);
                    }
                    to.r(false);
                    to.b0(984724545);
                    if (c2.a == enumC2254Vr02 || c1942Sr0.i || HU2.a(c1942Sr0)) {
                        c = 2;
                    } else {
                        int ordinal = c1942Sr0.m.ordinal();
                        if (ordinal == 0 || ordinal == 1) {
                            c = 2;
                            to.b0(984739812);
                            to.r(false);
                        } else {
                            c = 2;
                            if (ordinal == 2) {
                                to.b0(984730548);
                                f(0, to, p13.g(R.string.settings_voice_hunter_plan_other_brain, to), !z5);
                                to.r(false);
                            } else if (ordinal != i4) {
                                to.b0(462176866);
                                to.r(false);
                            } else {
                                to.b0(984734766);
                                f(0, to, p13.g(R.string.settings_voice_hunter_plan_ended, to), !z5);
                                to.r(false);
                            }
                        }
                    }
                    to.r(false);
                    z2 = (((Boolean) interfaceC1367Nd17.getValue()).booleanValue() && c2.c == 1 && c2.a != enumC2254Vr02) ? false : true;
                    to.b0(984748077);
                    if (z2) {
                        z3 = true;
                        c9113zb12 = c9113zb1;
                    } else {
                        C9113zb1 c9113zb15 = c9113zb1;
                        AbstractC8216w03.a(to, d.f(c9113zb15, 8));
                        C2525Yh g22 = AbstractC3385ci.g(10);
                        C5802mM o = AbstractC1416Np2.o(2130758517, to, new C1526Or0(c2, interfaceC1367Nd17, obj27, interfaceC1367Nd18, interfaceC1367Nd19, context, interfaceC1367Nd113, as, interfaceC1367Nd115, z5, c8758yB0, interfaceC1367Nd16, interfaceC1367Nd112, interfaceC1367Nd111, interfaceC1367Nd114, g2));
                        c9113zb12 = c9113zb15;
                        obj3 = obj3;
                        z3 = true;
                        AbstractC6617pc0.a(null, g22, null, 0, 0, null, o, to, 1572912, 61);
                    }
                    to.r(false);
                    c1727Qp1 = (C1727Qp1) interfaceC1367Nd115.getValue();
                    to.b0(984858148);
                    if (c1727Qp1 != null) {
                        f(0, to, (String) c1727Qp1.O, ((Boolean) c1727Qp1.N).booleanValue());
                    }
                    to.r(false);
                    int intValue = ((Number) interfaceC1367Nd16.getValue()).intValue();
                    to.b0(984862764);
                    e = to.e(intValue);
                    Object Q7 = to.Q();
                    Object obj31 = Q7;
                    if (!e || Q7 == obj3) {
                        C1080Kj1 c1080Kj13 = C1080Kj1.a;
                        Object obj32 = C1080Kj1.c;
                        to.l0(obj32);
                        obj31 = obj32;
                    }
                    list = (List) obj31;
                    to.r(false);
                    to.b0(984867361);
                    if (list.isEmpty() ^ z3) {
                        obj5 = obj3;
                        i5 = 8;
                        i6 = 6;
                    } else {
                        int intValue2 = ((Number) interfaceC1367Nd16.getValue()).intValue();
                        to.b0(984865911);
                        boolean e4 = to.e(intValue2);
                        Object Q8 = to.Q();
                        Object obj33 = Q8;
                        if (e4 || Q8 == obj3) {
                            C1080Kj1 c1080Kj14 = C1080Kj1.a;
                            Object c3 = C1080Kj1.c(context);
                            to.l0(c3);
                            obj33 = c3;
                        }
                        to.r(false);
                        float f4 = 8;
                        AbstractC5106jZ2.b(IB0.h(c9113zb12, f4, to, R.string.settings_voice_hunter_pack, to), null, to, 0, 2);
                        obj5 = obj3;
                        AbstractC6617pc0.a(null, AbstractC3385ci.g(f4), null, 0, 0, null, AbstractC1416Np2.o(-825445356, to, new C7217s1(list, (String) obj33, context, c8758yB0, interfaceC1367Nd19, interfaceC1367Nd122, interfaceC1367Nd16)), to, 1572912, 61);
                        AbstractC8216w03.a(to, d.f(c9113zb12, 6));
                        i5 = 8;
                        i6 = 6;
                        AbstractC6617pc0.a(null, AbstractC3385ci.g(f4), null, 0, 0, null, AbstractC1416Np2.o(1892495037, to, new C8975z3(list, interfaceC1367Nd119, interfaceC1367Nd120, context, as, g2, c8758yB0, interfaceC1367Nd118, interfaceC1367Nd19, interfaceC1367Nd122, interfaceC1367Nd16)), to, 1572912, 61);
                    }
                    InterfaceC1367Nd1 interfaceC1367Nd124 = interfaceC1367Nd121;
                    for (C2331Wk1 c2331Wk1 : (List) AT0.c(to, false, 984969262, interfaceC1367Nd124)) {
                        InterfaceC4653hl1 interfaceC4653hl1 = c2331Wk1.c;
                        if (interfaceC4653hl1 instanceof C4402gl1) {
                            to.b0(469359504);
                            AbstractC8216w03.a(to, d.f(c9113zb12, i5));
                            C0920Iv1 c0920Iv1 = ((C4402gl1) interfaceC4653hl1).a;
                            String h = p13.h(R.string.settings_voice_hunter_waiting, new Object[]{c0920Iv1.b, c2331Wk1.a, String.valueOf(AbstractC3953ey2.a(c0920Iv1.g))}, to);
                            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                            C1589Ph.a.a();
                            c9113zb13 = c9113zb12;
                            interfaceC1367Nd14 = interfaceC1367Nd124;
                            AbstractC2020Tk2.b(h, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                            i7 = 6;
                            interfaceC1367Nd15 = interfaceC1367Nd123;
                            OV0.c(p13.g(((Boolean) AbstractC4244g8.i(c9113zb13, (float) 6, to, interfaceC1367Nd15)).booleanValue() ? R.string.settings_voice_hunter_importing : R.string.settings_voice_hunter_import, to), new C1585Pg(as, interfaceC1367Nd15, interfaceC1367Nd118, g2, c2331Wk1, context, interfaceC1367Nd14, interfaceC1367Nd16), null, null, !((Boolean) interfaceC1367Nd15.getValue()).booleanValue(), 0L, to, 0, 44);
                            z4 = false;
                            to.r(false);
                        } else {
                            interfaceC1367Nd14 = interfaceC1367Nd124;
                            c9113zb13 = c9113zb12;
                            z4 = z6;
                            i7 = i6;
                            interfaceC1367Nd15 = interfaceC1367Nd123;
                            if (interfaceC4653hl1 instanceof C3399cl1) {
                                to.b0(985056399);
                                C3399cl1 c3399cl1 = (C3399cl1) interfaceC4653hl1;
                                f(i7, to, p13.f(R.plurals.settings_voice_hunter_found_incomplete, c3399cl1.b.size(), new Object[]{c2331Wk1.a, String.valueOf(c3399cl1.b.size())}, to), z4);
                                to.r(z4);
                            } else if (interfaceC4653hl1 instanceof C4151fl1) {
                                to.b0(985067157);
                                f(i7, to, p13.h(R.string.settings_voice_hunter_found_unreadable, new Object[]{c2331Wk1.a}, to), z4);
                                to.r(z4);
                            } else if (TX2.b(interfaceC4653hl1, C3650dl1.a)) {
                                to.b0(985072051);
                                f(i7, to, p13.h(R.string.settings_voice_hunter_found_not_pack, new Object[]{c2331Wk1.a}, to), z4);
                                to.r(z4);
                            } else if (TX2.b(interfaceC4653hl1, C3900el1.a)) {
                                to.b0(985076196);
                                to.r(z4);
                            } else {
                                to.b0(472604770);
                                to.r(z4);
                            }
                        }
                        i6 = i7;
                        interfaceC1367Nd123 = interfaceC1367Nd15;
                        interfaceC1367Nd124 = interfaceC1367Nd14;
                        c9113zb12 = c9113zb13;
                        z6 = z4;
                        i5 = 8;
                    }
                    boolean z7 = z6;
                    to.r(z7);
                    c1727Qp12 = (C1727Qp1) interfaceC1367Nd118.getValue();
                    to.b0(985077412);
                    if (c1727Qp12 != null) {
                        f(z7 ? 1 : 0, to, (String) c1727Qp12.O, ((Boolean) c1727Qp12.N).booleanValue());
                    }
                    to.r(z7);
                    to.b0(985078863);
                    if (((Boolean) interfaceC1367Nd112.getValue()).booleanValue()) {
                        obj6 = obj5;
                    } else {
                        EnumC2336Wl2 enumC2336Wl23 = EnumC2336Wl2.P;
                        to.b0(985082421);
                        Object Q9 = to.Q();
                        obj6 = obj5;
                        Object obj34 = Q9;
                        if (Q9 == obj6) {
                            Object c8750y90 = new C8750y90(interfaceC1367Nd112, 13);
                            to.l0(c8750y90);
                            obj34 = c8750y90;
                        }
                        to.r(z7);
                        AbstractC4072fR2.a("Hunter TTS", enumC2336Wl23, enumC2336Wl22, (InterfaceC0439Ef0) obj34, to, 3126);
                    }
                    to.r(z7);
                    if (((Boolean) interfaceC1367Nd113.getValue()).booleanValue()) {
                        to.b0(985085849);
                        Object Q10 = to.Q();
                        if (Q10 == obj6) {
                            interfaceC1367Nd13 = interfaceC1367Nd113;
                            Object c8750y902 = new C8750y90(interfaceC1367Nd13, 14);
                            to.l0(c8750y902);
                            obj7 = c8750y902;
                        } else {
                            interfaceC1367Nd13 = interfaceC1367Nd113;
                            obj7 = Q10;
                        }
                        to.r(z7);
                        Context context3 = context;
                        AbstractC7578tS2.a((InterfaceC0439Ef0) obj7, AbstractC1416Np2.o(-1759256289, to, new C0487Er0(z7 ? 1 : 0, interfaceC1367Nd13, context3)), null, AbstractC1416Np2.o(-1260699487, to, new C0487Er0(1, interfaceC1367Nd13, context3)), null, AbstractC4555hN.c, AbstractC1416Np2.o(-512864284, to, new K(c1942Sr0, 16)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, 1772598, 0, 16276);
                    }
                }
            } else {
                iw12 = iw1;
            }
            z = true;
            Object Q62 = to.Q();
            if (z) {
            }
            i4 = 3;
            Object c4987j62 = new C4987j6(iw12.f, 3);
            to.l0(c4987j62);
            obj4 = c4987j62;
            to.r(false);
            InterfaceC1367Nd1 a42 = AbstractC6217o03.a((InterfaceC1047Kb0) obj4, "hinglish", null, to, 56, 2);
            UU1 uu12 = IW1.g;
            String str42 = (String) a42.getValue();
            uu12.getClass();
            g = UU1.g(str42);
            to.b0(984700660);
            Set set22 = AbstractC7016rD0.a;
            if (!AbstractC7016rD0.a.contains(g.a)) {
            }
            to.r(false);
            to.b0(984724545);
            if (c2.a == enumC2254Vr02) {
            }
            c = 2;
            to.r(false);
            if (((Boolean) interfaceC1367Nd17.getValue()).booleanValue()) {
            }
            to.b0(984748077);
            if (z2) {
            }
            to.r(false);
            c1727Qp1 = (C1727Qp1) interfaceC1367Nd115.getValue();
            to.b0(984858148);
            if (c1727Qp1 != null) {
            }
            to.r(false);
            int intValue3 = ((Number) interfaceC1367Nd16.getValue()).intValue();
            to.b0(984862764);
            e = to.e(intValue3);
            Object Q72 = to.Q();
            Object obj312 = Q72;
            if (!e) {
            }
            C1080Kj1 c1080Kj132 = C1080Kj1.a;
            Object obj322 = C1080Kj1.c;
            to.l0(obj322);
            obj312 = obj322;
            list = (List) obj312;
            to.r(false);
            to.b0(984867361);
            if (list.isEmpty() ^ z3) {
            }
            InterfaceC1367Nd1 interfaceC1367Nd1242 = interfaceC1367Nd121;
            while (r28.hasNext()) {
            }
            boolean z72 = z6;
            to.r(z72);
            c1727Qp12 = (C1727Qp1) interfaceC1367Nd118.getValue();
            to.b0(985077412);
            if (c1727Qp12 != null) {
            }
            to.r(z72);
            to.b0(985078863);
            if (((Boolean) interfaceC1367Nd112.getValue()).booleanValue()) {
            }
            to.r(z72);
            if (((Boolean) interfaceC1367Nd113.getValue()).booleanValue()) {
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4236g6(iw1, c3233c6, i, c8758yB0, i2, 2);
        }
    }

    public static final int d(InterfaceC1367Nd1 interfaceC1367Nd1) {
        return ((Number) interfaceC1367Nd1.getValue()).intValue();
    }

    public static final boolean e(InterfaceC1367Nd1 interfaceC1367Nd1) {
        return ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
    }

    public static final void f(int i, TO to, String str, boolean z) {
        int i2;
        long j;
        to.d0(-1756137671);
        if ((i & 14) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            if (z) {
                C1589Ph.a.a();
                j = C1589Ph.c().p;
            } else {
                C1589Ph.a.a();
                j = C1589Ph.c().o;
            }
            AbstractC2020Tk2.b(str, androidx.compose.foundation.layout.a.q(C9113zb1.b, 0.0f, 8, 0.0f, 0.0f, 13), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, ((i2 >> 3) & 14) | 48, 0, 65528);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8027vG(str, i, z);
        }
    }

    public static final void g(C6648pk c6648pk, C8147vk c8147vk, AbstractC3925er2 abstractC3925er2, TO to, int i) {
        C2356Wq2 c2356Wq2;
        W7 w7;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        to.d0(127060740);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(-1474965377);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q == c0767Hj0) {
            Q = AbstractC6217o03.g(Boolean.valueOf(c6648pk.a.getBoolean("support_enabled", false)), c7562tO2);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q;
        Object k = AbstractC2628Zg2.k(-1474962909, to, false);
        if (k == c0767Hj0) {
            k = AbstractC6217o03.g(Boolean.valueOf(c6648pk.a.getBoolean("support_unsaved_only", true)), c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(-1474960434, to, false);
        if (k2 == c0767Hj0) {
            k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(-1474956726, to, false);
        if (k3 == c0767Hj0) {
            c6648pk.m();
            k3 = Integer.valueOf(c6648pk.a.getInt("total_today", 0));
            to.l0(k3);
        }
        int intValue = ((Number) k3).intValue();
        to.r(false);
        to.b0(-1474955235);
        boolean z = (((i & 896) ^ 384) > 256 && to.g(abstractC3925er2)) || (i & 384) == 256;
        Object Q2 = to.Q();
        if (z || Q2 == c0767Hj0) {
            C3233c6 e = OR2.e(context);
            C3424cr2 c3424cr2 = abstractC3925er2 instanceof C3424cr2 ? (C3424cr2) abstractC3925er2 : null;
            boolean z2 = (c3424cr2 == null || (c2356Wq2 = c3424cr2.a) == null || (w7 = c2356Wq2.a) == null) ? true : w7.d;
            if ((!AbstractC2396Xa2.p("")) && z2) {
                Q2 = "";
            } else {
                Q2 = e.f ? AbstractC8320wQ2.h(context, R.string.settings_safety_autoreply_eyes_self, new Object[0]) : AbstractC8320wQ2.h(context, R.string.settings_safety_autoreply_eyes_none, new Object[0]);
            }
            to.l0(Q2);
        }
        String str = (String) Q2;
        Object k4 = AbstractC2628Zg2.k(-1474950202, to, false);
        if (k4 == c0767Hj0) {
            k4 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
        Object k5 = AbstractC2628Zg2.k(-1474947765, to, false);
        if (k5 == c0767Hj0) {
            k5 = AbstractC6217o03.g(0L, c7562tO2);
            to.l0(k5);
        }
        InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k5;
        to.r(false);
        AbstractC6793qJ2.e(to, new C5398kk(null, interfaceC1367Nd15, interfaceC1367Nd16, context), C0589Fq2.a);
        AbstractC5106jZ2.k(M03.S(), p13.g(R.string.settings_safety_autoreply_support_title, to), null, p13.g(R.string.settings_safety_autoreply_support_subtitle, to), 0L, null, false, "autoreply.support", AbstractC1416Np2.o(276413093, to, new C5648lk(c8147vk, str, intValue, interfaceC1367Nd12, c6648pk, interfaceC1367Nd14, context, interfaceC1367Nd13, interfaceC1367Nd15, interfaceC1367Nd16)), to, 113246208, 116);
        if (((Boolean) interfaceC1367Nd14.getValue()).booleanValue()) {
            to.b0(-1474708446);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj0) {
                interfaceC1367Nd1 = interfaceC1367Nd14;
                Q3 = new r(interfaceC1367Nd1, 18);
                to.l0(Q3);
            } else {
                interfaceC1367Nd1 = interfaceC1367Nd14;
            }
            to.r(false);
            AbstractC7578tS2.a((InterfaceC0439Ef0) Q3, AbstractC1416Np2.o(-1855528367, to, new Q6(interfaceC1367Nd1, c6648pk, context, interfaceC1367Nd12, 1)), null, AbstractC1416Np2.o(75597267, to, new C7225s3(interfaceC1367Nd1, 2)), null, AbstractC8801yM.g, AbstractC8801yM.h, null, 0L, 0L, 0L, 0L, 0.0f, null, to, 1772598, 0, 16276);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1(c6648pk, c8147vk, abstractC3925er2, i, 7);
        }
    }

    public static final void h(long j, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        C7562tO2 c7562tO2;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        C7562tO2 c7562tO22;
        C0767Hj0 c0767Hj0;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        C0767Hj0 c0767Hj02;
        TO to2;
        boolean z;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        C0767Hj0 c0767Hj03;
        InterfaceC1367Nd1 interfaceC1367Nd14;
        C0767Hj0 c0767Hj04;
        TO to3;
        boolean z2;
        InterfaceC1367Nd1 interfaceC1367Nd15;
        to.d0(771781282);
        if ((i & 14) == 0) {
            i2 = i | (to.f(j) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Object Q = to.Q();
            C0767Hj0 c0767Hj05 = OO.a;
            if (Q == c0767Hj05) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            to.b0(-515564654);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj05) {
                Q2 = AbstractC5894mj.f(to);
            }
            C6986r52 c6986r52 = (C6986r52) Q2;
            Object k = AbstractC2628Zg2.k(-515559944, to, false);
            if (k == c0767Hj05) {
                k = AbstractC5894mj.f(to);
            }
            C6986r52 c6986r522 = (C6986r52) k;
            Object k2 = AbstractC2628Zg2.k(-515542389, to, false);
            C7562tO2 c7562tO23 = C7562tO2.d0;
            if (k2 == c0767Hj05) {
                k2 = IB0.f(60, c7562tO23, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(-515540760, to, false);
            if (k3 == c0767Hj05) {
                k3 = IB0.f(0, c7562tO23, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(-515534023, to, false);
            if (k4 == c0767Hj05) {
                k4 = AbstractC6217o03.g(new UC1(), c7562tO23);
                to.l0(k4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k4;
            Object k5 = AbstractC2628Zg2.k(-515531997, to, false);
            if (k5 == c0767Hj05) {
                k5 = AbstractC5894mj.f(to);
            }
            C6986r52 c6986r523 = (C6986r52) k5;
            Object k6 = AbstractC2628Zg2.k(-515529448, to, false);
            if (k6 == c0767Hj05) {
                k6 = AbstractC5894mj.f(to);
            }
            C6986r52 c6986r524 = (C6986r52) k6;
            Object k7 = AbstractC2628Zg2.k(-515527220, to, false);
            if (k7 == c0767Hj05) {
                k7 = AbstractC6217o03.g(Boolean.FALSE, c7562tO23);
                to.l0(k7);
            }
            InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) k7;
            Object k8 = AbstractC2628Zg2.k(-515525396, to, false);
            if (k8 == c0767Hj05) {
                k8 = AbstractC6217o03.g(Boolean.FALSE, c7562tO23);
                to.l0(k8);
            }
            InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) k8;
            Object k9 = AbstractC2628Zg2.k(-515523489, to, false);
            if (k9 == c0767Hj05) {
                k9 = AbstractC6217o03.g(null, c7562tO23);
                to.l0(k9);
            }
            InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) k9;
            Object k10 = AbstractC2628Zg2.k(-515521031, to, false);
            if (k10 == c0767Hj05) {
                k10 = AbstractC6217o03.g(null, c7562tO23);
                to.l0(k10);
            }
            InterfaceC1367Nd1 interfaceC1367Nd112 = (InterfaceC1367Nd1) k10;
            Object k11 = AbstractC2628Zg2.k(-515518936, to, false);
            if (k11 == c0767Hj05) {
                k11 = IB0.f(0, c7562tO23, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd113 = (InterfaceC1367Nd1) k11;
            Object k12 = AbstractC2628Zg2.k(-515509204, to, false);
            if (k12 == c0767Hj05) {
                k12 = AbstractC6217o03.g(Boolean.FALSE, c7562tO23);
                to.l0(k12);
            }
            InterfaceC1367Nd1 interfaceC1367Nd114 = (InterfaceC1367Nd1) k12;
            to.r(false);
            AbstractC6793qJ2.f(Integer.valueOf(((Number) interfaceC1367Nd16.getValue()).intValue()), Integer.valueOf(((Number) interfaceC1367Nd113.getValue()).intValue()), new VF2(c6986r52, c6986r522, context, c6986r523, c6986r524, interfaceC1367Nd18, interfaceC1367Nd19, interfaceC1367Nd16, interfaceC1367Nd17, interfaceC1367Nd114, null), to);
            to.b0(-515453077);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj05) {
                Q3 = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
                to.l0(Q3);
            }
            SimpleDateFormat simpleDateFormat = (SimpleDateFormat) Q3;
            Object k13 = AbstractC2628Zg2.k(-515448071, to, false);
            if (k13 == c0767Hj05) {
                k13 = AbstractC6217o03.g(null, c7562tO23);
                to.l0(k13);
            }
            InterfaceC1367Nd1 interfaceC1367Nd115 = (InterfaceC1367Nd1) k13;
            Object k14 = AbstractC2628Zg2.k(-515445895, to, false);
            if (k14 == c0767Hj05) {
                k14 = AbstractC6217o03.g(null, c7562tO23);
                to.l0(k14);
            }
            InterfaceC1367Nd1 interfaceC1367Nd116 = (InterfaceC1367Nd1) k14;
            Object k15 = AbstractC2628Zg2.k(-515436088, to, false);
            if (k15 == c0767Hj05) {
                k15 = IB0.f(0, c7562tO23, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd117 = (InterfaceC1367Nd1) k15;
            if (!((Boolean) AT0.c(to, false, -515434660, interfaceC1367Nd114)).booleanValue()) {
                AbstractC5426kr.a(d.c, to, 6);
                to.r(false);
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new L40(i, 4, j, interfaceC0439Ef0);
                    return;
                }
                return;
            }
            to.r(false);
            to.b0(-515424184);
            if (c6986r52.isEmpty() && c6986r522.isEmpty() && ((UC1) interfaceC1367Nd18.getValue()).a.isEmpty() && c6986r523.isEmpty()) {
                C9113zb1 c9113zb1 = C9113zb1.b;
                InterfaceC0216Cb1 m = androidx.compose.foundation.layout.a.m(d.c, 32);
                I61 e = AbstractC5426kr.e(C7363sb1.S, false);
                int i3 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, m);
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
                C6060nO c6060nO = JO.f;
                YQ2.c(to, c6060nO, e);
                C6060nO c6060nO2 = JO.e;
                YQ2.c(to, c6060nO2, n);
                C6060nO c6060nO3 = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                    AbstractC4244g8.n(i3, to, i3, c6060nO3);
                }
                C6060nO c6060nO4 = JO.d;
                YQ2.c(to, c6060nO4, h);
                C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
                int i4 = to.P;
                InterfaceC3431ct1 n2 = to.n();
                InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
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
                YQ2.c(to, c6060nO, a2);
                YQ2.c(to, c6060nO2, n2);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                    AbstractC4244g8.n(i4, to, i4, c6060nO3);
                }
                YQ2.c(to, c6060nO4, h2);
                String g = p13.g(R.string.shell_yaad_empty, to);
                C1589Ph.a.a();
                AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, UO2.e(22), 0, false, 0, 0, null, C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f), to, 0, 6, 64506);
                AbstractC8216w03.a(to, d.f(c9113zb1, 20));
                b(j, interfaceC0439Ef0, to, i2 & 126);
                to.r(true);
                to.r(true);
                to.r(false);
                C5276kF1 v2 = to.v();
                if (v2 != null) {
                    v2.d = new L40(i, 5, j, interfaceC0439Ef0);
                    return;
                }
                return;
            }
            to.r(false);
            float f = 16;
            AS as = (AS) interfaceC7329sT;
            TY2.a(d.c, null, new C9169zp1(f, f, f, f), false, AbstractC3385ci.g(12), null, null, false, new C4530hG2(c6986r523, c6986r52, c6986r522, c6986r524, interfaceC1367Nd18, j, simpleDateFormat, interfaceC1367Nd111, as, context, interfaceC1367Nd112, interfaceC1367Nd115, interfaceC1367Nd116, interfaceC1367Nd17, interfaceC1367Nd16, interfaceC1367Nd110, interfaceC1367Nd113, interfaceC1367Nd19, interfaceC0439Ef0, interfaceC1367Nd117), to, 24966, 234);
            O71 o71 = (O71) interfaceC1367Nd115.getValue();
            TO to4 = to;
            to4.b0(-515196462);
            if (o71 == null) {
                c7562tO22 = c7562tO23;
                c0767Hj0 = c0767Hj05;
            } else {
                to4.b0(2019653846);
                boolean f2 = to4.f(o71.a);
                Object Q4 = to.Q();
                if (f2 || Q4 == c0767Hj05) {
                    c7562tO2 = c7562tO23;
                    Q4 = AbstractC6217o03.g(o71.b, c7562tO2);
                    to4.l0(Q4);
                } else {
                    c7562tO2 = c7562tO23;
                }
                InterfaceC1367Nd1 interfaceC1367Nd118 = (InterfaceC1367Nd1) Q4;
                Object k16 = AbstractC2628Zg2.k(2019656955, to4, false);
                if (k16 == c0767Hj05) {
                    interfaceC1367Nd1 = interfaceC1367Nd115;
                    k16 = new C2544Yl2(interfaceC1367Nd1, 18);
                    to4.l0(k16);
                } else {
                    interfaceC1367Nd1 = interfaceC1367Nd115;
                }
                to4.r(false);
                c7562tO22 = c7562tO2;
                c0767Hj0 = c0767Hj05;
                AbstractC7578tS2.a((InterfaceC0439Ef0) k16, AbstractC1416Np2.o(1604654886, to4, new C5281kG2(as, c6986r522, interfaceC1367Nd118, context, o71, interfaceC1367Nd1, j)), null, AbstractC1416Np2.o(236194276, to4, new Z62(interfaceC1367Nd1, 6)), null, AbstractC8059vO.j, AbstractC1416Np2.o(-1816496639, to4, new Z31(interfaceC1367Nd118, j, 1)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, 1772598, 0, 16276);
                to4 = to;
            }
            to4.r(false);
            VC1 vc1 = (VC1) interfaceC1367Nd111.getValue();
            to4.b0(-515124495);
            if (vc1 == null) {
                to2 = to4;
                z = false;
                c0767Hj02 = c0767Hj0;
            } else {
                to4.b0(2019726080);
                String str = vc1.a;
                boolean g2 = to4.g(str);
                Object Q5 = to.Q();
                C0767Hj0 c0767Hj06 = c0767Hj0;
                if (g2 || Q5 == c0767Hj06) {
                    Q5 = AbstractC6217o03.g(ZC1.c.contains(str) ? "" : vc1.b, c7562tO22);
                    to4.l0(Q5);
                }
                InterfaceC1367Nd1 interfaceC1367Nd119 = (InterfaceC1367Nd1) Q5;
                Object k17 = AbstractC2628Zg2.k(2019730496, to4, false);
                if (k17 == c0767Hj06) {
                    interfaceC1367Nd12 = interfaceC1367Nd111;
                    k17 = new C2544Yl2(interfaceC1367Nd12, 20);
                    to4.l0(k17);
                } else {
                    interfaceC1367Nd12 = interfaceC1367Nd111;
                }
                to4.r(false);
                c0767Hj02 = c0767Hj06;
                AbstractC7578tS2.a((InterfaceC0439Ef0) k17, AbstractC1416Np2.o(1053591654, to4, new C5281kG2(as, interfaceC1367Nd119, context, vc1, interfaceC1367Nd113, interfaceC1367Nd12, j)), null, AbstractC1416Np2.o(363760164, to4, new Z62(interfaceC1367Nd12, 7)), null, AbstractC1416Np2.o(-326071326, to4, new RM1(vc1, 18)), AbstractC1416Np2.o(-670987071, to4, new Z31(interfaceC1367Nd119, j, 2)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, 1772598, 0, 16276);
                to2 = to;
                z = false;
            }
            to2.r(z);
            C4686ht2 c4686ht2 = (C4686ht2) interfaceC1367Nd112.getValue();
            to2.b0(-515062507);
            if (c4686ht2 == null) {
                c0767Hj03 = c0767Hj02;
            } else {
                to2.b0(2019790015);
                Object Q6 = to.Q();
                C0767Hj0 c0767Hj07 = c0767Hj02;
                if (Q6 == c0767Hj07) {
                    interfaceC1367Nd13 = interfaceC1367Nd112;
                    Q6 = new C2544Yl2(interfaceC1367Nd13, 22);
                    to2.l0(Q6);
                } else {
                    interfaceC1367Nd13 = interfaceC1367Nd112;
                }
                to2.r(z);
                c0767Hj03 = c0767Hj07;
                AbstractC7578tS2.a((InterfaceC0439Ef0) Q6, AbstractC1416Np2.o(2016629733, to2, new C2089Uc(as, c6986r523, context, (Object) c4686ht2, interfaceC1367Nd113, interfaceC1367Nd13, 12)), null, AbstractC1416Np2.o(-1769558749, to2, new Z62(interfaceC1367Nd13, 8)), null, AbstractC8059vO.n, AbstractC1416Np2.o(-1006390528, to2, new RM1(c4686ht2, 19)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, 1772598, 0, 16276);
            }
            if (((Number) AT0.c(to, false, -515031583, interfaceC1367Nd117)).intValue() > 0) {
                boolean z4 = ((Number) interfaceC1367Nd117.getValue()).intValue() == 2;
                to.b0(-515031044);
                Object Q7 = to.Q();
                C0767Hj0 c0767Hj08 = c0767Hj03;
                if (Q7 == c0767Hj08) {
                    Q7 = new C2544Yl2(interfaceC1367Nd117, 11);
                    to.l0(Q7);
                }
                to.r(false);
                interfaceC1367Nd14 = interfaceC1367Nd17;
                c0767Hj04 = c0767Hj08;
                AbstractC7578tS2.a((InterfaceC0439Ef0) Q7, AbstractC1416Np2.o(-1383996243, to, new OK0(z4, as, c6986r522, c6986r523, c6986r524, context, interfaceC1367Nd17, interfaceC1367Nd18, interfaceC1367Nd117)), null, AbstractC1416Np2.o(-1813654549, to, new Z62(interfaceC1367Nd117, 4)), null, AbstractC1416Np2.o(2051654441, to, new C3671dr(z4, 11)), AbstractC1416Np2.o(1836825288, to, new C5023jF(z4, interfaceC1367Nd17, 4)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, 1772598, 0, 16276);
                to3 = to;
                z2 = false;
            } else {
                interfaceC1367Nd14 = interfaceC1367Nd17;
                c0767Hj04 = c0767Hj03;
                to3 = to;
                z2 = false;
            }
            to3.r(z2);
            O71 o712 = (O71) interfaceC1367Nd116.getValue();
            if (o712 != null) {
                to3.b0(2019916508);
                Object Q8 = to.Q();
                if (Q8 == c0767Hj04) {
                    interfaceC1367Nd15 = interfaceC1367Nd116;
                    Q8 = new C2544Yl2(interfaceC1367Nd15, 13);
                    to3.l0(Q8);
                } else {
                    interfaceC1367Nd15 = interfaceC1367Nd116;
                }
                to3.r(z2);
                AbstractC7578tS2.a((InterfaceC0439Ef0) Q8, AbstractC1416Np2.o(-781624929, to3, new C2089Uc(as, c6986r522, context, (Object) o712, interfaceC1367Nd14, interfaceC1367Nd15, 11)), null, AbstractC1416Np2.o(-1612278563, to3, new Z62(interfaceC1367Nd15, 5)), null, AbstractC8059vO.r, AbstractC1416Np2.o(1436708282, to3, new RM1(o712, 17)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, 1772598, 0, 16276);
            }
        }
        C5276kF1 v3 = to.v();
        if (v3 != null) {
            v3.d = new L40(i, 3, j, interfaceC0439Ef0);
        }
    }

    public static final void i(InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, Context context, Object obj, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15) {
        if (e(interfaceC1367Nd1)) {
            return;
        }
        interfaceC1367Nd1.setValue(Boolean.TRUE);
        interfaceC1367Nd12.setValue(null);
        interfaceC1367Nd15.setValue(KX2.d(interfaceC7329sT, null, 0, new C1838Rr0(z, interfaceC0439Ef0, context, obj, interfaceC1367Nd13, interfaceC1367Nd1, interfaceC1367Nd14, null), 3));
    }

    public static final void j(QO0 qo0, long j, VZ1 vz1, C6614pb1 c6614pb1, TO to, int i) {
        to.d0(-1482010337);
        float f = 14;
        HR2.a(d.d(C9113zb1.b, 1.0f), j, 18, new C9169zp1(f, f, f, f), AbstractC1416Np2.o(204295180, to, new I81(j, vz1, qo0, c6614pb1)), to, (i & 112) | 28038, 0);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new HC(qo0, j, vz1, c6614pb1, i, 6);
        }
    }

    public static final void k(O71 o71, long j, String str, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, TO to, int i) {
        int i2;
        to.d0(1915559316);
        if ((i & 14) == 0) {
            i2 = (to.g(o71) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(str) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= to.i(interfaceC0439Ef02) ? 16384 : 8192;
        }
        if ((46811 & i2) == 9362 && to.F()) {
            to.V();
        } else {
            float f = 14;
            HR2.a(d.d(C9113zb1.b, 1.0f), j, 18, new C9169zp1(f, f, f, f), AbstractC1416Np2.o(1091827137, to, new X31(o71, str, j, interfaceC0439Ef0, interfaceC0439Ef02, 2)), to, (i2 & 112) | 28038, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new Y31(o71, j, str, interfaceC0439Ef0, interfaceC0439Ef02, i, 3);
        }
    }

    public static final void l(String str, long j, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(1041428609);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 n = androidx.compose.foundation.layout.a.n(a.e(LZ2.f(C9113zb1.b, AbstractC6304oM1.b(14)), false, null, null, interfaceC0439Ef0, 7), 12, 8);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i3 = to.P;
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
            YQ2.c(to, JO.f, e);
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC2020Tk2.b(str, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, (i2 & 14) | ((i2 << 3) & 896), 0, 65530);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new W31(str, j, interfaceC0439Ef0, i, 3);
        }
    }

    public static final int m(InterfaceC1367Nd1 interfaceC1367Nd1) {
        return ((Number) interfaceC1367Nd1.getValue()).intValue();
    }

    public static final String n(long j) {
        return String.format(Locale.US, "%.1f s", Arrays.copyOf(new Object[]{Double.valueOf(j / 1000.0d)}, 1));
    }

    public static final String o(String str, TO to) {
        int i;
        int i2;
        to.b0(-426808846);
        if (str.equals("offline")) {
            i = 2008059172;
            i2 = R.string.settings_safety_autoreply_hold_offline;
        } else if (str.equals("no_model")) {
            i = 2008062437;
            i2 = R.string.settings_safety_autoreply_hold_no_model;
        } else if (str.equals("timeout")) {
            i = 2008065700;
            i2 = R.string.settings_safety_autoreply_hold_timeout;
        } else if (str.equals("failed")) {
            i = 2008068899;
            i2 = R.string.settings_safety_autoreply_hold_failed;
        } else if (str.equals("empty")) {
            i = 2008072034;
            i2 = R.string.settings_safety_autoreply_hold_empty;
        } else if (str.equals("refused")) {
            i = 2008075204;
            i2 = R.string.settings_safety_autoreply_hold_refused;
        } else if (str.equals("unsafe")) {
            i = 2008078403;
            i2 = R.string.settings_safety_autoreply_hold_unsafe;
        } else {
            if (!str.equals("unreadable")) {
                to.b0(2008084168);
                to.r(false);
                to.r(false);
                return str;
            }
            i = 2008081703;
            i2 = R.string.settings_safety_autoreply_hold_unreadable;
        }
        str = AT0.f(to, i, i2, to, false);
        to.r(false);
        return str;
    }

    public static Point p(Context context) {
        Point point = new Point();
        try {
            DisplayManager displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display != null) {
                display.getRealSize(point);
            }
        } catch (Throwable unused) {
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (point.x <= 0 || point.y <= 0) {
            point.set(displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        if (!a) {
            a = true;
            File file = W5.a;
            int i = point.x;
            int i2 = point.y;
            int i3 = displayMetrics.widthPixels;
            int i4 = displayMetrics.heightPixels;
            StringBuilder p = AbstractC5894mj.p(i, i2, "SCREEN size real=", "x", " window=");
            p.append(i3);
            p.append("x");
            p.append(i4);
            W5.c(p.toString());
        }
        return point;
    }
}
