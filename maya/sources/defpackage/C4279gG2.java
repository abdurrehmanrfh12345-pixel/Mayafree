package defpackage;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* renamed from: gG2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4279gG2 extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ List O;
    public final /* synthetic */ long P;
    public final /* synthetic */ SimpleDateFormat Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4279gG2(List list, long j, SimpleDateFormat simpleDateFormat, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(4);
        this.O = list;
        this.P = j;
        this.Q = simpleDateFormat;
        this.R = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        Object obj5 = (TE0) obj;
        int intValue = ((Number) obj2).intValue();
        TO to = (TO) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i = (to.g(obj5) ? 4 : 2) | intValue2;
        } else {
            i = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i |= to.e(intValue) ? 32 : 16;
        }
        if ((i & 147) == 146 && to.F()) {
            to.V();
        } else {
            C1727Qp1 c1727Qp1 = (C1727Qp1) this.O.get(intValue);
            to.b0(-1092367860);
            C4686ht2 c4686ht2 = (C4686ht2) c1727Qp1.N;
            int intValue3 = ((Number) c1727Qp1.O).intValue();
            String format = this.Q.format(new Date(c4686ht2.e));
            to.b0(-35235813);
            boolean g = to.g(c4686ht2);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                Q = new VZ1(22, c4686ht2, this.R);
                to.l0(Q);
            }
            to.r(false);
            AbstractC2127Ul1.d(c4686ht2, intValue3, this.P, format, (InterfaceC0439Ef0) Q, to, 0);
            to.r(false);
        }
        return C0589Fq2.a;
    }
}
