package defpackage;

/* renamed from: Kl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1087Kl0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ C6655pl2 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ InterfaceC0216Cb1 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ long T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1087Kl0(String str, C6655pl2 c6655pl2, long j, InterfaceC0216Cb1 interfaceC0216Cb1, int i, long j2, int i2, int i3) {
        super(2);
        this.O = str;
        this.P = c6655pl2;
        this.Q = j;
        this.R = interfaceC0216Cb1;
        this.S = i;
        this.T = j2;
        this.U = i2;
        this.V = i3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.U | 1);
        int i = this.S;
        long j = this.T;
        AbstractC8582xT2.b(this.O, this.P, this.Q, this.R, i, j, (TO) obj, h, this.V);
        return C0589Fq2.a;
    }
}
