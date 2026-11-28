package defpackage;

/* renamed from: Lq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1210Lq extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1313Mq O;
    public final /* synthetic */ InterfaceC0216Cb1 P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ InterfaceC5352kY1 S;
    public final /* synthetic */ long T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1210Lq(C1313Mq c1313Mq, InterfaceC0216Cb1 interfaceC0216Cb1, float f, float f2, InterfaceC5352kY1 interfaceC5352kY1, long j, int i, int i2) {
        super(2);
        this.O = c1313Mq;
        this.P = interfaceC0216Cb1;
        this.Q = f;
        this.R = f2;
        this.S = interfaceC5352kY1;
        this.T = j;
        this.U = i;
        this.V = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.U | 1);
        InterfaceC5352kY1 interfaceC5352kY1 = this.S;
        long j = this.T;
        this.O.a(this.P, this.Q, this.R, interfaceC5352kY1, j, (TO) obj, h, this.V);
        return C0589Fq2.a;
    }
}
