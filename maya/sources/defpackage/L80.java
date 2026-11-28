package defpackage;

import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class L80 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ C7996v80 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ C2663Zp1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L80(C7996v80 c7996v80, InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp1) {
        super(1);
        this.P = c7996v80;
        this.Q = interfaceC1367Nd1;
        this.R = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C7996v80 c7996v80 = this.P;
                C2663Zp1 c2663Zp1 = this.R;
                if (booleanValue) {
                    AbstractC4244g8.p(c7996v80.a, "liveness", true);
                    HP2.d(c2663Zp1.h() + 1, c2663Zp1);
                } else {
                    this.Q.setValue(new K70(c7996v80, c2663Zp1, 7));
                }
                return C0589Fq2.a;
            default:
                this.P.a.edit().putStringSet("app_lock_pkgs", new HashSet((Set) obj)).apply();
                this.Q.setValue(Boolean.FALSE);
                C2663Zp1 c2663Zp12 = this.R;
                HP2.d(c2663Zp12.h() + 1, c2663Zp12);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L80(C7996v80 c7996v80, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(1);
        this.P = c7996v80;
        this.R = c2663Zp1;
        this.Q = interfaceC1367Nd1;
    }
}
