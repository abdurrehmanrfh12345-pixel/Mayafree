package defpackage;

/* loaded from: classes.dex */
public final class ZV1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZV1(String str, long j, CS cs) {
        super(2, cs);
        this.S = str;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ZV1 zv1 = (ZV1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        zv1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ZV1 zv1 = new ZV1(this.S, this.T, cs);
        zv1.R = obj;
        return zv1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0224Cd1 c0224Cd1 = (C0224Cd1) this.R;
        c0224Cd1.e(IW1.E0, this.S);
        c0224Cd1.e(IW1.F0, new Long(this.T));
        return C0589Fq2.a;
    }
}
