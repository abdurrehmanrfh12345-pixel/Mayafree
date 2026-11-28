package defpackage;

/* renamed from: gk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4399gk2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ InterfaceC0959Jf0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4399gk2(int i, long j, InterfaceC0959Jf0 interfaceC0959Jf0) {
        super(2);
        this.O = i;
        this.P = j;
        this.Q = interfaceC0959Jf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
                    to.V();
                } else {
                    AbstractC5401kk2.c(this.P, this.Q, to, 0);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC5401kk2.c(this.P, this.Q, to2, 0);
                }
                return C0589Fq2.a;
        }
    }
}
