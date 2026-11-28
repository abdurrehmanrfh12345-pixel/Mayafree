package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.getmaya.android.assistant.MayaVoiceInteractionService;
import com.getmaya.android.automation.MayaNotificationListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: rZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7106rZ2 {
    public static WV2 a;
    public static C1854Rv0 b;

    public static final void a(C6614pb1 c6614pb1, TO to, int i) {
        int i2;
        boolean z;
        to.d0(928988204);
        if ((i & 14) == 0) {
            i2 = (to.i(c6614pb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(870187924);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC5717m03.i(0);
                to.l0(Q);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) Q;
            Object k = AbstractC2628Zg2.k(870189408, to, false);
            if (k == c0767Hj0) {
                k = new C4635hh(23, c2663Zp1);
                to.l0(k);
            }
            to.r(false);
            d((InterfaceC0439Ef0) k, to, 6);
            c2663Zp1.h();
            try {
                z = ((PowerManager) context.getSystemService("power")).isIgnoringBatteryOptimizations(context.getPackageName());
            } catch (Exception unused) {
                z = true;
            }
            boolean z2 = z;
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, FL1.a0, to, 3080, 6);
            boolean canDrawOverlays = Settings.canDrawOverlays(context);
            InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
            boolean A = C1310Mp0.A(context);
            C3707e c3707e = C3707e.a;
            EnumC6462p l = C3707e.l(context);
            boolean z3 = MayaVoiceInteractionService.N;
            i(AbstractC1416Np2.o(-226707930, to, new QX1(z2, canDrawOverlays, A, l, p13.d(context), context, interfaceC1367Nd1)), AbstractC1416Np2.o(288812519, to, new C7988v60(z2, c6614pb1, interfaceC1367Nd1, 3)), to, 54);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new H4(i, 17, c6614pb1);
        }
    }

    public static final void b(IW1 iw1, C6614pb1 c6614pb1, C6614pb1 c6614pb12, TO to, int i) {
        to.d0(-708268722);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        C4006fB0 f = AbstractC6603pY2.f(to);
        to.b0(-886858299);
        Object Q2 = to.Q();
        if (Q2 == c0767Hj0) {
            Q2 = new AtomicBoolean(false);
            to.l0(Q2);
        }
        AtomicBoolean atomicBoolean = (AtomicBoolean) Q2;
        to.r(false);
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, FL1.b0, to, 3080, 6);
        AbstractC6793qJ2.e(to, new RX1(null, interfaceC1367Nd1, context), C0589Fq2.a);
        i(AbstractC1416Np2.o(12272328, to, new I4(f, 24)), AbstractC1416Np2.o(1806457673, to, new C7217s1(f, (AS) interfaceC7329sT, context, iw1, c6614pb1, atomicBoolean, c6614pb12)), to, 54);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C9008zB0(iw1, c6614pb1, c6614pb12, i, 1);
        }
    }

    public static final void c(EnumC5787mI0 enumC5787mI0, InterfaceC9036zI0 interfaceC9036zI0, C0489Er2 c0489Er2, TO to, int i) {
        int i2;
        to.d0(-709389590);
        if ((i & 6) == 0) {
            i2 = (to.g(enumC5787mI0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.i(c0489Er2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 147) == 146 && to.F()) {
            to.V();
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                interfaceC9036zI0 = (InterfaceC9036zI0) to.l(AbstractC7048rL0.a);
            } else {
                to.V();
            }
            int i3 = i2 & (-113);
            to.s();
            if (enumC5787mI0 == EnumC5787mI0.ON_DESTROY) {
                throw new IllegalArgumentException("LifecycleEventEffect cannot be used to listen for Lifecycle.Event.ON_DESTROY, since Compose disposes of the composition before ON_DESTROY observers are invoked.");
            }
            InterfaceC1367Nd1 m = AbstractC6217o03.m(c0489Er2, to);
            boolean g = ((i3 & 14) == 4) | to.g(m) | to.i(interfaceC9036zI0);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                Q = new C8036vI0(interfaceC9036zI0, enumC5787mI0, m, 0);
                to.l0(Q);
            }
            AbstractC6793qJ2.b(interfaceC9036zI0, (InterfaceC0543Ff0) Q, to);
        }
        InterfaceC9036zI0 interfaceC9036zI02 = interfaceC9036zI0;
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1((Object) enumC5787mI0, (Object) interfaceC9036zI02, (InterfaceC0751Hf0) c0489Er2, i, 26);
        }
    }

    public static final void d(InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(1139352136);
        if ((i & 14) == 0) {
            i2 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) to.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            AbstractC6793qJ2.b(interfaceC9036zI0, new C6916qo1(interfaceC9036zI0, interfaceC0439Ef0), to);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new H4(i, 18, interfaceC0439Ef0);
        }
    }

    public static final void e(C6614pb1 c6614pb1, TO to, int i) {
        to.d0(367274928);
        if ((((i & 14) == 0 ? (to.i(c6614pb1) ? 4 : 2) | i : i) & 11) == 2 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(648120799);
            Object Q = to.Q();
            Object obj = OO.a;
            if (Q == obj) {
                int i2 = Build.VERSION.SDK_INT;
                ArrayList o = TK.o(new OX1(NX1.N, "Microphone", "So you can talk to Maya. Required.", Collections.singletonList("android.permission.RECORD_AUDIO"), true, false, 32));
                if (i2 >= 33) {
                    o.add(new OX1(NX1.O, "Notifications", "Maya's own notification, which keeps her running in the background.", Collections.singletonList("android.permission.POST_NOTIFICATIONS"), false, false, 48));
                }
                o.add(new OX1(NX1.P, "Camera", "So she can take a photo or look at what you point the phone at.", Collections.singletonList("android.permission.CAMERA"), false, false, 48));
                o.add(new OX1(NX1.Q, "Phone calls", "So she can place a call for you.", Collections.singletonList("android.permission.CALL_PHONE"), false, false, 48));
                o.add(new OX1(NX1.R, "Contacts", "So a name is enough — she looks up the number.", Collections.singletonList("android.permission.READ_CONTACTS"), false, false, 48));
                o.add(new OX1(NX1.S, "SMS", "So she can send a text message.", Collections.singletonList("android.permission.SEND_SMS"), false, false, 48));
                o.add(new OX1(NX1.T, "Location", "Weather, navigation, and where you are.", TK.m("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"), false, true, 16));
                o.add(new OX1(NX1.U, "Gallery & files", "So she can find a photo or file and send it.", i2 >= 33 ? TK.m("android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO") : Collections.singletonList("android.permission.READ_EXTERNAL_STORAGE"), false, true, 16));
                o.add(new OX1(NX1.V, "Answer & manage calls", "So she can announce who is calling and answer or reject it.", TK.m("android.permission.READ_PHONE_STATE", "android.permission.ANSWER_PHONE_CALLS", "android.permission.READ_CALL_LOG"), false, false, 48));
                if (i2 >= 31) {
                    o.add(new OX1(NX1.W, "Bluetooth", "So her voice plays on your earbuds or speaker.", Collections.singletonList("android.permission.BLUETOOTH_CONNECT"), false, false, 48));
                }
                to.l0(o);
                Q = o;
            }
            List<OX1> list = (List) Q;
            Object k = AbstractC2628Zg2.k(648123022, to, false);
            if (k == obj) {
                k = AbstractC5717m03.i(0);
                to.l0(k);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) k;
            to.r(false);
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, FL1.c0, to, 3080, 6);
            to.b0(648149770);
            Object Q2 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q2 == obj) {
                Q2 = AbstractC6217o03.g(H30.N, c7562tO2);
                to.l0(Q2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q2;
            Object k2 = AbstractC2628Zg2.k(648152303, to, false);
            if (k2 == obj) {
                k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
            to.r(false);
            H2 h2 = new H2(5);
            to.b0(648157386);
            boolean g = to.g(interfaceC1367Nd1);
            Object Q3 = to.Q();
            if (g || Q3 == obj) {
                Q3 = new C8036vI0(interfaceC1367Nd1, interfaceC1367Nd13, c2663Zp1, 26);
                to.l0(Q3);
            }
            to.r(false);
            C6315oP0 r = AbstractC2819aR2.r(h2, (InterfaceC0543Ff0) Q3, to, 8);
            to.b0(648161722);
            Object Q4 = to.Q();
            if (Q4 == obj) {
                Q4 = new C4635hh(24, c2663Zp1);
                to.l0(Q4);
            }
            to.r(false);
            d((InterfaceC0439Ef0) Q4, to, 6);
            c2663Zp1.h();
            int e = CP0.e(UK.t(list, 10));
            if (e < 16) {
                e = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(e);
            for (OX1 ox1 : list) {
                linkedHashMap.put(ox1.a, Boolean.valueOf(AbstractC6857qZ2.b(ox1, new VX1(context, 1))));
            }
            boolean z = RQ2.b(context, "android.permission.RECORD_AUDIO") == 0;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (!TX2.b(linkedHashMap.get(((OX1) obj2).a), Boolean.TRUE)) {
                    arrayList.add(obj2);
                }
            }
            List list2 = (List) interfaceC1367Nd12.getValue();
            Boolean bool = (Boolean) interfaceC1367Nd13.getValue();
            bool.getClass();
            AbstractC6793qJ2.f(list2, bool, new WX1(r, interfaceC1367Nd13, interfaceC1367Nd12, context, null), to);
            i(AbstractC1416Np2.o(-370811402, to, new C5258kB(list, z, linkedHashMap, interfaceC1367Nd12, interfaceC1367Nd1, context)), AbstractC1416Np2.o(323835605, to, new C7075rS(arrayList, c6614pb1, z, interfaceC1367Nd13, interfaceC1367Nd12)), to, 54);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new H4(i, 19, c6614pb1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0122, code lost:
    
        if (defpackage.TX2.b(r51.Q(), java.lang.Integer.valueOf(r5)) == false) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(PX1 px1, int i, int i2, TO to, int i3) {
        C1727Qp1 c1727Qp1;
        C2449Xo c2449Xo;
        C6060nO c6060nO;
        int i4;
        long j;
        to.d0(-1363996292);
        int i5 = (i3 & 14) == 0 ? (to.g(px1) ? 4 : 2) | i3 : i3;
        if ((i3 & 112) == 0) {
            i5 |= to.e(i) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i5 |= to.e(i2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i5 & 731) == 146 && to.F()) {
            to.V();
            i4 = i;
        } else {
            int ordinal = px1.ordinal();
            if (ordinal == 0) {
                to.b0(-1431353478);
                c1727Qp1 = new C1727Qp1(p13.g(R.string.shell_setup_key_title, to), p13.g(R.string.shell_setup_key_subtitle, to));
                to.r(false);
            } else if (ordinal == 1) {
                to.b0(-1431348162);
                c1727Qp1 = new C1727Qp1(p13.g(R.string.shell_setup_perms_title, to), p13.g(R.string.shell_setup_perms_subtitle, to));
                to.r(false);
            } else {
                if (ordinal != 2) {
                    throw AbstractC5894mj.e(-1431600761, to, false);
                }
                to.b0(-1431342880);
                c1727Qp1 = new C1727Qp1(p13.g(R.string.shell_setup_access_title, to), p13.g(R.string.shell_setup_access_subtitle, to));
                to.r(false);
            }
            String str = (String) c1727Qp1.N;
            String str2 = (String) c1727Qp1.O;
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = X51.e;
            float f2 = X51.d;
            InterfaceC0216Cb1 n = a.n(c9113zb1, f, f2);
            C3841eW2 c3841eW2 = AbstractC3385ci.c;
            C2449Xo c2449Xo2 = C7363sb1.a0;
            C7547tL a2 = AbstractC7047rL.a(c3841eW2, c2449Xo2, to, 0);
            int i6 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, n);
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
            C6060nO c6060nO2 = JO.f;
            YQ2.c(to, c6060nO2, a2);
            C6060nO c6060nO3 = JO.e;
            YQ2.c(to, c6060nO3, n2);
            C6060nO c6060nO4 = JO.g;
            if (to.O) {
                c2449Xo = c2449Xo2;
            } else {
                c2449Xo = c2449Xo2;
            }
            AbstractC4244g8.n(i6, to, i6, c6060nO4);
            C6060nO c6060nO5 = JO.d;
            YQ2.c(to, c6060nO5, h);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i7 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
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
            YQ2.c(to, c6060nO2, b2);
            YQ2.c(to, c6060nO3, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                AbstractC4244g8.n(i7, to, i7, c6060nO4);
            }
            YQ2.c(to, c6060nO5, h2);
            AbstractC1519Op1 d = NQ2.d(R.drawable.maya_logo, to);
            InterfaceC0216Cb1 l = d.l(c9113zb1, 40);
            float f3 = X51.c;
            C2449Xo c2449Xo3 = c2449Xo;
            AbstractC4088fV2.a(d, null, LZ2.f(l, AbstractC6304oM1.b(f3)), null, null, 0.0f, null, to, 56, 120);
            AbstractC8216w03.a(to, d.p(c9113zb1, f3));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a3 = AbstractC7047rL.a(c3841eW2, c2449Xo3, to, 0);
            int i8 = to.P;
            InterfaceC3431ct1 n4 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, layoutWeightElement);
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
            YQ2.c(to, c6060nO2, a3);
            YQ2.c(to, c6060nO3, n4);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                c6060nO = c6060nO4;
                AbstractC4244g8.n(i8, to, i8, c6060nO);
            } else {
                c6060nO = c6060nO4;
            }
            YQ2.c(to, c6060nO5, h3);
            String g = p13.g(R.string.shell_setup_header, to);
            C6655pl2 z2 = C1779Rc1.z();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            C6060nO c6060nO6 = c6060nO;
            AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z2, to, 0, 0, 65530);
            i4 = i;
            String h4 = p13.h(R.string.shell_setup_step_of, new Object[]{String.valueOf(i4 + 1), String.valueOf(i2)}, to);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(h4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            to.r(true);
            h(0, to);
            to.r(true);
            AbstractC8216w03.a(to, d.f(c9113zb1, f2));
            C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.g(X51.a), C7363sb1.X, to, 6);
            int i9 = to.P;
            InterfaceC3431ct1 n5 = to.n();
            InterfaceC0216Cb1 h5 = CP0.h(to, c9113zb1);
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
            YQ2.c(to, c6060nO2, b3);
            YQ2.c(to, c6060nO3, n5);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                AbstractC4244g8.n(i9, to, i9, c6060nO6);
            }
            YQ2.c(to, c6060nO5, h5);
            to.b0(-1149517953);
            for (int i10 = 0; i10 < i2; i10++) {
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                InterfaceC0216Cb1 f4 = LZ2.f(d.f(new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), 4), AbstractC6304oM1.a);
                if (i10 <= i4) {
                    C1589Ph.a.a();
                    j = C1589Ph.c().k;
                } else {
                    C1589Ph.a.a();
                    j = C1589Ph.c().j;
                }
                AbstractC5426kr.a(androidx.compose.foundation.a.b(f4, j, PO2.a), to, 0);
            }
            to.r(false);
            to.r(true);
            AbstractC8216w03.a(to, d.f(c9113zb1, X51.e));
            C6655pl2 E = C1779Rc1.E();
            C1589Ph c1589Ph2 = C1589Ph.a;
            c1589Ph2.a();
            AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, E, to, 0, 0, 65530);
            AbstractC8216w03.a(to, d.f(c9113zb1, X51.b));
            C6655pl2 I2 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            c1589Ph2.a();
            AbstractC2020Tk2.b(str2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65530);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new YX1(px1, i4, i2, i3);
        }
    }

    public static final void g(IW1 iw1, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        to.d0(826658948);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, new XX1(context, 1), to, 8, 6);
        boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
        to.b0(-727768759);
        boolean h = to.h(booleanValue);
        Object Q = to.Q();
        Object obj = OO.a;
        if (h || Q == obj) {
            boolean booleanValue2 = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
            PX1 px1 = PX1.P;
            PX1 px12 = PX1.O;
            Q = booleanValue2 ? TK.m(px12, px1) : TK.m(PX1.N, px12, px1);
            to.l0(Q);
        }
        List list = (List) Q;
        to.r(false);
        C2663Zp1 c2663Zp1 = (C2663Zp1) AbstractC9098zX2.b(new Object[0], null, FL1.d0, to, 3080, 6);
        PX1 px13 = (PX1) list.get(BU2.l(c2663Zp1.h(), 0, TK.l(list)));
        C6614pb1 c6614pb1 = new C6614pb1((Object) list, (Object) context, interfaceC0439Ef0, (Object) c2663Zp1, 9);
        boolean z = c2663Zp1.h() > 0;
        to.b0(-727755759);
        boolean g = to.g(c2663Zp1);
        Object Q2 = to.Q();
        if (g || Q2 == obj) {
            Q2 = new C4635hh(25, c2663Zp1);
            to.l0(Q2);
        }
        to.r(false);
        PU2.a(z, (InterfaceC0439Ef0) Q2, to, 0, 0);
        AbstractC6793qJ2.e(to, new ZX1(context, null), C0589Fq2.a);
        AbstractC6793qJ2.e(to, new C2846aY1(px13, (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, FL1.e0, to, 3080, 6), interfaceC1367Nd1, context, null), px13);
        FillElement fillElement = d.c;
        C1589Ph c1589Ph = C1589Ph.a;
        c1589Ph.a();
        ZK zk = new ZK(C1589Ph.c().f);
        c1589Ph.a();
        InterfaceC0216Cb1 b2 = XT2.b(XT2.c(CP0.a(androidx.compose.foundation.a.a(fillElement, UG.g0(TK.m(zk, new ZK(C1589Ph.c().s)), 0.0f, 0.0f, 14), null, 6), new C7809uO(3, 16))));
        C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
        int i2 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h2 = CP0.h(to, b2);
        KO.f.getClass();
        InterfaceC0439Ef0 interfaceC0439Ef02 = JO.b;
        if (!(to.a instanceof InterfaceC1693Qh)) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(interfaceC0439Ef02);
        } else {
            to.o0();
        }
        YQ2.c(to, JO.f, a2);
        YQ2.c(to, JO.e, n);
        C6060nO c6060nO = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
            AbstractC4244g8.n(i2, to, i2, c6060nO);
        }
        YQ2.c(to, JO.d, h2);
        f(px13, c2663Zp1.h(), list.size(), to, 0);
        int ordinal = px13.ordinal();
        if (ordinal == 0) {
            to.b0(1432595803);
            b(iw1, c6614pb1, c6614pb1, to, 8);
            to.r(false);
        } else if (ordinal == 1) {
            to.b0(1432598887);
            e(c6614pb1, to, 0);
            to.r(false);
        } else if (ordinal != 2) {
            to.b0(1460999613);
            to.r(false);
        } else {
            to.b0(1432601184);
            a(c6614pb1, to, 0);
            to.r(false);
        }
        to.r(true);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3977f4(iw1, interfaceC0439Ef0, i, 2);
        }
    }

    public static final void h(int i, TO to) {
        to.d0(1335127976);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            if (!((Boolean) AbstractC6571pQ2.d(KB2.b, to).getValue()).booleanValue()) {
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C8993z71(i, 11);
                    return;
                }
                return;
            }
            C2945ax0 a2 = BX2.a(BX2.e(0, to, "welcome"), 0.0f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(700, 0, AbstractC5473l20.d, 2), 2, 4), "welcomePhase", to, 29112, 0);
            String g = p13.g(R.string.shell_common_close, to);
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = X51.b;
            InterfaceC0216Cb1 n = a.n(androidx.compose.foundation.a.e(LZ2.f(c9113zb1, AbstractC6304oM1.b(f)), false, g, null, FL1.f0, 5), f, X51.a);
            to.b0(-694405771);
            boolean g2 = to.g(g);
            Object Q = to.Q();
            if (g2 || Q == OO.a) {
                Q = new C3334cV0(g, 24);
                to.l0(Q);
            }
            to.r(false);
            InterfaceC0216Cb1 b2 = AbstractC6832qT1.b(n, false, (InterfaceC0543Ff0) Q);
            C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.g(3), C7363sb1.Y, to, 54);
            int i2 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, b2);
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
            YQ2.c(to, JO.f, b3);
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            to.b0(-690333608);
            Iterator it = TK.m(Float.valueOf(0.35f), Float.valueOf(1.0f), Float.valueOf(0.6f)).iterator();
            while (it.hasNext()) {
                InterfaceC0216Cb1 f2 = LZ2.f(d.f(d.p(c9113zb1, 4), (Math.abs((((((Number) a2.Q.getValue()).floatValue() + ((Number) it.next()).floatValue()) % 1.0f) * 2.0f) - 1.0f) * 14) + 6), AbstractC6304oM1.a);
                C1589Ph.a.a();
                AbstractC5426kr.a(androidx.compose.foundation.a.b(f2, C1589Ph.c().k, PO2.a), to, 0);
            }
            to.r(false);
            to.r(true);
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C8993z71(i, 12);
        }
    }

    public static final void i(C5802mM c5802mM, C5802mM c5802mM2, TO to, int i) {
        int i2;
        InterfaceC1063Kf0 interfaceC1063Kf0;
        to.d0(-1319744689);
        if ((i & 14) == 0) {
            i2 = (to.i(c5802mM) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(c5802mM2) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
            interfaceC1063Kf0 = c5802mM2;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            FillElement fillElement = d.c;
            C3841eW2 c3841eW2 = AbstractC3385ci.c;
            C2449Xo c2449Xo = C7363sb1.a0;
            C7547tL a2 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, fillElement);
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
            YQ2.c(to, c6060nO, a2);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            C7797uL c7797uL = C7797uL.a;
            InterfaceC0216Cb1 e = FY2.e(c7797uL.a(c9113zb1, true), FY2.d(0, to, 0, 1));
            float f = X51.e;
            InterfaceC0216Cb1 o = a.o(e, f, 0.0f, 2);
            int i4 = (i2 << 9) & 7168;
            int i5 = i2;
            C7547tL a3 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
            int i6 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, o);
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
            YQ2.c(to, c6060nO, a3);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            c5802mM.i(c7797uL, to, Integer.valueOf(((i4 >> 6) & 112) | 6));
            to.r(true);
            InterfaceC0216Cb1 n3 = a.n(c9113zb1, f, X51.d);
            int i7 = ((i5 << 6) & 7168) | 6;
            C7547tL a4 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
            int i8 = to.P;
            InterfaceC3431ct1 n4 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, n3);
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
            YQ2.c(to, c6060nO, a4);
            YQ2.c(to, c6060nO2, n4);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                AbstractC4244g8.n(i8, to, i8, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h3);
            interfaceC1063Kf0 = c5802mM2;
            interfaceC1063Kf0.i(c7797uL, to, Integer.valueOf(((i7 >> 6) & 112) | 6));
            to.r(true);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6126ne1(c5802mM, interfaceC1063Kf0, i, 8);
        }
    }

    public static final void j(int i, TO to) {
        to.d0(-1341304836);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            C1854Rv0 q = M03.q();
            String g = p13.g(R.string.shell_setup_allowed, to);
            C1589Ph.a.a();
            AbstractC0699Gs0.a(q, g, d.l(C9113zb1.b, 22), C1589Ph.c().n, to, 384, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8993z71(i, 9);
        }
    }

    public static final void k(int i, TO to) {
        to.d0(766858641);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 f = LZ2.f(C9113zb1.b, AbstractC6304oM1.a);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            InterfaceC0216Cb1 n = a.n(androidx.compose.foundation.a.b(f, ZK.b(0.14f, C1589Ph.c().m), PO2.a), X51.c, X51.a);
            I61 e = AbstractC5426kr.e(C7363sb1.O, false);
            int i2 = to.P;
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            String g = p13.g(R.string.shell_common_pending, to);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().m, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8993z71(i, 10);
        }
    }

    public static final void l(C1854Rv0 c1854Rv0, String str, String str2, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(1069380979);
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
            i2 |= to.h(z) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= to.i(c5802mM) ? 131072 : 65536;
        }
        if ((374491 & i2) == 74898 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 q = a.q(d.d(C9113zb1.b, 1.0f), 0.0f, 0.0f, 0.0f, X51.b, 7);
            C1589Ph.a.a();
            C6054nM1 b2 = AbstractC6304oM1.b(C1589Ph.b().O * 14);
            float f = X51.c;
            HR2.b(q, interfaceC0439Ef0, b2, 0L, null, 0.0f, new C9169zp1(f, f, f, f), AbstractC1416Np2.o(-847477821, to, new C7075rS(z, c5802mM, c1854Rv0, str, str2)), to, ((i2 >> 9) & 112) | 14155782, 56);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C2920ar(c1854Rv0, str, str2, z, interfaceC0439Ef0, c5802mM, i);
        }
    }

    public static final C1854Rv0 m() {
        C1854Rv0 c1854Rv0 = b;
        if (c1854Rv0 != null) {
            return c1854Rv0;
        }
        C1750Qv0 c1750Qv0 = new C1750Qv0("Filled.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = AbstractC8936yt2.a;
        L62 l62 = new L62(ZK.b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new C7173rq1(9.0f, 16.17f));
        arrayList.add(new C6924qq1(4.83f, 12.0f));
        arrayList.add(new C8923yq1(-1.42f, 1.41f));
        arrayList.add(new C6924qq1(9.0f, 19.0f));
        arrayList.add(new C6924qq1(21.0f, 7.0f));
        arrayList.add(new C8923yq1(-1.41f, -1.41f));
        arrayList.add(C6174nq1.c);
        C1750Qv0.a(c1750Qv0, arrayList, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C1854Rv0 b2 = c1750Qv0.b();
        b = b2;
        return b2;
    }
}
