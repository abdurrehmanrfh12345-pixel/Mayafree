package defpackage;

/* loaded from: classes.dex */
public final class OF0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1063Kf0 P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OF0(C5802mM c5802mM, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = c5802mM;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC5357kZ2.a((C5802mM) this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            default:
                AbstractC2819aR2.j((C5802mM) this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
        }
    }
}
