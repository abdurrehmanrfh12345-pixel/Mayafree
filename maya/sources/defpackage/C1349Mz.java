package defpackage;

/* renamed from: Mz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1349Mz extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C7007rB S;
    public final /* synthetic */ C0414Dz T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1349Mz(C7007rB c7007rB, C0414Dz c0414Dz, CS cs) {
        super(2, cs);
        this.S = c7007rB;
        this.T = c0414Dz;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1349Mz) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1349Mz c1349Mz = new C1349Mz(this.S, this.T, cs);
        c1349Mz.R = obj;
        return c1349Mz;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        try {
            rk1 = Boolean.valueOf(this.S.a(this.T));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return new SK1(rk1);
    }
}
