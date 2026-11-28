package defpackage;

/* renamed from: yV1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8839yV1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ boolean S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8839yV1(boolean z, CS cs) {
        super(2, cs);
        this.S = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8839yV1 c8839yV1 = (C8839yV1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c8839yV1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8839yV1 c8839yV1 = new C8839yV1(this.S, cs);
        c8839yV1.R = obj;
        return c8839yV1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0224Cd1 c0224Cd1 = (C0224Cd1) this.R;
        C7259sB1 c7259sB1 = IW1.C;
        boolean z = this.S;
        c0224Cd1.e(c7259sB1, Boolean.valueOf(z));
        if (z) {
            c0224Cd1.e(IW1.F, Boolean.FALSE);
        }
        return C0589Fq2.a;
    }
}
