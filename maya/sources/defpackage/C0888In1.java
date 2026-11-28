package defpackage;

import java.util.List;

/* renamed from: In1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0888In1 extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ List O;
    public final /* synthetic */ EnumC0576Fn1 P;
    public final /* synthetic */ EnumC1719Qn1 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ C0795Hq0 T;
    public final /* synthetic */ InterfaceC0543Ff0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0888In1(List list, EnumC0576Fn1 enumC0576Fn1, EnumC1719Qn1 enumC1719Qn1, long j, long j2, C0795Hq0 c0795Hq0, F3 f3) {
        super(4);
        this.O = list;
        this.P = enumC0576Fn1;
        this.Q = enumC1719Qn1;
        this.R = j;
        this.S = j2;
        this.T = c0795Hq0;
        this.U = f3;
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
            EnumC0576Fn1 enumC0576Fn1 = (EnumC0576Fn1) this.O.get(intValue);
            to.b0(802739727);
            boolean z = enumC0576Fn1 == this.P;
            to.b0(-1913759158);
            Object obj6 = this.U;
            boolean g = to.g(obj6) | to.g(enumC0576Fn1);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                Q = new C5982n41(12, (F3) obj6, enumC0576Fn1);
                to.l0(Q);
            }
            to.r(false);
            AbstractC1303Mn1.h(enumC0576Fn1, z, this.Q, this.R, this.S, this.T, (InterfaceC0439Ef0) Q, to, 0);
            to.r(false);
        }
        return C0589Fq2.a;
    }
}
