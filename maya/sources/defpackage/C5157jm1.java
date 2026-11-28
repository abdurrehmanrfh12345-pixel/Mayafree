package defpackage;

import androidx.compose.foundation.layout.d;
import java.util.List;

/* renamed from: jm1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5157jm1 extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5157jm1(int i, List list) {
        super(4);
        this.O = i;
        this.P = list;
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3;
        switch (this.O) {
            case 0:
                TE0 te0 = (TE0) obj;
                int intValue = ((Number) obj2).intValue();
                TO to = (TO) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i = (to.g(te0) ? 4 : 2) | intValue2;
                } else {
                    i = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i |= to.e(intValue) ? 32 : 16;
                }
                if ((i & 147) == 146 && to.F()) {
                    to.V();
                } else {
                    String str = (String) this.P.get(intValue);
                    to.b0(-1094864168);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(str, d.d(C9113zb1.b, 1.0f), C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 48, 0, 65528);
                    to.r(false);
                }
                return C0589Fq2.a;
            case 1:
                C9020zE0 c9020zE0 = (C9020zE0) obj;
                int intValue3 = ((Number) obj2).intValue();
                TO to2 = (TO) obj3;
                int intValue4 = ((Number) obj4).intValue();
                if ((intValue4 & 6) == 0) {
                    i2 = (to2.g(c9020zE0) ? 4 : 2) | intValue4;
                } else {
                    i2 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i2 |= to2.e(intValue3) ? 32 : 16;
                }
                if ((i2 & 147) == 146 && to2.F()) {
                    to2.V();
                } else {
                    long longValue = ((Number) this.P.get(intValue3)).longValue();
                    to2.b0(-2088678300);
                    OR2.c(longValue, to2, 0);
                    to2.r(false);
                }
                return C0589Fq2.a;
            default:
                TE0 te02 = (TE0) obj;
                int intValue5 = ((Number) obj2).intValue();
                TO to3 = (TO) obj3;
                int intValue6 = ((Number) obj4).intValue();
                if ((intValue6 & 6) == 0) {
                    i3 = (to3.g(te02) ? 4 : 2) | intValue6;
                } else {
                    i3 = intValue6;
                }
                if ((intValue6 & 48) == 0) {
                    i3 |= to3.e(intValue5) ? 32 : 16;
                }
                if ((i3 & 147) == 146 && to3.F()) {
                    to3.V();
                } else {
                    LY ly = (LY) this.P.get(intValue5);
                    to3.b0(-1499255457);
                    AbstractC5333kT2.b(ly.c, YS2.d(ly.d, to3), ly.b, null, to3, 0);
                    to3.r(false);
                }
                return C0589Fq2.a;
        }
    }
}
