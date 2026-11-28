package defpackage;

/* renamed from: vE0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8020vE0 extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1063Kf0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8020vE0(InterfaceC1063Kf0 interfaceC1063Kf0, int i) {
        super(4);
        this.O = i;
        this.P = interfaceC1063Kf0;
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.O) {
            case 0:
                C9020zE0 c9020zE0 = (C9020zE0) obj;
                ((Number) obj2).intValue();
                TO to = (TO) obj3;
                int intValue = ((Number) obj4).intValue();
                if ((intValue & 6) == 0) {
                    intValue |= to.g(c9020zE0) ? 4 : 2;
                }
                if ((intValue & 131) == 130 && to.F()) {
                    to.V();
                } else {
                    this.P.i(c9020zE0, to, Integer.valueOf(intValue & 14));
                }
                return C0589Fq2.a;
            default:
                TE0 te0 = (TE0) obj;
                ((Number) obj2).intValue();
                TO to2 = (TO) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= to2.g(te0) ? 4 : 2;
                }
                if ((intValue2 & 131) == 130 && to2.F()) {
                    to2.V();
                } else {
                    this.P.i(te0, to2, Integer.valueOf(intValue2 & 14));
                }
                return C0589Fq2.a;
        }
    }
}
