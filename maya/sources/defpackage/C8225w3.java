package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: w3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8225w3 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8225w3(C3530dH1 c3530dH1, XX1 xx1, Q7 q7, TG tg) {
        super(3);
        this.O = 23;
        this.Q = c3530dH1;
        this.P = xx1;
        this.R = q7;
        this.S = tg;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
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
            C5756mA1 c5756mA1 = (C5756mA1) this.P;
            String str = c5756mA1.b;
            boolean p = AbstractC2396Xa2.p(str);
            String str2 = c5756mA1.a;
            if (p) {
                str = str2;
            }
            C6655pl2 c6655pl2 = AbstractC0547Fg0.G;
            long j = C0651Gg0.i;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC2020Tk2.b(str, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6655pl2, to, 0, 1572864, 65528);
            String g = p13.g(R.string.toolsui_play_unblock, to);
            AS as = (AS) ((InterfaceC7329sT) this.R);
            C0204By1 c0204By1 = (C0204By1) this.Q;
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.S;
            AbstractC7574tR2.b(g, new C6246o8(c5756mA1, c0204By1, as, interfaceC1367Nd1, 15), AbstractC2018Tk0.m, false, to, 384);
            to.r(true);
            AbstractC7574tR2.e(interfaceC1367Nd1, "unblock:" + str2, to);
        }
        return C0589Fq2.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        String str;
        C0995Jo0 c0995Jo0;
        C0995Jo0 c0995Jo02;
        C6060nO c6060nO;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C5756mA1 c5756mA1 = ((C0308Cy1) ((J92) this.P).getValue()).a;
            C2553Yo c2553Yo = C7363sb1.Y;
            C2525Yh g = AbstractC3385ci.g(12);
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(g, c2553Yo, to, 54);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
            KO.f.getClass();
            C0995Jo0 c0995Jo03 = JO.b;
            boolean z = to.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo03);
            } else {
                to.o0();
            }
            C6060nO c6060nO2 = JO.f;
            YQ2.c(to, c6060nO2, b);
            C6060nO c6060nO3 = JO.e;
            YQ2.c(to, c6060nO3, n);
            C6060nO c6060nO4 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO4);
            }
            C6060nO c6060nO5 = JO.d;
            YQ2.c(to, c6060nO5, h);
            String str2 = c5756mA1 != null ? c5756mA1.b : null;
            if (str2 == null) {
                str2 = "";
            }
            int i2 = 0;
            while (true) {
                if (i2 >= str2.length()) {
                    str = "?";
                    break;
                }
                int codePointAt = str2.codePointAt(i2);
                if (Character.isLetterOrDigit(codePointAt)) {
                    str = new String(Character.toChars(codePointAt)).toUpperCase(Locale.ROOT);
                    break;
                }
                i2 += Character.charCount(codePointAt);
            }
            AbstractC4331gT2.b(str, C0651Gg0.u, C0651Gg0.q, EnumC1290Mk0.Q, null, null, to, 3072, 48);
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
                c0995Jo0 = c0995Jo03;
                to.m(c0995Jo0);
            } else {
                c0995Jo0 = c0995Jo03;
                to.o0();
            }
            YQ2.c(to, c6060nO2, a);
            YQ2.c(to, c6060nO3, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO4);
            }
            YQ2.c(to, c6060nO5, h2);
            String g2 = p13.g(R.string.toolsui_play_my_id, to);
            C6655pl2 c6655pl2 = AbstractC0547Fg0.M;
            long j = C0651Gg0.j;
            C0995Jo0 c0995Jo04 = c0995Jo0;
            AbstractC2020Tk2.b(g2, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6655pl2, to, 0, 1572864, 65530);
            String str3 = c5756mA1 != null ? c5756mA1.a : null;
            to.b0(-335425477);
            if (str3 == null) {
                str3 = p13.g(R.string.toolsui_play_my_id_pending, to);
            }
            to.r(false);
            AbstractC2020Tk2.b(str3, null, C0651Gg0.n, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.n, to, 0, 1572864, 65530);
            to.r(true);
            to.r(true);
            TG tg = (TG) to.l(AbstractC3560dP.d);
            if (c5756mA1 != null) {
                to.b0(325383695);
                C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(8), C7363sb1.X, to, 6);
                int i4 = to.P;
                InterfaceC3431ct1 n3 = to.n();
                InterfaceC0216Cb1 h3 = CP0.h(to, c9113zb1);
                if (!z) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    c0995Jo02 = c0995Jo04;
                    to.m(c0995Jo02);
                } else {
                    c0995Jo02 = c0995Jo04;
                    to.o0();
                }
                YQ2.c(to, c6060nO2, b2);
                YQ2.c(to, c6060nO3, n3);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                    c6060nO = c6060nO4;
                    AbstractC4244g8.n(i4, to, i4, c6060nO);
                } else {
                    c6060nO = c6060nO4;
                }
                YQ2.c(to, c6060nO5, h3);
                String g3 = p13.g(R.string.toolsui_play_copy, to);
                B80 b80 = new B80(4, tg, c5756mA1);
                C1914Sk0 c1914Sk0 = AbstractC2018Tk0.m;
                AbstractC7574tR2.b(g3, b80, c1914Sk0, false, to, 384);
                String h4 = p13.h(R.string.toolsui_play_share_text, new Object[]{c5756mA1.a}, to);
                String g4 = p13.g(R.string.toolsui_play_share, to);
                AbstractC7574tR2.b(g4, new C4224g3(h4, (Context) this.Q, g4, 20), c1914Sk0, false, to, 384);
                to.r(true);
                C6060nO c6060nO6 = c6060nO;
                C0995Jo0 c0995Jo05 = c0995Jo02;
                AbstractC2020Tk2.b(p13.g(R.string.toolsui_play_my_name, to), null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6655pl2, to, 0, 1572864, 65530);
                C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
                int i5 = to.P;
                InterfaceC3431ct1 n4 = to.n();
                InterfaceC0216Cb1 h5 = CP0.h(to, c9113zb1);
                if (!z) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo05);
                } else {
                    to.o0();
                }
                YQ2.c(to, c6060nO2, b3);
                YQ2.c(to, c6060nO3, n4);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                    AbstractC4244g8.n(i5, to, i5, c6060nO6);
                }
                YQ2.c(to, c6060nO5, h5);
                to.b0(59194296);
                String str4 = c5756mA1.b;
                if (AbstractC2396Xa2.p(str4)) {
                    str4 = p13.g(R.string.toolsui_play_no_name, to);
                }
                to.r(false);
                C6655pl2 c6655pl22 = AbstractC0547Fg0.t;
                long j2 = C0651Gg0.i;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AbstractC2020Tk2.b(str4, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, c6655pl22, to, 0, 1575984, 55288);
                String g5 = p13.g(R.string.toolsui_play_edit_name, to);
                to.b0(59204181);
                Object Q = to.Q();
                if (Q == OO.a) {
                    Q = new C8750y90((InterfaceC1367Nd1) this.R, 8);
                    to.l0(Q);
                }
                to.r(false);
                AbstractC7574tR2.b(g5, (InterfaceC0439Ef0) Q, c1914Sk0, false, to, 432);
                to.r(true);
                AbstractC7574tR2.e((InterfaceC1367Nd1) this.S, "name", to);
                to.r(false);
            } else {
                to.b0(326732970);
                AbstractC8082vT2.d(p13.g(R.string.toolsui_play_my_id_wait, to), null, false, to, 0, 6);
                to.r(false);
            }
        }
        return C0589Fq2.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            String g = p13.g(R.string.toolsui_market_record, to);
            C6655pl2 z = C1779Rc1.z();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z, to, 0, 0, 65530);
            C9113zb1 c9113zb1 = C9113zb1.b;
            String g2 = AT0.g(c9113zb1, X51.a, to, R.string.toolsui_market_record_note, to);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            float f = X51.c;
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.Q;
            String str = (String) interfaceC1367Nd1.getValue();
            String g3 = p13.g(R.string.toolsui_market_company, to);
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            to.b0(145649179);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = new E80(interfaceC1367Nd1, 20);
                to.l0(Q);
            }
            to.r(false);
            C8499x9.d(str, (InterfaceC0543Ff0) Q, g3, d, false, to, 27696, 0);
            float f2 = X51.b;
            AbstractC8216w03.a(to, d.f(c9113zb1, f2));
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(f2), C7363sb1.X, to, 6);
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
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) this.R;
            String str2 = (String) interfaceC1367Nd12.getValue();
            to.b0(956624279);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = new E80(interfaceC1367Nd12, 21);
                to.l0(Q2);
            }
            InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) Q2;
            to.r(false);
            String g4 = p13.g(R.string.toolsui_market_quantity, to);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            C8499x9.d(str2, interfaceC0543Ff0, g4, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), false, to, 48, 16);
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) this.S;
            String str3 = (String) interfaceC1367Nd13.getValue();
            to.b0(956631929);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj0) {
                Q3 = new E80(interfaceC1367Nd13, 22);
                to.l0(Q3);
            }
            InterfaceC0543Ff0 interfaceC0543Ff02 = (InterfaceC0543Ff0) Q3;
            to.r(false);
            String g5 = p13.g(R.string.toolsui_market_buy_price, to);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            boolean z2 = true;
            C8499x9.d(str3, interfaceC0543Ff02, g5, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), false, to, 48, 16);
            to.r(true);
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            String g6 = p13.g(R.string.toolsui_market_add_position, to);
            if (!(!AbstractC2396Xa2.p((String) interfaceC1367Nd1.getValue())) || AbstractC2188Va2.j((String) interfaceC1367Nd12.getValue()) == null || AbstractC2188Va2.j((String) interfaceC1367Nd13.getValue()) == null) {
                z2 = false;
            }
            InterfaceC0216Cb1 d2 = d.d(c9113zb1, 1.0f);
            to.b0(145683978);
            InterfaceC1063Kf0 interfaceC1063Kf0 = (InterfaceC1063Kf0) this.P;
            boolean g7 = to.g(interfaceC1063Kf0);
            Object Q4 = to.Q();
            if (g7 || Q4 == c0767Hj0) {
                C6246o8 c6246o8 = new C6246o8(interfaceC1063Kf0, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd1, 22);
                to.l0(c6246o8);
                Q4 = c6246o8;
            }
            to.r(false);
            OV0.a(g6, (InterfaceC0439Ef0) Q4, d2, null, z2, 0L, to, 384, 40);
        }
        return C0589Fq2.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        C8683xt c8683xt;
        TO to;
        TO to2 = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
            to2.V();
        } else {
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to2, 48);
            int i = to2.P;
            InterfaceC3431ct1 n = to2.n();
            InterfaceC0216Cb1 h = CP0.h(to2, c9113zb1);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z = to2.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to2.f0();
            if (to2.O) {
                to2.m(c0995Jo0);
            } else {
                to2.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to2, c6060nO, b);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to2, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to2, i, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to2, c6060nO4, h);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
            int i2 = to2.P;
            InterfaceC3431ct1 n2 = to2.n();
            InterfaceC0216Cb1 h2 = CP0.h(to2, layoutWeightElement);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to2.f0();
            if (to2.O) {
                to2.m(c0995Jo0);
            } else {
                to2.o0();
            }
            YQ2.c(to2, c6060nO, a);
            YQ2.c(to2, c6060nO2, n2);
            if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to2, i2, c6060nO3);
            }
            YQ2.c(to2, c6060nO4, h2);
            C8683xt c8683xt2 = (C8683xt) this.P;
            String str = c8683xt2.b;
            C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
            C1589Ph.a.a();
            AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, I, to2, 0, 3120, 55290);
            to2.b0(-760219859);
            String str2 = c8683xt2.c;
            boolean z2 = !AbstractC2396Xa2.p(str2);
            String str3 = c8683xt2.d;
            if (z2 || (!AbstractC2396Xa2.p(str3))) {
                List m = TK.m(str2, str3);
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : m) {
                    if (!AbstractC2396Xa2.p((String) obj4)) {
                        arrayList.add(obj4);
                    }
                }
                String R = SK.R(arrayList, " · ", null, null, null, 62);
                C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                C1589Ph.a.a();
                c8683xt = c8683xt2;
                AbstractC2020Tk2.b(R, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to2, 0, 0, 65530);
                to = to2;
            } else {
                to = to2;
                c8683xt = c8683xt2;
            }
            to.r(false);
            to.r(true);
            C8683xt c8683xt3 = c8683xt;
            TO to3 = to;
            RX2.c(new C4224g3((AS) ((InterfaceC7329sT) this.Q), (C1221Lt) this.R, c8683xt3, 29), null, false, null, null, null, null, null, null, AbstractC6806qN.b, to3, 805306368, 510);
            RX2.c(new CR0(c8683xt3, (InterfaceC1367Nd1) this.S, 1), null, false, null, null, null, null, null, null, AbstractC6806qN.c, to3, 805306368, 510);
            to.r(true);
        }
        return C0589Fq2.a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:43|(4:139|105|144|(19:146|(1:165)|150|151|(2:154|152)|155|156|(2:160|(1:162)(1:163))|164|46|47|48|49|(1:51)|52|(1:135)(1:58)|59|(2:121|(1:134)(1:125))(1:63)|(9:103|104|105|106|(1:110)|111|112|(1:114)|115)(1:(1:(1:(1:102)(1:101))(4:76|301|(1:89)|90))(3:67|68|69))))|45|46|47|48|49|(0)|52|(1:54)|135|59|(1:61)|121|(1:123)|126|132|134|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01c2, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x01c3, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0240 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object k(Object obj, Object obj2, Object obj3) {
        List<C8670xp2> q0;
        X2 x2;
        C6484p5 c6484p5;
        NL nl;
        Object rk1;
        char c;
        Object rk12;
        C5738m6 c5738m6;
        Object rk13;
        boolean z = false;
        String str = (String) obj;
        long longValue = ((Number) obj2).longValue();
        long longValue2 = ((Number) obj3).longValue();
        if (!((U41) this.P).J(str)) {
            if ((((C6484p5) this.Q) != null && ((W7) this.R).f) || ((U41) this.P).v || ((U41) this.P).c0.r().equals("callee")) {
                C8741y7 c8741y7 = (C8741y7) this.S;
                InterfaceC0439Ef0 interfaceC0439Ef0 = c8741y7.D0;
                if (interfaceC0439Ef0 != null) {
                    if (!c8741y7.t0 && !AbstractC2396Xa2.p(str)) {
                        try {
                            rk13 = (String) interfaceC0439Ef0.a();
                        } catch (Throwable th) {
                            rk13 = new RK1(th);
                        }
                        String str2 = (String) (rk13 instanceof RK1 ? null : rk13);
                        c8741y7.r.l("DUET line chars=" + str.length() + " by=" + (str2 != null ? "peer" : "owner"));
                        if (str2 == null) {
                            str2 = "Boss";
                        }
                        C8741y7.N0(c8741y7, AbstractC3830eU.k("[", str2, "]: ", str), true, null, true, null, true, false, null, 212);
                    }
                } else if (!c8741y7.C0) {
                    C6484p5 c6484p52 = c8741y7.E;
                    if (c6484p52 == null || c8741y7.t0 || AbstractC2396Xa2.p(str)) {
                        C8741y7.N0(c8741y7, str, true, null, false, null, false, false, null, 252);
                    } else {
                        if (((Z2) c6484p52.d) != null) {
                            synchronized (c8741y7.G) {
                                q0 = SK.q0(c8741y7.G);
                            }
                            c8741y7.l0(new C8670xp2(false, str));
                            if (C3722e3.b != null) {
                                C3472d3 c3472d3 = C3722e3.b;
                                if (c3472d3 == null || (x2 = (X2) c3472d3.d) == null) {
                                    x2 = new X2();
                                }
                                X2 x22 = x2;
                                NL a = AbstractC6717q03.a();
                                ArrayList arrayList = new ArrayList(UK.t(q0, 10));
                                for (C8670xp2 c8670xp2 : q0) {
                                    arrayList.add(new C8670xp2(c8670xp2.a, C0493Es2.d(c8670xp2.b, (List) c6484p52.b)));
                                }
                                String d = C0493Es2.d(str, (List) c6484p52.b);
                                c6484p5 = c6484p52;
                                Q6 q6 = new Q6(c8741y7, x22, str, a, 0);
                                if (C3722e3.b != null && !AbstractC2396Xa2.p(d)) {
                                    AtomicInteger atomicInteger = C3722e3.d;
                                    if (atomicInteger.incrementAndGet() > 8) {
                                        atomicInteger.decrementAndGet();
                                    } else {
                                        C3722e3.e.execute(new RunnableC3221c3(q6, arrayList, d, 0));
                                    }
                                }
                                nl = a;
                                Set set = AbstractC1489Oi.a;
                                C6484p5 c6484p53 = c6484p5;
                                boolean a2 = AbstractC1489Oi.a(str, (List) c6484p53.b);
                                long currentTimeMillis = System.currentTimeMillis();
                                rk1 = Long.valueOf(((Number) ((InterfaceC0439Ef0) c6484p53.e).a()).longValue());
                                if (rk1 instanceof RK1) {
                                    rk1 = 0L;
                                }
                                long longValue3 = ((Number) rk1).longValue();
                                boolean z2 = longValue3 <= 0 && currentTimeMillis < longValue3 && longValue3 - currentTimeMillis <= 1800000;
                                Set set2 = AbstractC1489Oi.a;
                                String g = AbstractC1815Rl1.g(" ", AbstractC5749m82.h(AbstractC5749m82.e(str)), " ");
                                c = (a2 || !AbstractC1489Oi.f.a(g)) ? ((!AbstractC1489Oi.b.a(g) || AbstractC1564Pa2.x(g, " your name ", false)) && (AbstractC1489Oi.c.a(g) || AbstractC1489Oi.e.a(g) || AbstractC1564Pa2.x(g, " quiet ", false)) && AbstractC1489Oi.d.a(g)) ? (char) 1 : (char) 0 : (char) 2;
                                if (c != 1) {
                                    try {
                                        ((InterfaceC0543Ff0) c6484p53.f).l(Long.valueOf(currentTimeMillis + 1800000));
                                    } catch (Throwable unused) {
                                    }
                                    try {
                                        C2172Uw2 c2172Uw2 = C2172Uw2.a;
                                        if (C2172Uw2.z() && C2172Uw2.t()) {
                                            z = true;
                                        }
                                        rk12 = Boolean.valueOf(z);
                                    } catch (Throwable th2) {
                                        rk12 = new RK1(th2);
                                    }
                                    Object obj4 = Boolean.TRUE;
                                    if (rk12 instanceof RK1) {
                                        rk12 = obj4;
                                    }
                                    boolean booleanValue = ((Boolean) rk12).booleanValue();
                                    c8741y7.r.l("ATTEND name_only on min=30 was_on=" + z2 + " can_tell=" + booleanValue + " chars=" + str.length());
                                    Set set3 = AbstractC1489Oi.a;
                                    C8741y7.N0(c8741y7, str, true, null, true, null, true, false, AbstractC1489Oi.d(c8741y7.F, true, booleanValue), 84);
                                } else if (c == 2 && z2) {
                                    try {
                                        ((InterfaceC0543Ff0) c6484p53.f).l(0L);
                                    } catch (Throwable unused2) {
                                    }
                                    c8741y7.r.l("ATTEND name_only off by=user chars=" + str.length());
                                    Set set4 = AbstractC1489Oi.a;
                                    C8741y7.N0(c8741y7, str, true, null, true, null, true, false, AbstractC1489Oi.d(c8741y7.F, false, true), 84);
                                } else if (z2 && !a2 && !c8741y7.M0(str)) {
                                    synchronized (c8741y7.C) {
                                        c8741y7.U("attendAside", str);
                                        C5738m6 c5738m62 = c8741y7.Y;
                                        if (c5738m62 != null) {
                                            if (!G03.o(c5738m62.a, str)) {
                                                c5738m62 = null;
                                            }
                                            if (c5738m62 != null) {
                                                c8741y7.Y = null;
                                                c5738m6 = c5738m62;
                                            }
                                        }
                                        c5738m6 = null;
                                    }
                                    if (c5738m6 != null) {
                                        c8741y7.d0(c5738m6, "aside", "");
                                    }
                                    c8741y7.r.l("ATTEND silent by=name_only chars=" + str.length() + " - no request");
                                } else if (nl == null || a2 || c8741y7.M0(str)) {
                                    c8741y7.A0(c6484p53, str, longValue, longValue2, a2, null);
                                } else {
                                    KX2.d(c8741y7.B, null, 0, new C6742q7(c8741y7, c6484p53, str, longValue, longValue2, nl, null), 3);
                                }
                            }
                        }
                        c6484p5 = c6484p52;
                        nl = null;
                        Set set5 = AbstractC1489Oi.a;
                        C6484p5 c6484p532 = c6484p5;
                        boolean a22 = AbstractC1489Oi.a(str, (List) c6484p532.b);
                        long currentTimeMillis2 = System.currentTimeMillis();
                        rk1 = Long.valueOf(((Number) ((InterfaceC0439Ef0) c6484p532.e).a()).longValue());
                        if (rk1 instanceof RK1) {
                        }
                        long longValue32 = ((Number) rk1).longValue();
                        if (longValue32 <= 0) {
                        }
                        Set set22 = AbstractC1489Oi.a;
                        String g2 = AbstractC1815Rl1.g(" ", AbstractC5749m82.h(AbstractC5749m82.e(str)), " ");
                        if (a22) {
                        }
                        if (c != 1) {
                        }
                    }
                } else if (!c8741y7.t0 && !AbstractC2396Xa2.p(str)) {
                    C8741y7.N0(c8741y7, str, true, null, true, null, true, false, null, 212);
                }
            } else {
                ((C8741y7) this.S).h(str);
            }
        }
        return C0589Fq2.a;
    }

    private final Object m(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            to.b0(759330486);
            if (((OE) this.Q).c) {
                YS2.c(p13.g(R.string.toolsui_proom_rules_end, to), false, to, 0, 2);
            }
            to.r(false);
            PE pe = (PE) this.R;
            if (!pe.a()) {
                if (pe.u != null) {
                    to.b0(2064564053);
                    to.r(false);
                } else {
                    boolean z = pe.s;
                    String str = (String) this.S;
                    if (z) {
                        to.b0(759336720);
                        YS2.c(p13.h(R.string.toolsui_proom_rematch_waiting, new Object[]{str}, to), false, to, 0, 2);
                        to.r(false);
                    } else {
                        to.b0(2064700546);
                        to.b0(759340450);
                        if (pe.t) {
                            YS2.c(p13.h(R.string.toolsui_proom_rematch_them, new Object[]{str}, to), false, to, 0, 2);
                        }
                        to.r(false);
                        AbstractC5833mT2.q(p13.g(R.string.toolsui_proom_rematch, to), (InterfaceC0439Ef0) this.P, null, M03.l0(), false, to, 0, 20);
                        to.r(false);
                    }
                }
            }
        }
        return C0589Fq2.a;
    }

    private final Object n(Object obj, Object obj2, Object obj3) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        C8238w60 c8238w60 = (C8238w60) obj;
        TO to = (TO) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 14) == 0) {
            intValue |= to.g(c8238w60) ? 4 : 2;
        }
        int i = intValue;
        if ((i & 91) == 18 && to.F()) {
            to.V();
        } else {
            C2895ak2 o = AbstractC5106jZ2.o(to);
            InterfaceC0216Cb1 b = c8238w60.b(d.d(C9113zb1.b, 1.0f));
            RU1 ru1 = RU1.R;
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) this.Q;
            AbstractC6028nG.i((String) this.P, ru1, b, false, true, null, null, null, null, AbstractC1416Np2.o(97716094, to, new C7225s3(interfaceC1367Nd12, 26)), null, null, null, false, null, null, null, false, 0, 0, null, o, to, 805330992, 0, 0, 2096616);
            boolean booleanValue = ((Boolean) interfaceC1367Nd12.getValue()).booleanValue();
            to.b0(510093603);
            Object Q = to.Q();
            if (Q == OO.a) {
                interfaceC1367Nd1 = interfaceC1367Nd12;
                Q = new A71(interfaceC1367Nd1, 23);
                to.l0(Q);
            } else {
                interfaceC1367Nd1 = interfaceC1367Nd12;
            }
            to.r(false);
            c8238w60.a(booleanValue, (InterfaceC0439Ef0) Q, null, null, false, null, 0L, 0.0f, 0.0f, null, AbstractC1416Np2.o(-899743425, to, new C8131vg((List) this.R, this.S, interfaceC1367Nd1, 20, false)), to, 48, 6 | ((i << 3) & 112));
        }
        return C0589Fq2.a;
    }

    private final Object o(Object obj, Object obj2, Object obj3) {
        int i;
        String str;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            to.b0(-722659712);
            if (((C7232s42) this.Q).d) {
                YS2.c(p13.g(R.string.toolsui_proom_rules_end, to), false, to, 0, 2);
            }
            to.r(false);
            C7482t42 c7482t42 = (C7482t42) this.R;
            if (!c7482t42.b() && ((i = c7482t42.c) <= 2 || c7482t42.r.isEmpty())) {
                C9204zy0 v = BU2.v(0, i);
                ArrayList arrayList = new ArrayList();
                C8954yy0 it = v.iterator();
                while (it.P) {
                    Object next = it.next();
                    int intValue = ((Number) next).intValue();
                    Integer num = c7482t42.d;
                    if (num == null || intValue != num.intValue()) {
                        arrayList.add(next);
                    }
                }
                boolean z = i > 2;
                Set set = c7482t42.t;
                String str2 = (String) this.S;
                if (z) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        if (!set.contains(Integer.valueOf(((Number) next2).intValue()))) {
                            arrayList2.add(next2);
                        }
                    }
                    str = SK.R(arrayList2, ", ", null, null, new C3729e42(c7482t42, 1), 30);
                } else {
                    str = str2;
                }
                if (i > 2) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        Object next3 = it3.next();
                        if (set.contains(Integer.valueOf(((Number) next3).intValue()))) {
                            arrayList3.add(next3);
                        }
                    }
                    str2 = SK.R(arrayList3, ", ", null, null, new C3729e42(c7482t42, 0), 30);
                }
                if (c7482t42.p != null) {
                    to.b0(-926994869);
                    to.r(false);
                } else if (c7482t42.n) {
                    to.b0(-722638495);
                    YS2.c(p13.h(R.string.toolsui_proom_rematch_waiting, new Object[]{str}, to), false, to, 0, 2);
                    to.r(false);
                } else {
                    to.b0(-926851370);
                    to.b0(-722634546);
                    if (c7482t42.o) {
                        YS2.c(p13.h(R.string.toolsui_proom_rematch_them, new Object[]{str2}, to), false, to, 0, 2);
                    }
                    to.r(false);
                    AbstractC5833mT2.q(p13.g(R.string.toolsui_proom_rematch, to), (InterfaceC0439Ef0) this.P, null, M03.l0(), false, to, 0, 20);
                    to.r(false);
                }
            }
        }
        return C0589Fq2.a;
    }

    private final Object p(Object obj, Object obj2, Object obj3) {
        String m;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            String g = p13.g(R.string.settings_safety_social_autopost_callout, to);
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.P;
            boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
            EnumC2685Zv enumC2685Zv = EnumC2685Zv.O;
            AbstractC5106jZ2.a(g, null, booleanValue ? enumC2685Zv : EnumC2685Zv.N, to, 0, 2);
            C9113zb1 c9113zb1 = C9113zb1.b;
            String g2 = AT0.g(c9113zb1, 10, to, R.string.settings_safety_social_autopost_toggle, to);
            boolean booleanValue2 = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
            C4741i62 c4741i62 = new C4741i62(2, interfaceC1367Nd1, (C3737e62) this.Q);
            if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                to.b0(987206525);
                m = p13.h(R.string.settings_safety_social_autopost_on, new Object[]{TX2.b((String) ((InterfaceC1367Nd1) this.R).getValue(), "FACEBOOK") ? "Facebook" : "Instagram"}, to);
                to.r(false);
            } else {
                m = AT0.m(to, 987215535, R.string.settings_safety_social_autopost_off, to, false);
            }
            AbstractC5106jZ2.l(g2, booleanValue2, c4741i62, m, null, false, "social.autopost", to, 1572864, 48);
            if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue() && !((Boolean) ((InterfaceC1367Nd1) this.S).getValue()).booleanValue()) {
                AbstractC5106jZ2.a(AT0.g(c9113zb1, 8, to, R.string.settings_safety_social_autopost_no_unlock, to), null, enumC2685Zv, to, 384, 2);
            }
        }
        return C0589Fq2.a;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r12v9 ??, still in use, count: 1, list:
          (r12v9 ?? I:java.lang.Object) from 0x00ca: INVOKE (r11v1 ?? I:TO), (r12v9 ?? I:java.lang.Object) VIRTUAL call: TO.l0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:34)
        */
    private final java.lang.Object r(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r12v9 ??, still in use, count: 1, list:
          (r12v9 ?? I:java.lang.Object) from 0x00ca: INVOKE (r11v1 ?? I:TO), (r12v9 ?? I:java.lang.Object) VIRTUAL call: TO.l0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:237)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    private final Object s(Object obj, Object obj2, Object obj3) {
        int i;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            AbstractC5106jZ2.b(p13.g(R.string.settings_safety_touchguard_sensitivity_label, to), null, to, 0, 2);
            float f = 8;
            C2525Yh g = AbstractC3385ci.g(f);
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.P;
            C0993Jn2 c0993Jn2 = (C0993Jn2) this.Q;
            AbstractC6617pc0.a(null, g, null, 0, 0, null, AbstractC1416Np2.o(-1936590953, to, new C7650tk2(2, interfaceC1367Nd1, c0993Jn2)), to, 1572912, 61);
            C9113zb1 c9113zb1 = C9113zb1.b;
            int ordinal = ((EnumC8662xn2) AbstractC4244g8.r(c9113zb1, f, to, interfaceC1367Nd1)).ordinal();
            if (ordinal == 0) {
                i = R.string.settings_safety_touchguard_sens_low_desc;
            } else if (ordinal == 1) {
                i = R.string.settings_safety_touchguard_sens_medium_desc;
            } else {
                if (ordinal != 2) {
                    throw new RuntimeException();
                }
                i = R.string.settings_safety_touchguard_sens_high_desc;
            }
            String g2 = p13.g(i, to);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            C1589Ph.a.a();
            AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            AbstractC5106jZ2.g(null, to, 0);
            String g3 = p13.g(R.string.settings_safety_touchguard_unplug_label, to);
            String g4 = p13.g(R.string.settings_safety_touchguard_unplug_sub, to);
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) this.R;
            AbstractC5106jZ2.l(g3, ((Boolean) interfaceC1367Nd12.getValue()).booleanValue(), new C0681Gn2(c0993Jn2, interfaceC1367Nd12, 6), g4, null, false, "touch_guard.unplug", to, 1572864, 48);
            AbstractC5106jZ2.g(null, to, 0);
            String g5 = p13.g(R.string.settings_safety_touchguard_stealth_label, to);
            String g6 = p13.g(R.string.settings_safety_touchguard_stealth_sub, to);
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) this.S;
            AbstractC5106jZ2.l(g5, ((Boolean) interfaceC1367Nd13.getValue()).booleanValue(), new C0681Gn2(c0993Jn2, interfaceC1367Nd13, 7), g6, null, false, "touch_guard.stealth", to, 1572864, 48);
            if (((Boolean) interfaceC1367Nd13.getValue()).booleanValue()) {
                AbstractC5106jZ2.a(AT0.g(c9113zb1, 10, to, R.string.settings_safety_touchguard_stealth_warn, to), null, EnumC2685Zv.O, to, 384, 2);
            }
        }
        return C0589Fq2.a;
    }

    private final Object t(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            AbstractC3312cP2.a(p13.g(R.string.settings_core_oss_back_about, to), (InterfaceC0439Ef0) this.P, to, 0);
            C9113zb1 c9113zb1 = C9113zb1.b;
            String g = AT0.g(c9113zb1, X51.c, to, R.string.settings_core_ui_language_title, to);
            C6655pl2 E = C1779Rc1.E();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, E, to, 0, 0, 65530);
            String g2 = p13.g(R.string.settings_core_ui_language_sub, to);
            C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(g2, a.q(c9113zb1, 0.0f, X51.a, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 48, 0, 65528);
            AbstractC8216w03.a(to, d.f(c9113zb1, X51.d));
            String h = p13.h(R.string.settings_core_ui_language_follow, new Object[]{AbstractC7820uQ2.g((EnumC5425kq2) this.Q)}, to);
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.R;
            boolean z = ((EnumC5425kq2) interfaceC1367Nd1.getValue()) == null;
            Context context = (Context) this.S;
            Context context2 = context;
            InterfaceC1367Nd1 interfaceC1367Nd12 = interfaceC1367Nd1;
            C9113zb1 c9113zb12 = c9113zb1;
            AbstractC5106jZ2.f(h, null, z, new C3417cq(16, interfaceC1367Nd1, context), null, false, null, null, false, null, "", to, 48, 6, 1008);
            TO to2 = to;
            to2.b0(-1642402101);
            C2980b50 c2980b50 = EnumC5425kq2.X;
            C2957b0 j = AbstractC3637di0.j(c2980b50, c2980b50);
            while (j.hasNext()) {
                EnumC5425kq2 enumC5425kq2 = (EnumC5425kq2) j.next();
                AbstractC8216w03.a(to2, d.f(c9113zb12, 6));
                InterfaceC1367Nd1 interfaceC1367Nd13 = interfaceC1367Nd12;
                Context context3 = context2;
                AbstractC5106jZ2.f(AbstractC7820uQ2.g(enumC5425kq2), null, ((EnumC5425kq2) interfaceC1367Nd12.getValue()) == enumC5425kq2, new C5241k62(enumC5425kq2, context3, interfaceC1367Nd13, 5), null, false, null, null, false, null, "", to2, 48, 6, 1008);
                to2 = to2;
                context2 = context3;
                c9113zb12 = c9113zb12;
                interfaceC1367Nd12 = interfaceC1367Nd13;
            }
            C9113zb1 c9113zb13 = c9113zb12;
            TO to3 = to2;
            to3.r(false);
            AbstractC8216w03.a(to3, d.f(c9113zb13, X51.f));
        }
        return C0589Fq2.a;
    }

    private final Object u(Object obj, Object obj2, Object obj3) {
        C3530dH1 c3530dH1;
        String str;
        boolean z;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C1854Rv0 c1854Rv0 = P03.a;
            if (c1854Rv0 == null) {
                C1750Qv0 c1750Qv0 = new C1750Qv0("Filled.Star", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i = AbstractC8936yt2.a;
                L62 l62 = new L62(ZK.b);
                C0622Fz d = AbstractC5894mj.d(12.0f, 17.27f, 18.18f, 21.0f);
                d.k(-1.64f, -7.03f);
                d.j(22.0f, 9.24f);
                d.k(-7.19f, -0.61f);
                d.j(12.0f, 2.0f);
                d.j(9.19f, 8.63f);
                d.j(2.0f, 9.24f);
                d.k(5.46f, 4.73f);
                d.j(5.82f, 21.0f);
                d.e();
                C1750Qv0.a(c1750Qv0, d.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                c1854Rv0 = c1750Qv0.b();
                P03.a = c1854Rv0;
            }
            long j = K03.e().k;
            C9113zb1 c9113zb1 = C9113zb1.b;
            AbstractC0699Gs0.a(c1854Rv0, null, d.l(c9113zb1, 34), j, to, 432, 0);
            float f = 8;
            AbstractC2020Tk2.b(AT0.g(c9113zb1, f, to, R.string.shell_lic_ref_title, to), null, K03.e().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.z(), to, 0, 0, 65530);
            float f2 = 6;
            AbstractC8216w03.a(to, d.f(c9113zb1, f2));
            C3530dH1 c3530dH12 = (C3530dH1) this.Q;
            Integer valueOf = c3530dH12 != null ? Integer.valueOf(c3530dH12.b) : null;
            AbstractC2020Tk2.b(AbstractC5894mj.i("Recommend Maya to your friends — you earn ", valueOf != null ? valueOf.intValue() : 10, "% of each friend's first purchase."), null, K03.e().q, UO2.d(12.5d), null, null, null, 0L, null, null, UO2.e(18), 0, false, 0, 0, null, null, to, 3072, 6, 130034);
            TO to2 = to;
            to2.b0(1546992375);
            if (c3530dH12 != null) {
                to2.r(false);
                float f3 = 16;
                AbstractC8216w03.a(to2, d.f(c9113zb1, f3));
                InterfaceC0216Cb1 d2 = d.d(c9113zb1, 1.0f);
                C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.f, C7363sb1.X, to2, 6);
                int i2 = to2.P;
                InterfaceC3431ct1 n = to2.n();
                InterfaceC0216Cb1 h = CP0.h(to2, d2);
                KO.f.getClass();
                C0995Jo0 c0995Jo0 = JO.b;
                if (!(to2.a instanceof InterfaceC1693Qh)) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to2.f0();
                if (to2.O) {
                    to2.m(c0995Jo0);
                } else {
                    to2.o0();
                }
                YQ2.c(to2, JO.f, b);
                YQ2.c(to2, JO.e, n);
                C6060nO c6060nO = JO.g;
                if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i2))) {
                    AbstractC4244g8.n(i2, to2, i2, c6060nO);
                }
                YQ2.c(to2, JO.d, h);
                AbstractC2819aR2.o(p13.g(R.string.shell_lic_ref_friends, to2), String.valueOf(c3530dH12.f), to2, 0);
                AbstractC2819aR2.o(p13.g(R.string.shell_lic_ref_pending, to2), "₹" + ((int) c3530dH12.g), to2, 0);
                AbstractC2819aR2.o(p13.g(R.string.shell_lic_ref_withdrawable, to2), "₹" + ((int) c3530dH12.h), to2, 0);
                to2.r(true);
                to2.b0(1547015274);
                if (true ^ AbstractC2396Xa2.p(c3530dH12.d)) {
                    str = "₹";
                    AbstractC2020Tk2.b(AT0.g(c9113zb1, f3, to2, R.string.shell_lic_ref_your_code, to2), null, K03.e().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to2, 0, 0, 65530);
                    AbstractC8216w03.a(to2, d.f(c9113zb1, 4));
                    AbstractC2020Tk2.b(c3530dH12.d, null, K03.e().l, 0L, null, C3370ce0.U, AbstractC0223Cd0.Q, UO2.e(3), null, null, 0L, 0, false, 0, 0, null, C1779Rc1.E(), to2, 12779520, 0, 65306);
                    AbstractC8216w03.a(to2, d.f(c9113zb1, 14));
                    VZ1 vz1 = new VZ1(15, (Q7) ((InterfaceC0543Ff0) this.R), c3530dH12);
                    InterfaceC0216Cb1 d3 = d.d(c9113zb1, 1.0f);
                    C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                    to2 = to2;
                    AbstractC6028nG.c(vz1, d3, false, null, AbstractC1429Nt.a(K03.e().k, 0L, 0L, 0L, to2, 14), null, null, null, null, AbstractC5310kO.a, to2, 805306416, 492);
                    AbstractC8216w03.a(to2, d.f(c9113zb1, f));
                    c3530dH1 = c3530dH12;
                    AbstractC6028nG.g(new VZ1(16, (TG) this.S, c3530dH12), d.d(c9113zb1, 1.0f), false, null, AbstractC1429Nt.e(K03.e().l, 0L, to2, 13), null, null, null, null, AbstractC5310kO.b, to2, 805306416, 492);
                    z = false;
                } else {
                    c3530dH1 = c3530dH12;
                    str = "₹";
                    z = false;
                }
                to2.r(z);
                AbstractC8216w03.a(to2, d.f(c9113zb1, 14));
                TO to3 = to2;
                AbstractC2020Tk2.b(p13.h(R.string.shell_lic_ref_min_payout, new Object[]{str + c3530dH1.c}, to2), null, K03.e().q, UO2.d(11.5d), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to3, 3072, 0, 131058);
                AbstractC8216w03.a(to3, d.f(c9113zb1, f2));
                C9169zp1 c9169zp12 = AbstractC1429Nt.a;
                AbstractC6028nG.g((InterfaceC0439Ef0) this.P, null, false, null, AbstractC1429Nt.e(K03.e().l, 0L, to3, 13), null, null, null, null, AbstractC5310kO.c, to3, 805306368, 494);
                return C0589Fq2.a;
            }
            AbstractC8216w03.a(to2, d.f(c9113zb1, 16));
            AbstractC7517tD1.a(d.l(c9113zb1, 24), K03.e().k, 0.0f, 0L, 0, to2, 6, 28);
            to2.r(false);
        }
        return C0589Fq2.a;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        int i;
        String h;
        boolean z;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        C9113zb1 c9113zb1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    AbstractC5106jZ2.j(AbstractC9086zU2.e(), p13.g(R.string.settings_core_advanced_theme_title, to), (InterfaceC0439Ef0) this.P, null, p13.g(R.string.settings_core_advanced_theme_sub, to), null, 0L, false, "page.theme", to, 100663296, 232);
                    AbstractC5106jZ2.j(RP2.d(), p13.g(R.string.settings_core_advanced_appearance_title, to), (InterfaceC0439Ef0) this.Q, null, p13.g(R.string.settings_core_advanced_appearance_sub, to), null, 0L, false, "page.appearance", to, 100663296, 232);
                    AbstractC5106jZ2.j(AbstractC9086zU2.e(), p13.g(R.string.settings_core_advanced_behaviour_title, to), (InterfaceC0439Ef0) this.R, null, p13.g(R.string.settings_core_advanced_behaviour_sub, to), null, 0L, false, "page.behaviour", to, 100663296, 232);
                    AbstractC5106jZ2.j(MN2.b(), p13.g(R.string.settings_core_advanced_typing_title, to), (InterfaceC0439Ef0) this.S, null, p13.g(R.string.settings_core_advanced_typing_sub, to), null, 0L, false, "page.typing", to, 113246208, 104);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC5106jZ2.l(p13.g(R.string.toolsui_term_settings_label, to2), ((Boolean) ((J92) this.Q).getValue()).booleanValue(), new C1(1, (AS) ((InterfaceC7329sT) this.R), (Context) this.S), ((Boolean) ((J92) this.P).getValue()).booleanValue() ? AT0.f(to2, 706070441, R.string.toolsui_term_settings_label_sub, to2, false) : AT0.f(to2, 706072938, R.string.toolsui_term_settings_server_off, to2, false), null, false, "behaviour.terminal", to2, 1572864, 48);
                }
                return C0589Fq2.a;
            case 2:
                InterfaceC4870id interfaceC4870id = (InterfaceC4870id) obj;
                TO to3 = (TO) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 6) == 0) {
                    intValue |= (intValue & 8) == 0 ? to3.g(interfaceC4870id) : to3.i(interfaceC4870id) ? 4 : 2;
                }
                if ((intValue & 19) == 18 && to3.F()) {
                    to3.V();
                } else {
                    C6986r52 c6986r52 = (C6986r52) this.P;
                    boolean g = to3.g(c6986r52);
                    Object obj4 = this.Q;
                    boolean i2 = g | to3.i(obj4);
                    C3115bd c3115bd = (C3115bd) this.R;
                    boolean i3 = i2 | to3.i(c3115bd);
                    Object Q = to3.Q();
                    C0767Hj0 c0767Hj0 = OO.a;
                    if (i3 || Q == c0767Hj0) {
                        Q = new A1(c6986r52, obj4, c3115bd, 3);
                        to3.l0(Q);
                    }
                    AbstractC6793qJ2.b(interfaceC4870id, (InterfaceC0543Ff0) Q, to3);
                    c3115bd.d.i(obj4, ((C5119jd) interfaceC4870id).a);
                    Object Q2 = to3.Q();
                    if (Q2 == c0767Hj0) {
                        Q2 = new Object();
                        to3.l0(Q2);
                    }
                    ((InterfaceC1167Lf0) this.S).q((C2401Xc) Q2, obj4, to3, 0);
                }
                return C0589Fq2.a;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    String g2 = p13.g(R.string.settings_safety_autoreply_enable, to4);
                    String g3 = p13.g(R.string.settings_safety_autoreply_off_by_default, to4);
                    InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) this.P;
                    boolean booleanValue = ((Boolean) interfaceC1367Nd13.getValue()).booleanValue();
                    C6648pk c6648pk = (C6648pk) this.Q;
                    AbstractC5106jZ2.l(g2, booleanValue, new C4647hk(c6648pk, interfaceC1367Nd13, 0), g3, null, false, "autoreply.enable", to4, 1572864, 48);
                    boolean z2 = false;
                    AbstractC5106jZ2.g(null, to4, 0);
                    String g4 = p13.g(R.string.settings_safety_autoreply_only_asleep, to4);
                    String g5 = p13.g(R.string.settings_safety_autoreply_only_asleep_sub, to4);
                    InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) this.R;
                    AbstractC5106jZ2.l(g4, ((Boolean) interfaceC1367Nd14.getValue()).booleanValue(), new C4647hk(c6648pk, interfaceC1367Nd14, 1), g5, null, false, "autoreply.only_asleep", to4, 1572864, 48);
                    AbstractC5106jZ2.g(null, to4, 0);
                    int i4 = 2;
                    AbstractC5106jZ2.b(p13.g(R.string.settings_safety_autoreply_volume_label, to4), null, to4, 0, 2);
                    to4.b0(-1441334071);
                    EnumC6148nk[] values = EnumC6148nk.values();
                    int length = values.length;
                    int i5 = 0;
                    int i6 = 0;
                    while (true) {
                        C9113zb1 c9113zb12 = C9113zb1.b;
                        if (i6 < length) {
                            EnumC6148nk enumC6148nk = values[i6];
                            int i7 = i5 + 1;
                            to4.b0(-1441333253);
                            if (i5 > 0) {
                                AbstractC8216w03.a(to4, d.f(c9113zb12, 6));
                            }
                            to4.r(z2);
                            int ordinal = enumC6148nk.ordinal();
                            if (ordinal == 0) {
                                i = R.string.settings_safety_autoreply_volume_normal;
                            } else if (ordinal == 1) {
                                i = R.string.settings_safety_autoreply_volume_more;
                            } else {
                                if (ordinal != i4) {
                                    throw new RuntimeException();
                                }
                                i = R.string.settings_safety_autoreply_volume_most;
                            }
                            String g6 = p13.g(i, to4);
                            String h2 = p13.h(R.string.settings_safety_autoreply_volume_note, new Object[]{String.valueOf(enumC6148nk.O), String.valueOf(enumC6148nk.P)}, to4);
                            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) this.S;
                            AbstractC5106jZ2.f(g6, h2, ((EnumC6148nk) interfaceC1367Nd15.getValue()) == enumC6148nk ? true : z2, new C4224g3(enumC6148nk, c6648pk, interfaceC1367Nd15, 3), null, false, null, null, false, null, "autoreply.volume", to4, 0, 6, 1008);
                            i6++;
                            i5 = i7;
                            length = length;
                            values = values;
                            i4 = i4;
                            c6648pk = c6648pk;
                            z2 = false;
                        } else {
                            to4.r(z2);
                            String g7 = p13.g(R.string.settings_safety_autoreply_batching_note, to4);
                            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                            C1589Ph.a.a();
                            AbstractC2020Tk2.b(g7, a.q(c9113zb12, 0.0f, X51.b, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to4, 48, 0, 65528);
                        }
                    }
                }
                return C0589Fq2.a;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    C8147vk c8147vk = (C8147vk) this.P;
                    int ordinal2 = c8147vk.a.ordinal();
                    if (ordinal2 == 0) {
                        to5.b0(-1441282018);
                        h = p13.h(R.string.settings_safety_autoreply_writer_agentic, new Object[]{c8147vk.b}, to5);
                        to5.r(false);
                    } else {
                        if (ordinal2 != 1) {
                            throw AbstractC5894mj.e(-1441566673, to5, false);
                        }
                        h = AT0.f(to5, -1441277393, R.string.settings_safety_autoreply_writer_helper, to5, false);
                    }
                    C6655pl2 I2 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(h, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to5, 0, 0, 65530);
                    String g8 = p13.g(R.string.settings_safety_autoreply_privacy_note, to5);
                    C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    long j = C1589Ph.c().q;
                    C9113zb1 c9113zb13 = C9113zb1.b;
                    float f = X51.b;
                    AbstractC2020Tk2.b(g8, a.q(c9113zb13, 0.0f, f, 0.0f, 0.0f, 13), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to5, 48, 0, 65528);
                    AbstractC5106jZ2.g(null, to5, 0);
                    AbstractC5106jZ2.b(p13.g(R.string.settings_safety_autoreply_instructions, to5), null, to5, 0, 2);
                    InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) this.Q;
                    String str = (String) interfaceC1367Nd16.getValue();
                    C2895ak2 o = AbstractC5106jZ2.o(to5);
                    InterfaceC0216Cb1 d = d.d(c9113zb13, 1.0f);
                    C6648pk c6648pk2 = (C6648pk) this.R;
                    AbstractC6028nG.i(str, new C4647hk(c6648pk2, interfaceC1367Nd16, 2), d, false, false, null, null, AbstractC8801yM.a, null, null, null, null, null, false, null, null, null, false, 0, 3, null, o, to5, 12583296, 805306368, 0, 1572728);
                    String g9 = p13.g(R.string.settings_safety_autoreply_instructions_note, to5);
                    C6655pl2 I4 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g9, a.q(c9113zb13, 0.0f, f, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I4, to5, 48, 0, 65528);
                    AbstractC5106jZ2.g(null, to5, 0);
                    AbstractC5106jZ2.b(p13.g(R.string.settings_safety_autoreply_default_message, to5), null, to5, 0, 2);
                    InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) this.S;
                    AbstractC6028nG.i((String) interfaceC1367Nd17.getValue(), new C4647hk(c6648pk2, interfaceC1367Nd17, 3), d.d(c9113zb13, 1.0f), false, false, null, null, AbstractC8801yM.b, null, null, null, null, null, false, null, null, null, false, 0, 0, null, AbstractC5106jZ2.o(to5), to5, 12583296, 12582912, 0, 1965944);
                    String h3 = p13.h(R.string.settings_safety_autoreply_default_note, new Object[]{"20"}, to5);
                    C6655pl2 I5 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(h3, a.q(c9113zb13, 0.0f, f, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I5, to5, 48, 0, 65528);
                }
                return C0589Fq2.a;
            case 5:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    to6.b0(-579154812);
                    if (((YA) this.P).c) {
                        YS2.c(p13.g(R.string.toolsui_proom_rules_end, to6), false, to6, 0, 2);
                    }
                    to6.r(false);
                    ZA za = (ZA) this.Q;
                    if (!za.a()) {
                        if (za.o != null) {
                            to6.b0(-773760695);
                            to6.r(false);
                        } else {
                            boolean z3 = za.m;
                            String str2 = (String) this.R;
                            if (z3) {
                                to6.b0(-579148000);
                                YS2.c(p13.h(R.string.toolsui_proom_rematch_waiting, new Object[]{str2}, to6), false, to6, 0, 2);
                                to6.r(false);
                            } else {
                                to6.b0(-773610810);
                                to6.b0(-579143886);
                                if (za.n) {
                                    YS2.c(p13.h(R.string.toolsui_proom_rematch_them, new Object[]{str2}, to6), false, to6, 0, 2);
                                }
                                to6.r(false);
                                AbstractC5833mT2.q(p13.g(R.string.toolsui_proom_rematch, to6), new EA((InterfaceC7329sT) this.S, 0), null, M03.l0(), false, to6, 0, 20);
                                to6.r(false);
                            }
                        }
                    }
                }
                return C0589Fq2.a;
            case 6:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    String g10 = p13.g(R.string.shell_chat_past_title, to7);
                    C6655pl2 z4 = C1779Rc1.z();
                    C1589Ph.a.a();
                    long j2 = C1589Ph.c().p;
                    C9113zb1 c9113zb14 = C9113zb1.b;
                    AbstractC2020Tk2.b(g10, a.n(c9113zb14, X51.e, X51.b), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z4, to7, 0, 0, 65528);
                    TY2.a(a.q(c9113zb14, 0.0f, 0.0f, 0.0f, 24, 7), null, null, false, null, null, null, false, new C5480l4((InterfaceC1367Nd1) ((J92) this.P), (InterfaceC1367Nd1) this.Q, (InterfaceC1367Nd1) this.R, (OC) this.S, 4), to7, 6, 254);
                }
                return C0589Fq2.a;
            case 7:
                TO to8 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to8.F()) {
                    to8.V();
                } else {
                    for (FI fi : (List) this.P) {
                        AbstractC8611xb.b(AbstractC1416Np2.o(-1980676018, to8, new SH(fi, 0)), new C6246o8((Object) fi, (InterfaceC1367Nd1) this.Q, (InterfaceC1367Nd1) this.R, (InterfaceC1367Nd1) this.S, 6), null, null, null, false, null, null, null, to8, 6, 508);
                    }
                }
                return C0589Fq2.a;
            case 8:
                TO to9 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to9.F()) {
                    to9.V();
                } else {
                    C9113zb1 c9113zb15 = C9113zb1.b;
                    InterfaceC0216Cb1 m = a.m(c9113zb15, 16);
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to9, 0);
                    int i8 = to9.P;
                    InterfaceC3431ct1 n = to9.n();
                    InterfaceC0216Cb1 h4 = CP0.h(to9, m);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z5 = to9.a instanceof InterfaceC1693Qh;
                    if (!z5) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to9.f0();
                    if (to9.O) {
                        to9.m(c0995Jo0);
                    } else {
                        to9.o0();
                    }
                    YQ2.c(to9, JO.f, a);
                    YQ2.c(to9, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to9.O || !TX2.b(to9.Q(), Integer.valueOf(i8))) {
                        AbstractC4244g8.n(i8, to9, i8, c6060nO);
                    }
                    YQ2.c(to9, JO.d, h4);
                    String g11 = p13.g(R.string.toolsui_code_memory_title, to9);
                    C1589Ph c1589Ph2 = C1589Ph.a;
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(g11, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to9, 0, 0, 65530);
                    String g12 = AT0.g(c9113zb15, 4, to9, R.string.toolsui_code_memory_note, to9);
                    c1589Ph2.a();
                    AbstractC2020Tk2.b(g12, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to9, 0, 0, 65530);
                    C9113zb1 c9113zb16 = c9113zb15;
                    AbstractC8216w03.a(to9, d.f(c9113zb16, 10));
                    List<C6036nI> list = (List) this.P;
                    if (list.isEmpty()) {
                        to9.b0(421053761);
                        String g13 = p13.g(R.string.toolsui_code_memory_empty, to9);
                        c1589Ph2.a();
                        AbstractC2020Tk2.b(g13, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to9, 0, 0, 65530);
                        to9.r(false);
                        z = true;
                    } else {
                        boolean z6 = false;
                        float f2 = 18.0f;
                        float f3 = 0.0f;
                        float f4 = 13.0f;
                        to9.b0(421315835);
                        for (C6036nI c6036nI : list) {
                            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to9, 48);
                            int i9 = to9.P;
                            InterfaceC3431ct1 n2 = to9.n();
                            InterfaceC0216Cb1 h5 = CP0.h(to9, c9113zb16);
                            KO.f.getClass();
                            C0995Jo0 c0995Jo02 = JO.b;
                            if (!z5) {
                                AbstractC7216s03.c();
                                throw null;
                            }
                            to9.f0();
                            if (to9.O) {
                                to9.m(c0995Jo02);
                            } else {
                                to9.o0();
                            }
                            YQ2.c(to9, JO.f, b);
                            YQ2.c(to9, JO.e, n2);
                            C6060nO c6060nO2 = JO.g;
                            if (to9.O || !TX2.b(to9.Q(), Integer.valueOf(i9))) {
                                AbstractC4244g8.n(i9, to9, i9, c6060nO2);
                            }
                            YQ2.c(to9, JO.d, h5);
                            String str3 = c6036nI.b;
                            C1589Ph.a.a();
                            long j3 = C1589Ph.c().p;
                            C6655pl2 I6 = C1779Rc1.I(f4, f2, C3370ce0.S, f3);
                            if (1.0f <= 0.0d) {
                                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                            }
                            C9113zb1 c9113zb17 = c9113zb16;
                            AbstractC2020Tk2.b(str3, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I6, to9, 0, 0, 65528);
                            LU2.a(new C6246o8(this.Q, (Object) c6036nI, (Context) this.R, (InterfaceC1367Nd1) this.S, 7), d.l(c9113zb17, 32), false, null, null, MM.f, to9, 196656, 28);
                            to9.r(true);
                            c9113zb16 = c9113zb17;
                            f2 = f2;
                            f3 = f3;
                            f4 = f4;
                            z6 = false;
                        }
                        z = true;
                        to9.r(z6);
                    }
                    to9.r(z);
                }
                return C0589Fq2.a;
            case 9:
                TO to10 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to10.F()) {
                    to10.V();
                } else {
                    String g14 = p13.g(R.string.settings_safety_triggers_master_label, to10);
                    String g15 = p13.g(R.string.settings_safety_triggers_master_sub, to10);
                    InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) this.P;
                    boolean booleanValue2 = ((Boolean) interfaceC1367Nd18.getValue()).booleanValue();
                    I50 i50 = (I50) this.Q;
                    AbstractC5106jZ2.l(g14, booleanValue2, new J50(i50, interfaceC1367Nd18, 0), g15, null, false, "events.master", to10, 1572864, 48);
                    AbstractC5106jZ2.g(null, to10, 0);
                    String g16 = p13.g(R.string.settings_safety_triggers_asleep_label, to10);
                    String g17 = p13.g(R.string.settings_safety_triggers_asleep_sub, to10);
                    InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) this.R;
                    AbstractC5106jZ2.l(g16, ((Boolean) interfaceC1367Nd19.getValue()).booleanValue(), new J50(i50, interfaceC1367Nd19, 1), g17, null, false, "events.asleep", to10, 1572864, 48);
                    AbstractC5106jZ2.g(null, to10, 0);
                    String g18 = p13.g(R.string.settings_safety_triggers_silent_label, to10);
                    String g19 = p13.g(R.string.settings_safety_triggers_silent_sub, to10);
                    InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) this.S;
                    AbstractC5106jZ2.l(g18, ((Boolean) interfaceC1367Nd110.getValue()).booleanValue(), new J50(i50, interfaceC1367Nd110, 2), g19, null, false, "events.silent", to10, 1572864, 48);
                }
                return C0589Fq2.a;
            case 10:
                TO to11 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to11.F()) {
                    to11.V();
                } else {
                    C5879mf0 c5879mf0 = (C5879mf0) this.P;
                    String str4 = c5879mf0.a;
                    String str5 = c5879mf0.b;
                    boolean p = AbstractC2396Xa2.p(str5);
                    String str6 = c5879mf0.a;
                    if (p) {
                        str5 = str6;
                    }
                    AbstractC7574tR2.g(str4, str5, p13.h(R.string.toolsui_play_request_in, new Object[]{str6}, to11), C0651Gg0.q, 0L, to11, 0);
                    C2525Yh g20 = AbstractC3385ci.g(8);
                    C9113zb1 c9113zb18 = C9113zb1.b;
                    C8803yM1 b2 = AbstractC8553xM1.b(g20, C7363sb1.X, to11, 6);
                    int i10 = to11.P;
                    InterfaceC3431ct1 n3 = to11.n();
                    InterfaceC0216Cb1 h6 = CP0.h(to11, c9113zb18);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo03 = JO.b;
                    if (!(to11.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to11.f0();
                    if (to11.O) {
                        to11.m(c0995Jo03);
                    } else {
                        to11.o0();
                    }
                    YQ2.c(to11, JO.f, b2);
                    YQ2.c(to11, JO.e, n3);
                    C6060nO c6060nO3 = JO.g;
                    if (to11.O || !TX2.b(to11.Q(), Integer.valueOf(i10))) {
                        AbstractC4244g8.n(i10, to11, i10, c6060nO3);
                    }
                    YQ2.c(to11, JO.d, h6);
                    String g21 = p13.g(R.string.toolsui_play_accept, to11);
                    AS as = (AS) ((InterfaceC7329sT) this.R);
                    C0204By1 c0204By1 = (C0204By1) this.Q;
                    InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) this.S;
                    AbstractC7574tR2.b(g21, new C7378sf0(c5879mf0, c0204By1, as, interfaceC1367Nd111, 0), AbstractC2018Tk0.l, false, to11, 384);
                    AbstractC7574tR2.b(p13.g(R.string.toolsui_play_decline, to11), new C7378sf0(c5879mf0, c0204By1, as, interfaceC1367Nd111, 1), AbstractC2018Tk0.m, false, to11, 384);
                    to11.r(true);
                    AbstractC7574tR2.e(interfaceC1367Nd111, "req:" + str6, to11);
                }
                return C0589Fq2.a;
            case 11:
                return c(obj, obj2, obj3);
            case 12:
                return e(obj, obj2, obj3);
            case TYPE_UINT32_VALUE:
                return f(obj, obj2, obj3);
            case TYPE_ENUM_VALUE:
                return h(obj, obj2, obj3);
            case 15:
                return k(obj, obj2, obj3);
            case 16:
                return m(obj, obj2, obj3);
            case TYPE_SINT32_VALUE:
                return n(obj, obj2, obj3);
            case TYPE_SINT64_VALUE:
                return o(obj, obj2, obj3);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return p(obj, obj2, obj3);
            case 20:
                return r(obj, obj2, obj3);
            case 21:
                return s(obj, obj2, obj3);
            case 22:
                return t(obj, obj2, obj3);
            case 23:
                return u(obj, obj2, obj3);
            default:
                TO to12 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to12.F()) {
                    to12.V();
                } else {
                    to12.b0(245115475);
                    InterfaceC1367Nd1 interfaceC1367Nd112 = (InterfaceC1367Nd1) this.P;
                    boolean isEmpty = ((List) interfaceC1367Nd112.getValue()).isEmpty();
                    C9113zb1 c9113zb19 = C9113zb1.b;
                    InterfaceC1367Nd1 interfaceC1367Nd113 = (InterfaceC1367Nd1) this.Q;
                    if (isEmpty && ((DJ1) interfaceC1367Nd113.getValue()) == null) {
                        String g22 = p13.g(R.string.settings_safety_wagroups_formats_empty, to12);
                        C6655pl2 I7 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        C1589Ph.a.a();
                        interfaceC1367Nd12 = interfaceC1367Nd113;
                        interfaceC1367Nd1 = interfaceC1367Nd112;
                        AbstractC2020Tk2.b(g22, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I7, to12, 0, 0, 65530);
                        c9113zb1 = c9113zb19;
                        AbstractC8216w03.a(to12, d.f(c9113zb1, 12));
                    } else {
                        interfaceC1367Nd1 = interfaceC1367Nd112;
                        c9113zb1 = c9113zb19;
                        interfaceC1367Nd12 = interfaceC1367Nd113;
                    }
                    InterfaceC1367Nd1 interfaceC1367Nd114 = interfaceC1367Nd1;
                    int i11 = 0;
                    for (Object obj5 : (List) AT0.c(to12, false, 245126803, interfaceC1367Nd114)) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            TK.s();
                            throw null;
                        }
                        DJ1 dj1 = (DJ1) obj5;
                        to12.b0(245127781);
                        if (i11 > 0) {
                            AbstractC5106jZ2.g(null, to12, 0);
                        }
                        to12.r(false);
                        FT2.k(dj1, new VZ1(20, dj1, interfaceC1367Nd12), new C5241k62((CJ1) this.R, dj1, interfaceC1367Nd114, 21), to12, 8);
                        i11 = i12;
                    }
                    InterfaceC1367Nd1 interfaceC1367Nd115 = interfaceC1367Nd12;
                    to12.r(false);
                    if (((DJ1) interfaceC1367Nd115.getValue()) == null) {
                        String h7 = IB0.h(c9113zb1, 14, to12, R.string.settings_safety_wagroups_new_format, to12);
                        C1854Rv0 i13 = M03.i();
                        boolean z7 = ((List) interfaceC1367Nd114.getValue()).size() < 20;
                        to12.b0(245149682);
                        Object Q3 = to12.Q();
                        if (Q3 == OO.a) {
                            Q3 = new C3131bh((InterfaceC1367Nd1) this.S, interfaceC1367Nd115, 19);
                            to12.l0(Q3);
                        }
                        to12.r(false);
                        OV0.c(h7, (InterfaceC0439Ef0) Q3, null, i13, z7, 0L, to12, 48, 36);
                    }
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8225w3(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(3);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
        this.S = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8225w3(Object obj, Object obj2, String str, AbstractC5016jD0 abstractC5016jD0, int i) {
        super(3);
        this.O = i;
        this.Q = obj;
        this.R = obj2;
        this.S = str;
        this.P = abstractC5016jD0;
    }
}
