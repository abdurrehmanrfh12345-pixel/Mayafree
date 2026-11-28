package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import com.getmaya.android.R;

/* renamed from: ku0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5439ku0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ InterfaceC0439Ef0 S;
    public final /* synthetic */ InterfaceC0439Ef0 T;
    public final /* synthetic */ C5188ju0 U;
    public final /* synthetic */ InterfaceC0543Ff0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5439ku0(boolean z, C6189nu0 c6189nu0, boolean z2, C6189nu0 c6189nu02, InterfaceC0439Ef0 interfaceC0439Ef0, C7738u60 c7738u60, C5188ju0 c5188ju0, C5939mu0 c5939mu0) {
        super(3);
        this.O = z;
        this.P = c6189nu0;
        this.Q = z2;
        this.R = c6189nu02;
        this.S = interfaceC0439Ef0;
        this.T = c7738u60;
        this.U = c5188ju0;
        this.V = c5939mu0;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String str;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 n = a.n(C9113zb1.b, 12, 8);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i = to.P;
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
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, b);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n2);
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
            InterfaceC3431ct1 n3 = to.n();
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
            YQ2.c(to, c6060nO2, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            String g = p13.g(R.string.settings_voice_common_unnamed, to);
            String g2 = p13.g(R.string.settings_voice_images_no_base_url, to);
            C5188ju0 c5188ju0 = this.U;
            String str2 = c5188ju0.b;
            if (!AbstractC2396Xa2.p(str2)) {
                g = str2;
            }
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 0, 0, 65530);
            String str3 = c5188ju0.c;
            if (TX2.b(str3, "pollinations")) {
                str = "Pollinations";
            } else if (TX2.b(str3, "gemini")) {
                str = "Google";
            } else if (TX2.b(str3, "nvidia")) {
                str = "NVIDIA NIM";
            } else {
                String X = AbstractC1564Pa2.X("https://", c5188ju0.d);
                if (!AbstractC2396Xa2.p(X)) {
                    g2 = X;
                }
                str = g2;
            }
            String str4 = str + "  ·  " + c5188ju0.a();
            c1589Ph.a();
            AbstractC2020Tk2.b(str4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, 0, 0, 65530);
            to.r(true);
            AbstractC4590hV2.f("↑", this.O, this.P, to, 6);
            AbstractC4590hV2.f("↓", this.Q, this.R, to, 6);
            AbstractC4590hV2.f(p13.g(R.string.settings_voice_images_edit, to), true, this.S, to, 48);
            AbstractC4590hV2.f(p13.g(R.string.settings_voice_common_delete, to), true, this.T, to, 48);
            c1589Ph.a();
            long j = C1589Ph.c().k;
            c1589Ph.a();
            AbstractC6028nG.h(c5188ju0.g, this.V, null, null, false, AbstractC5285kH2.e(j, ZK.b(0.4f, C1589Ph.c().k), 0L, 0L, 0L, 0L, to, 65532), null, to, 0, 92);
            to.r(true);
        }
        return C0589Fq2.a;
    }
}
