package defpackage;

/* renamed from: nW1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6094nW1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ boolean S = true;

    public C6094nW1(CS cs) {
        super(2, cs);
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C6094nW1 c6094nW1 = (C6094nW1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c6094nW1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6094nW1 c6094nW1 = new C6094nW1(cs);
        c6094nW1.R = obj;
        return c6094nW1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        ((C0224Cd1) this.R).e(IW1.y, Boolean.valueOf(this.S));
        return C0589Fq2.a;
    }
}
