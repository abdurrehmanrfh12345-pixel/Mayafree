package defpackage;

/* loaded from: classes.dex */
public final class DG extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ InterfaceC0751Hf0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DG(boolean z, InterfaceC0751Hf0 interfaceC0751Hf0, boolean z2, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = z;
        this.S = interfaceC0751Hf0;
        this.Q = z2;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int h = LU2.h(this.R | 1);
                FG.j(this.P, (InterfaceC0543Ff0) this.S, this.Q, to, h);
                return C0589Fq2.a;
            default:
                int h2 = LU2.h(this.R | 1);
                AbstractC3940ev1.b(this.P, (InterfaceC0959Jf0) this.S, this.Q, to, h2);
                return C0589Fq2.a;
        }
    }
}
