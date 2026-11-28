package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class E41 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ UG1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E41(UG1 ug1, int i) {
        super(1);
        this.O = i;
        this.P = ug1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                this.P.N = (String) obj;
                return C0589Fq2.a;
            case 1:
                KA1 ka1 = (KA1) obj;
                UG1 ug1 = this.P;
                Object obj2 = ug1.N;
                if (obj2 == null && ka1.c0) {
                    ug1.N = ka1;
                } else if (obj2 != null && ka1.b0 && ka1.c0) {
                    ug1.N = ka1;
                }
                return Boolean.TRUE;
            case 2:
                KA1 ka12 = (KA1) obj;
                EnumC2660Zo2 enumC2660Zo2 = EnumC2660Zo2.N;
                if (!ka12.c0) {
                    return enumC2660Zo2;
                }
                this.P.N = ka12;
                return ka12.b0 ? EnumC2660Zo2.O : enumC2660Zo2;
            case 3:
                KA1 ka13 = (KA1) obj;
                if (ka13.b0 && ka13.c0) {
                    this.P.N = ka13;
                }
                return Boolean.TRUE;
            default:
                C6525pF0 c6525pF0 = ((C3166bp2) ((InterfaceC2915ap2) obj)).a0;
                UG1 ug12 = this.P;
                List list = (List) ug12.N;
                if (list != null) {
                    list.add(c6525pF0);
                } else {
                    list = TK.o(c6525pF0);
                }
                ug12.N = list;
                return EnumC2660Zo2.O;
        }
    }
}
