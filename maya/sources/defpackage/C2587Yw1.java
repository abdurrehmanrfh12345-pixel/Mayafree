package defpackage;

/* renamed from: Yw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2587Yw1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3197bx1 R;
    public final /* synthetic */ C0204By1 S;
    public final /* synthetic */ Throwable T;
    public final /* synthetic */ JK1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2587Yw1(C3197bx1 c3197bx1, C0204By1 c0204By1, Throwable th, JK1 jk1, CS cs) {
        super(2, cs);
        this.R = c3197bx1;
        this.S = c0204By1;
        this.T = th;
        this.U = jk1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2587Yw1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2587Yw1(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        int i = this.R.a;
        C0204By1 c0204By1 = this.S;
        int i2 = c0204By1.G;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i != i2) {
            return c0589Fq2;
        }
        String simpleName = this.T.getClass().getSimpleName();
        JK1 jk1 = this.U;
        C0204By1.S("socket failure " + simpleName + " code=" + (jk1 != null ? jk1.Q : 0));
        c0204By1.O(0);
        return c0589Fq2;
    }
}
