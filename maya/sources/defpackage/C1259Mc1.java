package defpackage;

/* renamed from: Mc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1259Mc1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C1363Nc1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1259Mc1(C1363Nc1 c1363Nc1, int i) {
        super(1);
        this.O = i;
        this.P = c1363Nc1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                this.P.j.l((String) obj);
                return C0589Fq2.a;
            default:
                ((Number) obj).longValue();
                this.P.d(EnumC1467Oc1.P);
                return C0589Fq2.a;
        }
    }
}
