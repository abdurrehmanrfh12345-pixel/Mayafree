package defpackage;

/* renamed from: lS, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5576lS extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8575xS P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ InterfaceC0216Cb1 R;
    public final /* synthetic */ InterfaceC0543Ff0 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5576lS(C8575xS c8575xS, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0543Ff0 interfaceC0543Ff0, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = c8575xS;
        this.Q = interfaceC0439Ef0;
        this.R = interfaceC0216Cb1;
        this.S = interfaceC0543Ff0;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                U03.a(this.P, this.Q, this.R, this.S, (TO) obj, LU2.h(this.T | 1));
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                U03.a(this.P, this.Q, this.R, this.S, (TO) obj, LU2.h(this.T | 1));
                return C0589Fq2.a;
        }
    }
}
