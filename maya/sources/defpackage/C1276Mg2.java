package defpackage;

/* renamed from: Mg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1276Mg2 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ TJ0 P;
    public final /* synthetic */ boolean Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1276Mg2(TJ0 tj0, boolean z, int i) {
        super(3);
        this.O = i;
        this.P = tj0;
        this.Q = z;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    HJ2.a(this.P, this.Q, to, 0);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    HJ2.a(this.P, this.Q, to2, 0);
                }
                return C0589Fq2.a;
        }
    }
}
