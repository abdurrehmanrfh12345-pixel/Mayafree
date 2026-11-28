package defpackage;

/* renamed from: rx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7202rx2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ byte[] S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7202rx2(byte[] bArr, CS cs) {
        super(2, cs);
        this.S = bArr;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7202rx2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7202rx2 c7202rx2 = new C7202rx2(this.S, cs);
        c7202rx2.R = obj;
        return c7202rx2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        try {
            rk1 = C2172Uw2.w(this.S);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
