package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: kB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5258kB extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 5;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5258kB(InterfaceC0439Ef0 interfaceC0439Ef0, boolean z, C5802mM c5802mM, C1854Rv0 c1854Rv0, String str, String str2) {
        super(3);
        this.R = interfaceC0439Ef0;
        this.P = z;
        this.S = c5802mM;
        this.T = c1854Rv0;
        this.Q = str;
        this.U = str2;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        C1854Rv0 Z;
        int i;
        int i2;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            to.b0(-1568348287);
            for (OX1 ox1 : (List) this.Q) {
                boolean b = TX2.b(((Map) this.R).get(ox1.a), Boolean.TRUE);
                NX1 nx1 = ox1.a;
                switch (nx1.ordinal()) {
                    case 0:
                        Z = M03.Z();
                        break;
                    case 1:
                        Z = M03.k0();
                        break;
                    case 2:
                        Z = M03.o();
                        break;
                    case 3:
                        Z = M03.n();
                        break;
                    case 4:
                        Z = M03.B();
                        break;
                    case 5:
                        Z = UZ2.b;
                        if (Z == null) {
                            C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Sms", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i3 = AbstractC8936yt2.a;
                            L62 l62 = new L62(ZK.b);
                            C0622Fz d = AbstractC5894mj.d(20.0f, 2.0f, 4.0f, 2.0f);
                            d.g(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                            d.r(18.0f);
                            d.k(4.0f, -4.0f);
                            d.i(14.0f);
                            d.g(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                            d.j(22.0f, 4.0f);
                            d.g(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                            IB0.j(d, 9.0f, 11.0f, 7.0f, 11.0f);
                            d.j(7.0f, 9.0f);
                            d.i(2.0f);
                            d.r(2.0f);
                            d.e();
                            d.l(13.0f, 11.0f);
                            d.i(-2.0f);
                            d.j(11.0f, 9.0f);
                            d.i(2.0f);
                            d.r(2.0f);
                            d.e();
                            d.l(17.0f, 11.0f);
                            d.i(-2.0f);
                            d.j(15.0f, 9.0f);
                            d.i(2.0f);
                            d.r(2.0f);
                            d.e();
                            C1750Qv0.a(c1750Qv0, d.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                            Z = c1750Qv0.b();
                            UZ2.b = Z;
                            break;
                        }
                        break;
                    case 6:
                        Z = SZ2.a;
                        if (Z == null) {
                            C1750Qv0 c1750Qv02 = new C1750Qv0("Rounded.LocationOn", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i4 = AbstractC8936yt2.a;
                            L62 l622 = new L62(ZK.b);
                            C0622Fz a = AbstractC6454oy.a(12.0f, 2.0f);
                            a.g(-4.2f, 0.0f, -8.0f, 3.22f, -8.0f, 8.2f);
                            a.g(0.0f, 3.18f, 2.45f, 6.92f, 7.34f, 11.23f);
                            a.g(0.38f, 0.33f, 0.95f, 0.33f, 1.33f, 0.0f);
                            a.f(17.55f, 17.12f, 20.0f, 13.38f, 20.0f, 10.2f);
                            a.f(20.0f, 5.22f, 16.2f, 2.0f, 12.0f, 2.0f);
                            a.e();
                            a.l(12.0f, 12.0f);
                            a.g(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
                            a.g(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
                            a.g(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
                            a.f(14.0f, 11.1f, 13.1f, 12.0f, 12.0f, 12.0f);
                            a.e();
                            C1750Qv0.a(c1750Qv02, a.a, "", l622, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                            Z = c1750Qv02.b();
                            SZ2.a = Z;
                            break;
                        }
                        break;
                    case 7:
                        Z = M03.N();
                        break;
                    case 8:
                        Z = PT2.b();
                        break;
                    case 9:
                        C1854Rv0 c1854Rv0 = AbstractC9098zX2.a;
                        if (c1854Rv0 == null) {
                            C1750Qv0 c1750Qv03 = new C1750Qv0("Rounded.Bluetooth", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i5 = AbstractC8936yt2.a;
                            L62 l623 = new L62(ZK.b);
                            C0622Fz h = AbstractC3830eU.h(17.0f, 7.0f, -4.29f, -4.29f);
                            h.g(-0.63f, -0.63f, -1.71f, -0.19f, -1.71f, 0.7f);
                            h.r(6.18f);
                            h.j(7.11f, 5.7f);
                            h.g(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                            h.g(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                            h.j(10.59f, 12.0f);
                            h.j(5.7f, 16.89f);
                            h.g(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                            h.g(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                            h.j(11.0f, 14.41f);
                            h.r(6.18f);
                            h.g(0.0f, 0.89f, 1.08f, 1.34f, 1.71f, 0.71f);
                            h.j(17.0f, 17.0f);
                            h.g(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                            h.j(13.41f, 12.0f);
                            h.j(17.0f, 8.42f);
                            h.g(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.42f);
                            h.e();
                            h.l(13.0f, 5.83f);
                            h.k(1.88f, 1.88f);
                            h.j(13.0f, 9.59f);
                            h.j(13.0f, 5.83f);
                            h.e();
                            h.l(14.88f, 16.29f);
                            h.j(13.0f, 18.17f);
                            h.r(-3.76f);
                            h.k(1.88f, 1.88f);
                            h.e();
                            C1750Qv0.a(c1750Qv03, h.a, "", l623, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                            c1854Rv0 = c1750Qv03.b();
                            AbstractC9098zX2.a = c1854Rv0;
                        }
                        Z = c1854Rv0;
                        break;
                    default:
                        throw new RuntimeException();
                }
                switch (nx1.ordinal()) {
                    case 0:
                        i = R.string.shell_setup_grant_mic;
                        break;
                    case 1:
                        i = R.string.shell_setup_grant_notifications;
                        break;
                    case 2:
                        i = R.string.shell_setup_grant_camera;
                        break;
                    case 3:
                        i = R.string.shell_setup_grant_phone;
                        break;
                    case 4:
                        i = R.string.shell_setup_grant_contacts;
                        break;
                    case 5:
                        i = R.string.shell_setup_grant_sms;
                        break;
                    case 6:
                        i = R.string.shell_setup_grant_location;
                        break;
                    case 7:
                        i = R.string.shell_setup_grant_media;
                        break;
                    case 8:
                        i = R.string.shell_setup_grant_calls;
                        break;
                    case 9:
                        i = R.string.shell_setup_grant_bluetooth;
                        break;
                    default:
                        throw new RuntimeException();
                }
                String g = p13.g(i, to);
                switch (nx1.ordinal()) {
                    case 0:
                        i2 = R.string.shell_setup_grant_mic_why;
                        break;
                    case 1:
                        i2 = R.string.shell_setup_grant_notifications_why;
                        break;
                    case 2:
                        i2 = R.string.shell_setup_grant_camera_why;
                        break;
                    case 3:
                        i2 = R.string.shell_setup_grant_phone_why;
                        break;
                    case 4:
                        i2 = R.string.shell_setup_grant_contacts_why;
                        break;
                    case 5:
                        i2 = R.string.shell_setup_grant_sms_why;
                        break;
                    case 6:
                        i2 = R.string.shell_setup_grant_location_why;
                        break;
                    case 7:
                        i2 = R.string.shell_setup_grant_media_why;
                        break;
                    case 8:
                        i2 = R.string.shell_setup_grant_calls_why;
                        break;
                    case 9:
                        i2 = R.string.shell_setup_grant_bluetooth_why;
                        break;
                    default:
                        throw new RuntimeException();
                }
                AbstractC7106rZ2.l(Z, g, p13.g(i2, to), b, b ? null : new C5982n41(28, ox1, (InterfaceC1367Nd1) this.T), AbstractC1416Np2.o(1569359684, to, new C3671dr(b, 9)), to, 196608);
            }
            to.r(false);
            to.b0(-1568329749);
            boolean z = this.P;
            C9113zb1 c9113zb1 = C9113zb1.b;
            if (!z && ((Boolean) ((InterfaceC1367Nd1) this.U).getValue()).booleanValue()) {
                float f = X51.b;
                AbstractC5106jZ2.a(IB0.h(c9113zb1, f, to, R.string.shell_setup_mic_refused, to), null, EnumC2685Zv.P, to, 384, 2);
                OV0.c(IB0.h(c9113zb1, f, to, R.string.shell_setup_open_app_settings, to), new XX1((Context) this.S, 0), d.d(c9113zb1, 1.0f), M03.o0(), false, 0L, to, 384, 48);
            }
            to.r(false);
            AbstractC8216w03.a(to, d.f(c9113zb1, X51.d));
        }
        return C0589Fq2.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:179:0x07fd, code lost:
    
        if (defpackage.TX2.b(r0.Q(), java.lang.Integer.valueOf(r11)) == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x03bc, code lost:
    
        if (defpackage.TX2.b(r4.Q(), java.lang.Integer.valueOf(r6)) == false) goto L96;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [TO] */
    /* JADX WARN: Type inference failed for: r20v4, types: [Cb1] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r6v21 */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        Object obj4;
        C0767Hj0 c0767Hj0;
        ?? r6;
        Object obj5;
        boolean g;
        float f;
        boolean z;
        int i;
        C9113zb1 c9113zb1;
        int i2 = 20;
        C0767Hj0 c0767Hj02 = OO.a;
        C9113zb1 c9113zb12 = C9113zb1.b;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        boolean z2 = this.P;
        Object obj6 = this.R;
        Object obj7 = this.S;
        Object obj8 = this.Q;
        Object obj9 = this.U;
        Object obj10 = this.T;
        switch (this.O) {
            case 0:
                InterfaceC9053zM1 interfaceC9053zM1 = (InterfaceC9053zM1) obj;
                TO to = (TO) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 14) == 0) {
                    intValue |= to.g(interfaceC9053zM1) ? 4 : 2;
                }
                if ((intValue & 91) == 18 && to.F()) {
                    to.V();
                } else {
                    AS as = (AS) ((InterfaceC7329sT) obj6);
                    J92 j92 = (J92) obj7;
                    int i3 = intValue & 14;
                    AbstractC5833mT2.b(interfaceC9053zM1, AbstractC9086zU2.e(), p13.h(R.string.toolsui_carrom_act_maya, new Object[]{(String) obj8}, to), new EA(as, 3), ((C0830Hz) j92.getValue()).a() && !z2, AbstractC2018Tk0.v, to, i3 | 196608, 0);
                    AbstractC5833mT2.b(interfaceC9053zM1, AbstractC7606tZ2.b(), p13.g(R.string.toolsui_carrom_act_suggest, to), new EA(as, 4), ((C0830Hz) j92.getValue()).a() && !z2, null, to, i3, 16);
                    C1854Rv0 i4 = M03.i();
                    String g2 = p13.g(R.string.toolsui_carrom_act_new, to);
                    to.b0(1081779960);
                    Object Q = to.Q();
                    if (Q == c0767Hj02) {
                        Q = new HA((InterfaceC1367Nd1) obj10, 4);
                        to.l0(Q);
                    }
                    to.r(false);
                    AbstractC5833mT2.b(interfaceC9053zM1, i4, g2, (InterfaceC0439Ef0) Q, false, null, to, i3 | 3072, 24);
                    C1854Rv0 u = M03.u();
                    String g3 = p13.g(R.string.toolsui_carrom_act_quit, to);
                    to.b0(1081783868);
                    Object Q2 = to.Q();
                    if (Q2 == c0767Hj02) {
                        Q2 = new HA((InterfaceC1367Nd1) obj9, 5);
                        to.l0(Q2);
                    }
                    to.r(false);
                    AbstractC5833mT2.b(interfaceC9053zM1, u, g3, (InterfaceC0439Ef0) Q2, false, AbstractC2018Tk0.w, to, i3 | 199680, 8);
                }
                return c0589Fq2;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC0699Gs0.a(M03.v(), null, d.l(c9113zb12, 32), z2 ? C0651Gg0.n : C0651Gg0.j, to2, 432, 0);
                    AbstractC2020Tk2.b((String) obj8, null, z2 ? C0651Gg0.n : C0651Gg0.i, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, AbstractC0547Fg0.h, to2, 0, 1572864, 65018);
                    AbstractC5833mT2.h((String) obj6, null, false, false, null, null, to2, 0, 62);
                    C9015zD c9015zD = (C9015zD) obj7;
                    int i5 = c9015zD.e;
                    int i6 = c9015zD.d;
                    int i7 = i5 - i6;
                    AbstractC5833mT2.h(p13.h(R.string.toolsui_chess_rating_change, new Object[]{String.valueOf(i6), String.valueOf(c9015zD.e)}, to2) + "  (" + (i7 >= 0 ? "+" : "") + i7 + ")", null, false, false, AbstractC0547Fg0.N, new ZK(i7 >= 0 ? C0651Gg0.A : C0651Gg0.z), to2, 24576, 14);
                    AbstractC5833mT2.q(p13.g(R.string.toolsui_chess_new_game, to2), (InterfaceC0439Ef0) obj10, null, M03.i(), false, to2, 0, 20);
                    AbstractC5833mT2.r(p13.g(R.string.toolsui_chess_analyse, to2), (InterfaceC0439Ef0) obj9, null, M03.s(), null, false, to2, 0, 52);
                }
                return c0589Fq2;
            case 2:
                ?? r0 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && r0.F()) {
                    r0.V();
                } else {
                    InterfaceC0216Cb1 m = a.m(androidx.compose.foundation.a.a(d.d(c9113zb12, 1.0f), new OI0(TK.m(new ZK(ZK.b(0.28f, K03.e().k)), new ZK(ZK.b(0.1f, K03.e().l))), null, 0L, 9187343241974906880L, 0), null, 6), 20);
                    C3841eW2 c3841eW2 = AbstractC3385ci.c;
                    C2449Xo c2449Xo = C7363sb1.a0;
                    C7547tL a = AbstractC7047rL.a(c3841eW2, c2449Xo, r0, 0);
                    int i8 = r0.P;
                    InterfaceC3431ct1 n = r0.n();
                    InterfaceC0216Cb1 h = CP0.h(r0, m);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z3 = r0.a instanceof InterfaceC1693Qh;
                    if (!z3) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    r0.f0();
                    if (r0.O) {
                        r0.m(c0995Jo0);
                    } else {
                        r0.o0();
                    }
                    C6060nO c6060nO = JO.f;
                    YQ2.c(r0, c6060nO, a);
                    C6060nO c6060nO2 = JO.e;
                    YQ2.c(r0, c6060nO2, n);
                    C6060nO c6060nO3 = JO.g;
                    if (!r0.O) {
                        obj4 = obj10;
                        break;
                    } else {
                        obj4 = obj10;
                    }
                    AbstractC4244g8.n(i8, r0, i8, c6060nO3);
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(r0, c6060nO4, h);
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, r0, 48);
                    int i9 = r0.P;
                    InterfaceC3431ct1 n2 = r0.n();
                    InterfaceC0216Cb1 h2 = CP0.h(r0, c9113zb12);
                    if (!z3) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    r0.f0();
                    if (r0.O) {
                        r0.m(c0995Jo0);
                    } else {
                        r0.o0();
                    }
                    YQ2.c(r0, c6060nO, b);
                    YQ2.c(r0, c6060nO2, n2);
                    if (r0.O || !TX2.b(r0.Q(), Integer.valueOf(i9))) {
                        AbstractC4244g8.n(i9, r0, i9, c6060nO3);
                    }
                    YQ2.c(r0, c6060nO4, h2);
                    InterfaceC0216Cb1 l = d.l(c9113zb12, 56);
                    C6054nM1 c6054nM1 = AbstractC6304oM1.a;
                    InterfaceC0216Cb1 c = BX2.c(2, K03.e().k, androidx.compose.foundation.a.b(LZ2.f(l, c6054nM1), ZK.b(0.25f, K03.e().k), PO2.a), c6054nM1);
                    I61 e = AbstractC5426kr.e(C7363sb1.S, false);
                    int i10 = r0.P;
                    InterfaceC3431ct1 n3 = r0.n();
                    InterfaceC0216Cb1 h3 = CP0.h(r0, c);
                    if (!z3) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    r0.f0();
                    if (r0.O) {
                        r0.m(c0995Jo0);
                    } else {
                        r0.o0();
                    }
                    YQ2.c(r0, c6060nO, e);
                    YQ2.c(r0, c6060nO2, n3);
                    if (r0.O || !TX2.b(r0.Q(), Integer.valueOf(i10))) {
                        AbstractC4244g8.n(i10, r0, i10, c6060nO3);
                    }
                    YQ2.c(r0, c6060nO4, h3);
                    AbstractC0699Gs0.a(M03.K(), null, d.l(c9113zb12, 30), K03.e().p, r0, 432, 0);
                    r0.r(true);
                    float f2 = 14;
                    AbstractC8216w03.a(r0, d.p(c9113zb12, f2));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    C7547tL a2 = AbstractC7047rL.a(c3841eW2, c2449Xo, r0, 0);
                    int i11 = r0.P;
                    InterfaceC3431ct1 n4 = r0.n();
                    InterfaceC0216Cb1 h4 = CP0.h(r0, layoutWeightElement);
                    if (!z3) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    r0.f0();
                    if (r0.O) {
                        r0.m(c0995Jo0);
                    } else {
                        r0.o0();
                    }
                    YQ2.c(r0, c6060nO, a2);
                    YQ2.c(r0, c6060nO2, n4);
                    if (r0.O || !TX2.b(r0.Q(), Integer.valueOf(i11))) {
                        AbstractC4244g8.n(i11, r0, i11, c6060nO3);
                    }
                    YQ2.c(r0, c6060nO4, h4);
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_faces_title, r0), null, K03.e().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.E(), r0, 0, 0, 65530);
                    AbstractC2020Tk2.b(p13.g(R.string.settings_safety_faces_intro, r0), null, K03.e().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), r0, 0, 0, 65530);
                    AbstractC2020Tk2.b(AT0.g(c9113zb12, 4, r0, R.string.settings_safety_faces_say_hint, r0), null, K03.e().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), r0, 0, 0, 65530);
                    r0.r(true);
                    r0.r(true);
                    AbstractC8216w03.a(r0, d.f(c9113zb12, f2));
                    float f3 = 8;
                    C6986r52 c6986r52 = (C6986r52) obj8;
                    AbstractC6617pc0.a(null, AbstractC3385ci.g(f3), AbstractC3385ci.g(f3), 0, 0, null, AbstractC1416Np2.o(-1619865502, r0, new C5115jc(z2, c6986r52, 2)), r0, 1573296, 57);
                    AbstractC8216w03.a(r0, d.f(c9113zb12, 16));
                    C7547tL a3 = AbstractC7047rL.a(AbstractC3385ci.g(10), c2449Xo, r0, 6);
                    int i12 = r0.P;
                    InterfaceC3431ct1 n5 = r0.n();
                    InterfaceC0216Cb1 h5 = CP0.h(r0, c9113zb12);
                    if (!z3) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    r0.f0();
                    if (r0.O) {
                        r0.m(c0995Jo0);
                    } else {
                        r0.o0();
                    }
                    YQ2.c(r0, c6060nO, a3);
                    YQ2.c(r0, c6060nO2, n5);
                    if (r0.O || !TX2.b(r0.Q(), Integer.valueOf(i12))) {
                        AbstractC4244g8.n(i12, r0, i12, c6060nO3);
                    }
                    YQ2.c(r0, c6060nO4, h5);
                    C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                    C1325Mt a4 = AbstractC1429Nt.a(K03.e().k, 0L, 0L, 0L, r0, 14);
                    C6054nM1 b2 = AbstractC6304oM1.b(f2);
                    InterfaceC0216Cb1 d = d.d(c9113zb12, 1.0f);
                    r0.b0(-375286817);
                    InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) obj6;
                    boolean g4 = r0.g(interfaceC0439Ef0);
                    Object Q3 = r0.Q();
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj4;
                    InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) obj9;
                    if (g4) {
                        c0767Hj0 = c0767Hj02;
                    } else {
                        c0767Hj0 = c0767Hj02;
                        if (Q3 != c0767Hj0) {
                            r6 = 0;
                            obj5 = Q3;
                            r0.r(r6);
                            AbstractC6028nG.c((InterfaceC0439Ef0) obj5, d, false, b2, a4, null, null, null, null, AbstractC1416Np2.o(165497989, r0, new D90((C8610xa2) obj7, r6)), r0, 805306416, 484);
                            boolean z4 = !c6986r52.isEmpty();
                            C6054nM1 b3 = AbstractC6304oM1.b(f2);
                            InterfaceC0216Cb1 d2 = d.d(c9113zb12, 1.0f);
                            r0.b0(-375263412);
                            g = r0.g(interfaceC0439Ef0);
                            Object Q4 = r0.Q();
                            Object obj11 = Q4;
                            if (!g || Q4 == c0767Hj0) {
                                C90 c90 = new C90((KU0) interfaceC0439Ef0, interfaceC1367Nd1, interfaceC1367Nd12, 1);
                                r0.l0(c90);
                                obj11 = c90;
                            }
                            r0.r(false);
                            AbstractC6028nG.g((InterfaceC0439Ef0) obj11, d2, z4, b3, null, null, null, null, null, AbstractC3552dN.a, r0, 805306416, 496);
                            r0.r(true);
                            r0.r(true);
                        }
                    }
                    r6 = 0;
                    C90 c902 = new C90((KU0) interfaceC0439Ef0, interfaceC1367Nd1, interfaceC1367Nd12, false ? 1 : 0);
                    r0.l0(c902);
                    obj5 = c902;
                    r0.r(r6);
                    AbstractC6028nG.c((InterfaceC0439Ef0) obj5, d, false, b2, a4, null, null, null, null, AbstractC1416Np2.o(165497989, r0, new D90((C8610xa2) obj7, r6)), r0, 805306416, 484);
                    boolean z42 = !c6986r52.isEmpty();
                    C6054nM1 b32 = AbstractC6304oM1.b(f2);
                    InterfaceC0216Cb1 d22 = d.d(c9113zb12, 1.0f);
                    r0.b0(-375263412);
                    g = r0.g(interfaceC0439Ef0);
                    Object Q42 = r0.Q();
                    Object obj112 = Q42;
                    if (!g) {
                    }
                    C90 c903 = new C90((KU0) interfaceC0439Ef0, interfaceC1367Nd1, interfaceC1367Nd12, 1);
                    r0.l0(c903);
                    obj112 = c903;
                    r0.r(false);
                    AbstractC6028nG.g((InterfaceC0439Ef0) obj112, d22, z42, b32, null, null, null, null, null, AbstractC3552dN.a, r0, 805306416, 496);
                    r0.r(true);
                    r0.r(true);
                }
                return c0589Fq2;
            case 3:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) obj10;
                    AbstractC5106jZ2.k(M03.k0(), p13.g(R.string.settings_safety_messages_alerts_title, to3), null, p13.g(R.string.settings_safety_messages_alerts_subtitle, to3), 0L, null, false, "messages.alerts", AbstractC1416Np2.o(-1314617376, to3, new C5980n4(1, (AS) ((InterfaceC7329sT) obj6), interfaceC1367Nd13, (Context) obj7)), to3, 113246208, 116);
                    float f4 = 20;
                    AbstractC5285kH2.c(0, to3, ((Boolean) AbstractC4244g8.r(c9113zb12, f4, to3, interfaceC1367Nd13)).booleanValue());
                    AbstractC8216w03.a(to3, d.f(c9113zb12, f4));
                    if (z2) {
                        to3.b0(-1213004092);
                        FU2.a(0, to3);
                        to3.r(false);
                    } else {
                        to3.b0(-1212922500);
                        AbstractC5106jZ2.k(TZ2.b(), p13.g(R.string.settings_safety_autoreply_title, to3), null, p13.g(R.string.settings_safety_autoreply_subtitle, to3), 0L, null, false, "messages.autoreply", AbstractC1416Np2.o(1586304700, to3, new C8725y3((KU0) ((InterfaceC0439Ef0) obj9), 9)), to3, 113246208, 116);
                        to3.r(false);
                    }
                    AbstractC8216w03.a(to3, d.f(c9113zb12, f4));
                    AbstractC5106jZ2.i(M03.O(), p13.g(R.string.settings_safety_messages_groups_title, to3), p13.g(R.string.settings_safety_messages_groups_subtitle, to3), (InterfaceC0439Ef0) obj8, null, 0L, "page.wa_groups", to3, 1572864);
                    AbstractC8216w03.a(to3, d.f(c9113zb12, 24));
                }
                return c0589Fq2;
            case 4:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    String g5 = p13.g(R.string.settings_safety_screenlock_test_body, to4);
                    C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g5, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to4, 0, 0, 65530);
                    float f5 = X51.c;
                    AbstractC8216w03.a(to4, d.f(c9113zb12, f5));
                    InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) obj10;
                    String g6 = p13.g(((Boolean) interfaceC1367Nd14.getValue()).booleanValue() ? R.string.settings_safety_screenlock_testing : R.string.settings_safety_screenlock_test_button, to4);
                    if (((Boolean) interfaceC1367Nd14.getValue()).booleanValue() || !z2) {
                        f = 1.0f;
                        z = false;
                    } else {
                        f = 1.0f;
                        z = true;
                    }
                    OV0.a(g6, new C1509On((AS) ((InterfaceC7329sT) obj6), (InterfaceC1367Nd1) obj10, (InterfaceC1367Nd1) obj9, (Context) obj8, (InterfaceC1367Nd1) obj7), d.d(c9113zb12, f), null, z, 0L, to4, 384, 40);
                    C7512tC0 c7512tC0 = (C7512tC0) ((InterfaceC1367Nd1) obj9).getValue();
                    if (c7512tC0 != null) {
                        AbstractC8216w03.a(to4, d.f(c9113zb12, f5));
                        AbstractC5106jZ2.a(c7512tC0.b, null, c7512tC0.a ? EnumC2685Zv.N : EnumC2685Zv.P, to4, 0, 2);
                    }
                }
                return c0589Fq2;
            case 5:
                C7797uL c7797uL = (C7797uL) obj;
                TO to5 = (TO) obj2;
                int intValue2 = ((Number) obj3).intValue();
                if ((intValue2 & 14) == 0) {
                    intValue2 |= to5.g(c7797uL) ? 4 : 2;
                }
                if ((intValue2 & 91) == 18 && to5.F()) {
                    to5.V();
                    return c0589Fq2;
                }
                C2553Yo c2553Yo = C7363sb1.Y;
                C9113zb1 c9113zb13 = C9113zb1.b;
                InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) obj6;
                float f6 = 4;
                InterfaceC0216Cb1 q = a.q(interfaceC0439Ef02 != null ? androidx.compose.foundation.a.e(c9113zb13, false, null, null, interfaceC0439Ef02, 7) : c9113zb13, f6, 2, f6, 0.0f, 8);
                C8803yM1 b4 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to5, 48);
                int i13 = to5.P;
                InterfaceC3431ct1 n6 = to5.n();
                InterfaceC0216Cb1 h6 = CP0.h(to5, q);
                KO.f.getClass();
                C0995Jo0 c0995Jo02 = JO.b;
                boolean z5 = to5.a instanceof InterfaceC1693Qh;
                if (!z5) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to5.f0();
                if (to5.O) {
                    to5.m(c0995Jo02);
                } else {
                    to5.o0();
                }
                C6060nO c6060nO5 = JO.f;
                YQ2.c(to5, c6060nO5, b4);
                C6060nO c6060nO6 = JO.e;
                YQ2.c(to5, c6060nO6, n6);
                C6060nO c6060nO7 = JO.g;
                if (!to5.O) {
                    i = intValue2;
                    break;
                } else {
                    i = intValue2;
                }
                AbstractC4244g8.n(i13, to5, i13, c6060nO7);
                C6060nO c6060nO8 = JO.d;
                YQ2.c(to5, c6060nO8, h6);
                FG.c((C1854Rv0) obj10, 34, 12, false, false, 18, to5, 197040, 24);
                AbstractC8216w03.a(to5, d.p(c9113zb13, 10));
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                C7547tL a5 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to5, 0);
                int i14 = to5.P;
                InterfaceC3431ct1 n7 = to5.n();
                InterfaceC0216Cb1 h7 = CP0.h(to5, layoutWeightElement2);
                if (!z5) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to5.f0();
                if (to5.O) {
                    to5.m(c0995Jo02);
                } else {
                    to5.o0();
                }
                YQ2.c(to5, c6060nO5, a5);
                YQ2.c(to5, c6060nO6, n7);
                if (to5.O || !TX2.b(to5.Q(), Integer.valueOf(i14))) {
                    AbstractC4244g8.n(i14, to5, i14, c6060nO7);
                }
                YQ2.c(to5, c6060nO8, h7);
                AbstractC2020Tk2.b((String) obj8, null, AbstractC2772aG.d(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7562tO2.M(17.0f, C3370ce0.W, 0.0f), to5, 0, 0, 65530);
                to5.b0(-1207277899);
                String str = (String) obj9;
                if (str != null) {
                    AbstractC2020Tk2.b(str, null, AbstractC2772aG.e(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7562tO2.M(13.0f, C3370ce0.U, 0.0f), to5, 0, 0, 65530);
                }
                to5.r(false);
                to5.r(true);
                to5.b0(-966416830);
                if (interfaceC0439Ef02 != null) {
                    c9113zb1 = c9113zb13;
                    AbstractC0699Gs0.a(z2 ? M03.I() : M03.J(), null, d.l(c9113zb1, 22), AbstractC2772aG.e(), to5, 432, 0);
                } else {
                    c9113zb1 = c9113zb13;
                }
                to5.r(false);
                to5.r(true);
                if (!z2) {
                    return c0589Fq2;
                }
                AbstractC8216w03.a(to5, d.f(c9113zb1, 14));
                ((InterfaceC1063Kf0) obj7).i(c7797uL, to5, Integer.valueOf(i & 14));
                return c0589Fq2;
            case 6:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    to6.b0(-610722015);
                    EnumC2685Zv enumC2685Zv = EnumC2685Zv.O;
                    if (!z2) {
                        AbstractC5106jZ2.a(p13.g(R.string.settings_core_maya_driving_unlicensed, to6), null, enumC2685Zv, to6, 384, 2);
                        AbstractC8216w03.a(to6, d.f(c9113zb12, 10));
                    }
                    to6.r(false);
                    InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) obj10;
                    C6719q10 c6719q10 = (C6719q10) obj8;
                    AbstractC5106jZ2.l(p13.g(R.string.settings_core_maya_driving_toggle, to6), ((Boolean) interfaceC1367Nd15.getValue()).booleanValue() && z2, new C8036vI0(c6719q10, (Context) obj6, interfaceC1367Nd15, 25), null, null, this.P, "maya.driving", to6, 1572864, 24);
                    String g7 = p13.g(R.string.settings_core_maya_driving_limit, to6);
                    C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g7, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to6, 0, 0, 65530);
                    String h8 = IB0.h(c9113zb12, 12, to6, R.string.settings_core_maya_driving_reply_label, to6);
                    C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(h8, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to6, 0, 0, 65530);
                    float f7 = 6;
                    AbstractC8216w03.a(to6, d.f(c9113zb12, f7));
                    InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) obj9;
                    String str2 = (String) interfaceC1367Nd16.getValue();
                    C2895ak2 o = AbstractC5106jZ2.o(to6);
                    InterfaceC0216Cb1 d3 = d.d(c9113zb12, 1.0f);
                    to6.b0(-610680145);
                    Object Q5 = to6.Q();
                    InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) obj7;
                    if (Q5 == c0767Hj02) {
                        Q5 = new C5726m3(interfaceC1367Nd16, interfaceC1367Nd17, 13);
                        to6.l0(Q5);
                    }
                    to6.r(false);
                    AbstractC6028nG.i(str2, (InterfaceC0543Ff0) Q5, d3, false, false, null, null, TN.j, null, null, null, null, null, false, null, null, null, false, 0, 0, null, o, to6, 12583344, 0, 0, 2097016);
                    AbstractC5106jZ2.a(IB0.h(c9113zb12, f7, to6, R.string.settings_core_maya_driving_reply_note, to6), null, null, to6, 0, 6);
                    float f8 = 10;
                    AbstractC6357oZ2.f(((Boolean) AbstractC4244g8.i(c9113zb12, f8, to6, interfaceC1367Nd17)).booleanValue(), false, null, new GR0(c6719q10, interfaceC1367Nd16, interfaceC1367Nd17, 23), to6, 0, 6);
                    AbstractC5106jZ2.a(IB0.h(c9113zb12, f8, to6, R.string.settings_core_maya_driving_warn, to6), null, enumC2685Zv, to6, 384, 2);
                }
                return c0589Fq2;
            case 7:
                return c(obj, obj2, obj3);
            default:
                InterfaceC9053zM1 interfaceC9053zM12 = (InterfaceC9053zM1) obj;
                TO to7 = (TO) obj2;
                int intValue3 = ((Number) obj3).intValue();
                if ((intValue3 & 14) == 0) {
                    intValue3 |= to7.g(interfaceC9053zM12) ? 4 : 2;
                }
                if ((intValue3 & 91) == 18 && to7.F()) {
                    to7.V();
                } else {
                    to7.b0(-410325544);
                    C7482t42 c7482t42 = (C7482t42) obj8;
                    if (c7482t42.b() && !c7482t42.a()) {
                        to7.b0(-410320749);
                        C3299cM1 c3299cM1 = (C3299cM1) obj7;
                        if (!(c3299cM1 != null && c3299cM1.c())) {
                            AbstractC5833mT2.b(interfaceC9053zM12, AbstractC9086zU2.e(), p13.g(R.string.toolsui_snakes_roll_for_me, to7), new EA((AS) ((InterfaceC7329sT) obj6), i2), z2 && !c7482t42.q, AbstractC2018Tk0.v, to7, (intValue3 & 14) | 196608, 0);
                        }
                        to7.r(false);
                        C1854Rv0 u2 = M03.u();
                        String g8 = p13.g(R.string.toolsui_snakes_room_resign, to7);
                        to7.b0(-410308688);
                        Object Q6 = to7.Q();
                        if (Q6 == c0767Hj02) {
                            Q6 = new C6348oX1((InterfaceC1367Nd1) obj10, 9);
                            to7.l0(Q6);
                        }
                        to7.r(false);
                        AbstractC5833mT2.b(interfaceC9053zM12, u2, g8, (InterfaceC0439Ef0) Q6, false, AbstractC2018Tk0.w, to7, (intValue3 & 14) | 199680, 8);
                    }
                    to7.r(false);
                    C1854Rv0 p = M03.p();
                    String g9 = p13.g(R.string.toolsui_proom_act_chat, to7);
                    to7.b0(-410303893);
                    Object Q7 = to7.Q();
                    if (Q7 == c0767Hj02) {
                        Q7 = new C6348oX1((InterfaceC1367Nd1) obj9, 10);
                        to7.l0(Q7);
                    }
                    to7.r(false);
                    AbstractC5833mT2.b(interfaceC9053zM12, p, g9, (InterfaceC0439Ef0) Q7, false, null, to7, (intValue3 & 14) | 3072, 24);
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5258kB(C7482t42 c7482t42, C3299cM1 c3299cM1, boolean z, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(3);
        this.Q = c7482t42;
        this.S = c3299cM1;
        this.P = z;
        this.R = as;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5258kB(String str, boolean z, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(3);
        this.Q = str;
        this.P = z;
        this.R = as;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = interfaceC1367Nd13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5258kB(List list, boolean z, LinkedHashMap linkedHashMap, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context) {
        super(3);
        this.Q = list;
        this.P = z;
        this.R = linkedHashMap;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
        this.S = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5258kB(boolean z, KU0 ku0, InterfaceC1367Nd1 interfaceC1367Nd1, AS as, Context context, KU0 ku02) {
        super(3);
        this.P = z;
        this.Q = ku0;
        this.T = interfaceC1367Nd1;
        this.R = as;
        this.S = context;
        this.U = ku02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5258kB(boolean z, InterfaceC1367Nd1 interfaceC1367Nd1, AS as, InterfaceC1367Nd1 interfaceC1367Nd12, Context context, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(3);
        this.P = z;
        this.T = interfaceC1367Nd1;
        this.R = as;
        this.U = interfaceC1367Nd12;
        this.Q = context;
        this.S = interfaceC1367Nd13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5258kB(boolean z, InterfaceC1367Nd1 interfaceC1367Nd1, C6719q10 c6719q10, Context context, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(3);
        this.P = z;
        this.T = interfaceC1367Nd1;
        this.Q = c6719q10;
        this.R = context;
        this.U = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5258kB(boolean z, C6986r52 c6986r52, KU0 ku0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C8610xa2 c8610xa2) {
        super(3);
        this.P = z;
        this.Q = c6986r52;
        this.R = ku0;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
        this.S = c8610xa2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5258kB(boolean z, String str, String str2, C9015zD c9015zD, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02) {
        super(3);
        this.P = z;
        this.Q = str;
        this.R = str2;
        this.S = c9015zD;
        this.T = interfaceC0439Ef0;
        this.U = interfaceC0439Ef02;
    }
}
