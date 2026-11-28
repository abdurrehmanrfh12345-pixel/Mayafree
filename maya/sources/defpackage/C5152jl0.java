package defpackage;

/* renamed from: jl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5152jl0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC0216Cb1 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5152jl0(String str, InterfaceC0216Cb1 interfaceC0216Cb1, long j, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = str;
        this.Q = interfaceC0216Cb1;
        this.R = j;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.S | 1);
                long j = this.R;
                AbstractC5833mT2.g(this.P, this.Q, j, (TO) obj, h);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.S | 1);
                long j2 = this.R;
                AbstractC0151Bl0.h(this.P, this.Q, j2, (TO) obj, h2);
                return C0589Fq2.a;
        }
    }
}
