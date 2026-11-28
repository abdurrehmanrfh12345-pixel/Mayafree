package defpackage;

/* renamed from: jG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5027jG extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ InterfaceC0216Cb1 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5027jG(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, long j, long j2, int i, int i2, int i3) {
        super(2);
        this.O = i3;
        this.P = interfaceC0439Ef0;
        this.Q = interfaceC0216Cb1;
        this.R = j;
        this.S = j2;
        this.T = i;
        this.U = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.T | 1);
                long j = this.R;
                long j2 = this.S;
                AbstractC6028nG.e(this.P, this.Q, j, j2, (TO) obj, h, this.U);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.T | 1);
                long j3 = this.R;
                long j4 = this.S;
                AbstractC6028nG.e(this.P, this.Q, j3, j4, (TO) obj, h2, this.U);
                return C0589Fq2.a;
        }
    }
}
