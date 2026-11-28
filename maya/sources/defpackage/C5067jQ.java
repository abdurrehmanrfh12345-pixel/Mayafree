package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: jQ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5067jQ extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC7329sT V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5067jQ(YP yp, ZP zp, WP wp, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, AS as, Context context, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16) {
        super(3);
        this.X = yp;
        this.Y = zp;
        this.Z = wp;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
        this.S = interfaceC1367Nd14;
        this.V = as;
        this.W = context;
        this.a0 = interfaceC0439Ef0;
        this.T = interfaceC1367Nd15;
        this.U = interfaceC1367Nd16;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        long j;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    InterfaceC0216Cb1 q = a.q(a.o(XT2.c(FY2.e(XT2.b(d.d(c9113zb1, 1.0f)), FY2.d(0, to, 0, 1))), X51.e, 0.0f, 2), 0.0f, 0.0f, 0.0f, X51.g, 7);
                    C3841eW2 c3841eW2 = AbstractC3385ci.c;
                    C2449Xo c2449Xo = C7363sb1.a0;
                    C7547tL a = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
                    int i = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, q);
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
                    YP yp = (YP) this.X;
                    G03.c(yp, 48, to, 56, 0);
                    AbstractC8216w03.a(to, d.p(c9113zb1, X51.c));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                    C7547tL a2 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
                    int i3 = to.P;
                    InterfaceC3431ct1 n3 = to.n();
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
                    YQ2.c(to, c6060nO, a2);
                    YQ2.c(to, c6060nO2, n3);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                        AbstractC4244g8.n(i3, to, i3, c6060nO3);
                    }
                    YQ2.c(to, c6060nO4, h3);
                    C6655pl2 E = C1779Rc1.E();
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(yp.b, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, E, to, 0, 0, 65530);
                    ZP zp = (ZP) this.Y;
                    String str = zp.c;
                    if (str == null) {
                        str = yp.e;
                    }
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    boolean z2 = zp.b;
                    if (z2) {
                        c1589Ph.a();
                        j = C1589Ph.c().n;
                    } else {
                        c1589Ph.a();
                        j = C1589Ph.c().q;
                    }
                    AbstractC2020Tk2.b(str, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                    to.r(true);
                    to.r(true);
                    String g = AT0.g(c9113zb1, X51.f, to, R.string.shell_conn_what_maya_can_do, to);
                    C6655pl2 B = C1779Rc1.B();
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to, 0, 0, 65530);
                    float f = X51.b;
                    AbstractC8216w03.a(to, d.f(c9113zb1, f));
                    HR2.b(null, null, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(-1913427743, to, new C4567hQ(yp, 0)), to, 12582912, 127);
                    AbstractC8216w03.a(to, d.f(c9113zb1, X51.d));
                    AbstractC5106jZ2.a(yp.g, null, EnumC2685Zv.N, to, 384, 2);
                    to.b0(-1611440892);
                    String str2 = yp.l;
                    if (str2 != null) {
                        AbstractC8216w03.a(to, d.f(c9113zb1, f));
                        AbstractC5106jZ2.a(str2, null, EnumC2685Zv.O, to, 384, 2);
                    }
                    to.r(false);
                    C0767Hj0 c0767Hj0 = OO.a;
                    WP wp = (WP) this.Z;
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
                    InterfaceC1367Nd1 interfaceC1367Nd12 = this.S;
                    InterfaceC7329sT interfaceC7329sT = this.V;
                    Context context = this.W;
                    InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.a0;
                    if (z2) {
                        to.b0(1585164001);
                        boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
                        InterfaceC1367Nd1 interfaceC1367Nd13 = this.Q;
                        boolean booleanValue2 = ((Boolean) interfaceC1367Nd13.getValue()).booleanValue();
                        InterfaceC1367Nd1 interfaceC1367Nd14 = this.R;
                        String str3 = (String) interfaceC1367Nd14.getValue();
                        String str4 = (String) interfaceC1367Nd12.getValue();
                        String f2 = wp.f(yp.a, "chat_name");
                        C4316gQ c4316gQ = new C4316gQ((AS) interfaceC7329sT, wp, yp, interfaceC1367Nd1, interfaceC1367Nd12, interfaceC1367Nd14, context, 1);
                        C3564dQ c3564dQ = new C3564dQ(wp, yp, context, interfaceC0439Ef0, interfaceC1367Nd12, 1);
                        to.b0(-1611372030);
                        Object Q = to.Q();
                        if (Q == c0767Hj0) {
                            Q = new XH(interfaceC1367Nd13, 5);
                            to.l0(Q);
                        }
                        to.r(false);
                        G03.g(yp, zp, booleanValue, booleanValue2, str3, str4, f2, c4316gQ, c3564dQ, (InterfaceC0439Ef0) Q, new C4224g3((Object) wp, (Object) yp, interfaceC0439Ef0, 15), to, 805306440, 0);
                        to.r(false);
                    } else {
                        to.b0(1587469905);
                        boolean booleanValue3 = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
                        InterfaceC1367Nd1 interfaceC1367Nd15 = this.T;
                        JP jp = (JP) interfaceC1367Nd15.getValue();
                        String str5 = (String) interfaceC1367Nd12.getValue();
                        InterfaceC1367Nd1 interfaceC1367Nd16 = this.U;
                        String str6 = (String) interfaceC1367Nd16.getValue();
                        to.b0(-1611353734);
                        Object Q2 = to.Q();
                        if (Q2 == c0767Hj0) {
                            Q2 = new C6975r3(interfaceC1367Nd16, 21);
                            to.l0(Q2);
                        }
                        to.r(false);
                        AS as = (AS) interfaceC7329sT;
                        G03.h(yp, booleanValue3, jp, str5, str6, (InterfaceC0543Ff0) Q2, new D1(21, yp, context), new C3564dQ(wp, yp, context, interfaceC0439Ef0, interfaceC1367Nd12, 0), new C1585Pg(as, wp, yp, interfaceC1367Nd1, interfaceC1367Nd12, context, interfaceC1367Nd15, interfaceC0439Ef0), new C4316gQ(as, wp, yp, interfaceC1367Nd1, interfaceC1367Nd12, interfaceC1367Nd16, interfaceC0439Ef0, 0), to, 196616);
                        to.r(false);
                    }
                    to.r(true);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else if (((Boolean) this.P.getValue()).booleanValue()) {
                    L20 b2 = AbstractC6563pO2.b(this.Q, this.R, this.S, this.T, this.U, (InterfaceC1367Nd1) this.X);
                    K20 d = AbstractC5313kO2.d((String) this.Q.getValue());
                    AbstractC5106jZ2.k(M03.H(), p13.g(R.string.settings_safety_email_send_as_title, to2), null, b2.b() ? AT0.f(to2, -1126126452, R.string.settings_safety_email_status_ready, to2, false) : AT0.f(to2, -1126123986, R.string.settings_safety_email_status_not_set, to2, false), 0L, null, false, "email.send_as", AbstractC1416Np2.o(-74008194, to2, new U20(d, this.Q, (InterfaceC1367Nd1) this.Y, (N20) this.Z, this.P, this.R, this.S, this.T, this.U, (InterfaceC1367Nd1) this.X, b2, (InterfaceC1367Nd1) this.a0, (AS) this.V, this.W)), to2, 113246208, 116);
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    float f3 = 16;
                    AbstractC8216w03.a(to2, d.f(c9113zb12, f3));
                    AbstractC5106jZ2.k(MN2.b(), p13.g(R.string.settings_safety_email_signature_title, to2), null, p13.g(R.string.settings_safety_email_signature_subtitle, to2), 0L, null, false, "email.signature", AbstractC1416Np2.o(1418916341, to2, new C6480p4((N20) this.Z, (InterfaceC1367Nd1) this.X, this.P, this.Q, this.R, this.S, this.T, this.U)), to2, 113246208, 116);
                    AbstractC8216w03.a(to2, d.f(c9113zb12, f3));
                    AbstractC5106jZ2.k(M03.j(), p13.g(R.string.settings_safety_email_server_title, to2), null, p13.g(R.string.settings_safety_email_server_subtitle, to2), 0L, null, false, "email.server", AbstractC1416Np2.o(2142206774, to2, new V4(d, this.Q, this.T, (InterfaceC1367Nd1) this.Y, (N20) this.Z, this.P, this.R, this.S, this.U, (InterfaceC1367Nd1) this.X)), to2, 113246208, 116);
                    AbstractC8216w03.a(to2, d.f(c9113zb12, 24));
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5067jQ(AS as, N20 n20, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, Context context) {
        super(3);
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
        this.S = interfaceC1367Nd14;
        this.T = interfaceC1367Nd15;
        this.U = interfaceC1367Nd16;
        this.X = interfaceC1367Nd17;
        this.Y = interfaceC1367Nd18;
        this.Z = n20;
        this.a0 = interfaceC1367Nd19;
        this.V = as;
        this.W = context;
    }
}
