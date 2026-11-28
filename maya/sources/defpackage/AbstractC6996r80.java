package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: r80, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6996r80 {
    public static final long a = AbstractC5216k03.d(4281652121L);
    public static final /* synthetic */ int b = 0;

    /* JADX WARN: Code restructure failed: missing block: B:200:0x0951, code lost:
    
        if (r4 == r9) goto L274;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x07f0  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x088a  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0ad4  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x07f3  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0ae2  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x021e  */
    /* JADX WARN: Type inference failed for: r1v14, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(String str, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0216Cb1 interfaceC0216Cb1, String str3, InterfaceC0439Ef0 interfaceC0439Ef03, String str4, TO to, int i, int i2) {
        int i3;
        String str5;
        int i4;
        InterfaceC0439Ef0 interfaceC0439Ef04;
        int i5;
        String str6;
        int i6;
        Object Q;
        Object Q2;
        Object k;
        InterfaceC9036zI0 interfaceC9036zI0;
        Object obj;
        Object Q3;
        Object k2;
        Object obj2;
        Object k3;
        Object k4;
        Object k5;
        Object Q4;
        Object Q5;
        String str7;
        Object obj3;
        boolean g;
        boolean z;
        Object obj4;
        boolean g2;
        Object Q6;
        InterfaceC1693Qh interfaceC1693Qh;
        int i7;
        C0995Jo0 c0995Jo0;
        C6060nO c6060nO;
        float f;
        C6060nO c6060nO2;
        C6060nO c6060nO3;
        C6060nO c6060nO4;
        C0995Jo0 c0995Jo02;
        InterfaceC1693Qh interfaceC1693Qh2;
        C9113zb1 c9113zb1;
        QL0 ql0;
        boolean z2;
        boolean z3;
        ?? r1;
        String str8;
        C9113zb1 c9113zb12;
        C9113zb1 c9113zb13;
        float f2;
        boolean z4;
        C9113zb1 c9113zb14;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        QL0 ql02;
        InterfaceC0439Ef0 interfaceC0439Ef05;
        String str9;
        C9113zb1 c9113zb15;
        C9113zb1 c9113zb16;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        String str10;
        String str11;
        Object obj5;
        MB1 mb1 = MB1.O;
        C0767Hj0 c0767Hj0 = OO.a;
        to.d0(-1946759353);
        if ((i & 14) == 0) {
            i3 = i | (to.g(str) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= to.i(interfaceC0439Ef02) ? 2048 : 1024;
        }
        int i8 = i3;
        int i9 = i8 | 24576;
        int i10 = 32 & i2;
        if (i10 != 0) {
            i9 = 221184 | i8;
        } else if ((458752 & i) == 0) {
            str5 = str3;
            i9 |= to.g(str5) ? 131072 : 65536;
            i4 = i2 & 64;
            if (i4 == 0) {
                i9 |= 1572864;
                interfaceC0439Ef04 = interfaceC0439Ef03;
            } else {
                interfaceC0439Ef04 = interfaceC0439Ef03;
                if ((i & 3670016) == 0) {
                    i9 |= to.i(interfaceC0439Ef04) ? 1048576 : 524288;
                }
            }
            i5 = 128 & i2;
            if (i5 == 0) {
                i9 |= 12582912;
                str6 = str4;
            } else {
                str6 = str4;
                if ((i & 29360128) == 0) {
                    i9 |= to.g(str6) ? 8388608 : 4194304;
                }
            }
            i6 = i9;
            if ((i6 & 23967451) == 4793490 || !to.F()) {
                C9113zb1 c9113zb17 = C9113zb1.b;
                String str12 = i10 == 0 ? null : str5;
                InterfaceC0439Ef0 interfaceC0439Ef06 = i4 == 0 ? null : interfaceC0439Ef04;
                if (i5 != 0) {
                    str6 = null;
                }
                Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
                Context applicationContext = context.getApplicationContext();
                InterfaceC9036zI0 interfaceC9036zI02 = (InterfaceC9036zI0) to.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                InterfaceC0259Cm0 interfaceC0259Cm0 = (InterfaceC0259Cm0) to.l(AbstractC3560dP.j);
                Q = to.Q();
                Object obj6 = Q;
                if (Q == c0767Hj0) {
                    obj6 = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
                }
                InterfaceC7329sT interfaceC7329sT = ((C3810eP) obj6).N;
                to.b0(-621435410);
                Q2 = to.Q();
                Object obj7 = Q2;
                if (Q2 == c0767Hj0) {
                    C7996v80 F = C7996v80.b.F(applicationContext);
                    to.l0(F);
                    obj7 = F;
                }
                C7996v80 c7996v80 = (C7996v80) obj7;
                k = AbstractC2628Zg2.k(-621429150, to, false);
                if (k != c0767Hj0) {
                    interfaceC9036zI0 = interfaceC9036zI02;
                    QL0 ql03 = new QL0(c7996v80.a.getBoolean("liveness", true) || interfaceC0439Ef06 != null);
                    to.l0(ql03);
                    obj = ql03;
                } else {
                    interfaceC9036zI0 = interfaceC9036zI02;
                    obj = k;
                }
                QL0 ql04 = (QL0) obj;
                to.r(false);
                InterfaceC1367Nd1 b2 = AbstractC6217o03.b(ql04.h, to);
                InterfaceC1367Nd1 m = AbstractC6217o03.m(interfaceC0439Ef0, to);
                to.b0(-621423788);
                Q3 = to.Q();
                MB1 mb12 = MB1.N;
                C7562tO2 c7562tO2 = C7562tO2.d0;
                Object obj8 = Q3;
                if (Q3 == c0767Hj0) {
                    C3419cq1 g3 = AbstractC6217o03.g(mb12, c7562tO2);
                    to.l0(g3);
                    obj8 = g3;
                }
                InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) obj8;
                k2 = AbstractC2628Zg2.k(-621421520, to, false);
                if (k2 != c0767Hj0) {
                    C3419cq1 g4 = AbstractC6217o03.g(null, c7562tO2);
                    to.l0(g4);
                    obj2 = g4;
                } else {
                    obj2 = k2;
                }
                InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) obj2;
                k3 = AbstractC2628Zg2.k(-621419694, to, false);
                Object obj9 = k3;
                if (k3 == c0767Hj0) {
                    C3419cq1 g5 = AbstractC6217o03.g(null, c7562tO2);
                    to.l0(g5);
                    obj9 = g5;
                }
                InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) obj9;
                InterfaceC0439Ef0 interfaceC0439Ef07 = interfaceC0439Ef06;
                k4 = AbstractC2628Zg2.k(-621417814, to, false);
                Object obj10 = k4;
                if (k4 == c0767Hj0) {
                    C3419cq1 g6 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                    to.l0(g6);
                    obj10 = g6;
                }
                InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) obj10;
                k5 = AbstractC2628Zg2.k(-621416138, to, false);
                Object obj11 = k5;
                if (k5 == c0767Hj0) {
                    Object systemService = applicationContext.getSystemService("keyguard");
                    KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
                    Boolean valueOf = Boolean.valueOf(keyguardManager != null && keyguardManager.isDeviceSecure());
                    to.l0(valueOf);
                    obj11 = valueOf;
                }
                boolean booleanValue = ((Boolean) obj11).booleanValue();
                to.r(false);
                to.b0(-621413700);
                Q4 = to.Q();
                Object obj12 = Q4;
                if (Q4 == c0767Hj0) {
                    obj12 = AbstractC6454oy.c(RQ2.b(context, "android.permission.CAMERA") == 0, c7562tO2, to);
                }
                InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) obj12;
                to.r(false);
                H2 h2 = new H2(6);
                to.b0(-621405794);
                Q5 = to.Q();
                if (Q5 != c0767Hj0) {
                    str7 = str6;
                    C6975r3 c6975r3 = new C6975r3(interfaceC1367Nd16, 28);
                    to.l0(c6975r3);
                    obj3 = c6975r3;
                } else {
                    str7 = str6;
                    obj3 = Q5;
                }
                to.r(false);
                C6315oP0 r = AbstractC2819aR2.r(h2, (InterfaceC0543Ff0) obj3, to, 56);
                C5997n80 c5997n80 = new C5997n80(context, c7996v80, ql04, interfaceC7329sT, str2, m, interfaceC1367Nd15, interfaceC1367Nd13, applicationContext, interfaceC1367Nd14);
                to.b0(529770389);
                Context context2 = (Context) to.l(AndroidCompositionLocals_androidKt.b);
                InterfaceC1367Nd1 m2 = AbstractC6217o03.m(c5997n80, to);
                H2 h22 = new H2(7);
                to.b0(-464903137);
                g = to.g(m2);
                Object Q7 = to.Q();
                if (!g || Q7 == c0767Hj0) {
                    z = false;
                    DX dx = new DX(m2, false ? 1 : 0);
                    to.l0(dx);
                    obj4 = dx;
                } else {
                    z = false;
                    obj4 = Q7;
                }
                to.r(z);
                C6315oP0 r2 = AbstractC2819aR2.r(h22, (InterfaceC0543Ff0) obj4, to, 8);
                to.b0(-464895377);
                g2 = to.g(context2);
                Object Q8 = to.Q();
                Object obj13 = Q8;
                if (!g2 || Q8 == c0767Hj0) {
                    A1 a1 = new A1(context2, m2, r2, 15);
                    to.l0(a1);
                    obj13 = a1;
                }
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) obj13;
                to.r(false);
                to.r(false);
                Boolean bool = (Boolean) interfaceC1367Nd16.getValue();
                bool.getClass();
                AbstractC6793qJ2.e(to, new C3994f80(r, interfaceC1367Nd16, interfaceC1367Nd12, applicationContext, ql04, null), bool);
                AbstractC6793qJ2.e(to, new C4245g80(ql04, interfaceC1367Nd12, null), (MB1) interfaceC1367Nd12.getValue());
                AbstractC6793qJ2.e(to, new C4747i80(interfaceC0259Cm0, c7996v80, ql04, b2, str2, m, interfaceC1367Nd15, interfaceC1367Nd13, interfaceC7329sT, applicationContext, null), ((SL0) b2.getValue()).a);
                InterfaceC0216Cb1 a2 = a.a(d.c, K03.d(), null, 6);
                to.b0(-621293425);
                Q6 = to.Q();
                Object obj14 = Q6;
                if (Q6 == c0767Hj0) {
                    obj14 = AbstractC6454oy.b(to);
                }
                to.r(false);
                InterfaceC0216Cb1 n = androidx.compose.foundation.layout.a.n(FY2.e(a.d(a2, (C7121rd1) obj14, null, false, null, null, C3309cP.l0, 28), FY2.d(0, to, 0, 1)), 22, 18);
                C7547tL a3 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
                int i11 = to.P;
                InterfaceC3431ct1 n2 = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, n);
                KO.f.getClass();
                C0995Jo0 c0995Jo03 = JO.b;
                interfaceC1693Qh = to.a;
                if (interfaceC1693Qh instanceof InterfaceC1693Qh) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo03);
                } else {
                    to.o0();
                }
                C6060nO c6060nO5 = JO.f;
                YQ2.c(to, c6060nO5, a3);
                C6060nO c6060nO6 = JO.e;
                YQ2.c(to, c6060nO6, n2);
                C6060nO c6060nO7 = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i11))) {
                    AbstractC4244g8.n(i11, to, i11, c6060nO7);
                }
                C6060nO c6060nO8 = JO.d;
                YQ2.c(to, c6060nO8, h);
                InterfaceC0216Cb1 l = d.l(c9113zb17, 52);
                C6054nM1 c6054nM1 = AbstractC6304oM1.a;
                InterfaceC0216Cb1 f3 = LZ2.f(l, c6054nM1);
                long b3 = ZK.b(0.22f, K03.e().k);
                C2366Wt0 c2366Wt0 = PO2.a;
                InterfaceC0216Cb1 b4 = a.b(f3, b3, c2366Wt0);
                float f4 = 2;
                InterfaceC0216Cb1 c = BX2.c(f4, K03.e().k, b4, c6054nM1);
                C2657Zo c2657Zo = C7363sb1.S;
                I61 e = AbstractC5426kr.e(c2657Zo, false);
                int i12 = to.P;
                InterfaceC3431ct1 n3 = to.n();
                InterfaceC0216Cb1 h3 = CP0.h(to, c);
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
                YQ2.c(to, c6060nO5, e);
                YQ2.c(to, c6060nO6, n3);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i12))) {
                    AbstractC4244g8.n(i12, to, i12, c6060nO7);
                }
                YQ2.c(to, c6060nO8, h3);
                InterfaceC9036zI0 interfaceC9036zI03 = interfaceC9036zI0;
                AbstractC0699Gs0.a(TZ2.b(), null, d.l(c9113zb17, 26), K03.e().p, to, 432, 0);
                to.r(true);
                float f5 = 10;
                String str13 = str7;
                AbstractC2020Tk2.b(IB0.h(c9113zb17, f5, to, R.string.settings_safety_lock_label, to), null, K03.e().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.B(), to, 0, 0, 65530);
                AbstractC8216w03.a(to, d.f(c9113zb17, f4));
                to.b0(-1869291795);
                String h4 = str12 == null ? p13.h(R.string.settings_safety_lock_heading, new Object[]{str}, to) : str12;
                to.r(false);
                AbstractC2020Tk2.b(h4, null, K03.e().p, 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, C1779Rc1.E(), to, 0, 0, 65018);
                MB1 mb13 = (MB1) AbstractC4244g8.i(c9113zb17, 4, to, interfaceC1367Nd12);
                SL0 sl0 = (SL0) b2.getValue();
                if (mb13 != mb1) {
                    i7 = R.string.settings_safety_lock_unavailable_now;
                } else {
                    int ordinal = sl0.a.ordinal();
                    if (ordinal == 2) {
                        i7 = R.string.settings_safety_lock_turn_head;
                    } else if (ordinal == 3) {
                        i7 = R.string.settings_safety_lock_passed;
                    } else if (ordinal == 4) {
                        i7 = R.string.settings_safety_lock_not_recognised;
                    } else if (ordinal != 5) {
                        int C = AbstractC8195vw.C(sl0.b);
                        i7 = C != 0 ? C != 1 ? C != 4 ? R.string.settings_safety_lock_hold_still : R.string.settings_safety_lock_looking_for_owner : R.string.settings_safety_lock_come_closer : R.string.settings_safety_lock_look_at_camera;
                    } else {
                        i7 = R.string.settings_safety_lock_timed_out;
                    }
                }
                AbstractC2020Tk2.b(p13.g(i7, to), null, ((SL0) b2.getValue()).a == EnumC1931So1.Q ? a : K03.e().q, 0L, null, C3370ce0.T, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f), to, 196608, 0, 64986);
                float f6 = 14;
                InterfaceC0216Cb1 b5 = a.b(LZ2.f(androidx.compose.foundation.layout.a.e(AbstractC4244g8.d(c9113zb17, f6, to, c9113zb17, 0.86f), 0.75f), AbstractC6304oM1.b(28)), ZK.b, c2366Wt0);
                I61 e2 = AbstractC5426kr.e(c2657Zo, false);
                int i13 = to.P;
                InterfaceC3431ct1 n4 = to.n();
                InterfaceC0216Cb1 h5 = CP0.h(to, b5);
                if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    c0995Jo0 = c0995Jo03;
                    to.m(c0995Jo0);
                } else {
                    c0995Jo0 = c0995Jo03;
                    to.o0();
                }
                YQ2.c(to, c6060nO5, e2);
                YQ2.c(to, c6060nO6, n4);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i13))) {
                    c6060nO = c6060nO7;
                    AbstractC4244g8.n(i13, to, i13, c6060nO);
                } else {
                    c6060nO = c6060nO7;
                }
                YQ2.c(to, c6060nO8, h5);
                int ordinal2 = ((MB1) interfaceC1367Nd12.getValue()).ordinal();
                if (ordinal2 == 0) {
                    f = f6;
                    c6060nO2 = c6060nO8;
                    c6060nO3 = c6060nO;
                    c6060nO4 = c6060nO5;
                    c0995Jo02 = c0995Jo0;
                    interfaceC1693Qh2 = interfaceC1693Qh;
                    c9113zb1 = c9113zb17;
                    to.b0(-1008332699);
                    ql0 = ql04;
                    z2 = false;
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_lock_getting_ready, to), null, K03.e().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 0, 0, 65530);
                    to.r(false);
                } else if (ordinal2 != 1) {
                    to.b0(-1193388122);
                    int ordinal3 = ((MB1) interfaceC1367Nd12.getValue()).ordinal();
                    c6060nO2 = c6060nO8;
                    c6060nO3 = c6060nO;
                    c6060nO4 = c6060nO5;
                    c0995Jo02 = c0995Jo0;
                    interfaceC1693Qh2 = interfaceC1693Qh;
                    c9113zb1 = c9113zb17;
                    f = f6;
                    AbstractC2020Tk2.b(p13.g(ordinal3 != 2 ? ordinal3 != 3 ? ordinal3 != 4 ? R.string.settings_safety_lock_engine_failed : R.string.settings_safety_lock_no_model : R.string.settings_safety_lock_no_owner : R.string.settings_safety_lock_need_camera, to), androidx.compose.foundation.layout.a.m(c9113zb17, 24), K03.e().q, 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 48, 0, 65016);
                    to.r(false);
                    z2 = false;
                    ql0 = ql04;
                } else {
                    f = f6;
                    c6060nO2 = c6060nO8;
                    c6060nO3 = c6060nO;
                    c6060nO4 = c6060nO5;
                    c0995Jo02 = c0995Jo0;
                    interfaceC1693Qh2 = interfaceC1693Qh;
                    c9113zb1 = c9113zb17;
                    to.b0(-1193864778);
                    b(!((SL0) b2.getValue()).a.a(), interfaceC9036zI03, new C1(29, applicationContext, ql04), to, 64);
                    c((SL0) b2.getValue(), to, 0);
                    to.r(false);
                    r1 = 0;
                    z3 = true;
                    ql0 = ql04;
                    to.r(z3);
                    str8 = (String) interfaceC1367Nd14.getValue();
                    to.b0(-1869240377);
                    if (str8 != null) {
                        c9113zb12 = c9113zb1;
                    } else {
                        C9113zb1 c9113zb18 = c9113zb1;
                        AbstractC8216w03.a(to, d.f(c9113zb18, 8));
                        c9113zb12 = c9113zb18;
                        AbstractC2020Tk2.b(str8, null, K03.e().o, 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65018);
                    }
                    to.r(r1);
                    c9113zb13 = c9113zb12;
                    if (((SL0) AbstractC4244g8.i(c9113zb13, 16, to, b2)).a != EnumC1931So1.R || ((SL0) b2.getValue()).a == EnumC1931So1.S) {
                        f2 = 0.86f;
                        z4 = true;
                    } else {
                        z4 = r1;
                        f2 = 0.86f;
                    }
                    InterfaceC0216Cb1 d = d.d(c9113zb13, f2);
                    C7547tL a4 = AbstractC7047rL.a(AbstractC3385ci.g(f5), C7363sb1.a0, to, 6);
                    int i14 = to.P;
                    InterfaceC3431ct1 n5 = to.n();
                    InterfaceC0216Cb1 h6 = CP0.h(to, d);
                    if (interfaceC1693Qh2 instanceof InterfaceC1693Qh) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo02);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, c6060nO4, a4);
                    YQ2.c(to, c6060nO6, n5);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i14))) {
                        AbstractC4244g8.n(i14, to, i14, c6060nO3);
                    }
                    YQ2.c(to, c6060nO2, h6);
                    to.b0(-1008305199);
                    if (z4 && ((MB1) interfaceC1367Nd12.getValue()) == mb1) {
                        C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                        QL0 ql05 = ql0;
                        interfaceC1367Nd1 = interfaceC1367Nd14;
                        ql02 = ql05;
                        c9113zb14 = c9113zb13;
                        AbstractC6028nG.c(new D1(29, ql05, interfaceC1367Nd14), d.d(c9113zb13, 1.0f), false, AbstractC6304oM1.b(f), AbstractC1429Nt.a(K03.e().k, 0L, 0L, 0L, to, 14), null, null, null, null, AbstractC2800aN.a, to, 805306416, 484);
                    } else {
                        c9113zb14 = c9113zb13;
                        interfaceC1367Nd1 = interfaceC1367Nd14;
                        ql02 = ql0;
                    }
                    to.r(r1);
                    if (interfaceC0439Ef07 != null) {
                        to.b0(-1192235325);
                        C6054nM1 b6 = AbstractC6304oM1.b(f);
                        C9113zb1 c9113zb19 = c9113zb14;
                        InterfaceC0216Cb1 d2 = d.d(c9113zb19, 1.0f);
                        to.b0(-1008288671);
                        boolean z5 = (i6 & 3670016) == 1048576 ? true : r1;
                        Object Q9 = to.Q();
                        if (!z5) {
                            obj5 = Q9;
                        }
                        C3985f6 c3985f6 = new C3985f6(interfaceC0439Ef07, interfaceC1367Nd1, 3);
                        to.l0(c3985f6);
                        obj5 = c3985f6;
                        to.r(r1);
                        str9 = str13;
                        interfaceC0439Ef05 = interfaceC0439Ef07;
                        AbstractC6028nG.g((InterfaceC0439Ef0) obj5, d2, false, b6, null, null, null, null, null, AbstractC1416Np2.o(-980568735, to, new C4996j80(str13, r1)), to, 805306416, 500);
                        to.r(r1);
                        c9113zb16 = c9113zb19;
                    } else {
                        interfaceC0439Ef05 = interfaceC0439Ef07;
                        str9 = str13;
                        InterfaceC1367Nd1 interfaceC1367Nd17 = interfaceC1367Nd1;
                        C9113zb1 c9113zb110 = c9113zb14;
                        if (booleanValue) {
                            to.b0(-1191904059);
                            String h7 = p13.h(R.string.settings_safety_lock_open_title, new Object[]{str}, to);
                            C6054nM1 b7 = AbstractC6304oM1.b(f);
                            InterfaceC0216Cb1 d3 = d.d(c9113zb110, 1.0f);
                            to.b0(-1008275028);
                            boolean g7 = to.g(interfaceC0543Ff0) | to.g(h7);
                            Object Q10 = to.Q();
                            Object obj15 = Q10;
                            if (g7 || Q10 == c0767Hj0) {
                                C5247k80 c5247k80 = new C5247k80(interfaceC0543Ff0, h7, interfaceC1367Nd17, r1);
                                to.l0(c5247k80);
                                obj15 = c5247k80;
                            }
                            to.r(r1);
                            AbstractC6028nG.g((InterfaceC0439Ef0) obj15, d3, false, b7, null, null, null, null, null, AbstractC2800aN.b, to, 805306416, 500);
                            to.r(r1);
                            c9113zb16 = c9113zb110;
                        } else {
                            if (((MB1) interfaceC1367Nd12.getValue()) != mb12) {
                                to.b0(-1191448576);
                                AbstractC2020Tk2.b(p13.g(R.string.settings_safety_lock_no_screen_lock, to), null, K03.e().m, 0L, null, null, null, 0L, null, C1496Oj2.a(), 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65018);
                                c9113zb15 = c9113zb110;
                                AbstractC6028nG.g(new C4316gQ(str2, ql02, m, interfaceC1367Nd15, interfaceC1367Nd13, interfaceC7329sT, applicationContext), d.d(c9113zb110, 1.0f), false, AbstractC6304oM1.b(f), null, null, null, null, null, AbstractC2800aN.c, to, 805306416, 500);
                                to.r(r1);
                            } else {
                                c9113zb15 = c9113zb110;
                                to.b0(-1190591364);
                                to.r(r1);
                            }
                            c9113zb16 = c9113zb15;
                        }
                    }
                    RX2.c(interfaceC0439Ef02, d.d(c9113zb16, 1.0f), false, null, null, null, null, null, null, AbstractC2800aN.d, to, ((i6 >> 9) & 14) | 805306416, 508);
                    to.r(true);
                    to.r(true);
                    interfaceC0216Cb12 = c9113zb16;
                    str10 = str9;
                    interfaceC0439Ef04 = interfaceC0439Ef05;
                    str11 = str12;
                }
                z3 = true;
                r1 = z2;
                to.r(z3);
                str8 = (String) interfaceC1367Nd14.getValue();
                to.b0(-1869240377);
                if (str8 != null) {
                }
                to.r(r1);
                c9113zb13 = c9113zb12;
                if (((SL0) AbstractC4244g8.i(c9113zb13, 16, to, b2)).a != EnumC1931So1.R) {
                }
                f2 = 0.86f;
                z4 = true;
                InterfaceC0216Cb1 d4 = d.d(c9113zb13, f2);
                C7547tL a42 = AbstractC7047rL.a(AbstractC3385ci.g(f5), C7363sb1.a0, to, 6);
                int i142 = to.P;
                InterfaceC3431ct1 n52 = to.n();
                InterfaceC0216Cb1 h62 = CP0.h(to, d4);
                if (interfaceC1693Qh2 instanceof InterfaceC1693Qh) {
                }
            } else {
                to.V();
                interfaceC0216Cb12 = interfaceC0216Cb1;
                str11 = str5;
                str10 = str6;
            }
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C5497l80(str, str2, interfaceC0439Ef0, interfaceC0439Ef02, interfaceC0216Cb12, str11, interfaceC0439Ef04, str10, i, i2);
                return;
            }
            return;
        }
        str5 = str3;
        i4 = i2 & 64;
        if (i4 == 0) {
        }
        i5 = 128 & i2;
        if (i5 == 0) {
        }
        i6 = i9;
        if ((i6 & 23967451) == 4793490) {
        }
        C9113zb1 c9113zb172 = C9113zb1.b;
        if (i10 == 0) {
        }
        if (i4 == 0) {
        }
        if (i5 != 0) {
        }
        Context context3 = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        Context applicationContext2 = context3.getApplicationContext();
        InterfaceC9036zI0 interfaceC9036zI022 = (InterfaceC9036zI0) to.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
        InterfaceC0259Cm0 interfaceC0259Cm02 = (InterfaceC0259Cm0) to.l(AbstractC3560dP.j);
        Q = to.Q();
        Object obj62 = Q;
        if (Q == c0767Hj0) {
        }
        InterfaceC7329sT interfaceC7329sT2 = ((C3810eP) obj62).N;
        to.b0(-621435410);
        Q2 = to.Q();
        Object obj72 = Q2;
        if (Q2 == c0767Hj0) {
        }
        C7996v80 c7996v802 = (C7996v80) obj72;
        k = AbstractC2628Zg2.k(-621429150, to, false);
        if (k != c0767Hj0) {
        }
        QL0 ql042 = (QL0) obj;
        to.r(false);
        InterfaceC1367Nd1 b22 = AbstractC6217o03.b(ql042.h, to);
        InterfaceC1367Nd1 m3 = AbstractC6217o03.m(interfaceC0439Ef0, to);
        to.b0(-621423788);
        Q3 = to.Q();
        MB1 mb122 = MB1.N;
        C7562tO2 c7562tO22 = C7562tO2.d0;
        Object obj82 = Q3;
        if (Q3 == c0767Hj0) {
        }
        InterfaceC1367Nd1 interfaceC1367Nd122 = (InterfaceC1367Nd1) obj82;
        k2 = AbstractC2628Zg2.k(-621421520, to, false);
        if (k2 != c0767Hj0) {
        }
        InterfaceC1367Nd1 interfaceC1367Nd132 = (InterfaceC1367Nd1) obj2;
        k3 = AbstractC2628Zg2.k(-621419694, to, false);
        Object obj92 = k3;
        if (k3 == c0767Hj0) {
        }
        InterfaceC1367Nd1 interfaceC1367Nd142 = (InterfaceC1367Nd1) obj92;
        InterfaceC0439Ef0 interfaceC0439Ef072 = interfaceC0439Ef06;
        k4 = AbstractC2628Zg2.k(-621417814, to, false);
        Object obj102 = k4;
        if (k4 == c0767Hj0) {
        }
        InterfaceC1367Nd1 interfaceC1367Nd152 = (InterfaceC1367Nd1) obj102;
        k5 = AbstractC2628Zg2.k(-621416138, to, false);
        Object obj112 = k5;
        if (k5 == c0767Hj0) {
        }
        boolean booleanValue2 = ((Boolean) obj112).booleanValue();
        to.r(false);
        to.b0(-621413700);
        Q4 = to.Q();
        Object obj122 = Q4;
        if (Q4 == c0767Hj0) {
        }
        InterfaceC1367Nd1 interfaceC1367Nd162 = (InterfaceC1367Nd1) obj122;
        to.r(false);
        H2 h23 = new H2(6);
        to.b0(-621405794);
        Q5 = to.Q();
        if (Q5 != c0767Hj0) {
        }
        to.r(false);
        C6315oP0 r3 = AbstractC2819aR2.r(h23, (InterfaceC0543Ff0) obj3, to, 56);
        C5997n80 c5997n802 = new C5997n80(context3, c7996v802, ql042, interfaceC7329sT2, str2, m3, interfaceC1367Nd152, interfaceC1367Nd132, applicationContext2, interfaceC1367Nd142);
        to.b0(529770389);
        Context context22 = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        InterfaceC1367Nd1 m22 = AbstractC6217o03.m(c5997n802, to);
        H2 h222 = new H2(7);
        to.b0(-464903137);
        g = to.g(m22);
        Object Q72 = to.Q();
        if (g) {
        }
        z = false;
        DX dx2 = new DX(m22, false ? 1 : 0);
        to.l0(dx2);
        obj4 = dx2;
        to.r(z);
        C6315oP0 r22 = AbstractC2819aR2.r(h222, (InterfaceC0543Ff0) obj4, to, 8);
        to.b0(-464895377);
        g2 = to.g(context22);
        Object Q82 = to.Q();
        Object obj132 = Q82;
        if (!g2) {
        }
        A1 a12 = new A1(context22, m22, r22, 15);
        to.l0(a12);
        obj132 = a12;
        InterfaceC0543Ff0 interfaceC0543Ff02 = (InterfaceC0543Ff0) obj132;
        to.r(false);
        to.r(false);
        Boolean bool2 = (Boolean) interfaceC1367Nd162.getValue();
        bool2.getClass();
        AbstractC6793qJ2.e(to, new C3994f80(r3, interfaceC1367Nd162, interfaceC1367Nd122, applicationContext2, ql042, null), bool2);
        AbstractC6793qJ2.e(to, new C4245g80(ql042, interfaceC1367Nd122, null), (MB1) interfaceC1367Nd122.getValue());
        AbstractC6793qJ2.e(to, new C4747i80(interfaceC0259Cm02, c7996v802, ql042, b22, str2, m3, interfaceC1367Nd152, interfaceC1367Nd132, interfaceC7329sT2, applicationContext2, null), ((SL0) b22.getValue()).a);
        InterfaceC0216Cb1 a22 = a.a(d.c, K03.d(), null, 6);
        to.b0(-621293425);
        Q6 = to.Q();
        Object obj142 = Q6;
        if (Q6 == c0767Hj0) {
        }
        to.r(false);
        InterfaceC0216Cb1 n6 = androidx.compose.foundation.layout.a.n(FY2.e(a.d(a22, (C7121rd1) obj142, null, false, null, null, C3309cP.l0, 28), FY2.d(0, to, 0, 1)), 22, 18);
        C7547tL a32 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
        int i112 = to.P;
        InterfaceC3431ct1 n22 = to.n();
        InterfaceC0216Cb1 h8 = CP0.h(to, n6);
        KO.f.getClass();
        C0995Jo0 c0995Jo032 = JO.b;
        interfaceC1693Qh = to.a;
        if (interfaceC1693Qh instanceof InterfaceC1693Qh) {
        }
    }

    public static final void b(boolean z, InterfaceC9036zI0 interfaceC9036zI0, C1 c1, TO to, int i) {
        to.d0(-1900032112);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(-576144675);
        Object Q = to.Q();
        Object obj = OO.a;
        Object obj2 = Q;
        if (Q == obj) {
            C6264oC1 c6264oC1 = new C6264oC1(context);
            c6264oC1.setScaleType(EnumC5764mC1.FILL_CENTER);
            to.l0(c6264oC1);
            obj2 = c6264oC1;
        }
        C6264oC1 c6264oC12 = (C6264oC1) obj2;
        Object k = AbstractC2628Zg2.k(-576141228, to, false);
        if (k == obj) {
            k = Executors.newSingleThreadExecutor();
            to.l0(k);
        }
        ExecutorService executorService = (ExecutorService) k;
        to.r(false);
        AbstractC6793qJ2.b(C0589Fq2.a, new C3489d70(executorService, 1), to);
        AbstractC6793qJ2.b(Boolean.valueOf(z), new L3(z, context, c6264oC12, executorService, interfaceC9036zI0, c1), to);
        androidx.compose.ui.viewinterop.a.a(new C4743i70(c6264oC12, 1), d.c, null, to, 48);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4364gc(z, interfaceC9036zI0, c1, i, 3);
        }
    }

    public static final void c(SL0 sl0, TO to, int i) {
        int i2;
        int i3;
        FillElement fillElement;
        to.d0(2074158660);
        if ((i & 14) == 0) {
            i2 = (to.g(sl0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            C3696dx0 e = BX2.e(0, to, "lock");
            C3229c5 c3229c5 = AbstractC5473l20.d;
            C2945ax0 a2 = BX2.a(e, 0.0f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(2000, 0, c3229c5, 2), 1, 4), "sweep", to, 29112, 0);
            C2945ax0 a3 = BX2.a(e, 0.0f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(1100, 0, c3229c5, 2), 1, 4), "arrows", to, 29112, 0);
            J92 b2 = AbstractC1881Sc.b(sl0.c, AbstractC4833iT2.q(180, 0, null, 6), "progress", to, 3120, 20);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            long j = C1589Ph.c().k;
            c1589Ph.a();
            long j2 = C1589Ph.c().o;
            FillElement fillElement2 = d.c;
            to.b0(-1113456089);
            boolean f = to.f(j2) | ((i2 & 14) == 4) | to.f(j) | to.g(a2) | to.g(b2) | to.g(a3);
            Object Q = to.Q();
            if (f || Q == OO.a) {
                i3 = 6;
                fillElement = fillElement2;
                Object c6747q80 = new C6747q80(sl0, j2, j, a2, b2, a3);
                to.l0(c6747q80);
                Q = c6747q80;
            } else {
                fillElement = fillElement2;
                i3 = 6;
            }
            to.r(false);
            FY2.a(fillElement, (InterfaceC0543Ff0) Q, to, i3);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5234k5(sl0, i, 7);
        }
    }

    public static final void d(String str, QL0 ql0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC7329sT interfaceC7329sT, Context context, String str2) {
        int i;
        if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
            return;
        }
        interfaceC1367Nd12.setValue(Boolean.TRUE);
        File file = W5.a;
        String l0 = AbstractC1564Pa2.l0(str, ':', str);
        synchronized (ql0.a) {
            i = ql0.b.h;
        }
        StringBuilder o = AbstractC8195vw.o("FACELOCK open where=", l0, " via=", str2, " frames=");
        o.append(i);
        W5.c(o.toString());
        Long l = (Long) interfaceC1367Nd13.getValue();
        if (l != null) {
            KX2.d(interfaceC7329sT, AbstractC7349sY.b, 0, new C6247o80(context, l.longValue(), null), 2);
        }
        interfaceC1367Nd13.setValue(null);
        ((InterfaceC0439Ef0) interfaceC1367Nd1.getValue()).a();
    }

    public static final void e(InterfaceC2712a10 interfaceC2712a10, WF1 wf1, float f, long j, long j2) {
        long j3 = j2;
        long c = wf1.c();
        float g = wf1.g() / 2.0f;
        float B = interfaceC2712a10.B(12);
        int i = 0;
        while (i < 3) {
            float f2 = ((i / 3.0f) + f) % 1.0f;
            long i2 = C7891ui1.i(c, C7891ui1.j((interfaceC2712a10.B(22) * f2) + interfaceC2712a10.B(10) + g, j3));
            float f3 = (1.0f - f2) * 0.9f;
            long j4 = C7891ui1.j(-B, j3);
            long j5 = c;
            long j6 = C7891ui1.j(B, HO2.a(-C7891ui1.f(j2), C7891ui1.e(j2)));
            float f4 = 4;
            interfaceC2712a10.w(ZK.b(f3, j), i2, C7891ui1.i(C7891ui1.i(i2, j4), j6), interfaceC2712a10.B(f4), (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
            interfaceC2712a10.w(ZK.b(f3, j), i2, C7891ui1.h(C7891ui1.i(i2, j4), j6), interfaceC2712a10.B(f4), (r24 & 16) != 0 ? 0 : 1, (r24 & 32) != 0 ? null : null, 1.0f, null, 3);
            i++;
            j3 = j2;
            c = j5;
            B = B;
        }
    }
}
