package defpackage;

/* renamed from: pD1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6518pD1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC0216Cb1 O;
    public final /* synthetic */ long P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6518pD1(InterfaceC0216Cb1 interfaceC0216Cb1, long j, float f, long j2, int i, int i2, int i3) {
        super(2);
        this.O = interfaceC0216Cb1;
        this.P = j;
        this.Q = f;
        this.R = j2;
        this.S = i;
        this.T = i2;
        this.U = i3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.T | 1);
        long j = this.R;
        int i = this.S;
        AbstractC7517tD1.a(this.O, this.P, this.Q, j, i, (TO) obj, h, this.U);
        return C0589Fq2.a;
    }
}
