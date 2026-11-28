package defpackage;

import java.util.Set;

/* loaded from: classes.dex */
public final class VB extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0543Ff0 P;
    public final /* synthetic */ Set Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VB(I i, Set set, int i2) {
        super(1);
        this.O = i2;
        this.P = i;
        this.Q = set;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                Set set = this.Q;
                return YT1.b((I) this.P, set, (C7158rm2) obj);
            default:
                Set set2 = this.Q;
                return YT1.b((I) this.P, set2, (C7158rm2) obj);
        }
    }
}
