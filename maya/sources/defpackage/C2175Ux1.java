package defpackage;

/* renamed from: Ux1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2175Ux1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC0439Ef0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2175Ux1(InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        super(2, cs);
        this.R = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C2175Ux1 c2175Ux1 = (C2175Ux1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c2175Ux1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2175Ux1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.R.a();
        return C0589Fq2.a;
    }
}
