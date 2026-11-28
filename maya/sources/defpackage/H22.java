package defpackage;

/* loaded from: classes.dex */
public final class H22 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C2723a32 S;
    public final /* synthetic */ boolean T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H22(C2723a32 c2723a32, boolean z, CS cs) {
        super(2, cs);
        this.S = c2723a32;
        this.T = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        H22 h22 = (H22) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        h22.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        H22 h22 = new H22(this.S, this.T, cs);
        h22.R = obj;
        return h22;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.R;
        C2723a32 c2723a32 = this.S;
        for (C8970z12 c8970z12 : c2723a32.b.b()) {
            KX2.d(interfaceC7329sT, null, 0, new F22(c2723a32, c8970z12, this.T, null), 3);
            KX2.d(interfaceC7329sT, null, 0, new G22(c2723a32, c8970z12, null), 3);
        }
        return C0589Fq2.a;
    }
}
