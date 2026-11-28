package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.widget.Toast;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: Nw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1444Nw2 {
    public static final ArrayList a;
    public static final Set b;
    public static final LinkedHashSet c;
    public static final DateTimeFormatter d;
    public static final DateTimeFormatter e;
    public static final DateTimeFormatter f;

    static {
        S7 s7 = S7.R;
        List singletonList = Collections.singletonList(s7);
        S7[] values = S7.values();
        ArrayList arrayList = new ArrayList();
        for (S7 s72 : values) {
            if (s72 != s7) {
                arrayList.add(s72);
            }
        }
        a = SK.d0(arrayList, singletonList);
        Set h = AbstractC7835uU1.h(EnumC2732a6.T, EnumC2732a6.W, EnumC2732a6.X, EnumC2732a6.Y, EnumC2732a6.Z, EnumC2732a6.a0);
        b = h;
        c = AbstractC7835uU1.f(h, AbstractC7835uU1.h(EnumC2732a6.U, EnumC2732a6.V));
        Locale locale = Locale.ENGLISH;
        d = DateTimeFormatter.ofPattern("d MMM yyyy", locale);
        e = DateTimeFormatter.ofPattern("EEE d MMM, h:mm a", locale);
        f = DateTimeFormatter.ofPattern("h:mm a", locale);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:89:0x02df. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(IW1 iw1, C3233c6 c3233c6, C3417cq c3417cq, TO to, int i) {
        CS cs;
        boolean z;
        C0767Hj0 c0767Hj0;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC7329sT interfaceC7329sT;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        C6675pq2 c6675pq2;
        Context context;
        C9113zb1 c9113zb1;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        C3356ca2 c3356ca2;
        InterfaceC1367Nd1 interfaceC1367Nd14;
        boolean z2;
        int i2;
        int i3;
        int i4;
        float f2;
        InterfaceC1367Nd1 interfaceC1367Nd15;
        C9113zb1 c9113zb12;
        boolean z3;
        TO to2;
        String str;
        C3424cr2 c3424cr2;
        String h;
        InterfaceC1367Nd1 interfaceC1367Nd16;
        C3424cr2 c3424cr22;
        char c2;
        C3424cr2 c3424cr23;
        to.d0(-1823293096);
        C3356ca2 c3356ca22 = AndroidCompositionLocals_androidKt.b;
        Context context2 = (Context) to.l(c3356ca22);
        Object Q = to.Q();
        C0767Hj0 c0767Hj02 = OO.a;
        if (Q == c0767Hj02) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT2 = ((C3810eP) Q).N;
        C6675pq2 g = AbstractC4817iP2.g(to);
        to.b0(1309627769);
        Object Q2 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q2 == c0767Hj02) {
            Q2 = AbstractC6217o03.g(c3233c6.b, c7562tO2);
            to.l0(Q2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) Q2;
        Object k = AbstractC2628Zg2.k(1309629719, to, false);
        if (k == c0767Hj02) {
            k = AbstractC6217o03.g(c3233c6.c, c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(1309631629, to, false);
        if (k2 == c0767Hj02) {
            k2 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(1309633261, to, false);
        if (k3 == c0767Hj02) {
            k3 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) k3;
        Object k4 = AbstractC2628Zg2.k(1309634928, to, false);
        if (k4 == c0767Hj02) {
            k4 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) k4;
        Object k5 = AbstractC2628Zg2.k(1309636656, to, false);
        if (k5 == c0767Hj02) {
            k5 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k5);
        }
        InterfaceC1367Nd1 interfaceC1367Nd112 = (InterfaceC1367Nd1) k5;
        Object k6 = AbstractC2628Zg2.k(1309638503, to, false);
        if (k6 == c0767Hj02) {
            k6 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k6);
        }
        InterfaceC1367Nd1 interfaceC1367Nd113 = (InterfaceC1367Nd1) k6;
        Object k7 = AbstractC2628Zg2.k(1309640926, to, false);
        if (k7 == c0767Hj02) {
            k7 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k7);
        }
        InterfaceC1367Nd1 interfaceC1367Nd114 = (InterfaceC1367Nd1) k7;
        Object k8 = AbstractC2628Zg2.k(1309643280, to, false);
        if (k8 == c0767Hj02) {
            k8 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k8);
        }
        InterfaceC1367Nd1 interfaceC1367Nd115 = (InterfaceC1367Nd1) k8;
        Object k9 = AbstractC2628Zg2.k(1309651027, to, false);
        if (k9 == c0767Hj02) {
            k9 = AbstractC6454oy.c(YR2.c(c3233c6.b) == null, c7562tO2, to);
        }
        InterfaceC1367Nd1 interfaceC1367Nd116 = (InterfaceC1367Nd1) k9;
        Object k10 = AbstractC2628Zg2.k(1309659337, to, false);
        if (k10 == c0767Hj02) {
            k10 = AbstractC6217o03.g(OR2.d(context2), c7562tO2);
            to.l0(k10);
        }
        InterfaceC1367Nd1 interfaceC1367Nd117 = (InterfaceC1367Nd1) k10;
        Object k11 = AbstractC2628Zg2.k(1309661840, to, false);
        if (k11 == c0767Hj02) {
            k11 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k11);
        }
        InterfaceC1367Nd1 interfaceC1367Nd118 = (InterfaceC1367Nd1) k11;
        Object k12 = AbstractC2628Zg2.k(1309663687, to, false);
        if (k12 == c0767Hj02) {
            k12 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k12);
        }
        InterfaceC1367Nd1 interfaceC1367Nd119 = (InterfaceC1367Nd1) k12;
        Object k13 = AbstractC2628Zg2.k(1309668492, to, false);
        if (k13 == c0767Hj02) {
            k13 = IB0.f(0, c7562tO2, to);
        }
        InterfaceC1367Nd1 interfaceC1367Nd120 = (InterfaceC1367Nd1) k13;
        to.r(false);
        InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(C5496l8.c, to);
        InterfaceC1367Nd1 d3 = AbstractC6571pQ2.d(C5496l8.f, to);
        to.b0(1309684688);
        Object Q3 = to.Q();
        if (Q3 == c0767Hj02) {
            Q3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(Q3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd121 = (InterfaceC1367Nd1) Q3;
        Object k14 = AbstractC2628Zg2.k(1309686456, to, false);
        if (k14 == c0767Hj02) {
            k14 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k14);
        }
        InterfaceC1367Nd1 interfaceC1367Nd122 = (InterfaceC1367Nd1) k14;
        Object k15 = AbstractC2628Zg2.k(1309690792, to, false);
        if (k15 == c0767Hj02) {
            cs = null;
            k15 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k15);
        } else {
            cs = null;
        }
        InterfaceC1367Nd1 interfaceC1367Nd123 = (InterfaceC1367Nd1) k15;
        to.r(false);
        AbstractC6793qJ2.e(to, new C4447gw2(cs, interfaceC1367Nd110, iw1, context2), C0589Fq2.a);
        InterfaceC1367Nd1 d4 = AbstractC6571pQ2.d(C1543Ov1.c, to);
        List list = AbstractC2514Ye0.a;
        boolean z4 = AbstractC2514Ye0.c((String) interfaceC1367Nd17.getValue()) && AbstractC2396Xa2.p((String) interfaceC1367Nd18.getValue());
        int intValue = ((Number) interfaceC1367Nd120.getValue()).intValue();
        AbstractC3925er2 abstractC3925er2 = (AbstractC3925er2) d2.getValue();
        AbstractC6829qS2 abstractC6829qS2 = ((C5197jw1) d4.getValue()).a;
        to.b0(1309864414);
        int i5 = i & 112;
        boolean e2 = to.e(intValue) | (((i5 ^ 48) > 32 && to.g(c3233c6)) || (i & 48) == 32) | to.g(abstractC3925er2) | to.g(abstractC6829qS2);
        Object Q4 = to.Q();
        if (e2 || Q4 == c0767Hj02) {
            z = false;
            Q4 = C0767Hj0.s(6, context2, false);
            to.l0(Q4);
        } else {
            z = false;
        }
        AbstractC2983b6 abstractC2983b6 = (AbstractC2983b6) Q4;
        to.r(z);
        to.b0(1309873442);
        boolean g2 = to.g(iw1);
        Object Q5 = to.Q();
        if (g2 || Q5 == c0767Hj02) {
            Q5 = new C4987j6(iw1.f, 17);
            to.l0(Q5);
        }
        to.r(false);
        InterfaceC1367Nd1 b2 = AbstractC6571pQ2.b((InterfaceC1047Kb0) Q5, "hinglish", to, 56);
        boolean z5 = abstractC2983b6 instanceof Z5;
        C9113zb1 c9113zb13 = C9113zb1.b;
        if (z5) {
            to.b0(1951614142);
            Z5 z52 = (Z5) abstractC2983b6;
            X7 x7 = z52.a;
            if (x7.f) {
                C0142Bj c0142Bj = (C0142Bj) interfaceC1367Nd117.getValue();
                if (c0142Bj != null) {
                    String str2 = c0142Bj.a;
                    if (!AbstractC2396Xa2.p(str2)) {
                        str = g.a(new Object[]{str2}, R.string.settings_voice_auto_named);
                    }
                }
                str = g.a(new Object[0], R.string.settings_voice_auto_not_picked);
            } else {
                str = x7.a.c;
            }
            String str3 = (String) b2.getValue();
            X7 x72 = z52.a;
            int g3 = x72.a(str3).g();
            S7 c3 = YR2.c(x72.a.b);
            String str4 = c3 != null ? c3.N : null;
            boolean i6 = JZ2.i();
            String str5 = "Hunter TTS";
            switch (g3) {
                case 1:
                    str5 = "Gemini voice";
                    String str6 = str5;
                    if (i6) {
                        to.b0(1951856996);
                        C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to, 0);
                        int i7 = to.P;
                        InterfaceC3431ct1 n = to.n();
                        InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb13);
                        KO.f.getClass();
                        C0995Jo0 c0995Jo0 = JO.b;
                        interfaceC1367Nd1 = interfaceC1367Nd116;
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
                        YQ2.c(to, JO.f, b3);
                        YQ2.c(to, JO.e, n);
                        C6060nO c6060nO = JO.g;
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                            AbstractC4244g8.n(i7, to, i7, c6060nO);
                        }
                        YQ2.c(to, JO.d, h2);
                        String g4 = p13.g(R.string.settings_voice_ready_word, to);
                        if (str4 != null) {
                            str = str4;
                        }
                        FG.f(0, to, AbstractC3830eU.l(g4, " · ", str, " · ", str6), false);
                        to.r(true);
                        to.r(false);
                        interfaceC1367Nd16 = interfaceC1367Nd114;
                        interfaceC7329sT = interfaceC7329sT2;
                        interfaceC1367Nd12 = interfaceC1367Nd110;
                        c6675pq2 = g;
                        c0767Hj0 = c0767Hj02;
                        c3424cr2 = null;
                    } else {
                        interfaceC1367Nd1 = interfaceC1367Nd116;
                        c3424cr2 = null;
                        to.b0(1309896987);
                        if (str4 != null) {
                            to.b0(1309898178);
                            h = p13.h(R.string.settings_voice_agentic_ready_via, new Object[]{str, str4, str6}, to);
                            to.r(false);
                        } else {
                            to.b0(1309901561);
                            h = p13.h(R.string.settings_voice_agentic_ready, new Object[]{str, str6}, to);
                            to.r(false);
                        }
                        interfaceC1367Nd16 = interfaceC1367Nd114;
                        interfaceC1367Nd12 = interfaceC1367Nd110;
                        c6675pq2 = g;
                        interfaceC7329sT = interfaceC7329sT2;
                        c0767Hj0 = c0767Hj02;
                        AbstractC5106jZ2.a(h, null, null, to, 0, 6);
                        to.r(false);
                    }
                    AbstractC3925er2 abstractC3925er22 = (AbstractC3925er2) d2.getValue();
                    c3424cr22 = abstractC3925er22 instanceof C3424cr2 ? (C3424cr2) abstractC3925er22 : c3424cr2;
                    if (c3424cr22 != null) {
                        c2 = 2;
                        if (c3424cr22.b == 2) {
                            c3424cr23 = c3424cr22;
                            if (c3424cr23 != null) {
                                int i8 = ((Boolean) AbstractC4244g8.i(c9113zb13, (float) 6, to, d3)).booleanValue() ? R.string.settings_voice_agentic_grace_checking : R.string.settings_voice_agentic_grace_waiting;
                                long f3 = BU2.f(c3424cr23.c / 60000, 0L);
                                String h3 = p13.h(i8, new Object[]{f3 < 120 ? c6675pq2.a(new Object[]{String.valueOf(f3)}, R.string.settings_voice_common_minutes) : c6675pq2.a(new Object[]{String.valueOf(f3 / 60)}, R.string.settings_voice_common_hours)}, to);
                                C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                                C1589Ph.a.a();
                                AbstractC2020Tk2.b(h3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                            }
                            to.r(false);
                            context = context2;
                            c9113zb1 = c9113zb13;
                            interfaceC1367Nd13 = interfaceC1367Nd16;
                            c3356ca2 = c3356ca22;
                            interfaceC1367Nd14 = interfaceC1367Nd120;
                            z2 = false;
                            i2 = 1;
                            break;
                        }
                    } else {
                        c2 = 2;
                    }
                    c3424cr23 = c3424cr2;
                    if (c3424cr23 != null) {
                    }
                    to.r(false);
                    context = context2;
                    c9113zb1 = c9113zb13;
                    interfaceC1367Nd13 = interfaceC1367Nd16;
                    c3356ca2 = c3356ca22;
                    interfaceC1367Nd14 = interfaceC1367Nd120;
                    z2 = false;
                    i2 = 1;
                    break;
                case 2:
                case 3:
                    String str62 = str5;
                    if (i6) {
                    }
                    AbstractC3925er2 abstractC3925er222 = (AbstractC3925er2) d2.getValue();
                    if (abstractC3925er222 instanceof C3424cr2) {
                    }
                    if (c3424cr22 != null) {
                    }
                    c3424cr23 = c3424cr2;
                    if (c3424cr23 != null) {
                    }
                    to.r(false);
                    context = context2;
                    c9113zb1 = c9113zb13;
                    interfaceC1367Nd13 = interfaceC1367Nd16;
                    c3356ca2 = c3356ca22;
                    interfaceC1367Nd14 = interfaceC1367Nd120;
                    z2 = false;
                    i2 = 1;
                    break;
                case 4:
                    str5 = "Gemini TTS";
                    String str622 = str5;
                    if (i6) {
                    }
                    AbstractC3925er2 abstractC3925er2222 = (AbstractC3925er2) d2.getValue();
                    if (abstractC3925er2222 instanceof C3424cr2) {
                    }
                    if (c3424cr22 != null) {
                    }
                    c3424cr23 = c3424cr2;
                    if (c3424cr23 != null) {
                    }
                    to.r(false);
                    context = context2;
                    c9113zb1 = c9113zb13;
                    interfaceC1367Nd13 = interfaceC1367Nd16;
                    c3356ca2 = c3356ca22;
                    interfaceC1367Nd14 = interfaceC1367Nd120;
                    z2 = false;
                    i2 = 1;
                    break;
                case 5:
                    str5 = "OpenRouter TTS";
                    String str6222 = str5;
                    if (i6) {
                    }
                    AbstractC3925er2 abstractC3925er22222 = (AbstractC3925er2) d2.getValue();
                    if (abstractC3925er22222 instanceof C3424cr2) {
                    }
                    if (c3424cr22 != null) {
                    }
                    c3424cr23 = c3424cr2;
                    if (c3424cr23 != null) {
                    }
                    to.r(false);
                    context = context2;
                    c9113zb1 = c9113zb13;
                    interfaceC1367Nd13 = interfaceC1367Nd16;
                    c3356ca2 = c3356ca22;
                    interfaceC1367Nd14 = interfaceC1367Nd120;
                    z2 = false;
                    i2 = 1;
                    break;
                case 6:
                    str5 = "Hunter TTS Ultra Premium";
                    String str62222 = str5;
                    if (i6) {
                    }
                    AbstractC3925er2 abstractC3925er222222 = (AbstractC3925er2) d2.getValue();
                    if (abstractC3925er222222 instanceof C3424cr2) {
                    }
                    if (c3424cr22 != null) {
                    }
                    c3424cr23 = c3424cr2;
                    if (c3424cr23 != null) {
                    }
                    to.r(false);
                    context = context2;
                    c9113zb1 = c9113zb13;
                    interfaceC1367Nd13 = interfaceC1367Nd16;
                    c3356ca2 = c3356ca22;
                    interfaceC1367Nd14 = interfaceC1367Nd120;
                    z2 = false;
                    i2 = 1;
                    break;
                default:
                    throw null;
            }
        } else {
            c0767Hj0 = c0767Hj02;
            interfaceC1367Nd1 = interfaceC1367Nd116;
            interfaceC7329sT = interfaceC7329sT2;
            interfaceC1367Nd12 = interfaceC1367Nd110;
            c6675pq2 = g;
            if (abstractC2983b6 instanceof X5) {
                to.b0(1953244308);
                EnumC2732a6 enumC2732a6 = ((X5) abstractC2983b6).a;
                if (((Boolean) d3.getValue()).booleanValue() && b.contains(enumC2732a6)) {
                    to.b0(1953470577);
                    AbstractC5106jZ2.a(p13.g(R.string.settings_voice_agentic_connecting, to), null, null, to, 0, 6);
                    to.r(false);
                    context = context2;
                    c9113zb1 = c9113zb13;
                    interfaceC1367Nd13 = interfaceC1367Nd114;
                    c3356ca2 = c3356ca22;
                    interfaceC1367Nd14 = interfaceC1367Nd120;
                    z2 = false;
                    i2 = 1;
                } else {
                    to.b0(1953593802);
                    AbstractC5106jZ2.a(p(c6675pq2, enumC2732a6, (AbstractC3925er2) d2.getValue(), TX2.b(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(c3233c6.b).toString(), '/'), "maya-plan://agentic") ? ((C5197jw1) d4.getValue()).a : null), null, enumC2732a6 == EnumC2732a6.T ? EnumC2685Zv.N : EnumC2685Zv.O, to, 0, 2);
                    if (c.contains(enumC2732a6)) {
                        String h4 = IB0.h(c9113zb13, 6, to, R.string.settings_voice_common_try_again, to);
                        boolean z6 = !((Boolean) d3.getValue()).booleanValue();
                        context = context2;
                        c3356ca2 = c3356ca22;
                        c9113zb1 = c9113zb13;
                        interfaceC1367Nd13 = interfaceC1367Nd114;
                        i2 = 1;
                        interfaceC1367Nd14 = interfaceC1367Nd120;
                        OV0.c(h4, new C5241k62((AS) interfaceC7329sT, c3233c6, context2, 11, false), null, null, z6, 0L, to, 0, 44);
                    } else {
                        context = context2;
                        c9113zb1 = c9113zb13;
                        interfaceC1367Nd13 = interfaceC1367Nd114;
                        c3356ca2 = c3356ca22;
                        interfaceC1367Nd14 = interfaceC1367Nd120;
                        i2 = 1;
                    }
                    z2 = false;
                    to.r(false);
                }
                to.r(z2);
            } else {
                context = context2;
                c9113zb1 = c9113zb13;
                interfaceC1367Nd13 = interfaceC1367Nd114;
                c3356ca2 = c3356ca22;
                interfaceC1367Nd14 = interfaceC1367Nd120;
                z2 = false;
                i2 = 1;
                if (TX2.b(abstractC2983b6, Y5.a)) {
                    to.b0(1309968562);
                    to.r(false);
                } else {
                    to.b0(1954329556);
                    to.r(false);
                }
            }
        }
        Context context3 = context;
        int i9 = i5 | 8;
        AbstractC8824yR2.a(iw1, c3233c6, ((Number) AbstractC4244g8.i(c9113zb1, JZ2.i() ? 22 : 12, to, interfaceC1367Nd14)).intValue(), new C8758yB0(c3417cq, context3, interfaceC1367Nd14, i2), to, i9);
        AbstractC8216w03.a(to, d.f(c9113zb1, JZ2.i() ? 22 : 12));
        InterfaceC1367Nd1 interfaceC1367Nd124 = interfaceC1367Nd14;
        C9113zb1 c9113zb14 = c9113zb1;
        InterfaceC1367Nd1 interfaceC1367Nd125 = interfaceC1367Nd13;
        AbstractC5106jZ2.k(JZ2.i() ? AbstractC3082bU2.d() : M03.v0(), p13.g(R.string.settings_voice_brain_title, to), null, null, 0L, null, false, "voice_engine.brain", AbstractC1416Np2.o(1827226425, to, new C7198rw2(z4, c6675pq2, c3233c6, interfaceC1367Nd1, interfaceC1367Nd17, context3, (AS) interfaceC7329sT, interfaceC1367Nd18, interfaceC1367Nd111, interfaceC1367Nd113, interfaceC1367Nd13, c3417cq, interfaceC1367Nd124, d4, interfaceC1367Nd119, interfaceC1367Nd117, interfaceC1367Nd115, interfaceC1367Nd19, interfaceC1367Nd12, interfaceC1367Nd121, interfaceC1367Nd122, interfaceC1367Nd118, iw1, interfaceC1367Nd123, interfaceC1367Nd112)), to, 113246208, 124);
        if (JZ2.i()) {
            i3 = 22;
            f2 = 22;
            interfaceC1367Nd15 = interfaceC1367Nd124;
            c9113zb12 = c9113zb14;
            i4 = 12;
        } else {
            i3 = 22;
            i4 = 12;
            f2 = 12;
            interfaceC1367Nd15 = interfaceC1367Nd124;
            c9113zb12 = c9113zb14;
        }
        AbstractC5579lS2.a(iw1, c3233c6, ((Number) AbstractC4244g8.i(c9113zb12, f2, to, interfaceC1367Nd15)).intValue(), new C8758yB0(c3417cq, context3, interfaceC1367Nd15, 2), to, i9);
        to.b0(1310599246);
        if (AbstractC5579lS2.c((Context) to.l(c3356ca2), c3233c6) == 1) {
            AbstractC8216w03.a(to, d.f(c9113zb12, JZ2.i() ? i3 : i4));
            z3 = false;
            HS2.a(iw1, true, to, 56, 0);
        } else {
            z3 = false;
        }
        to.r(z3);
        List list2 = (List) interfaceC1367Nd125.getValue();
        if (list2 != null) {
            to.b0(563489999);
            Object Q6 = to.Q();
            C0767Hj0 c0767Hj03 = c0767Hj0;
            if (Q6 == c0767Hj03) {
                to2 = to;
                Q6 = new C2683Zu1(interfaceC1367Nd18, interfaceC1367Nd111, interfaceC1367Nd113, interfaceC1367Nd125, 1);
                to2.l0(Q6);
            } else {
                to2 = to;
            }
            InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) Q6;
            Object k16 = AbstractC2628Zg2.k(563492894, to2, z3);
            if (k16 == c0767Hj03) {
                k16 = new C2544Yl2(interfaceC1367Nd125, 2);
                to2.l0(k16);
            }
            to2.r(z3);
            c(list2, interfaceC0543Ff0, (InterfaceC0439Ef0) k16, to2, 440);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0(iw1, c3233c6, c3417cq, i, 25);
        }
    }

    public static final void b(String str, double d2, TO to, int i) {
        int i2;
        double d3;
        int i3;
        to.d0(1635936812);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            Object I = to.I();
            if ((I instanceof Double) && d2 == ((Number) I).doubleValue()) {
                i3 = 16;
            } else {
                to.m0(Double.valueOf(d2));
                i3 = 32;
            }
            i2 |= i3;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
            d3 = d2;
        } else {
            C2525Yh g = AbstractC3385ci.g(8);
            C9113zb1 c9113zb1 = C9113zb1.b;
            C7547tL a2 = AbstractC7047rL.a(g, C7363sb1.a0, to, 6);
            int i4 = to.P;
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
            YQ2.c(to, c6060nO, a2);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            InterfaceC0216Cb1 o = a.o(d.d(c9113zb1, 1.0f), 2, 0.0f, 2);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to, 0);
            int i5 = to.P;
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
            YQ2.c(to, c6060nO, b2);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            C6655pl2 M = C7562tO2.M(14.0f, C3370ce0.V, 0.0f);
            long d4 = AbstractC2772aG.d();
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC2020Tk2.b(str, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), d4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, M, to, i2 & 14, 0, 65528);
            AbstractC2020Tk2.b(String.format("%.0f%%", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1)), null, d2 >= 100.0d ? AbstractC2772aG.b() : AbstractC2772aG.a(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7562tO2.M(14.0f, C3370ce0.V, 0.0f), to, 0, 0, 65530);
            to.r(true);
            d3 = d2;
            FG.g((float) (d3 / 100.0d), null, to, 0, 2);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C9198zw2(str, d3, i);
        }
    }

    public static final void c(List list, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        to.d0(2042987541);
        to.b0(-833422435);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC6217o03.g("", C7562tO2.d0);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        to.r(false);
        String str = (String) interfaceC1367Nd1.getValue();
        to.b0(-833420792);
        boolean g = to.g(str) | to.g(list);
        Object Q2 = to.Q();
        if (g || Q2 == c0767Hj0) {
            if (AbstractC2396Xa2.p((String) interfaceC1367Nd1.getValue())) {
                Q2 = list;
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (AbstractC1564Pa2.x((String) obj, AbstractC1564Pa2.s0((String) interfaceC1367Nd1.getValue()).toString(), true)) {
                        arrayList.add(obj);
                    }
                }
                Q2 = arrayList;
            }
            to.l0(Q2);
        }
        to.r(false);
        AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC6310oO.b, null, AbstractC1416Np2.o(164145675, to, new C5476l3(interfaceC0439Ef0, 25)), null, AbstractC6310oO.d, AbstractC1416Np2.o(-480341784, to, new Q6(list, interfaceC1367Nd1, (List) Q2, interfaceC0543Ff0, 17)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, ((i >> 6) & 14) | 1772592, 0, 16276);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0(list, interfaceC0543Ff0, interfaceC0439Ef0, i, 26);
        }
    }

    public static final void d(String str, double d2, String str2, TO to, int i) {
        int i2;
        long j;
        long j2;
        int i3;
        to.d0(-1621795858);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            Object I = to.I();
            if ((I instanceof Double) && d2 == ((Number) I).doubleValue()) {
                i3 = 16;
            } else {
                to.m0(Double.valueOf(d2));
                i3 = 32;
            }
            i2 |= i3;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            boolean z = d2 >= 100.0d;
            if (z) {
                C1589Ph.a.a();
                j = C1589Ph.c().m;
            } else {
                C1589Ph.a.a();
                j = C1589Ph.c().k;
            }
            long j3 = j;
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 d3 = d.d(c9113zb1, 1.0f);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to, 0);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, d3);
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
            YQ2.c(to, JO.f, b2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            long j4 = C1589Ph.c().p;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            int i5 = i2;
            AbstractC2020Tk2.b(str, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, i2 & 14, 0, 65528);
            String h2 = p13.h(R.string.settings_voice_plan_used, new Object[]{String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1))}, to);
            C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            if (z) {
                c1589Ph.a();
                j2 = C1589Ph.c().m;
            } else {
                c1589Ph.a();
                j2 = C1589Ph.c().q;
            }
            AbstractC2020Tk2.b(h2, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to, 0, 0, 65530);
            to.r(true);
            AbstractC8216w03.a(to, d.f(c9113zb1, 4));
            to.b0(-1618072483);
            boolean z2 = (i5 & 112) == 32;
            Object Q = to.Q();
            if (z2 || Q == OO.a) {
                Q = new C0093Aw2(d2);
                to.l0(Q);
            }
            to.r(false);
            AbstractC7517tD1.b((InterfaceC0439Ef0) Q, d.f(d.d(c9113zb1, 1.0f), 6), j3, ZK.b(0.2f, j3), 0, 0.0f, null, to, 48, 112);
            if (str2.length() > 0) {
                C6655pl2 I4 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                c1589Ph.a();
                AbstractC2020Tk2.b(str2, a.q(c9113zb1, 0.0f, 2, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I4, to, ((i5 >> 6) & 14) | 48, 0, 65528);
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0197Bw2(str, d2, str2, i);
        }
    }

    public static final void e(String str, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(1132848355);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C5802mM o = AbstractC1416Np2.o(-216970412, to, new C4909in(str, 28));
            float f2 = AbstractC2186Va0.a;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            long b2 = ZK.b(0.18f, C1589Ph.c().k);
            c1589Ph.a();
            long j = C1589Ph.c().p;
            c1589Ph.a();
            int i4 = i3 >> 3;
            AbstractC6028nG.d(z, interfaceC0439Ef0, o, null, false, null, null, null, AbstractC2186Va0.a(0L, C1589Ph.c().q, b2, j, to, 3453), null, null, null, to, (i4 & 14) | 384 | (i4 & 112), 0, 3832);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3313cQ(str, z, interfaceC0439Ef0, i, 5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x015f, code lost:
    
        if (defpackage.TX2.b(r31.Q(), java.lang.Integer.valueOf(r5)) == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(IW1 iw1, TO to, int i) {
        boolean z;
        EnumC8263wC1 enumC8263wC1;
        float f2;
        C9113zb1 c9113zb1;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        Context context;
        boolean z2;
        IW1 iw12;
        TO to2 = to;
        to2.d0(-1240268792);
        Context context2 = (Context) to2.l(AndroidCompositionLocals_androidKt.b);
        to2.b0(170046176);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q == c0767Hj0) {
            Q = AbstractC6217o03.g(OR2.e(context2), c7562tO2);
            to2.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q;
        to2.r(false);
        EnumC8263wC1 enumC8263wC12 = EnumC8263wC1.Q;
        boolean d2 = AbstractC4817iP2.d(enumC8263wC12, to2);
        to2.b0(170050281);
        Object Q2 = to.Q();
        if (Q2 == c0767Hj0) {
            Q2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to2.l0(Q2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) Q2;
        to2.r(false);
        InterfaceC1367Nd1 d3 = AbstractC6571pQ2.d(MayaForegroundService.b7, to2);
        boolean z3 = ((C3233c6) interfaceC1367Nd12.getValue()).a && d2;
        to2.b0(170071129);
        if (((Boolean) interfaceC1367Nd13.getValue()).booleanValue()) {
            String g = p13.g(R.string.settings_voice_engine_agentic_title, to2);
            EnumC2336Wl2 c2 = AbstractC1508Om2.c(enumC8263wC12);
            EnumC2336Wl2 f3 = AbstractC4817iP2.f(to);
            to2.b0(170078553);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj0) {
                Q3 = new C2544Yl2(interfaceC1367Nd13, 7);
                to2.l0(Q3);
            }
            to2.r(false);
            z = z3;
            AbstractC4072fR2.a(g, c2, f3, (InterfaceC0439Ef0) Q3, to, 3072);
        } else {
            z = z3;
        }
        to2.r(false);
        C9113zb1 c9113zb12 = C9113zb1.b;
        FillElement fillElement = d.c;
        C1589Ph c1589Ph = C1589Ph.a;
        c1589Ph.a();
        ZK zk = new ZK(C1589Ph.c().f);
        c1589Ph.a();
        InterfaceC0216Cb1 e2 = FY2.e(XT2.b(androidx.compose.foundation.a.a(fillElement, UG.g0(TK.m(zk, new ZK(C1589Ph.c().s)), 0.0f, 0.0f, 14), null, 6)), FY2.d(0, to2, 0, 1));
        float f4 = 16;
        InterfaceC0216Cb1 n = a.n(e2, JZ2.i() ? 20 : 18, f4);
        C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
        int i2 = to2.P;
        InterfaceC3431ct1 n2 = to.n();
        InterfaceC0216Cb1 h = CP0.h(to2, n);
        KO.f.getClass();
        C0995Jo0 c0995Jo0 = JO.b;
        boolean z4 = to2.a instanceof InterfaceC1693Qh;
        if (!z4) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to2.O) {
            to2.m(c0995Jo0);
        } else {
            to.o0();
        }
        C6060nO c6060nO = JO.f;
        YQ2.c(to2, c6060nO, a2);
        C6060nO c6060nO2 = JO.e;
        YQ2.c(to2, c6060nO2, n2);
        C6060nO c6060nO3 = JO.g;
        if (to2.O) {
            enumC8263wC1 = enumC8263wC12;
        } else {
            enumC8263wC1 = enumC8263wC12;
        }
        AbstractC4244g8.n(i2, to2, i2, c6060nO3);
        C6060nO c6060nO4 = JO.d;
        YQ2.c(to2, c6060nO4, h);
        if (JZ2.i()) {
            to2.b0(-1540977370);
            InterfaceC0216Cb1 c3 = AbstractC4606hZ2.c(d.d(c9113zb12, 1.0f), "voice_engine.mode", to2);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(f4), C7363sb1.X, to2, 6);
            int i3 = to2.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to2, c3);
            if (!z4) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to2.O) {
                to2.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to2, c6060nO, b2);
            YQ2.c(to2, c6060nO2, n3);
            if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to2, i3, c6060nO3);
            }
            YQ2.c(to2, c6060nO4, h2);
            String g2 = p13.g(R.string.settings_voice_engine_normal, to2);
            C1854Rv0 d4 = RP2.d();
            boolean z5 = z;
            boolean z6 = !z5;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            f2 = f4;
            FG.b(0, to, new C0925Iw2(z5, context2, interfaceC1367Nd12, 0), d4, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), g2, z6);
            String g3 = p13.g(R.string.settings_voice_engine_agentic, to2);
            C1854Rv0 e3 = AbstractC9086zU2.e();
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            FG.b(0, to, new C1029Jw2(d2, z5, interfaceC1367Nd13, context2, interfaceC1367Nd12, 0), e3, AbstractC4606hZ2.c(new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), "voice_engine.agentic", to2), g3, z5);
            to2.r(true);
            AbstractC4817iP2.a(enumC8263wC1, p13.g(R.string.settings_voice_engine_agentic_title, to2), null, to2, 6);
            if (((Boolean) d3.getValue()).booleanValue()) {
                String h3 = IB0.h(c9113zb12, 6, to2, R.string.settings_voice_common_switching, to2);
                C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                c1589Ph.a();
                c9113zb1 = c9113zb12;
                z = z5;
                interfaceC1367Nd1 = interfaceC1367Nd12;
                context = context2;
                AbstractC2020Tk2.b(h3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            } else {
                c9113zb1 = c9113zb12;
                z = z5;
                interfaceC1367Nd1 = interfaceC1367Nd12;
                context = context2;
            }
            to2 = to;
            z2 = false;
            to2.r(false);
        } else {
            f2 = f4;
            c9113zb1 = c9113zb12;
            interfaceC1367Nd1 = interfaceC1367Nd12;
            context = context2;
            z2 = false;
            to2.b0(-603863305);
            AbstractC5106jZ2.k(NU2.d(), p13.g(R.string.settings_voice_engine_title, to2), null, null, 0L, null, false, "voice_engine.mode", AbstractC1416Np2.o(1867622945, to2, new C1133Kw2(z, context, interfaceC1367Nd1, d2, interfaceC1367Nd13, d3)), to, 113246208, 124);
            to2.r(false);
        }
        AbstractC8216w03.a(to2, d.f(c9113zb1, JZ2.i() ? 22 : f2));
        if (z) {
            to2.b0(-1538496099);
            iw12 = iw1;
            a(iw12, (C3233c6) interfaceC1367Nd1.getValue(), new C3417cq(17, interfaceC1367Nd1, context), to2, 8);
            to2.r(z2);
        } else {
            iw12 = iw1;
            to2.b0(-1538366643);
            VN2.a(iw12, to2, 8);
            to2.r(z2);
        }
        AbstractC8216w03.a(to2, d.f(c9113zb1, 24));
        to2.r(true);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3476d4(iw12, i, 13);
        }
    }

    public static final void g(InterfaceC0439Ef0 interfaceC0439Ef0, Context context, InterfaceC1367Nd1 interfaceC1367Nd1) {
        interfaceC1367Nd1.setValue(Integer.valueOf(((Number) interfaceC1367Nd1.getValue()).intValue() + 1));
        interfaceC0439Ef0.a();
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        C3160bo0.c(context);
    }

    public static final void h(boolean z, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C3233c6 c3233c6, Context context, InterfaceC1367Nd1 interfaceC1367Nd13, C3417cq c3417cq, InterfaceC1367Nd1 interfaceC1367Nd14, String str) {
        if (TX2.b(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0((String) interfaceC1367Nd1.getValue()).toString(), '/'), "maya-plan://agentic") || z || AbstractC2396Xa2.p((String) interfaceC1367Nd12.getValue()) || AbstractC2396Xa2.p((String) interfaceC1367Nd1.getValue())) {
            return;
        }
        KX2.d(as, null, 0, new C8198vw2(str, AbstractC1564Pa2.s0((String) interfaceC1367Nd12.getValue()).toString(), c3233c6, context, interfaceC1367Nd13, (String) interfaceC1367Nd1.getValue(), c3417cq, interfaceC1367Nd14, null), 3);
    }

    public static final void i(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C6675pq2 c6675pq2, IW1 iw1, Context context, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, boolean z) {
        if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
            return;
        }
        interfaceC1367Nd1.setValue(Boolean.TRUE);
        interfaceC1367Nd12.setValue(null);
        KX2.d(as, null, 0, new C8698xw2(c6675pq2, iw1, context, interfaceC1367Nd13, interfaceC1367Nd1, interfaceC1367Nd12, interfaceC1367Nd14, z, interfaceC1367Nd15, interfaceC1367Nd16, null), 3);
    }

    public static final Object j(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        String obj = AbstractC1564Pa2.s0((String) interfaceC1367Nd1.getValue()).toString();
        if (obj.length() == 0) {
            Object h = KX2.h(AbstractC7349sY.b, new C0486Er(context, 3, null), cs);
            if (h == EnumC7579tT.N) {
                return h;
            }
            obj = (String) h;
        }
        return obj;
    }

    public static final void k(InterfaceC1367Nd1 interfaceC1367Nd1, boolean z) {
        interfaceC1367Nd1.setValue(Boolean.valueOf(z));
    }

    public static final boolean l(InterfaceC1367Nd1 interfaceC1367Nd1) {
        return ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ec, code lost:
    
        if (defpackage.TX2.b(r51.Q(), java.lang.Integer.valueOf(r11)) == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(C5197jw1 c5197jw1, TO to, int i) {
        int i2;
        boolean z;
        long j;
        String str;
        C4195fw1 c4195fw1;
        String str2;
        boolean z2;
        int i3;
        C6060nO c6060nO;
        C6060nO c6060nO2;
        boolean z3;
        InterfaceC7329sT interfaceC7329sT;
        C0995Jo0 c0995Jo0;
        C6060nO c6060nO3;
        C9113zb1 c9113zb1;
        C2553Yo c2553Yo;
        C1855Rv1 c1855Rv1;
        Context context;
        C6060nO c6060nO4;
        C6060nO c6060nO5;
        to.d0(-1227858020);
        if ((i & 14) == 0) {
            i2 = (to.g(c5197jw1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
            i3 = 1;
        } else {
            Context context2 = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT2 = ((C3810eP) Q).N;
            C6675pq2 g = AbstractC4817iP2.g(to);
            AbstractC6793qJ2.e(to, new C0301Cw2(context2, null), C0589Fq2.a);
            long currentTimeMillis = System.currentTimeMillis();
            ZoneId systemDefault = ZoneId.systemDefault();
            to.b0(1360808387);
            boolean i4 = JZ2.i();
            C2553Yo c2553Yo2 = C7363sb1.X;
            C1855Rv1 c1855Rv12 = C1855Rv1.b;
            C1855Rv1 c1855Rv13 = C1855Rv1.d;
            C9113zb1 c9113zb12 = C9113zb1.b;
            InterfaceC1693Qh interfaceC1693Qh = to.a;
            if (i4) {
                InterfaceC0216Cb1 m = a.m(JZ2.g(d.d(c9113zb12, 1.0f), EnumC6528pG.S, 24), 16);
                C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.g(14), C7363sb1.a0, to, 6);
                int i5 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, m);
                KO.f.getClass();
                C0995Jo0 c0995Jo02 = JO.b;
                boolean z4 = interfaceC1693Qh instanceof InterfaceC1693Qh;
                if (!z4) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo02);
                } else {
                    to.o0();
                }
                C6060nO c6060nO6 = JO.f;
                YQ2.c(to, c6060nO6, a2);
                C6060nO c6060nO7 = JO.e;
                YQ2.c(to, c6060nO7, n);
                C6060nO c6060nO8 = JO.g;
                if (to.O) {
                    c6060nO = c6060nO6;
                } else {
                    c6060nO = c6060nO6;
                }
                AbstractC4244g8.n(i5, to, i5, c6060nO8);
                C6060nO c6060nO9 = JO.d;
                YQ2.c(to, c6060nO9, h);
                to.b0(-1847076005);
                if (TX2.b(c5197jw1.a, c1855Rv12)) {
                    c6060nO2 = c6060nO9;
                    z3 = z4;
                    interfaceC7329sT = interfaceC7329sT2;
                    c0995Jo0 = c0995Jo02;
                    c6060nO3 = c6060nO8;
                    c9113zb1 = c9113zb12;
                    c2553Yo = c2553Yo2;
                    c1855Rv1 = c1855Rv13;
                    context = context2;
                    c6060nO4 = c6060nO7;
                    c6060nO5 = c6060nO;
                } else {
                    c6060nO4 = c6060nO7;
                    z3 = z4;
                    interfaceC7329sT = interfaceC7329sT2;
                    c0995Jo0 = c0995Jo02;
                    context = context2;
                    c6060nO3 = c6060nO8;
                    c9113zb1 = c9113zb12;
                    c2553Yo = c2553Yo2;
                    c1855Rv1 = c1855Rv13;
                    c6060nO2 = c6060nO9;
                    c6060nO5 = c6060nO;
                    AbstractC2020Tk2.b(r(g, c5197jw1, currentTimeMillis, systemDefault), a.o(c9113zb12, 2, 0.0f, 2), AbstractC2772aG.e(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7562tO2.M(14.0f, C3370ce0.V, 0.0f), to, 48, 0, 65528);
                }
                to.r(false);
                C4195fw1 c4195fw12 = c5197jw1.b;
                int i6 = 1;
                AbstractC6891qi0.a(c4195fw12, true, to, 48);
                to.b0(-1847063644);
                if (c4195fw12 != null) {
                    b(p13.g(R.string.settings_voice_plan_today, to), c4195fw12.b, to, 0);
                    b(p13.g(R.string.settings_voice_plan_week, to), c4195fw12.c, to, 0);
                }
                to.r(false);
                InterfaceC0216Cb1 q = a.q(d.d(c9113zb1, 1.0f), 0.0f, 2, 0.0f, 0.0f, 13);
                C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(12), c2553Yo, to, 6);
                int i7 = to.P;
                InterfaceC3431ct1 n2 = to.n();
                InterfaceC0216Cb1 h2 = CP0.h(to, q);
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
                YQ2.c(to, c6060nO5, b2);
                YQ2.c(to, c6060nO4, n2);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                    AbstractC4244g8.n(i7, to, i7, c6060nO3);
                }
                YQ2.c(to, c6060nO2, h2);
                String g2 = p13.g(c5197jw1.c ? R.string.settings_voice_common_checking : R.string.settings_voice_plan_refresh, to);
                C1854Rv0 j0 = M03.j0();
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AS as = (AS) interfaceC7329sT;
                Context context3 = context;
                AbstractC6028nG.a(g2, new C1007Jr0(as, context3, i6), new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), false, j0, false, false, to, 0, 104);
                to.b0(-1018279365);
                AbstractC6829qS2 abstractC6829qS2 = c5197jw1.a;
                if (TX2.b(abstractC6829qS2, c1855Rv1) || (abstractC6829qS2 instanceof C2063Tv1) || AbstractC6891qi0.b(c4195fw12)) {
                    String g3 = p13.g(R.string.settings_voice_plan_buy, to);
                    C1854Rv0 c1854Rv0 = DZ2.a;
                    if (c1854Rv0 == null) {
                        C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.ShoppingCart", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i8 = AbstractC8936yt2.a;
                        L62 l62 = new L62(ZK.b);
                        C0622Fz a3 = AbstractC6454oy.a(7.0f, 18.0f);
                        a3.g(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
                        a3.m(5.9f, 22.0f, 7.0f, 22.0f);
                        a3.n(2.0f, -0.9f, 2.0f, -2.0f);
                        a3.n(-0.9f, -2.0f, -2.0f, -2.0f);
                        a3.e();
                        a3.l(1.0f, 3.0f);
                        a3.g(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                        a3.i(1.0f);
                        a3.k(3.6f, 7.59f);
                        a3.k(-1.35f, 2.44f);
                        a3.f(4.52f, 15.37f, 5.48f, 17.0f, 7.0f, 17.0f);
                        a3.i(11.0f);
                        a3.g(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        a3.n(-0.45f, -1.0f, -1.0f, -1.0f);
                        a3.j(7.0f, 15.0f);
                        a3.k(1.1f, -2.0f);
                        a3.i(7.45f);
                        a3.g(0.75f, 0.0f, 1.41f, -0.41f, 1.75f, -1.03f);
                        a3.k(3.58f, -6.49f);
                        a3.g(0.37f, -0.66f, -0.11f, -1.48f, -0.87f, -1.48f);
                        a3.j(5.21f, 4.0f);
                        a3.k(-0.67f, -1.43f);
                        a3.g(-0.16f, -0.35f, -0.52f, -0.57f, -0.9f, -0.57f);
                        a3.j(2.0f, 2.0f);
                        a3.g(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        a3.e();
                        a3.l(17.0f, 18.0f);
                        a3.g(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
                        a3.n(0.89f, 2.0f, 1.99f, 2.0f);
                        a3.n(2.0f, -0.9f, 2.0f, -2.0f);
                        a3.n(-0.9f, -2.0f, -2.0f, -2.0f);
                        a3.e();
                        C1750Qv0.a(c1750Qv0, a3.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                        c1854Rv0 = c1750Qv0.b();
                        DZ2.a = c1854Rv0;
                    }
                    C1854Rv0 c1854Rv02 = c1854Rv0;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC6028nG.a(g3, new C1007Jr0(as, context3, 2), new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), true, c1854Rv02, false, false, to, 3072, 96);
                }
                int i9 = 0;
                to.r(false);
                to.r(true);
                to.r(true);
                to.r(false);
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C0613Fw2(c5197jw1, i, i9);
                    return;
                }
                return;
            }
            to.r(false);
            AbstractC5106jZ2.b(p13.g(R.string.settings_voice_plan_title, to), null, to, 0, 2);
            String r = r(g, c5197jw1, currentTimeMillis, systemDefault);
            AbstractC6829qS2 abstractC6829qS22 = c5197jw1.a;
            AbstractC5106jZ2.a(r, null, (TX2.b(abstractC6829qS22, c1855Rv12) || TX2.b(abstractC6829qS22, C1855Rv1.e)) ? EnumC2685Zv.N : abstractC6829qS22 instanceof C2583Yv1 ? EnumC2685Zv.P : EnumC2685Zv.O, to, 0, 2);
            to.b0(1360876368);
            C4195fw1 c4195fw13 = c5197jw1.b;
            if (AbstractC6891qi0.b(c4195fw13)) {
                AbstractC8216w03.a(to, d.f(c9113zb12, 10));
                z = false;
                AbstractC6891qi0.a(c4195fw13, false, to, 48);
            } else {
                z = false;
            }
            to.r(z);
            to.b0(1360881444);
            if (c4195fw13 == null) {
                c4195fw1 = c4195fw13;
                z2 = false;
            } else {
                String h3 = IB0.h(c9113zb12, 10, to, R.string.settings_voice_plan_today, to);
                to.b0(1360886006);
                long j2 = c4195fw13.d;
                if (j2 > 0) {
                    j = currentTimeMillis;
                    str = p13.h(R.string.settings_voice_plan_resets, new Object[]{s(g, j2, j, systemDefault)}, to);
                } else {
                    j = currentTimeMillis;
                    str = "";
                }
                to.r(false);
                d(h3, c4195fw13.b, str, to, 0);
                String h4 = IB0.h(c9113zb12, 8, to, R.string.settings_voice_plan_week, to);
                to.b0(1360895192);
                long j3 = c4195fw13.e;
                if (j3 > 0) {
                    c4195fw1 = c4195fw13;
                    str2 = p13.h(R.string.settings_voice_plan_resets, new Object[]{s(g, j3, j, systemDefault)}, to);
                } else {
                    c4195fw1 = c4195fw13;
                    str2 = "";
                }
                z2 = false;
                to.r(false);
                d(h4, c4195fw1.c, str2, to, 0);
            }
            to.r(z2);
            float f2 = 10;
            AbstractC8216w03.a(to, d.f(c9113zb12, f2));
            C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.g(f2), c2553Yo2, to, 6);
            int i10 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h5 = CP0.h(to, c9113zb12);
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
            YQ2.c(to, JO.f, b3);
            YQ2.c(to, JO.e, n3);
            C6060nO c6060nO10 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i10))) {
                AbstractC4244g8.n(i10, to, i10, c6060nO10);
            }
            YQ2.c(to, JO.d, h5);
            AS as2 = (AS) interfaceC7329sT2;
            C4195fw1 c4195fw14 = c4195fw1;
            OV0.c(p13.g(c5197jw1.c ? R.string.settings_voice_common_checking : R.string.settings_voice_plan_refresh, to), new C1007Jr0(as2, context2, 3), null, null, false, 0L, to, 0, 60);
            to.b0(-1846983719);
            if (TX2.b(abstractC6829qS22, c1855Rv13) || (abstractC6829qS22 instanceof C2063Tv1) || AbstractC6891qi0.b(c4195fw14)) {
                OV0.c(p13.g(R.string.settings_voice_plan_buy, to), new C1007Jr0(as2, context2, 4), null, null, false, 0L, to, 0, 60);
            }
            to.r(false);
            i3 = 1;
            to.r(true);
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C0613Fw2(c5197jw1, i, i3);
        }
    }

    public static final void n(InterfaceC1367Nd1 interfaceC1367Nd1, Context context, boolean z) {
        SharedPreferences.Editor edit = context.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
        edit.putBoolean("enabled", z);
        edit.apply();
        B7.d.a();
        interfaceC1367Nd1.setValue(OR2.e(context));
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        C3160bo0.c(context);
    }

    public static final K7 o(String str, String str2) {
        if (str != null) {
            str2 = AbstractC3830eU.j(str2, " ", str);
        }
        return new K7(false, str2);
    }

    public static final String p(C6675pq2 c6675pq2, EnumC2732a6 enumC2732a6, AbstractC3925er2 abstractC3925er2, AbstractC6829qS2 abstractC6829qS2) {
        int i;
        switch (enumC2732a6.ordinal()) {
            case 0:
                return c6675pq2.a(new Object[0], R.string.settings_voice_why_no_key);
            case 1:
                return c6675pq2.a(new Object[0], R.string.settings_voice_why_no_model);
            case 2:
            case 4:
                return c6675pq2.a(new Object[0], R.string.settings_voice_why_unavailable);
            case 3:
                B7 b7 = B7.d;
                long f2 = (BU2.f(b7.b - System.currentTimeMillis(), 0L) / 60000) + 1;
                A7 a7 = b7.c;
                int i2 = a7 == null ? -1 : AbstractC1236Lw2.c[a7.ordinal()];
                if (i2 == -1) {
                    i = R.string.settings_voice_held_fault;
                } else if (i2 == 1) {
                    i = R.string.settings_voice_held_llm_config;
                } else if (i2 == 2) {
                    i = R.string.settings_voice_held_llm_down;
                } else if (i2 == 3) {
                    i = R.string.settings_voice_held_ears;
                } else if (i2 == 4) {
                    i = R.string.settings_voice_held_voice;
                } else {
                    if (i2 != 5) {
                        throw new RuntimeException();
                    }
                    i = R.string.settings_voice_held_plan;
                }
                return c6675pq2.a(new Object[]{c6675pq2.a(new Object[0], i), String.valueOf(f2)}, R.string.settings_voice_why_held);
            case 5:
                return c6675pq2.a(new Object[0], R.string.settings_voice_why_no_ears);
            case 6:
                return c6675pq2.a(new Object[0], R.string.settings_voice_why_checking);
            case 7:
                C3174br2 c3174br2 = abstractC3925er2 instanceof C3174br2 ? (C3174br2) abstractC3925er2 : null;
                String str = c3174br2 != null ? c3174br2.b : null;
                if (str == null) {
                    str = "";
                }
                return str.equals("device_cap") ? c6675pq2.a(new Object[0], R.string.settings_voice_why_licence_cap) : str.equals("inactive") ? c6675pq2.a(new Object[0], R.string.settings_voice_why_licence_inactive) : c6675pq2.a(new Object[0], R.string.settings_voice_why_licence_needed);
            case 8:
                return c6675pq2.a(new Object[0], R.string.settings_voice_why_suspended);
            case 9:
                C3674dr2 c3674dr2 = abstractC3925er2 instanceof C3674dr2 ? (C3674dr2) abstractC3925er2 : null;
                int i3 = c3674dr2 != null ? c3674dr2.a : 0;
                int i4 = i3 != 0 ? AbstractC1236Lw2.b[AbstractC8195vw.C(i3)] : -1;
                return i4 != 1 ? i4 != 2 ? c6675pq2.a(new Object[0], R.string.settings_voice_why_unreachable) : c6675pq2.a(new Object[0], R.string.settings_voice_why_server) : c6675pq2.a(new Object[0], R.string.settings_voice_why_busy);
            case 10:
                return c6675pq2.a(new Object[0], R.string.settings_voice_why_server_not_ready);
            case 11:
                return c6675pq2.a(new Object[0], R.string.settings_voice_why_clock);
            case 12:
                return c6675pq2.a(new Object[0], R.string.settings_voice_why_rejected);
            case TYPE_UINT32_VALUE:
                return c6675pq2.a(new Object[0], R.string.settings_voice_why_rules_outdated);
            case TYPE_ENUM_VALUE:
                return c6675pq2.a(new Object[0], R.string.settings_voice_why_key_locked);
            case 15:
                long currentTimeMillis = System.currentTimeMillis();
                ZoneId systemDefault = ZoneId.systemDefault();
                return abstractC6829qS2 instanceof C2167Uv1 ? c6675pq2.a(new Object[]{s(c6675pq2, ((C2167Uv1) abstractC6829qS2).a, currentTimeMillis, systemDefault)}, R.string.settings_voice_why_plan_daily) : abstractC6829qS2 instanceof C2271Vv1 ? c6675pq2.a(new Object[]{s(c6675pq2, ((C2271Vv1) abstractC6829qS2).a, currentTimeMillis, systemDefault)}, R.string.settings_voice_why_plan_weekly) : c6675pq2.a(new Object[0], R.string.settings_voice_why_plan_limit);
            case 16:
                return c6675pq2.a(new Object[0], R.string.settings_voice_why_plan_none);
            case TYPE_SINT32_VALUE:
                C2063Tv1 c2063Tv1 = abstractC6829qS2 instanceof C2063Tv1 ? (C2063Tv1) abstractC6829qS2 : null;
                if (c2063Tv1 != null) {
                    long j = c2063Tv1.a;
                    Long valueOf = j > 0 ? Long.valueOf(j) : null;
                    if (valueOf != null) {
                        return c6675pq2.a(new Object[]{d.format(Instant.ofEpochMilli(valueOf.longValue()).atZone(ZoneId.systemDefault()))}, R.string.settings_voice_why_plan_ended_on);
                    }
                }
                return c6675pq2.a(new Object[0], R.string.settings_voice_why_plan_ended);
            case TYPE_SINT64_VALUE:
                return c6675pq2.a(new Object[0], R.string.settings_voice_why_plan_testers);
            default:
                throw new RuntimeException();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:1|(2:3|(13:5|6|7|(1:(2:10|11)(2:30|31))(3:32|33|(1:35))|12|13|(1:15)|16|(2:25|26)|18|19|20|21))|38|6|7|(0)(0)|12|13|(0)|16|(0)|18|19|20|21) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0029, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x004c, code lost:
    
        r5 = new defpackage.RK1(r5);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object q(Context context, CS cs) {
        C1340Mw2 c1340Mw2;
        int i;
        Object rk1;
        String obj;
        if (cs instanceof C1340Mw2) {
            C1340Mw2 c1340Mw22 = (C1340Mw2) cs;
            int i2 = c1340Mw22.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1340Mw22.S = i2 - Integer.MIN_VALUE;
                c1340Mw2 = c1340Mw22;
                Object obj2 = c1340Mw2.R;
                Object obj3 = EnumC7579tT.N;
                i = c1340Mw2.S;
                if (i != 0) {
                    LX2.c(obj2);
                    C4536hI0 r = C4536hI0.w.r(context);
                    c1340Mw2.Q = context;
                    c1340Mw2.S = 1;
                    obj2 = r.b.k(c1340Mw2);
                    if (obj2 == obj3) {
                        return obj3;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    context = c1340Mw2.Q;
                    LX2.c(obj2);
                }
                rk1 = (String) obj2;
                if (rk1 instanceof RK1) {
                    rk1 = "";
                }
                obj = AbstractC1564Pa2.s0((String) rk1).toString();
                if (obj.length() > 0) {
                    try {
                        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("licence", obj));
                        Toast.makeText(context, AbstractC8320wQ2.h(context, R.string.system_plan_key_copied, new Object[0]), 1).show();
                    } catch (Throwable unused) {
                    }
                }
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://getmaya.online/dashboard/agentic")).addFlags(268435456));
                return C0589Fq2.a;
            }
        }
        c1340Mw2 = new DS(cs);
        Object obj22 = c1340Mw2.R;
        Object obj32 = EnumC7579tT.N;
        i = c1340Mw2.S;
        if (i != 0) {
        }
        rk1 = (String) obj22;
        if (rk1 instanceof RK1) {
        }
        obj = AbstractC1564Pa2.s0((String) rk1).toString();
        if (obj.length() > 0) {
        }
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://getmaya.online/dashboard/agentic")).addFlags(268435456));
        return C0589Fq2.a;
    }

    public static final String r(C6675pq2 c6675pq2, C5197jw1 c5197jw1, long j, ZoneId zoneId) {
        String a2;
        C4195fw1 c4195fw1 = c5197jw1.b;
        boolean z = c4195fw1 != null && c4195fw1.f;
        DateTimeFormatter dateTimeFormatter = d;
        String str = null;
        if (c4195fw1 != null) {
            long j2 = c4195fw1.a;
            Long valueOf = Long.valueOf(j2);
            if (j2 <= 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                str = c6675pq2.a(new Object[]{dateTimeFormatter.format(Instant.ofEpochMilli(valueOf.longValue()).atZone(zoneId))}, z ? R.string.settings_voice_plan_trial_until : R.string.settings_voice_plan_active_until);
            }
        }
        C1855Rv1 c1855Rv1 = C1855Rv1.e;
        AbstractC6829qS2 abstractC6829qS2 = c5197jw1.a;
        if (TX2.b(abstractC6829qS2, c1855Rv1)) {
            return c6675pq2.a(new Object[0], c5197jw1.c ? R.string.settings_voice_plan_checking : R.string.settings_voice_plan_not_checked);
        }
        if (TX2.b(abstractC6829qS2, C1855Rv1.b)) {
            if (str == null) {
                return c6675pq2.a(new Object[0], z ? R.string.settings_voice_plan_trial : R.string.settings_voice_plan_active);
            }
            return str;
        }
        if (abstractC6829qS2 instanceof C2167Uv1) {
            a2 = c6675pq2.a(new Object[]{s(c6675pq2, ((C2167Uv1) abstractC6829qS2).a, j, zoneId)}, R.string.settings_voice_plan_limit_daily);
            if (str != null) {
                a2 = AbstractC3830eU.j(a2, " ", str);
            }
        } else {
            if (!(abstractC6829qS2 instanceof C2271Vv1)) {
                if (TX2.b(abstractC6829qS2, C1855Rv1.d)) {
                    return c6675pq2.a(new Object[0], R.string.settings_voice_plan_none);
                }
                if (abstractC6829qS2 instanceof C2063Tv1) {
                    long j3 = ((C2063Tv1) abstractC6829qS2).a;
                    return AbstractC3830eU.j(j3 > 0 ? c6675pq2.a(new Object[]{dateTimeFormatter.format(Instant.ofEpochMilli(j3).atZone(zoneId))}, R.string.settings_voice_plan_ended_on) : c6675pq2.a(new Object[0], R.string.settings_voice_plan_ended), " ", c6675pq2.a(new Object[0], R.string.settings_voice_plan_renew));
                }
                if (TX2.b(abstractC6829qS2, C1855Rv1.g)) {
                    return c6675pq2.a(new Object[0], R.string.settings_voice_plan_testers);
                }
                if (abstractC6829qS2 instanceof C2375Wv1) {
                    return c6675pq2.a(new Object[0], R.string.settings_voice_plan_not_licensed);
                }
                if (abstractC6829qS2 instanceof C2583Yv1) {
                    return c6675pq2.a(new Object[0], R.string.settings_voice_plan_suspended);
                }
                if (TX2.b(abstractC6829qS2, C1855Rv1.f)) {
                    return c6675pq2.a(new Object[0], R.string.settings_voice_plan_not_configured);
                }
                if (abstractC6829qS2 instanceof C1959Sv1) {
                    return c6675pq2.a(new Object[0], R.string.settings_voice_plan_busy);
                }
                if (abstractC6829qS2 instanceof C2687Zv1) {
                    return c6675pq2.a(new Object[0], ((C2687Zv1) abstractC6829qS2).a == 1 ? R.string.settings_voice_plan_offline : R.string.settings_voice_plan_server_problem);
                }
                if (TX2.b(abstractC6829qS2, C1855Rv1.c)) {
                    return c6675pq2.a(new Object[0], R.string.settings_voice_plan_clock);
                }
                if (abstractC6829qS2 instanceof C2479Xv1) {
                    return c6675pq2.a(new Object[0], R.string.settings_voice_plan_rejected);
                }
                throw new RuntimeException();
            }
            a2 = c6675pq2.a(new Object[]{s(c6675pq2, ((C2271Vv1) abstractC6829qS2).a, j, zoneId)}, R.string.settings_voice_plan_limit_weekly);
            if (str != null) {
                a2 = AbstractC3830eU.j(a2, " ", str);
            }
        }
        return a2;
    }

    public static final String s(C6675pq2 c6675pq2, long j, long j2, ZoneId zoneId) {
        ZonedDateTime atZone = Instant.ofEpochMilli(j).atZone(zoneId);
        long j3 = j - j2;
        return (0 > j3 || j3 >= 86400001) ? c6675pq2.a(new Object[]{e.format(atZone)}, R.string.settings_voice_plan_on) : c6675pq2.a(new Object[]{f.format(atZone)}, R.string.settings_voice_plan_at);
    }
}
