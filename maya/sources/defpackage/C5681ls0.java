package defpackage;

/* renamed from: ls0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5681ls0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;
    public final /* synthetic */ C7680ts0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5681ls0(CS cs, C7680ts0 c7680ts0, String str) {
        super(2, cs);
        this.S = str;
        this.T = c7680ts0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5681ls0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5681ls0 c5681ls0 = new C5681ls0(cs, this.T, this.S);
        c5681ls0.R = obj;
        return c5681ls0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        long nanoTime = System.nanoTime();
        try {
            rk1 = this.T.b.g();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        InterfaceC9186zt2 interfaceC9186zt2 = (InterfaceC9186zt2) rk1;
        boolean z = interfaceC9186zt2 != null && TX2.b(interfaceC9186zt2.getTag(), this.S);
        this.T.d.l("MEMSEARCH model load ms=" + C2566Yr0.m(nanoTime) + " result=" + (z ? "ok" : interfaceC9186zt2 == null ? "failed" : "tag_changed"));
        if (z) {
            C7680ts0 c7680ts0 = this.T;
            synchronized (c7680ts0.u) {
                c7680ts0.v = interfaceC9186zt2;
            }
            this.T.n();
            C4181ft c4181ft = this.T.B;
            C0589Fq2 c0589Fq2 = C0589Fq2.a;
            c4181ft.o(c0589Fq2);
            return c0589Fq2;
        }
        if (interfaceC9186zt2 != null) {
            interfaceC9186zt2.close();
        }
        C7680ts0 c7680ts02 = this.T;
        Object obj2 = c7680ts02.u;
        String str = this.S;
        synchronized (obj2) {
            c7680ts02.y = str;
        }
        return C0589Fq2.a;
    }
}
