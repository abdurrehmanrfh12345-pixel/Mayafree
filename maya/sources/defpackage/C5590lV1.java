package defpackage;

/* renamed from: lV1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5590lV1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ boolean S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5590lV1(boolean z, CS cs) {
        super(2, cs);
        this.S = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C5590lV1 c5590lV1 = (C5590lV1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c5590lV1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5590lV1 c5590lV1 = new C5590lV1(this.S, cs);
        c5590lV1.R = obj;
        return c5590lV1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0224Cd1 c0224Cd1 = (C0224Cd1) this.R;
        c0224Cd1.e(IW1.u, new Integer(0));
        if (this.S) {
            c0224Cd1.e(IW1.v, Boolean.TRUE);
            C7259sB1 c7259sB1 = IW1.w;
            Integer num = (Integer) c0224Cd1.c(c7259sB1);
            if ((num != null ? num.intValue() : 0) <= 0) {
                c0224Cd1.e(c7259sB1, new Integer(1));
            }
        }
        return C0589Fq2.a;
    }
}
