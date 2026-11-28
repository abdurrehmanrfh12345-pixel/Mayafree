package defpackage;

/* loaded from: classes.dex */
public final class RD1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ C6655pl2 Q;
    public final /* synthetic */ InterfaceC0959Jf0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RD1(long j, C6655pl2 c6655pl2, InterfaceC0959Jf0 interfaceC0959Jf0, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = j;
        this.Q = c6655pl2;
        this.R = interfaceC0959Jf0;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.S | 1);
                C6655pl2 c6655pl2 = this.Q;
                InterfaceC0959Jf0 interfaceC0959Jf0 = this.R;
                ZT2.b(this.P, c6655pl2, interfaceC0959Jf0, (TO) obj, h);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.S | 1);
                C6655pl2 c6655pl22 = this.Q;
                InterfaceC0959Jf0 interfaceC0959Jf02 = this.R;
                AbstractC5401kk2.b(this.P, c6655pl22, interfaceC0959Jf02, (TO) obj, h2);
                return C0589Fq2.a;
        }
    }
}
