package defpackage;

import android.content.Context;
import java.util.List;

/* loaded from: classes.dex */
public final class UC extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ long P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UC(long j, Context context) {
        super(4);
        this.P = j;
        this.Q = context;
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.O) {
            case 0:
                int intValue = ((Number) obj2).intValue();
                TO to = (TO) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 112) == 0) {
                    intValue2 |= to.e(intValue) ? 32 : 16;
                }
                if ((intValue2 & 721) == 144 && to.F()) {
                    to.V();
                } else {
                    QC qc = (QC) ((List) this.Q).get(intValue);
                    boolean z = qc.a;
                    AbstractC6107nZ2.b(z, qc.b, this.P, null, z && !qc.c, null, to, 0, 40);
                }
                return C0589Fq2.a;
            default:
                ((Number) obj4).intValue();
                AbstractC6691pu2.a(this.P, new Q7((Context) this.Q, 8), (TO) obj3, 0);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UC(List list, long j) {
        super(4);
        this.Q = list;
        this.P = j;
    }
}
