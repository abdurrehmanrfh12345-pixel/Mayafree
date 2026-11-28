package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: vg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8131vg extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8131vg(Object obj, Object obj2, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(3);
        this.O = i;
        this.P = obj;
        this.R = obj2;
        this.Q = interfaceC1367Nd1;
    }

    private final Object A(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            for (C1727Qp1 c1727Qp1 : TK.m(new C1727Qp1("everyone", p13.g(R.string.settings_voice_guardian_listen_everyone, to)), new C1727Qp1("boss", p13.g(R.string.settings_voice_guardian_listen_owner, to)))) {
                String str = (String) c1727Qp1.N;
                String str2 = (String) c1727Qp1.O;
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.Q;
                boolean b = TX2.b((String) interfaceC1367Nd1.getValue(), str);
                C6614pb1 c6614pb1 = new C6614pb1(str, (C6675pq2) this.R, interfaceC1367Nd1, (InterfaceC1367Nd1) this.P, 18);
                C5802mM o = AbstractC1416Np2.o(524050274, to, new C4909in(str2, 29));
                float f = AbstractC2186Va0.a;
                C1589Ph.a.a();
                TO to2 = to;
                AbstractC6028nG.d(b, c6614pb1, o, null, false, null, null, null, AbstractC2186Va0.a(0L, 0L, ZK.b(0.25f, C1589Ph.c().k), 0L, to, 3967), null, null, null, to, 384, 0, 3832);
                AbstractC8216w03.a(to2, d.p(C9113zb1.b, 6));
                to = to2;
            }
        }
        return C0589Fq2.a;
    }

    private final Object B(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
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
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            C1854Rv0 a0 = M03.a0();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC0699Gs0.a(a0, null, d.l(c9113zb1, 18), C1589Ph.c().m, to, 432, 0);
            float f = X51.b;
            String f2 = AbstractC6454oy.f(c9113zb1, f, to, R.string.shell_wake_health_title, to);
            C6655pl2 z = C1779Rc1.z();
            c1589Ph.a();
            long j = C1589Ph.c().p;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC2020Tk2.b(f2, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z, to, 0, 0, 65528);
            OV0.b(0, 0L, to, (InterfaceC0439Ef0) this.P, M03.y(), null, p13.g(R.string.shell_wake_health_dismiss, to), false);
            to.r(true);
            AbstractC8216w03.a(to, d.f(c9113zb1, X51.a));
            EnumC4208fz2 enumC4208fz2 = (EnumC4208fz2) this.Q;
            switch (enumC4208fz2) {
                case MIC_PERMISSION:
                    i = R.string.shell_wake_health_mic_permission;
                    break;
                case MIC_SILENCED:
                    i = R.string.shell_wake_health_mic_silenced;
                    break;
                case MIC_BUSY:
                    i = R.string.shell_wake_health_mic_busy;
                    break;
                case LEASE:
                    i = R.string.shell_wake_health_lease;
                    break;
                case BATTERY:
                    i = R.string.shell_wake_health_battery;
                    break;
                case AUTOSTART:
                case SWIPE_KILL:
                    i = R.string.shell_wake_health_autostart;
                    break;
                default:
                    throw new RuntimeException();
            }
            String g = p13.g(i, to);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            switch (enumC4208fz2) {
                case MIC_PERMISSION:
                    i2 = R.string.shell_wake_health_button_mic;
                    break;
                case MIC_SILENCED:
                case MIC_BUSY:
                    i2 = R.string.shell_wake_health_button_listen;
                    break;
                case LEASE:
                    i2 = R.string.shell_wake_health_button_rearm;
                    break;
                case BATTERY:
                    i2 = R.string.shell_wake_health_button_battery;
                    break;
                case AUTOSTART:
                case SWIPE_KILL:
                    i2 = R.string.shell_wake_health_button_autostart;
                    break;
                default:
                    throw new RuntimeException();
            }
            OV0.a(p13.g(i2, to), (InterfaceC0439Ef0) this.R, null, null, false, 0L, to, 0, 60);
        }
        return C0589Fq2.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 m = a.m(c9113zb1, 16);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, m);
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
            YQ2.c(to, c6060nO, a);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i2 = to.P;
            InterfaceC3431ct1 n2 = to.n();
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
            YQ2.c(to, c6060nO, b);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            C1854Rv0 c1854Rv0 = RQ2.a;
            if (c1854Rv0 == null) {
                C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Folder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i3 = AbstractC8936yt2.a;
                L62 l62 = new L62(ZK.b);
                C0622Fz a2 = AbstractC6454oy.a(10.59f, 4.59f);
                a2.f(10.21f, 4.21f, 9.7f, 4.0f, 9.17f, 4.0f);
                a2.h(4.0f);
                a2.g(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
                a2.j(2.0f, 18.0f);
                a2.g(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                a2.i(16.0f);
                a2.g(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                a2.q(8.0f);
                a2.g(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                a2.i(-8.0f);
                a2.k(-1.41f, -1.41f);
                a2.e();
                C1750Qv0.a(c1750Qv0, a2.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                c1854Rv0 = c1750Qv0.b();
                RQ2.a = c1854Rv0;
            }
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC0699Gs0.a(c1854Rv0, null, d.l(c9113zb1, 18), C1589Ph.c().q, to, 432, 0);
            float f = 8;
            AbstractC8216w03.a(to, d.l(c9113zb1, f));
            String g = p13.g(R.string.toolsui_code_where_saved, to);
            c1589Ph.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to, 0, 0, 65530);
            to.r(true);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            String g2 = p13.g(R.string.toolsui_code_maya_works_in, to);
            c1589Ph.a();
            AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, 0, 0, 65530);
            Context context = (Context) this.R;
            String str = "Android/data/" + context.getPackageName() + "/files/code/";
            c1589Ph.a();
            AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, 0, 0, 65530);
            float f2 = 10;
            AbstractC8216w03.a(to, d.f(c9113zb1, f2));
            String g3 = p13.g(R.string.toolsui_code_exports_go, to);
            c1589Ph.a();
            AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, 0, 0, 65530);
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.Q;
            String str2 = (String) interfaceC1367Nd1.getValue();
            c1589Ph.a();
            AbstractC2020Tk2.b(str2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, 0, 0, 65530);
            AbstractC8216w03.a(to, d.f(c9113zb1, f2));
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(f), C7363sb1.X, to, 6);
            int i4 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, c9113zb1);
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
            YQ2.c(to, c6060nO, b2);
            YQ2.c(to, c6060nO2, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h3);
            AbstractC6028nG.g(new C4885ih((C6315oP0) this.P, 7), null, false, null, null, null, null, null, null, MM.d, to, 805306368, 510);
            to.b0(1451534187);
            if (UZ2.c(context) != null) {
                AbstractC6028nG.g(new C3417cq(3, interfaceC1367Nd1, context), null, false, null, null, null, null, null, null, MM.e, to, 805306368, 510);
            }
            AbstractC8232w42.k(to, false, true, true);
        }
        return C0589Fq2.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        Integer valueOf;
        C8131vg c8131vg = this;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            List list = (List) c8131vg.R;
            int i = 0;
            for (Object obj4 : list) {
                int i2 = i + 1;
                if (i < 0) {
                    TK.s();
                    throw null;
                }
                EnumC6735q50 enumC6735q50 = (EnumC6735q50) obj4;
                String g = p13.g(AbstractC4315gP2.d(enumC6735q50), to);
                int ordinal = enumC6735q50.ordinal();
                if (ordinal == 3) {
                    valueOf = Integer.valueOf(R.string.settings_safety_triggers_sub_once_per_discharge);
                } else if (ordinal == 4) {
                    valueOf = Integer.valueOf(R.string.settings_safety_triggers_sub_once_per_discharge);
                } else if (ordinal == 11) {
                    valueOf = Integer.valueOf(R.string.settings_safety_triggers_sub_wifi);
                } else if (ordinal != 12) {
                    switch (ordinal) {
                        case 15:
                            valueOf = Integer.valueOf(R.string.settings_safety_triggers_sub_silent);
                            break;
                        case 16:
                            valueOf = Integer.valueOf(R.string.settings_safety_triggers_sub_silent);
                            break;
                        case TYPE_SINT32_VALUE:
                            valueOf = Integer.valueOf(R.string.settings_safety_triggers_sub_app_installed);
                            break;
                        case TYPE_SINT64_VALUE:
                            valueOf = Integer.valueOf(R.string.settings_safety_triggers_sub_app_removed);
                            break;
                        default:
                            valueOf = null;
                            break;
                    }
                } else {
                    valueOf = Integer.valueOf(R.string.settings_safety_triggers_sub_wifi);
                }
                to.b0(-331151201);
                String g2 = valueOf == null ? null : p13.g(valueOf.intValue(), to);
                to.r(false);
                C7486t52 c7486t52 = (C7486t52) c8131vg.Q;
                Boolean bool = (Boolean) c7486t52.get(enumC6735q50);
                AbstractC5106jZ2.l(g, bool != null ? bool.booleanValue() : enumC6735q50.Q, new A1(c7486t52, enumC6735q50, (I50) c8131vg.P, 23), g2, null, false, "", to, 1572864, 48);
                to.b0(-331137996);
                if (i != TK.l(list)) {
                    AbstractC5106jZ2.g(null, to, 0);
                }
                to.r(false);
                c8131vg = this;
                i = i2;
            }
        }
        return C0589Fq2.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r12v8 */
    private final Object f(Object obj, Object obj2, Object obj3) {
        float f;
        C6060nO c6060nO;
        C6060nO c6060nO2;
        ?? r12;
        boolean z;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z2 = to.a instanceof InterfaceC1693Qh;
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO3 = JO.f;
            YQ2.c(to, c6060nO3, b);
            C6060nO c6060nO4 = JO.e;
            YQ2.c(to, c6060nO4, n);
            C6060nO c6060nO5 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO5);
            }
            C6060nO c6060nO6 = JO.d;
            YQ2.c(to, c6060nO6, h);
            float f2 = 56;
            float f3 = 12;
            InterfaceC0216Cb1 f4 = LZ2.f(d.l(c9113zb1, f2), AbstractC6304oM1.b(f3));
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            InterfaceC0216Cb1 b2 = androidx.compose.foundation.a.b(f4, C1589Ph.c().i, PO2.a);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i2 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, b2);
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO3, e);
            YQ2.c(to, c6060nO4, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO5);
            }
            YQ2.c(to, c6060nO6, h2);
            C4109fb c4109fb = (C4109fb) this.Q;
            if (c4109fb != null) {
                to.b0(2029032200);
                f = f3;
                AbstractC4088fV2.b(c4109fb, null, d.l(c9113zb1, f2), JR.a, to, 25016, 232);
                to.r(false);
                c6060nO = c6060nO5;
                c6060nO2 = c6060nO6;
                r12 = 0;
            } else {
                f = f3;
                to.b0(2029035257);
                C1854Rv0 K = M03.K();
                c1589Ph.a();
                c6060nO = c6060nO5;
                c6060nO2 = c6060nO6;
                r12 = 0;
                AbstractC0699Gs0.a(K, null, null, C1589Ph.c().q, to, 48, 4);
                to.r(false);
            }
            to.r(true);
            AbstractC8216w03.a(to, d.p(c9113zb1, f));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, r12);
            int i3 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, layoutWeightElement);
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO3, a);
            YQ2.c(to, c6060nO4, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, c6060nO2, h3);
            to.b0(-526098986);
            String g = p13.g(R.string.settings_safety_attempts_unknown_face, to);
            C7958uz0 c7958uz0 = (C7958uz0) this.P;
            String str = c7958uz0.d;
            if (!AbstractC2396Xa2.p(str)) {
                g = str;
            }
            String str2 = c7958uz0.e;
            switch (str2.hashCode()) {
                case 12195609:
                    if (str2.equals("guardian_lock")) {
                        to.b0(891856259);
                        g = p13.h(R.string.settings_safety_attempts_guardian, new Object[]{g}, to);
                        to.r(r12);
                        break;
                    }
                    to.b0(891862087);
                    to.r(r12);
                    break;
                case 545159723:
                    if (str2.equals("watchman")) {
                        to.b0(891859587);
                        g = p13.h(R.string.settings_safety_attempts_watchman, new Object[]{g}, to);
                        to.r(r12);
                        break;
                    }
                    to.b0(891862087);
                    to.r(r12);
                    break;
                case 1327015995:
                    if (str2.equals("not_recognised")) {
                        to.b0(891848745);
                        g = p13.h(R.string.settings_safety_attempts_not_recognised, new Object[]{g}, to);
                        to.r(r12);
                        break;
                    }
                    to.b0(891862087);
                    to.r(r12);
                    break;
                case 2056679977:
                    if (str2.equals("wrong_credential")) {
                        to.b0(891852523);
                        g = p13.h(R.string.settings_safety_attempts_wrong_credential, new Object[]{g}, to);
                        to.r(r12);
                        break;
                    }
                    to.b0(891862087);
                    to.r(r12);
                    break;
                default:
                    to.b0(891862087);
                    to.r(r12);
                    break;
            }
            to.r(r12);
            C6655pl2 x = C1779Rc1.x();
            c1589Ph.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x, to, 0, 0, 65530);
            to.b0(-903423296);
            String str3 = c7958uz0.c;
            if (TX2.b(str3, "settings")) {
                z = false;
                str3 = AT0.f(to, 1829101917, R.string.settings_safety_flset_area_settings, to, false);
            } else {
                z = false;
                if (TX2.b(str3, "chats")) {
                    str3 = AT0.f(to, 1829104505, R.string.settings_safety_flset_area_chat, to, false);
                } else if (TX2.b(str3, "memories")) {
                    str3 = AT0.f(to, 1829107069, R.string.settings_safety_flset_area_memories, to, false);
                } else if (TX2.b(str3, "guardian")) {
                    str3 = AT0.f(to, 1829109761, R.string.settings_safety_attempts_where_guardian, to, false);
                } else if (TX2.b(str3, "watchman")) {
                    str3 = AT0.f(to, 1829112571, R.string.settings_safety_ffeat_watch_title, to, false);
                } else if (AbstractC2396Xa2.u(str3, "app:", false)) {
                    to.b0(1829115381);
                    to.r(false);
                    str3 = AbstractC1564Pa2.X("app:", str3);
                } else {
                    to.b0(1829116418);
                    to.r(false);
                }
            }
            to.r(z);
            String j = AbstractC3830eU.j(str3, " · ", new SimpleDateFormat("d MMM, h:mm a", Locale.US).format(new Date(c7958uz0.b)));
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(j, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            to.r(true);
            LU2.a((InterfaceC0439Ef0) this.R, null, false, null, null, WM.h, to, 196608, 30);
            to.r(true);
        }
        return C0589Fq2.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0262, code lost:
    
        if (r4.a.getBoolean("intruder_photos", true) != false) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object h(Object obj, Object obj2, Object obj3) {
        C7996v80 c7996v80;
        boolean z;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            String g = p13.g(R.string.settings_safety_flset_liveness, to);
            C2663Zp1 c2663Zp1 = (C2663Zp1) this.P;
            int h = c2663Zp1.h();
            C7996v80 c7996v802 = (C7996v80) this.R;
            AbstractC5106jZ2.l(g, h >= 0 && c7996v802.a.getBoolean("liveness", true), new L80(c7996v802, c2663Zp1, (InterfaceC1367Nd1) this.Q), p13.g(R.string.settings_safety_flset_liveness_sub, to), null, false, "face_lock.liveness", to, 1572864, 48);
            AbstractC5106jZ2.g(null, to, 0);
            String g2 = p13.g(R.string.settings_safety_flset_ask_again, to);
            C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(g2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 6;
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            c2663Zp1.h();
            EnumC7496t80 b = c7996v802.b();
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.g(8), C7363sb1.a0, to, 6);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO);
            }
            YQ2.c(to, JO.d, h2);
            AbstractC5106jZ2.f(p13.g(R.string.settings_safety_flset_relock_every, to), p13.g(R.string.settings_safety_flset_relock_every_sub, to), b == EnumC7496t80.Q, new K70(c7996v802, c2663Zp1, 8), null, false, null, null, false, null, "face_lock.relock", to, 0, 6, 1008);
            AbstractC5106jZ2.f(p13.g(R.string.settings_safety_flset_relock_1min, to), p13.g(R.string.settings_safety_flset_relock_1min_sub, to), b == EnumC7496t80.R, new K70(c7996v802, c2663Zp1, 9), null, false, null, null, false, null, "face_lock.relock", to, 0, 6, 1008);
            AbstractC5106jZ2.f(p13.g(R.string.settings_safety_flset_relock_5min, to), p13.g(R.string.settings_safety_flset_relock_5min_sub, to), b == EnumC7496t80.S, new K70(c7996v802, c2663Zp1, 10), null, false, null, null, false, null, "face_lock.relock", to, 0, 6, 1008);
            to.r(true);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            String g3 = p13.g(R.string.settings_safety_flset_screen_off_note, to);
            C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65530);
            AbstractC5106jZ2.g(null, to, 0);
            String g4 = p13.g(R.string.settings_safety_flset_intruder_photos, to);
            if (c2663Zp1.h() >= 0) {
                c7996v80 = c7996v802;
                z = true;
            } else {
                c7996v80 = c7996v802;
            }
            z = false;
            AbstractC5106jZ2.l(g4, z, new N70(c7996v80, c2663Zp1, 7), p13.g(R.string.settings_safety_flset_intruder_photos_sub, to), null, false, "face_lock.intruder_photos", to, 1572864, 48);
        }
        return C0589Fq2.a;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        String str;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C2553Yo c2553Yo = C7363sb1.Y;
            C2525Yh g = AbstractC3385ci.g(10);
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(g, c2553Yo, to, 54);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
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
            YQ2.c(to, c6060nO, b);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            C0623Fz0 c0623Fz0 = (C0623Fz0) this.Q;
            String str2 = c0623Fz0.d.b;
            boolean p = AbstractC2396Xa2.p(str2);
            C5756mA1 c5756mA1 = c0623Fz0.d;
            if (p) {
                str2 = c5756mA1.a;
            }
            String str3 = str2;
            int i2 = 0;
            while (true) {
                if (i2 >= str3.length()) {
                    str = "?";
                    break;
                }
                int codePointAt = str3.codePointAt(i2);
                if (Character.isLetterOrDigit(codePointAt)) {
                    str = new String(Character.toChars(codePointAt)).toUpperCase(Locale.ROOT);
                    break;
                }
                i2 += Character.charCount(codePointAt);
            }
            String str4 = c5756mA1.a;
            List list = C0651Gg0.H;
            int size = list.size();
            AbstractC4331gT2.b(str, ((ZK) list.get(size <= 0 ? 0 : Math.floorMod(str4.hashCode(), size))).a, C0651Gg0.h, EnumC1290Mk0.R, null, null, to, 3072, 48);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i3 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, layoutWeightElement);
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
            YQ2.c(to, c6060nO, a);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            AbstractC2020Tk2.b(str3, null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0547Fg0.N, to, 0, 1575984, 55290);
            EnumC0831Hz0 enumC0831Hz0 = c0623Fz0.f;
            AbstractC2020Tk2.b(YS2.g(enumC0831Hz0, true, c0623Fz0.j, to), null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, AbstractC0547Fg0.M, to, 0, 1575936, 57338);
            to.r(true);
            if (enumC0831Hz0.O) {
                to.b0(-1379662574);
                float f = 12;
                float f2 = 8;
                AbstractC8582xT2.f(p13.g(R.string.toolsui_play_close, to), (InterfaceC0439Ef0) this.P, AbstractC2018Tk0.m, null, false, false, new C9169zp1(f, f2, f, f2), to, 1573248, 56);
                to.r(false);
            } else {
                to.b0(-1379859703);
                float f3 = 12;
                float f4 = 8;
                AbstractC8582xT2.f(p13.g(R.string.toolsui_play_cancel_invite, to), (InterfaceC0439Ef0) this.R, AbstractC2018Tk0.m, null, false, false, new C9169zp1(f3, f4, f3, f4), to, 1573248, 56);
                to.r(false);
            }
            to.r(true);
        }
        return C0589Fq2.a;
    }

    private final Object m(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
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
            YQ2.c(to, JO.f, b);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            C1854Rv0 i0 = M03.i0();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC0699Gs0.a(i0, null, d.l(c9113zb1, 16), C1589Ph.c().q, to, 432, 0);
            float f = X51.b;
            String f2 = AbstractC6454oy.f(c9113zb1, f, to, R.string.toolsui_market_price_alerts, to);
            C6655pl2 z2 = C1779Rc1.z();
            c1589Ph.a();
            C2553Yo c2553Yo2 = c2553Yo;
            AbstractC2020Tk2.b(f2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z2, to, 0, 0, 65530);
            to.r(true);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            String g = p13.g(R.string.toolsui_market_alerts_note, to);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            C9113zb1 c9113zb12 = c9113zb1;
            AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            TO to2 = to;
            to2.b0(-175823982);
            for (C7013rC1 c7013rC1 : (List) this.R) {
                C9113zb1 c9113zb13 = c9113zb12;
                AbstractC8216w03.a(to2, d.f(c9113zb13, X51.b));
                C2553Yo c2553Yo3 = c2553Yo2;
                C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo3, to2, 48);
                int i2 = to2.P;
                InterfaceC3431ct1 n2 = to2.n();
                InterfaceC0216Cb1 h2 = CP0.h(to2, c9113zb13);
                KO.f.getClass();
                C0995Jo0 c0995Jo02 = JO.b;
                if (!z) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to2.f0();
                if (to2.O) {
                    to2.m(c0995Jo02);
                } else {
                    to2.o0();
                }
                YQ2.c(to2, JO.f, b2);
                YQ2.c(to2, JO.e, n2);
                C6060nO c6060nO2 = JO.g;
                if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                    AbstractC4244g8.n(i2, to2, i2, c6060nO2);
                }
                YQ2.c(to2, JO.d, h2);
                String o = C8499x9.o(c7013rC1, to2);
                C6655pl2 I2 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                C1589Ph.a.a();
                long j = C1589Ph.c().p;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                TO to3 = to2;
                AbstractC2020Tk2.b(o, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to3, 0, 0, 65528);
                to3.b0(1480289948);
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.P;
                boolean g2 = to3.g(interfaceC0543Ff0) | to3.g(c7013rC1);
                Object Q = to3.Q();
                if (g2 || Q == OO.a) {
                    Q = new B80(22, (C80) interfaceC0543Ff0, c7013rC1);
                    to3.l0(Q);
                }
                to3.r(false);
                LU2.a((InterfaceC0439Ef0) Q, d.l(c9113zb13, 28), false, null, null, AbstractC6306oN.c, to3, 196656, 28);
                to3.r(true);
                to2 = to3;
                c9113zb12 = c9113zb13;
                c2553Yo2 = c2553Yo3;
            }
            TO to4 = to2;
            C9113zb1 c9113zb14 = c9113zb12;
            to4.r(false);
            List list = (List) this.Q;
            if (true ^ list.isEmpty()) {
                String g3 = AT0.g(c9113zb14, X51.c, to4, R.string.toolsui_market_already_fired, to4);
                C6655pl2 B = C1779Rc1.B();
                C1589Ph.a.a();
                TO to5 = to4;
                AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to5, 0, 0, 65530);
                Iterator it = SK.l0(list, 5).iterator();
                while (it.hasNext()) {
                    TO to6 = to5;
                    String o2 = C8499x9.o((C7013rC1) it.next(), to6);
                    C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(o2, a.q(c9113zb14, 0.0f, 2, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to6, 48, 0, 65528);
                    to5 = to6;
                }
            }
        }
        return C0589Fq2.a;
    }

    private final Object n(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            String g = p13.g(R.string.toolsui_mkt_active_business, to);
            C6655pl2 B = C1779Rc1.B();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to, 0, 0, 65530);
            C9113zb1 c9113zb1 = C9113zb1.b;
            AbstractC8216w03.a(to, d.f(c9113zb1, X51.a));
            C8683xt c8683xt = (C8683xt) this.R;
            String str = c8683xt.b;
            C6655pl2 z = C1779Rc1.z();
            c1589Ph.a();
            AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z, to, 0, 0, 65530);
            float f = X51.b;
            WR0.l(AT0.g(c9113zb1, f, to, R.string.toolsui_mkt_p_type, to), c8683xt.c, to, 0);
            WR0.l(p13.g(R.string.toolsui_mkt_p_location, to), c8683xt.d, to, 0);
            WR0.l(p13.g(R.string.toolsui_mkt_p_audience, to), c8683xt.e, to, 0);
            WR0.l(p13.g(R.string.toolsui_mkt_p_services, to), SK.R(c8683xt.f, ", ", null, null, null, 62), to, 0);
            WR0.l(p13.g(R.string.toolsui_mkt_p_usps, to), SK.R(c8683xt.g, ", ", null, null, null, 62), to, 0);
            WR0.l(p13.g(R.string.toolsui_mkt_p_tone, to), c8683xt.h, to, 0);
            WR0.l(p13.g(R.string.toolsui_mkt_p_offers, to), SK.R(c8683xt.i, ", ", null, null, null, 62), to, 0);
            WR0.l(p13.g(R.string.toolsui_mkt_p_pillars, to), SK.R(c8683xt.c(), ", ", null, null, null, 62), to, 0);
            WR0.l(p13.g(R.string.toolsui_mkt_p_platforms, to), SK.R(c8683xt.d(), ", ", null, null, null, 62), to, 0);
            WR0.l(p13.g(R.string.toolsui_mkt_p_language, to), c8683xt.b(), to, 0);
            WR0.l(p13.g(R.string.toolsui_mkt_p_handle, to), c8683xt.k, to, 0);
            WR0.l(p13.g(R.string.toolsui_mkt_p_phone, to), c8683xt.o, to, 0);
            WR0.l(p13.g(R.string.toolsui_mkt_p_website, to), c8683xt.p, to, 0);
            AbstractC8216w03.a(to, d.f(c9113zb1, X51.c));
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(f), C7363sb1.X, to, 6);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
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
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            OV0.a(p13.g(R.string.toolsui_common_edit, to), new CR0(c8683xt, (InterfaceC1367Nd1) this.Q, 0), null, null, false, 0L, to, 0, 60);
            String g2 = p13.g(R.string.toolsui_mkt_new_business, to);
            to.b0(-1315468948);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = new ON0((InterfaceC1367Nd1) this.P, 10);
                to.l0(Q);
            }
            to.r(false);
            OV0.c(g2, (InterfaceC0439Ef0) Q, null, null, false, 0L, to, 48, 60);
            to.r(true);
        }
        return C0589Fq2.a;
    }

    private final Object o(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            String g = p13.g(R.string.toolsui_mkt_seo_title, to);
            C6655pl2 z = C1779Rc1.z();
            C1589Ph.a.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z, to, 0, 0, 65530);
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = X51.b;
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.Q;
            String str = (String) interfaceC1367Nd1.getValue();
            C2895ak2 o = AbstractC5106jZ2.o(to);
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            to.b0(-1052900810);
            boolean g2 = to.g(interfaceC1367Nd1);
            Object Q = to.Q();
            if (g2 || Q == OO.a) {
                Q = new TR0(interfaceC1367Nd1, 0);
                to.l0(Q);
            }
            to.r(false);
            AbstractC6028nG.i(str, (InterfaceC0543Ff0) Q, d, false, false, null, AbstractC6806qN.o, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, o, to, 1573248, 12582912, 0, 1966008);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            InterfaceC0216Cb1 b = FY2.b(c9113zb1, FY2.d(0, to, 0, 1));
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(f), C7363sb1.X, to, 6);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, b);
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
            YQ2.c(to, JO.f, b2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            String g3 = p13.g(R.string.toolsui_mkt_audit_btn, to);
            boolean z2 = !AbstractC2396Xa2.p((String) interfaceC1367Nd1.getValue());
            Context context = (Context) this.R;
            OV0.a(g3, new C3417cq(9, interfaceC1367Nd1, context), null, null, z2, 0L, to, 0, 44);
            OV0.c(p13.g(R.string.toolsui_mkt_keyword_btn, to), new B80(26, (C8683xt) this.P, context), null, null, false, 0L, to, 0, 60);
            to.r(true);
        }
        return C0589Fq2.a;
    }

    private final Object p(Object obj, Object obj2, Object obj3) {
        C7797uL c7797uL = (C7797uL) obj;
        TO to = (TO) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 14) == 0) {
            intValue |= to.g(c7797uL) ? 4 : 2;
        }
        if ((intValue & 91) == 18 && to.F()) {
            to.V();
        } else {
            to.b0(-162626682);
            J92 j92 = (J92) this.R;
            if (((List) j92.getValue()).isEmpty()) {
                R03.a(p13.g(R.string.shell_notices_empty, to), null, null, to, 0);
                to.r(false);
            } else {
                to.r(false);
                C9113zb1 c9113zb1 = C9113zb1.b;
                InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                int i = to.P;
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
                YQ2.c(to, JO.f, b);
                YQ2.c(to, JO.e, n);
                C6060nO c6060nO = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                    AbstractC4244g8.n(i, to, i, c6060nO);
                }
                YQ2.c(to, JO.d, h);
                String f = p13.f(R.plurals.shell_notices_count, ((List) j92.getValue()).size(), new Object[]{String.valueOf(((List) j92.getValue()).size())}, to);
                C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                C1589Ph.a.a();
                AbstractC2020Tk2.b(f, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AbstractC8216w03.a(to, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true));
                RX2.c(new C7450sx0((C5888mh1) this.Q, 20), null, false, null, null, null, null, null, null, BN.a, to, 805306368, 510);
                to.r(true);
                AbstractC8216w03.a(to, d.f(c9113zb1, X51.b));
                to.b0(-162600764);
                for (C5137jh1 c5137jh1 : (List) j92.getValue()) {
                    AbstractC5313kO2.b(c5137jh1, new C5982n41(c7797uL, (Context) this.P, c5137jh1), to, 0);
                    AbstractC8216w03.a(to, d.f(c9113zb1, X51.c));
                }
                to.r(false);
                AbstractC8216w03.a(to, d.f(c9113zb1, X51.e));
            }
        }
        return C0589Fq2.a;
    }

    private final Object r(Object obj, Object obj2, Object obj3) {
        String format;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to, 0);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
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
            YQ2.c(to, c6060nO, b);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i2 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, layoutWeightElement);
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
            YQ2.c(to, c6060nO, a);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            SC0 sc0 = (SC0) this.R;
            String g = p13.g(AbstractC2111Uh1.e(sc0.c), to);
            boolean z2 = sc0.c.P;
            double d = sc0.d;
            if (z2) {
                format = WC0.d(Double.valueOf(d));
            } else {
                Double valueOf = Double.valueOf(d);
                format = (!TX2.a(valueOf, Math.floor(d)) || d >= 1.0E12d) ? String.format(Locale.ENGLISH, "%,.1f", Arrays.copyOf(new Object[]{valueOf}, 1)) : String.format(Locale.ENGLISH, "%,d", Arrays.copyOf(new Object[]{Long.valueOf((long) d)}, 1));
            }
            String j = AbstractC3830eU.j(g, ": ", format);
            C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(j, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            List list = RC0.a;
            String h3 = p13.h(R.string.toolsui_num_entry_meta, new Object[]{sc0.e, RC0.a(sc0.f, sc0.g), sc0.h}, to);
            C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(h3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65530);
            to.r(true);
            RX2.c(new GR0((AS) ((InterfaceC7329sT) this.Q), (C4265gD0) this.P, sc0, 11), null, false, null, null, null, null, null, null, DN.b, to, 805306368, 510);
            to.r(true);
        }
        return C0589Fq2.a;
    }

    private final Object s(Object obj, Object obj2, Object obj3) {
        C7797uL c7797uL = (C7797uL) obj;
        TO to = (TO) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 14) == 0) {
            intValue |= to.g(c7797uL) ? 4 : 2;
        }
        if ((intValue & 91) == 18 && to.F()) {
            to.V();
        } else {
            AbstractC3312cP2.a(p13.g(R.string.settings_core_oss_title, to), (InterfaceC0439Ef0) this.R, to, 0);
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = X51.c;
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            String str = ((C5908mm1) this.Q).a;
            C6655pl2 E = C1779Rc1.E();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, E, to, 0, 0, 65530);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            BK0 bk0 = (BK0) ((J92) this.P).getValue();
            if (TX2.b(bk0, C9044zK0.a)) {
                to.b0(985437706);
                String g = p13.g(R.string.settings_core_oss_loading, to);
                C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                c1589Ph.a();
                AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                to.r(false);
            } else if (TX2.b(bk0, C8794yK0.a)) {
                to.b0(985583747);
                String g2 = p13.g(R.string.settings_core_oss_failed, to);
                C6655pl2 I2 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                c1589Ph.a();
                AbstractC2020Tk2.b(g2, null, C1589Ph.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65530);
                to.r(false);
            } else if (bk0 instanceof AK0) {
                to.b0(-1076576355);
                TY2.a(C7797uL.b(c7797uL, d.d(c9113zb1, 1.0f)), null, null, false, null, null, null, false, new C2893ak0((AK0) bk0, 29), to, 0, 254);
                to.r(false);
            } else {
                to.b0(986120574);
                to.r(false);
            }
        }
        return C0589Fq2.a;
    }

    private final Object t(Object obj, Object obj2, Object obj3) {
        C8131vg c8131vg = this;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C6408om1 c6408om1 = (C6408om1) c8131vg.R;
            String str = c6408om1.a;
            C6655pl2 z = C1779Rc1.z();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            C6408om1 c6408om12 = c6408om1;
            AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z, to, 0, 0, 65530);
            C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            c1589Ph.a();
            long j = C1589Ph.c().p;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C9113zb1 c9113zb12 = c9113zb1;
            AbstractC2020Tk2.b(c6408om12.b, a.q(c9113zb1, 0.0f, X51.a, 0.0f, 0.0f, 13), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 48, 0, 65528);
            C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(c6408om12.c, a.q(c9113zb12, 0.0f, X51.b, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 48, 0, 65528);
            TO to2 = to;
            to2.b0(-1890680488);
            for (String str2 : c6408om12.d) {
                C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                C1589Ph.a.a();
                TO to3 = to2;
                AbstractC2020Tk2.b(str2, a.q(c9113zb12, 0.0f, X51.a, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to3, 48, 0, 65528);
                to2 = to3;
            }
            TO to4 = to2;
            boolean z2 = false;
            TO to5 = to4;
            to5.r(false);
            to5.b0(-1890672607);
            for (C6158nm1 c6158nm1 : c6408om12.e) {
                C9113zb1 c9113zb13 = c9113zb12;
                InterfaceC0216Cb1 e = androidx.compose.foundation.a.e(a.q(d.d(c9113zb13, 1.0f), 0.0f, X51.b, 0.0f, 0.0f, 13), false, null, null, new C5982n41(9, (Context) c8131vg.Q, c6158nm1), 7);
                C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to5, 48);
                int i = to5.P;
                InterfaceC3431ct1 n = to5.n();
                InterfaceC0216Cb1 h = CP0.h(to5, e);
                KO.f.getClass();
                C0995Jo0 c0995Jo0 = JO.b;
                boolean z3 = to5.a instanceof InterfaceC1693Qh;
                if (!z3) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to5.f0();
                if (to5.O) {
                    to5.m(c0995Jo0);
                } else {
                    to5.o0();
                }
                C6060nO c6060nO = JO.f;
                YQ2.c(to5, c6060nO, b);
                C6060nO c6060nO2 = JO.e;
                YQ2.c(to5, c6060nO2, n);
                C6060nO c6060nO3 = JO.g;
                if (to5.O || !TX2.b(to5.Q(), Integer.valueOf(i))) {
                    AbstractC4244g8.n(i, to5, i, c6060nO3);
                }
                C6060nO c6060nO4 = JO.d;
                YQ2.c(to5, c6060nO4, h);
                C6408om1 c6408om13 = c6408om12;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to5, 0);
                int i2 = to5.P;
                InterfaceC3431ct1 n2 = to5.n();
                InterfaceC0216Cb1 h2 = CP0.h(to5, layoutWeightElement);
                if (!z3) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to5.f0();
                if (to5.O) {
                    to5.m(c0995Jo0);
                } else {
                    to5.o0();
                }
                YQ2.c(to5, c6060nO, a);
                YQ2.c(to5, c6060nO2, n2);
                if (to5.O || !TX2.b(to5.Q(), Integer.valueOf(i2))) {
                    AbstractC4244g8.n(i2, to5, i2, c6060nO3);
                }
                YQ2.c(to5, c6060nO4, h2);
                String str3 = c6158nm1.a;
                C6655pl2 I4 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                C1589Ph c1589Ph2 = C1589Ph.a;
                c1589Ph2.a();
                TO to6 = to5;
                AbstractC2020Tk2.b(str3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I4, to6, 0, 0, 65530);
                C6655pl2 I5 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                c1589Ph2.a();
                AbstractC2020Tk2.b(c6158nm1.b, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I5, to6, 0, 0, 65530);
                to6.r(true);
                C1854Rv0 c0 = M03.c0();
                String g = p13.g(R.string.settings_core_open, to6);
                c1589Ph2.a();
                AbstractC0699Gs0.a(c0, g, d.l(c9113zb13, 18), C1589Ph.c().q, to6, 384, 0);
                to6.r(true);
                to5 = to6;
                c9113zb12 = c9113zb13;
                c6408om12 = c6408om13;
                z2 = false;
                c8131vg = this;
            }
            C9113zb1 c9113zb14 = c9113zb12;
            C6408om1 c6408om14 = c6408om12;
            TO to7 = to5;
            to7.r(z2);
            if (!c6408om14.f.isEmpty()) {
                AbstractC8216w03.a(to7, d.f(c9113zb14, X51.c));
                C7562tO2 c7562tO2 = AbstractC3385ci.a;
                float f = X51.b;
                AbstractC6617pc0.a(null, AbstractC3385ci.g(f), AbstractC3385ci.g(f), 0, 0, null, AbstractC1416Np2.o(-75154153, to7, new C3726e4(16, c6408om14, (InterfaceC0543Ff0) this.P)), to7, 1573296, 57);
            }
        }
        return C0589Fq2.a;
    }

    private final Object u(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            for (C1727Qp1 c1727Qp1 : (List) this.R) {
                String str = (String) c1727Qp1.N;
                C5802mM o = AbstractC1416Np2.o(-21410232, to, new C4909in((String) c1727Qp1.O, 20));
                to.b0(-1007525904);
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.P;
                boolean g = to.g(interfaceC0543Ff0) | to.g(str);
                Object Q = to.Q();
                if (g || Q == OO.a) {
                    Q = new C5247k80(interfaceC0543Ff0, str, (InterfaceC1367Nd1) this.Q, 1);
                    to.l0(Q);
                }
                to.r(false);
                AbstractC8611xb.b(o, (InterfaceC0439Ef0) Q, null, null, null, false, null, null, null, to, 6, 508);
            }
        }
        return C0589Fq2.a;
    }

    private final Object v(Object obj, Object obj2, Object obj3) {
        String h;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.Q;
            if (((Number) interfaceC1367Nd1.getValue()).intValue() == 0) {
                h = AT0.f(to, 987241265, R.string.settings_safety_social_scheduled_none, to, false);
            } else {
                to.b0(987243981);
                h = p13.h(R.string.settings_safety_social_scheduled_waiting, new Object[]{String.valueOf(((Number) interfaceC1367Nd1.getValue()).intValue())}, to);
                to.r(false);
            }
            C1589Ph.a.a();
            AbstractC2020Tk2.b(h, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
            if (((Number) interfaceC1367Nd1.getValue()).intValue() > 0) {
                C9113zb1 c9113zb1 = C9113zb1.b;
                AbstractC8216w03.a(to, d.f(c9113zb1, 10));
                AbstractC6028nG.g(new C5241k62((C3737e62) this.R, (Context) this.P, interfaceC1367Nd1, 0), d.d(c9113zb1, 1.0f), false, null, null, null, null, null, null, ZN.e, to, 805306416, 508);
            }
        }
        return C0589Fq2.a;
    }

    private final Object w(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            UJ0 uj0 = (UJ0) this.R;
            AbstractC1073Kh2.h(uj0.c, uj0.d, (C6655pl2) this.Q, null, false, Integer.valueOf(((C2663Zp1) this.P).h()), to, 64, 24);
        }
        return C0589Fq2.a;
    }

    private final Object x(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C3134bh2 c3134bh2 = (C3134bh2) this.Q;
            Long l = (Long) ((HashMap) this.R).get(Integer.valueOf(c3134bh2.a));
            if (l == null) {
                l = Long.valueOf(c3134bh2.g);
            }
            long longValue = l.longValue();
            AbstractC1073Kh2.h(c3134bh2.b, c3134bh2.c, (C6655pl2) this.P, c3134bh2.l ? Integer.valueOf(c3134bh2.a) : null, longValue < 1500, null, to, 64, 32);
        }
        return C0589Fq2.a;
    }

    private final Object y(Object obj, Object obj2, Object obj3) {
        C7797uL c7797uL = (C7797uL) obj;
        TO to = (TO) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 14) == 0) {
            intValue |= to.g(c7797uL) ? 4 : 2;
        }
        if ((intValue & 91) == 18 && to.F()) {
            to.V();
        } else {
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.Q;
            if (((List) interfaceC1367Nd1.getValue()).isEmpty()) {
                to.b0(-1206850373);
                String g = p13.g(R.string.settings_safety_touchguard_log_empty_body, to);
                C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                C1589Ph.a.a();
                AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                to.r(false);
            } else {
                to.b0(-1206594747);
                to.b0(238172808);
                int i = 0;
                for (Object obj4 : SK.l0((List) interfaceC1367Nd1.getValue(), 20)) {
                    int i2 = i + 1;
                    if (i < 0) {
                        TK.s();
                        throw null;
                    }
                    C0889In2 c0889In2 = (C0889In2) obj4;
                    to.b0(238173797);
                    if (i > 0) {
                        AbstractC5106jZ2.g(null, to, 0);
                    }
                    to.r(false);
                    HP2.e(c0889In2, new Q7(c7797uL, (Context) this.R), to, 8);
                    i = i2;
                }
                to.r(false);
                C9113zb1 c9113zb1 = C9113zb1.b;
                OV0.c(IB0.h(c9113zb1, 14, to, R.string.settings_safety_touchguard_clear_log, to), new VZ1(13, (C0993Jn2) this.P, interfaceC1367Nd1), d.d(c9113zb1, 1.0f), null, false, 0L, to, 384, 56);
                String h = IB0.h(c9113zb1, 6, to, R.string.settings_safety_touchguard_clear_note, to);
                C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                C1589Ph.a.a();
                AbstractC2020Tk2.b(h, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65530);
                to.r(false);
            }
        }
        return C0589Fq2.a;
    }

    private final Object z(Object obj, Object obj2, Object obj3) {
        String h;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            if (((Boolean) ((InterfaceC1367Nd1) this.Q).getValue()).booleanValue()) {
                h = AT0.f(to, 1251320829, R.string.settings_voice_common_listening, to, false);
            } else {
                to.b0(1251323633);
                h = p13.h(R.string.settings_voice_enroll_record_phrase, new Object[]{String.valueOf(AS2.c((InterfaceC1367Nd1) this.P) + 1), String.valueOf(((List) this.R).size())}, to);
                to.r(false);
            }
            C1589Ph.a.a();
            AbstractC2020Tk2.b(h, null, C1589Ph.c().k, 0L, null, C3370ce0.U, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 196608, 0, 131034);
        }
        return C0589Fq2.a;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        C9113zb1 c9113zb1 = C9113zb1.b;
        Object obj4 = OO.a;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj5 = this.P;
        Object obj6 = this.R;
        Object obj7 = this.Q;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    C2553Yo c2553Yo = C7363sb1.Y;
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
                    int i = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, c9113zb12);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z2 = to.a instanceof InterfaceC1693Qh;
                    if (!z2) {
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
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to, i, c6060nO3);
                    }
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(to, c6060nO4, h);
                    C1854Rv0 b2 = TZ2.b();
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC0699Gs0.a(b2, null, d.l(c9113zb12, 22), C1589Ph.c().k, to, 432, 0);
                    float f = 10;
                    AbstractC8216w03.a(to, d.p(c9113zb12, f));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
                    int i2 = to.P;
                    InterfaceC3431ct1 n2 = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to, layoutWeightElement);
                    if (!z2) {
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
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to, i2, c6060nO3);
                    }
                    YQ2.c(to, c6060nO4, h2);
                    String g = p13.g(R.string.settings_safety_applock_card_title, to);
                    C6655pl2 z3 = C1779Rc1.z();
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z3, to, 0, 0, 65530);
                    String g2 = p13.g(R.string.settings_safety_applock_card_body, to);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                    to.r(true);
                    to.r(true);
                    AbstractC8216w03.a(to, d.f(c9113zb12, f));
                    C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.g(8), c2553Yo, to, 54);
                    int i3 = to.P;
                    InterfaceC3431ct1 n3 = to.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to, c9113zb12);
                    if (!z2) {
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
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                        AbstractC4244g8.n(i3, to, i3, c6060nO3);
                    }
                    YQ2.c(to, c6060nO4, h3);
                    to.b0(1418411999);
                    InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) obj6;
                    boolean g3 = to.g(interfaceC0439Ef0);
                    Object Q = to.Q();
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj7;
                    if (g3 || Q == obj4) {
                        Q = new C3985f6((YT0) interfaceC0439Ef0, interfaceC1367Nd1, 1);
                        to.l0(Q);
                    }
                    to.r(false);
                    AbstractC6028nG.c((InterfaceC0439Ef0) Q, null, false, null, null, null, null, null, null, AbstractC7551tM.a, to, 805306368, 510);
                    RX2.c(new D1(6, (C2313Wg) obj5, interfaceC1367Nd1), a.q(c9113zb12, 4, 0.0f, 0.0f, 0.0f, 14), false, null, null, null, null, null, null, AbstractC7551tM.b, to, 805306416, 508);
                    to.r(true);
                }
                return c0589Fq2;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    C2663Zp1 c2663Zp1 = (C2663Zp1) obj6;
                    C2313Wg c2313Wg = (C2313Wg) obj5;
                    boolean z4 = c2663Zp1.h() >= 0 && c2313Wg.a.getBoolean("on", false);
                    AbstractC5106jZ2.l(p13.g(R.string.settings_safety_applock_switch, to2), z4, new C5636lh(c2313Wg, c2663Zp1, 2), p13.g(R.string.settings_safety_applock_switch_sub, to2), null, false, "app_lock.switch", to2, 1572864, 48);
                    String str = (String) ((InterfaceC1367Nd1) obj7).getValue();
                    to2.b0(-282170769);
                    if (str != null) {
                        AbstractC8216w03.a(to2, d.f(c9113zb1, 8));
                        AbstractC5106jZ2.a(str, null, EnumC2685Zv.N, to2, 384, 2);
                    }
                    to2.r(false);
                    float f2 = 10;
                    String h4 = IB0.h(c9113zb1, f2, to2, R.string.settings_safety_applock_covers, to2);
                    C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(h4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to2, 0, 0, 65530);
                    AbstractC5106jZ2.a(IB0.h(c9113zb1, f2, to2, R.string.settings_safety_applock_voice_not_yet, to2), null, EnumC2685Zv.O, to2, 384, 2);
                    if (z4) {
                        AbstractC8216w03.a(to2, d.f(c9113zb1, f2));
                        AbstractC6028nG.g(C7711u.o0, d.d(c9113zb1, 1.0f), false, null, null, null, null, null, null, AbstractC8301wM.e, to2, 805306422, 508);
                    }
                }
                return c0589Fq2;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    C8803yM1 b4 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to3, 48);
                    int i4 = to3.P;
                    InterfaceC3431ct1 n4 = to3.n();
                    InterfaceC0216Cb1 h5 = CP0.h(to3, c9113zb1);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    boolean z5 = to3.a instanceof InterfaceC1693Qh;
                    if (!z5) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to3.f0();
                    if (to3.O) {
                        to3.m(c0995Jo02);
                    } else {
                        to3.o0();
                    }
                    C6060nO c6060nO5 = JO.f;
                    YQ2.c(to3, c6060nO5, b4);
                    C6060nO c6060nO6 = JO.e;
                    YQ2.c(to3, c6060nO6, n4);
                    C6060nO c6060nO7 = JO.g;
                    if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i4))) {
                        AbstractC4244g8.n(i4, to3, i4, c6060nO7);
                    }
                    C6060nO c6060nO8 = JO.d;
                    YQ2.c(to3, c6060nO8, h5);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to3, 0);
                    int i5 = to3.P;
                    InterfaceC3431ct1 n5 = to3.n();
                    InterfaceC0216Cb1 h6 = CP0.h(to3, layoutWeightElement2);
                    if (!z5) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to3.f0();
                    if (to3.O) {
                        to3.m(c0995Jo02);
                    } else {
                        to3.o0();
                    }
                    YQ2.c(to3, c6060nO5, a2);
                    YQ2.c(to3, c6060nO6, n5);
                    if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i5))) {
                        AbstractC4244g8.n(i5, to3, i5, c6060nO7);
                    }
                    YQ2.c(to3, c6060nO8, h6);
                    C8679xs c8679xs = (C8679xs) obj6;
                    String str2 = (String) c8679xs.c.getValue();
                    String str3 = (String) obj7;
                    String str4 = AbstractC2396Xa2.p(str2) ? str3 : str2;
                    C6655pl2 z6 = C1779Rc1.z();
                    C1589Ph c1589Ph2 = C1589Ph.a;
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(str4, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, z6, to3, 0, 3120, 55290);
                    C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(str3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, I3, to3, 0, 3120, 55290);
                    to3.r(true);
                    AbstractC8216w03.a(to3, d.p(c9113zb1, X51.b));
                    OV0.b(0, 0L, to3, new D1(13, (BrowserActivity) obj5, c8679xs), M03.y(), null, p13.g(R.string.toolsui_browser_close_tab, to3), false);
                    to3.r(true);
                }
                return c0589Fq2;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    AbstractC3102bZ2.b(((C0830Hz) ((J92) obj7).getValue()).d, (String) obj6, new K((AS) ((InterfaceC7329sT) obj5), 8), to4, 0);
                }
                return c0589Fq2;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                    C8803yM1 b5 = AbstractC8553xM1.b(AbstractC3385ci.g, C7363sb1.X, to5, 6);
                    int i6 = to5.P;
                    InterfaceC3431ct1 n6 = to5.n();
                    InterfaceC0216Cb1 h7 = CP0.h(to5, d);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo03 = JO.b;
                    boolean z7 = to5.a instanceof InterfaceC1693Qh;
                    if (!z7) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to5.f0();
                    if (to5.O) {
                        to5.m(c0995Jo03);
                    } else {
                        to5.o0();
                    }
                    YQ2.c(to5, JO.f, b5);
                    YQ2.c(to5, JO.e, n6);
                    C6060nO c6060nO9 = JO.g;
                    if (to5.O || !TX2.b(to5.Q(), Integer.valueOf(i6))) {
                        AbstractC4244g8.n(i6, to5, i6, c6060nO9);
                    }
                    YQ2.c(to5, JO.d, h7);
                    to5.b0(-2058117468);
                    C2980b50 c2980b50 = EnumC0636Gc1.U;
                    C2957b0 j = AbstractC3637di0.j(c2980b50, c2980b50);
                    while (j.hasNext()) {
                        EnumC0636Gc1 enumC0636Gc1 = (EnumC0636Gc1) j.next();
                        C7547tL a3 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to5, 48);
                        int i7 = to5.P;
                        InterfaceC3431ct1 n7 = to5.n();
                        InterfaceC0216Cb1 h8 = CP0.h(to5, c9113zb1);
                        KO.f.getClass();
                        C0995Jo0 c0995Jo04 = JO.b;
                        if (!z7) {
                            AbstractC7216s03.c();
                            throw null;
                        }
                        to5.f0();
                        if (to5.O) {
                            to5.m(c0995Jo04);
                        } else {
                            to5.o0();
                        }
                        YQ2.c(to5, JO.f, a3);
                        YQ2.c(to5, JO.e, n7);
                        C6060nO c6060nO10 = JO.g;
                        if (to5.O || !TX2.b(to5.Q(), Integer.valueOf(i7))) {
                            AbstractC4244g8.n(i7, to5, i7, c6060nO10);
                        }
                        YQ2.c(to5, JO.d, h8);
                        AbstractC2020Tk2.b(String.valueOf(((int[]) obj5)[enumC0636Gc1.ordinal()]), null, GZ2.w(enumC0636Gc1), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.n, to5, 0, 1572864, 65530);
                        AbstractC2020Tk2.b(GZ2.x(enumC0636Gc1, to5), null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.U, to5, 0, 1572864, 65530);
                        to5.r(true);
                    }
                    to5.r(false);
                    to5.r(true);
                    AbstractC5833mT2.h(p13.h(R.string.toolsui_chess_avg_loss, new Object[]{String.valueOf(((Z8) obj6).c[((C8015vD) obj7).b])}, to5), null, false, false, AbstractC0547Fg0.M, null, to5, 24576, 46);
                }
                return c0589Fq2;
            case 5:
                TO to6 = (TO) obj2;
                ((Number) obj3).intValue();
                C9015zD c9015zD = (C9015zD) obj5;
                if (c9015zD != null) {
                    to6.b0(-145632815);
                    Object Q2 = to6.Q();
                    if (Q2 == obj4) {
                        Q2 = new HA((InterfaceC1367Nd1) obj7, 23);
                        to6.l0(Q2);
                    }
                    InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) Q2;
                    to6.r(false);
                    to6.b0(-145631730);
                    InterfaceC0439Ef0 interfaceC0439Ef03 = (InterfaceC0439Ef0) obj6;
                    boolean g4 = to6.g(c9015zD) | to6.g(interfaceC0439Ef03);
                    Object Q3 = to6.Q();
                    if (g4 || Q3 == obj4) {
                        Q3 = new D1(17, c9015zD, interfaceC0439Ef03);
                        to6.l0(Q3);
                    }
                    to6.r(false);
                    GZ2.n(c9015zD, interfaceC0439Ef02, (InterfaceC0439Ef0) Q3, to6, 48);
                }
                return c0589Fq2;
            case 6:
                InterfaceC9053zM1 interfaceC9053zM1 = (InterfaceC9053zM1) obj;
                TO to7 = (TO) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 14) == 0) {
                    intValue |= to7.g(interfaceC9053zM1) ? 4 : 2;
                }
                if ((intValue & 91) == 18 && to7.F()) {
                    to7.V();
                } else {
                    to7.b0(278868771);
                    CD cd = (CD) obj6;
                    boolean z8 = cd.p.e;
                    boolean z9 = cd.l;
                    if (z8) {
                        C1854Rv0 c1854Rv0 = GQ2.b;
                        if (c1854Rv0 == null) {
                            C1750Qv0 c1750Qv0 = new C1750Qv0("AutoMirrored.Rounded.Undo", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                            int i8 = AbstractC8936yt2.a;
                            L62 l62 = new L62(ZK.b);
                            C0622Fz a4 = AbstractC6454oy.a(12.5f, 8.0f);
                            a4.g(-2.65f, 0.0f, -5.05f, 0.99f, -6.9f, 2.6f);
                            a4.j(3.71f, 8.71f);
                            a4.f(3.08f, 8.08f, 2.0f, 8.52f, 2.0f, 9.41f);
                            a4.q(15.0f);
                            a4.g(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                            a4.i(5.59f);
                            a4.g(0.89f, 0.0f, 1.34f, -1.08f, 0.71f, -1.71f);
                            a4.k(-1.91f, -1.91f);
                            a4.g(1.39f, -1.16f, 3.16f, -1.88f, 5.12f, -1.88f);
                            a4.g(3.16f, 0.0f, 5.89f, 1.84f, 7.19f, 4.5f);
                            a4.g(0.27f, 0.56f, 0.91f, 0.84f, 1.5f, 0.64f);
                            a4.g(0.71f, -0.23f, 1.07f, -1.04f, 0.75f, -1.72f);
                            a4.f(20.23f, 10.42f, 16.65f, 8.0f, 12.5f, 8.0f);
                            a4.e();
                            C1750Qv0.a(c1750Qv0, a4.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                            c1854Rv0 = c1750Qv0.b();
                            GQ2.b = c1854Rv0;
                        }
                        C1854Rv0 c1854Rv02 = c1854Rv0;
                        String g5 = p13.g(R.string.toolsui_chess_undo, to7);
                        C8429ws c8429ws = C8429ws.d0;
                        if (!z9) {
                            List list = cd.g;
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    if (((C5256kA1) it.next()).e == cd.e) {
                                        z = true;
                                        AbstractC5833mT2.b(interfaceC9053zM1, c1854Rv02, g5, c8429ws, z, null, to7, (intValue & 14) | 3072, 16);
                                    }
                                }
                            }
                        }
                        z = false;
                        AbstractC5833mT2.b(interfaceC9053zM1, c1854Rv02, g5, c8429ws, z, null, to7, (intValue & 14) | 3072, 16);
                    }
                    to7.r(false);
                    int i9 = intValue & 14;
                    int i10 = i9 | 3072;
                    AbstractC5833mT2.b(interfaceC9053zM1, AbstractC7606tZ2.b(), p13.g(R.string.toolsui_chess_hint, to7), C8429ws.e0, !z9 && (cd.k.isEmpty() ^ true), null, to7, i10, 16);
                    C1854Rv0 u = M03.u();
                    String g6 = p13.g(R.string.toolsui_chess_resign, to7);
                    to7.b0(278885528);
                    Object Q4 = to7.Q();
                    if (Q4 == obj4) {
                        Q4 = new HA((InterfaceC1367Nd1) obj7, 24);
                        to7.l0(Q4);
                    }
                    to7.r(false);
                    AbstractC5833mT2.b(interfaceC9053zM1, u, g6, (InterfaceC0439Ef0) Q4, !z9, AbstractC2018Tk0.w, to7, i9 | 199680, 0);
                    C1854Rv0 i11 = M03.i();
                    String g7 = p13.g(R.string.toolsui_chess_new_game, to7);
                    to7.b0(278891602);
                    Object Q5 = to7.Q();
                    if (Q5 == obj4) {
                        Q5 = new HA((InterfaceC1367Nd1) obj5, 25);
                        to7.l0(Q5);
                    }
                    to7.r(false);
                    AbstractC5833mT2.b(interfaceC9053zM1, i11, g7, (InterfaceC0439Ef0) Q5, false, null, to7, i10, 24);
                }
                return c0589Fq2;
            case 7:
                return c(obj, obj2, obj3);
            case 8:
                return e(obj, obj2, obj3);
            case 9:
                return f(obj, obj2, obj3);
            case 10:
                return h(obj, obj2, obj3);
            case 11:
                TO to8 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to8.F()) {
                    to8.V();
                } else {
                    C5802mM c5802mM = AbstractC3802eN.a;
                    to8.b0(-1462557899);
                    InterfaceC0439Ef0 interfaceC0439Ef04 = (InterfaceC0439Ef0) obj6;
                    boolean g8 = to8.g(interfaceC0439Ef04);
                    Object Q6 = to8.Q();
                    InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) obj7;
                    if (g8 || Q6 == obj4) {
                        Q6 = new C3985f6(interfaceC0439Ef04, interfaceC1367Nd12, 5);
                        to8.l0(Q6);
                    }
                    to8.r(false);
                    AbstractC8611xb.b(c5802mM, (InterfaceC0439Ef0) Q6, null, null, null, false, null, null, null, to8, 6, 508);
                    C5802mM c5802mM2 = AbstractC3802eN.b;
                    to8.b0(-1462552076);
                    InterfaceC0439Ef0 interfaceC0439Ef05 = (InterfaceC0439Ef0) obj5;
                    boolean g9 = to8.g(interfaceC0439Ef05);
                    Object Q7 = to8.Q();
                    if (g9 || Q7 == obj4) {
                        Q7 = new C3985f6(interfaceC0439Ef05, interfaceC1367Nd12, 6);
                        to8.l0(Q7);
                    }
                    to8.r(false);
                    AbstractC8611xb.b(c5802mM2, (InterfaceC0439Ef0) Q7, null, null, null, false, null, null, null, to8, 6, 508);
                }
                return c0589Fq2;
            case 12:
                return k(obj, obj2, obj3);
            case TYPE_UINT32_VALUE:
                return m(obj, obj2, obj3);
            case TYPE_ENUM_VALUE:
                return n(obj, obj2, obj3);
            case 15:
                return o(obj, obj2, obj3);
            case 16:
                return p(obj, obj2, obj3);
            case TYPE_SINT32_VALUE:
                return r(obj, obj2, obj3);
            case TYPE_SINT64_VALUE:
                return s(obj, obj2, obj3);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return t(obj, obj2, obj3);
            case 20:
                return u(obj, obj2, obj3);
            case 21:
                return v(obj, obj2, obj3);
            case 22:
                return w(obj, obj2, obj3);
            case 23:
                return x(obj, obj2, obj3);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return y(obj, obj2, obj3);
            case 25:
                return z(obj, obj2, obj3);
            case 26:
                return A(obj, obj2, obj3);
            case 27:
                return B(obj, obj2, obj3);
            default:
                TO to9 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to9.F()) {
                    to9.V();
                } else {
                    AbstractC5106jZ2.a(p13.g(R.string.settings_safety_wagroups_gate_note, to9), null, EnumC2685Zv.O, to9, 384, 2);
                    float f3 = 14;
                    AbstractC8216w03.a(to9, d.f(c9113zb1, f3));
                    to9.b0(245036586);
                    InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) obj7;
                    if (((List) interfaceC1367Nd13.getValue()).isEmpty()) {
                        String g10 = p13.g(R.string.settings_safety_wagroups_no_groups, to9);
                        C6655pl2 I4 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(g10, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I4, to9, 0, 0, 65530);
                    }
                    Iterator it2 = ((List) AT0.c(to9, false, 245045938, interfaceC1367Nd13)).iterator();
                    int i12 = 0;
                    while (true) {
                        boolean hasNext = it2.hasNext();
                        C2553Yo c2553Yo2 = C7363sb1.Y;
                        CJ1 cj1 = (CJ1) obj6;
                        InterfaceC1693Qh interfaceC1693Qh = to9.a;
                        if (hasNext) {
                            Object next = it2.next();
                            int i13 = i12 + 1;
                            if (i12 < 0) {
                                TK.s();
                                throw null;
                            }
                            String str5 = (String) next;
                            to9.b0(245046629);
                            if (i12 > 0) {
                                AbstractC5106jZ2.g(null, to9, 0);
                            }
                            to9.r(false);
                            C8803yM1 b6 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo2, to9, 48);
                            int i14 = to9.P;
                            InterfaceC3431ct1 n8 = to9.n();
                            InterfaceC0216Cb1 h9 = CP0.h(to9, c9113zb1);
                            KO.f.getClass();
                            Iterator it3 = it2;
                            C0995Jo0 c0995Jo05 = JO.b;
                            if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                                AbstractC7216s03.c();
                                throw null;
                            }
                            to9.f0();
                            if (to9.O) {
                                to9.m(c0995Jo05);
                            } else {
                                to9.o0();
                            }
                            YQ2.c(to9, JO.f, b6);
                            YQ2.c(to9, JO.e, n8);
                            C6060nO c6060nO11 = JO.g;
                            if (to9.O || !TX2.b(to9.Q(), Integer.valueOf(i14))) {
                                AbstractC4244g8.n(i14, to9, i14, c6060nO11);
                            }
                            YQ2.c(to9, JO.d, h9);
                            C6655pl2 I5 = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                            C1589Ph.a.a();
                            long j2 = C1589Ph.c().p;
                            Object obj8 = obj6;
                            if (1.0f <= 0.0d) {
                                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                            }
                            AbstractC2020Tk2.b(str5, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I5, to9, 0, 0, 65528);
                            LU2.a(new C5241k62(cj1, str5, interfaceC1367Nd13, 19), null, false, null, null, AbstractC7059rO.a, to9, 196608, 30);
                            to9.r(true);
                            it2 = it3;
                            i12 = i13;
                            obj6 = obj8;
                        } else {
                            to9.r(false);
                            AbstractC8216w03.a(to9, d.f(c9113zb1, f3));
                            C8803yM1 b7 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo2, to9, 48);
                            int i15 = to9.P;
                            InterfaceC3431ct1 n9 = to9.n();
                            InterfaceC0216Cb1 h10 = CP0.h(to9, c9113zb1);
                            KO.f.getClass();
                            C0995Jo0 c0995Jo06 = JO.b;
                            if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                                AbstractC7216s03.c();
                                throw null;
                            }
                            to9.f0();
                            if (to9.O) {
                                to9.m(c0995Jo06);
                            } else {
                                to9.o0();
                            }
                            YQ2.c(to9, JO.f, b7);
                            YQ2.c(to9, JO.e, n9);
                            C6060nO c6060nO12 = JO.g;
                            if (to9.O || !TX2.b(to9.Q(), Integer.valueOf(i15))) {
                                AbstractC4244g8.n(i15, to9, i15, c6060nO12);
                            }
                            YQ2.c(to9, JO.d, h10);
                            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) obj5;
                            String str6 = (String) interfaceC1367Nd14.getValue();
                            C2895ak2 o = AbstractC5106jZ2.o(to9);
                            if (1.0f <= 0.0d) {
                                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                            }
                            LayoutWeightElement layoutWeightElement3 = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                            to9.b0(-1542886311);
                            Object Q8 = to9.Q();
                            if (Q8 == obj4) {
                                Q8 = new C5733m42(interfaceC1367Nd14, 22);
                                to9.l0(Q8);
                            }
                            to9.r(false);
                            AbstractC6028nG.i(str6, (InterfaceC0543Ff0) Q8, layoutWeightElement3, false, false, null, null, AbstractC7059rO.b, null, null, null, null, null, false, null, null, null, true, 0, 0, null, o, to9, 12582960, 12582912, 0, 1965944);
                            OV0.a(AbstractC6454oy.f(c9113zb1, 10, to9, R.string.settings_safety_common_add, to9), new C5241k62(cj1, interfaceC1367Nd14, interfaceC1367Nd13, 20, false), null, M03.i(), !AbstractC2396Xa2.p((String) interfaceC1367Nd14.getValue()), 0L, to9, 0, 36);
                            to9.r(true);
                        }
                    }
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8131vg(Object obj, Object obj2, InterfaceC1367Nd1 interfaceC1367Nd1, int i, boolean z) {
        super(3);
        this.O = i;
        this.R = obj;
        this.P = obj2;
        this.Q = interfaceC1367Nd1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8131vg(Object obj, Object obj2, Object obj3, int i) {
        super(3);
        this.O = i;
        this.R = obj;
        this.Q = obj2;
        this.P = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8131vg(Object obj, Object obj2, Object obj3, int i, boolean z) {
        super(3);
        this.O = i;
        this.Q = obj;
        this.R = obj2;
        this.P = obj3;
    }
}
