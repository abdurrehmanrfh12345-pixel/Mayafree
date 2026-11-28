package defpackage;

/* loaded from: classes.dex */
public final class H81 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ long P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H81(EnumC0392Dt1 enumC0392Dt1, long j, boolean z, int i) {
        super(2);
        this.S = enumC0392Dt1;
        this.P = j;
        this.Q = z;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.R | 1);
                boolean z = this.Q;
                H3 h3 = (H3) ((InterfaceC0543Ff0) this.S);
                AbstractC2127Ul1.a(z, this.P, h3, (TO) obj, h);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.R | 1);
                long j = this.P;
                boolean z2 = this.Q;
                AbstractC0808Ht1.b((EnumC0392Dt1) this.S, j, z2, (TO) obj, h2);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H81(boolean z, long j, H3 h3, int i) {
        super(2);
        this.Q = z;
        this.P = j;
        this.S = h3;
        this.R = i;
    }
}
