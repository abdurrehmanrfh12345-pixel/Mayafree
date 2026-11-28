package defpackage;

/* renamed from: Jv0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1023Jv0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1438Nv0 R;
    public final /* synthetic */ AI1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1023Jv0(C1438Nv0 c1438Nv0, C8037vI1 c8037vI1, CS cs) {
        super(2, cs);
        this.R = c1438Nv0;
        this.S = c8037vI1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1023Jv0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1023Jv0(this.R, (C8037vI1) this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return C1438Nv0.d(this.R, ((C8037vI1) this.S).a);
    }
}
