package defpackage;

/* renamed from: zv0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9192zv0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1438Nv0 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9192zv0(C1438Nv0 c1438Nv0, String str, CS cs) {
        super(2, cs);
        this.R = c1438Nv0;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C9192zv0 c9192zv0 = (C9192zv0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c9192zv0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C9192zv0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C1438Nv0.l(this.R, null, null, this.S, 3);
        return C0589Fq2.a;
    }
}
