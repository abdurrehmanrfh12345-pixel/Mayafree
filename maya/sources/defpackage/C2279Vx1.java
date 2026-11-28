package defpackage;

/* renamed from: Vx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2279Vx1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC0439Ef0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2279Vx1(InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        super(2, cs);
        this.R = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2279Vx1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2279Vx1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return this.R.a();
    }
}
