package defpackage;

/* loaded from: classes.dex */
public final class C4 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ InterfaceC0543Ff0 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4(boolean z, InterfaceC0543Ff0 interfaceC0543Ff0, boolean z2, boolean z3, int i, int i2) {
        super(2);
        this.O = z;
        this.P = interfaceC0543Ff0;
        this.Q = z2;
        this.R = z3;
        this.S = i;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.S | 1);
        boolean z = this.Q;
        boolean z2 = this.R;
        AbstractC7074rR2.r(this.O, this.P, z, z2, (TO) obj, h, this.T);
        return C0589Fq2.a;
    }
}
