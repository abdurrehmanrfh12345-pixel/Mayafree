package defpackage;

/* renamed from: z02, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8965z02 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ B02 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8965z02(B02 b02, CS cs) {
        super(2, cs);
        this.S = b02;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8965z02) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8965z02 c8965z02 = new C8965z02(this.S, cs);
        c8965z02.R = obj;
        return c8965z02;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        H30 h30 = H30.N;
        LX2.c(obj);
        B02 b02 = this.S;
        try {
            rk1 = b02.c.exists() ? B02.h(AbstractC1250Ma0.k(b02.c)) : h30;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return rk1 instanceof RK1 ? h30 : rk1;
    }
}
