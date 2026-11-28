package defpackage;

/* loaded from: classes.dex */
public final class V80 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ V80(int i, long j) {
        super(2);
        this.O = i;
        this.P = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                long longValue = ((Number) obj).longValue();
                ((Number) obj2).longValue();
                M92 m92 = Y80.e;
                Q80 q80 = new Q80(this.P + longValue, Y80.d);
                m92.getClass();
                m92.j(null, q80);
                return C0589Fq2.a;
            default:
                long longValue2 = ((Number) obj).longValue();
                ((Number) obj2).longValue();
                M92 m922 = C0048Al1.e;
                C6154nl1 c6154nl1 = new C6154nl1(this.P + longValue2, C0048Al1.b.f);
                m922.getClass();
                m922.j(null, c6154nl1);
                return C0589Fq2.a;
        }
    }
}
