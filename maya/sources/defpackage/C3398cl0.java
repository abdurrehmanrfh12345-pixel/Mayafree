package defpackage;

/* renamed from: cl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3398cl0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC0216Cb1 Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3398cl0(String str, InterfaceC0216Cb1 interfaceC0216Cb1, int i, int i2, int i3) {
        super(2);
        this.O = i3;
        this.P = str;
        this.Q = interfaceC0216Cb1;
        this.R = i;
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC5333kT2.h(this.P, this.Q, to, LU2.h(this.R | 1), this.S);
                return C0589Fq2.a;
            case 1:
                AbstractC5106jZ2.b(this.P, this.Q, to, LU2.h(this.R | 1), this.S);
                return C0589Fq2.a;
            default:
                AbstractC5106jZ2.b(this.P, this.Q, to, LU2.h(this.R | 1), this.S);
                return C0589Fq2.a;
        }
    }
}
