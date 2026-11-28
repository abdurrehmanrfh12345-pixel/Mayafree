package defpackage;

/* renamed from: bs, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3175bs extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C3425cs S;
    public final /* synthetic */ GD0 T;
    public final /* synthetic */ InterfaceC0439Ef0 U;
    public final /* synthetic */ InterfaceC0439Ef0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3175bs(C3425cs c3425cs, AbstractC8883yg1 abstractC8883yg1, InterfaceC0439Ef0 interfaceC0439Ef0, C4224g3 c4224g3, CS cs) {
        super(2, cs);
        this.S = c3425cs;
        this.T = abstractC8883yg1;
        this.U = interfaceC0439Ef0;
        this.V = c4224g3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3175bs) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3175bs c3175bs = new C3175bs(this.S, (AbstractC8883yg1) this.T, this.U, (C4224g3) this.V, cs);
        c3175bs.R = obj;
        return c3175bs;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.R;
        C3425cs c3425cs = this.S;
        KX2.d(interfaceC7329sT, null, 0, new C2669Zr(c3425cs, this.T, this.U, null), 3);
        return KX2.d(interfaceC7329sT, null, 0, new C2924as(c3425cs, this.V, null), 3);
    }
}
