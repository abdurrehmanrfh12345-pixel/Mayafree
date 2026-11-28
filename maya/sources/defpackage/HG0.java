package defpackage;

import android.content.Context;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes.dex */
public final class HG0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 2;
    public final /* synthetic */ long P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HG0(InterfaceC0439Ef0 interfaceC0439Ef0, long j, TG1 tg1, TG1 tg12, QG1 qg1) {
        super(2);
        this.T = interfaceC0439Ef0;
        this.P = j;
        this.R = tg1;
        this.S = tg12;
        this.Q = qg1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        VF0 vf0;
        long j;
        ZF0 zf0;
        VF0 vf02;
        boolean z;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    C2449Xo c2449Xo = C7363sb1.c0;
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo, to, 48);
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
                    float f = X51.a;
                    C2525Yh g = AbstractC3385ci.g(f);
                    C2553Yo c2553Yo = C7363sb1.X;
                    C8803yM1 b = AbstractC8553xM1.b(g, c2553Yo, to, 6);
                    int i2 = to.P;
                    InterfaceC3431ct1 n2 = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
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
                    YQ2.c(to, c6060nO, b);
                    YQ2.c(to, c6060nO2, n2);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to, i2, c6060nO3);
                    }
                    YQ2.c(to, c6060nO4, h2);
                    Context context = (Context) this.S;
                    VF0 vf03 = (VF0) this.R;
                    RX2.c(new C4224g3((Object) context, (Object) vf03, (InterfaceC0439Ef0) this.T, 23), null, false, null, null, null, null, null, null, AbstractC5306kN.d, to, 805306368, 510);
                    to.b0(1974649948);
                    if (!AbstractC2396Xa2.p(vf03.d)) {
                        vf0 = vf03;
                        RX2.c(new B80(13, context, vf03), null, false, null, null, null, null, null, null, AbstractC5306kN.e, to, 805306368, 510);
                    } else {
                        vf0 = vf03;
                    }
                    to.r(false);
                    to.r(true);
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(f), c2553Yo, to, 6);
                    int i3 = to.P;
                    InterfaceC3431ct1 n3 = to.n();
                    InterfaceC0216Cb1 h3 = CP0.h(to, c9113zb1);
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
                    YQ2.c(to, c6060nO, b2);
                    YQ2.c(to, c6060nO2, n3);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                        AbstractC4244g8.n(i3, to, i3, c6060nO3);
                    }
                    YQ2.c(to, c6060nO4, h3);
                    Map map = SG0.a;
                    VF0 vf04 = vf0;
                    ZF0 zf02 = vf04.k;
                    ZF0 zf03 = (ZF0) map.get(zf02);
                    to.b0(1974670327);
                    InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.Q;
                    long j2 = this.P;
                    if (zf03 == null) {
                        j = j2;
                        zf0 = zf02;
                        vf02 = vf04;
                        z = false;
                    } else {
                        FG0 fg0 = new FG0(zf03, (A1) interfaceC0543Ff0, j2, vf04, 0);
                        C5802mM o = AbstractC1416Np2.o(249945983, to, new I4(zf03, 13));
                        j = j2;
                        zf0 = zf02;
                        vf02 = vf04;
                        z = false;
                        RX2.c(fg0, null, false, null, null, null, null, null, null, o, to, 805306368, 510);
                    }
                    to.r(z);
                    if (zf0.a()) {
                        to.b0(1085807713);
                        RX2.c(new GG0((A1) interfaceC0543Ff0, j, vf02, 2), null, false, null, null, null, null, null, null, AbstractC5306kN.h, to, 805306368, 510);
                        to.r(z);
                    } else {
                        to.b0(1085524993);
                        A1 a1 = (A1) interfaceC0543Ff0;
                        long j3 = j;
                        VF0 vf05 = vf02;
                        RX2.c(new GG0(a1, j3, vf05, 0), null, false, null, null, null, null, null, null, AbstractC5306kN.f, to, 805306368, 510);
                        RX2.c(new GG0(a1, j3, vf05, 1), null, false, null, null, null, null, null, null, AbstractC5306kN.g, to, 805306368, 510);
                        to.r(z);
                    }
                    to.r(true);
                    to.r(true);
                }
                return C0589Fq2.a;
            case 1:
                byte[] bArr = (byte[]) obj;
                int intValue = ((Number) obj2).intValue();
                TG1 tg1 = (TG1) this.R;
                if (tg1.N < 0) {
                    tg1.N = System.currentTimeMillis() - this.P;
                }
                ((TG1) this.S).N += intValue;
                C8206vy2 c8206vy2 = (C8206vy2) this.T;
                byte[] b3 = c8206vy2 != null ? c8206vy2.b(intValue, bArr) : Arrays.copyOf(bArr, intValue);
                if (!(b3.length == 0)) {
                    ((InterfaceC0543Ff0) this.Q).l(b3);
                }
                return Boolean.TRUE;
            default:
                int intValue2 = ((Number) obj2).intValue();
                long longValue = ((Number) ((InterfaceC0439Ef0) this.T).a()).longValue() - this.P;
                TG1 tg12 = (TG1) this.R;
                if (tg12.N < 0) {
                    tg12.N = longValue;
                }
                ((TG1) this.S).N += intValue2;
                boolean z3 = true;
                if (longValue > 15000) {
                    ((QG1) this.Q).N = true;
                    z3 = false;
                }
                return Boolean.valueOf(z3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HG0(VF0 vf0, Context context, InterfaceC0439Ef0 interfaceC0439Ef0, A1 a1, long j) {
        super(2);
        this.R = vf0;
        this.S = context;
        this.T = interfaceC0439Ef0;
        this.Q = a1;
        this.P = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HG0(TG1 tg1, long j, TG1 tg12, C8206vy2 c8206vy2, InterfaceC0543Ff0 interfaceC0543Ff0) {
        super(2);
        this.R = tg1;
        this.P = j;
        this.S = tg12;
        this.T = c8206vy2;
        this.Q = interfaceC0543Ff0;
    }
}
