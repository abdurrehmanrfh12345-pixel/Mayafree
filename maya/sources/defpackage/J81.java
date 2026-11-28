package defpackage;

/* loaded from: classes.dex */
public final class J81 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J81(int i, boolean z, long j, InterfaceC0439Ef0 interfaceC0439Ef0, int i2) {
        super(2);
        this.O = i;
        this.P = z;
        this.Q = j;
        this.R = interfaceC0439Ef0;
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.S | 1);
        long j = this.Q;
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.R;
        AbstractC2127Ul1.c(this.O, this.P, j, interfaceC0439Ef0, (TO) obj, h);
        return C0589Fq2.a;
    }
}
