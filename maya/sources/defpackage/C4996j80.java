package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: j80, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4996j80 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4996j80(String str, int i) {
        super(3);
        this.O = i;
        this.P = str;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    to.b0(859908614);
                    String str = this.P;
                    if (str == null) {
                        str = p13.g(R.string.settings_safety_lock_use_pin, to);
                    }
                    to.r(false);
                    AbstractC2020Tk2.b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC2020Tk2.b(this.P, null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.G, to2, 0, 1572864, 65530);
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    AbstractC8582xT2.b(this.P, (C6655pl2) to3.l(AbstractC2020Tk2.a), ((ZK) to3.l(AbstractC6072nR.a)).a, null, 0, 0L, to3, 0, 56);
                }
                return C0589Fq2.a;
            case 3:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    AbstractC2020Tk2.b(this.P, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to4, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 4:
                TO to5 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to5.F()) {
                    to5.V();
                } else {
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(this.P, null, C1589Ph.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, to5, 0, 3456, 118778);
                }
                return C0589Fq2.a;
            case 5:
                TO to6 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to6.F()) {
                    to6.V();
                } else {
                    AbstractC2020Tk2.b(this.P, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.T.y(), to6, 0, 0, 65534);
                }
                return C0589Fq2.a;
            case 6:
                TO to7 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to7.F()) {
                    to7.V();
                } else {
                    AbstractC2020Tk2.b(this.P, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.T.y(), to7, 0, 0, 65534);
                }
                return C0589Fq2.a;
            default:
                TO to8 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to8.F()) {
                    to8.V();
                } else {
                    InterfaceC0216Cb1 d = d.d(C9113zb1.b, 1.0f);
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.h(10), C7363sb1.Y, to8, 54);
                    int i = to8.P;
                    InterfaceC3431ct1 n = to8.n();
                    InterfaceC0216Cb1 h = CP0.h(to8, d);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to8.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to8.f0();
                    if (to8.O) {
                        to8.m(c0995Jo0);
                    } else {
                        to8.o0();
                    }
                    YQ2.c(to8, JO.f, b);
                    YQ2.c(to8, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to8.O || !TX2.b(to8.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to8, i, c6060nO);
                    }
                    YQ2.c(to8, JO.d, h);
                    AbstractC5833mT2.o(null, to8, 0);
                    AbstractC2020Tk2.b(this.P, null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.a0, to8, 0, 1572864, 65530);
                    to8.r(true);
                }
                return C0589Fq2.a;
        }
    }
}
