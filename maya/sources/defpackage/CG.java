package defpackage;

/* loaded from: classes.dex */
public final class CG extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ float P;
    public final /* synthetic */ ZK Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CG(boolean z, float f, ZK zk, int i, int i2) {
        super(2);
        this.O = z;
        this.P = f;
        this.Q = zk;
        this.R = i;
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.R | 1);
        float f = this.P;
        ZK zk = this.Q;
        FG.h(this.O, f, zk, (TO) obj, h, this.S);
        return C0589Fq2.a;
    }
}
