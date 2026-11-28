package defpackage;

/* renamed from: Xw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2483Xw1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3197bx1 R;
    public final /* synthetic */ C0204By1 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2483Xw1(C3197bx1 c3197bx1, C0204By1 c0204By1, int i, CS cs) {
        super(2, cs);
        this.R = c3197bx1;
        this.S = c0204By1;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C2483Xw1 c2483Xw1 = (C2483Xw1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c2483Xw1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2483Xw1(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        int i = this.R.a;
        C0204By1 c0204By1 = this.S;
        if (i == c0204By1.G) {
            c0204By1.O(this.T);
        }
        return C0589Fq2.a;
    }
}
