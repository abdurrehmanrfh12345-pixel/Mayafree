package defpackage;

/* renamed from: Il0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0879Il0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0879Il0(Object obj, Object obj2, boolean z, int i, int i2, int i3) {
        super(2);
        this.O = i3;
        this.P = obj;
        this.Q = obj2;
        this.R = z;
        this.S = i;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.S | 1);
                InterfaceC0216Cb1 interfaceC0216Cb1 = (InterfaceC0216Cb1) this.Q;
                boolean z = this.R;
                AbstractC8082vT2.d((String) this.P, interfaceC0216Cb1, z, (TO) obj, h, this.T);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.S | 1);
                InterfaceC0216Cb1 interfaceC0216Cb12 = (InterfaceC0216Cb1) this.Q;
                boolean z2 = this.R;
                AbstractC8082vT2.d((String) this.P, interfaceC0216Cb12, z2, (TO) obj, h2, this.T);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.S | 1);
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.Q;
                boolean z3 = this.R;
                K03.a((InterfaceC0439Ef0) this.P, interfaceC0543Ff0, z3, (TO) obj, h3, this.T);
                return C0589Fq2.a;
        }
    }
}
