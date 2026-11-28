package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Iterator;

/* renamed from: j62, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4990j62 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ C3737e62 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4990j62(int i, InterfaceC1367Nd1 interfaceC1367Nd1, C3737e62 c3737e62) {
        super(3);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.Q = c3737e62;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        int i = 8;
        int i2 = 1;
        C9113zb1 c9113zb1 = C9113zb1.b;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C3737e62 c3737e62 = this.Q;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    AbstractC5106jZ2.a(p13.g(R.string.settings_safety_social_handle_callout, to), null, EnumC2685Zv.N, to, 384, 2);
                    AbstractC8216w03.a(to, d.f(c9113zb1, 10));
                    AbstractC6028nG.i((String) interfaceC1367Nd1.getValue(), new C4741i62(0, interfaceC1367Nd1, c3737e62), d.d(c9113zb1, 1.0f), false, false, null, null, ZN.a, null, null, null, null, null, false, null, null, null, true, 0, 0, null, AbstractC5106jZ2.o(to), to, 12583296, 12582912, 0, 1965944);
                }
                return c0589Fq2;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    Iterator it = EnumC7197rw1.T.iterator();
                    while (it.hasNext()) {
                        EnumC7197rw1 enumC7197rw1 = (EnumC7197rw1) it.next();
                        boolean b = TX2.b((String) interfaceC1367Nd1.getValue(), enumC7197rw1.name());
                        GR0 gr0 = new GR0(enumC7197rw1, c3737e62, interfaceC1367Nd1, 29);
                        C5802mM o = AbstractC1416Np2.o(1182406889, to2, new RM1(enumC7197rw1, i));
                        float f = AbstractC2186Va0.a;
                        C1589Ph c1589Ph = C1589Ph.a;
                        c1589Ph.a();
                        long j = C1589Ph.c().k;
                        c1589Ph.a();
                        AbstractC6028nG.d(b, gr0, o, null, false, null, null, null, AbstractC2186Va0.a(0L, 0L, j, C1589Ph.c().p, to2, 3455), null, null, null, to2, 384, 0, 3832);
                    }
                }
                return c0589Fq2;
            case 2:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    AbstractC6617pc0.a(null, AbstractC3385ci.g(8), null, 0, 0, null, AbstractC1416Np2.o(-709526740, to3, new C4990j62(i2, interfaceC1367Nd1, c3737e62)), to3, 1572912, 61);
                }
                return c0589Fq2;
            default:
                TO to4 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to4.F()) {
                    to4.V();
                } else {
                    AbstractC6028nG.i((String) interfaceC1367Nd1.getValue(), new C4741i62(1, interfaceC1367Nd1, c3737e62), d.d(c9113zb1, 1.0f), false, false, null, null, ZN.b, null, null, null, null, null, false, null, null, null, true, 0, 0, null, AbstractC5106jZ2.o(to4), to4, 12583296, 12582912, 0, 1965944);
                }
                return c0589Fq2;
        }
    }
}
