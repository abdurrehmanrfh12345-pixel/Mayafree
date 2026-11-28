package defpackage;

/* renamed from: cs0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3426cs0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ InterfaceC9186zt2 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C7680ts0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3426cs0(InterfaceC9186zt2 interfaceC9186zt2, String str, C7680ts0 c7680ts0, CS cs) {
        super(2, cs);
        this.S = interfaceC9186zt2;
        this.T = str;
        this.U = c7680ts0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3426cs0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3426cs0 c3426cs0 = new C3426cs0(this.S, this.T, this.U, cs);
        c3426cs0.R = obj;
        return c3426cs0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        long nanoTime = System.nanoTime();
        try {
            rk1 = this.S.n0(this.T);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        float[] fArr = (float[]) rk1;
        if (fArr == null) {
            return null;
        }
        C7680ts0 c7680ts0 = this.U;
        InterfaceC9186zt2 interfaceC9186zt2 = this.S;
        String str = this.T;
        String tag = interfaceC9186zt2.getTag();
        synchronized (c7680ts0.C) {
            c7680ts0.C.put(new C2925as0(tag, str), fArr);
        }
        try {
            InterfaceC0543Ff0 interfaceC0543Ff0 = c7680ts0.E;
            if (interfaceC0543Ff0 != null) {
                interfaceC0543Ff0.l(new Long(C2566Yr0.m(nanoTime)));
            }
        } catch (Throwable unused) {
        }
        return fArr;
    }
}
