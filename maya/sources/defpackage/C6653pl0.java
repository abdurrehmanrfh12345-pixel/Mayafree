package defpackage;

/* renamed from: pl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6653pl0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ InterfaceC0216Cb1 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6653pl0(String str, InterfaceC0439Ef0 interfaceC0439Ef0, String str2, InterfaceC0216Cb1 interfaceC0216Cb1, int i) {
        super(2);
        this.P = str;
        this.Q = interfaceC0439Ef0;
        this.R = str2;
        this.S = interfaceC0216Cb1;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.T | 1);
                AbstractC5833mT2.l(h, (TO) obj, this.Q, this.S, this.P, this.R);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.T | 1);
                String str = this.P;
                AbstractC8082vT2.f(h2, (TO) obj, this.Q, this.S, str, this.R);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6653pl0(String str, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, int i) {
        super(2);
        this.P = str;
        this.R = str2;
        this.Q = interfaceC0439Ef0;
        this.S = interfaceC0216Cb1;
        this.T = i;
    }
}
