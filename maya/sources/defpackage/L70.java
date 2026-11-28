package defpackage;

/* loaded from: classes.dex */
public final class L70 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0543Ff0 P;
    public final /* synthetic */ C7996v80 Q;
    public final /* synthetic */ C2663Zp1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ L70(InterfaceC0543Ff0 interfaceC0543Ff0, C7996v80 c7996v80, C2663Zp1 c2663Zp1, int i) {
        super(1);
        this.O = i;
        this.P = interfaceC0543Ff0;
        this.Q = c7996v80;
        this.R = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C7996v80 c7996v80 = this.Q;
                C2663Zp1 c2663Zp1 = this.R;
                if (booleanValue) {
                    this.P.l(new K70(c7996v80, c2663Zp1, 0));
                } else {
                    AbstractC4244g8.p(c7996v80.a, "touch_guard_face", false);
                    BP2.e(c2663Zp1.h() + 1, c2663Zp1);
                }
                return C0589Fq2.a;
            default:
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                C7996v80 c7996v802 = this.Q;
                C2663Zp1 c2663Zp12 = this.R;
                if (booleanValue2) {
                    this.P.l(new K70(c7996v802, c2663Zp12, 1));
                } else {
                    AbstractC4244g8.p(c7996v802.a, "guardian_face", false);
                    BP2.e(c2663Zp12.h() + 1, c2663Zp12);
                }
                return C0589Fq2.a;
        }
    }
}
