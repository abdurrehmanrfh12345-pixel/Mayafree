package defpackage;

/* renamed from: Ao0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0059Ao0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ long P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0059Ao0(long j, InterfaceC0439Ef0 interfaceC0439Ef0, boolean z, int i) {
        super(2);
        this.P = j;
        this.Q = interfaceC0439Ef0;
        this.R = z;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.S | 1);
                boolean z = this.R;
                C7450sx0 c7450sx0 = (C7450sx0) this.Q;
                AbstractC0163Bo0.h(z, this.P, c7450sx0, (TO) obj, h);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.S | 1);
                InterfaceC0439Ef0 interfaceC0439Ef0 = this.Q;
                boolean z2 = this.R;
                AbstractC6114nb1.c(this.P, interfaceC0439Ef0, z2, (TO) obj, h2);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0059Ao0(boolean z, long j, C7450sx0 c7450sx0, int i) {
        super(2);
        this.R = z;
        this.P = j;
        this.Q = c7450sx0;
        this.S = i;
    }
}
