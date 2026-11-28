package defpackage;

/* renamed from: ec, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3862ec extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC9141zi1 O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ EnumC6546pK1 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ long S;
    public final /* synthetic */ InterfaceC0216Cb1 T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3862ec(InterfaceC9141zi1 interfaceC9141zi1, boolean z, EnumC6546pK1 enumC6546pK1, boolean z2, long j, InterfaceC0216Cb1 interfaceC0216Cb1, int i) {
        super(2);
        this.O = interfaceC9141zi1;
        this.P = z;
        this.Q = enumC6546pK1;
        this.R = z2;
        this.S = j;
        this.T = interfaceC0216Cb1;
        this.U = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.U | 1);
        EnumC6546pK1 enumC6546pK1 = this.Q;
        boolean z = this.R;
        VS2.h(this.O, this.P, enumC6546pK1, z, this.S, this.T, (TO) obj, h);
        return C0589Fq2.a;
    }
}
