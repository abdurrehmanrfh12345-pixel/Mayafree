package defpackage;

/* renamed from: hS0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4576hS0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C7571tR R;
    public final /* synthetic */ C6077nS0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4576hS0(C7571tR c7571tR, C6077nS0 c6077nS0, CS cs) {
        super(2, cs);
        this.R = c7571tR;
        this.S = c6077nS0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4576hS0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4576hS0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        String str = (String) C6077nS0.g.get(this.R.d);
        if (str != null) {
            C6077nS0 c6077nS0 = this.S;
            c6077nS0.getClass();
            try {
                rk1 = Boolean.valueOf(c6077nS0.b.getPackageManager().getLaunchIntentForPackage(str) != null);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj2;
            }
            if (((Boolean) rk1).booleanValue()) {
                return str;
            }
        }
        return null;
    }
}
