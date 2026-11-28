package defpackage;

/* renamed from: aS1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2822aS1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8827yS1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2822aS1(C8827yS1 c8827yS1, int i) {
        super(0);
        this.O = i;
        this.P = c8827yS1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                C7891ui1 c7891ui1 = (C7891ui1) this.P.n.getValue();
                return new C7891ui1(c7891ui1 != null ? c7891ui1.a : 9205357640488583168L);
            case 1:
                C7891ui1 c7891ui12 = (C7891ui1) this.P.o.getValue();
                return new C7891ui1(c7891ui12 != null ? c7891ui12.a : 9205357640488583168L);
            case 2:
                C8827yS1 c8827yS1 = this.P;
                c8827yS1.s = true;
                c8827yS1.p();
                c8827yS1.p.setValue(null);
                c8827yS1.q.setValue(null);
                return C0589Fq2.a;
            default:
                this.P.i();
                return C0589Fq2.a;
        }
    }
}
