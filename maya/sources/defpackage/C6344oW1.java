package defpackage;

/* renamed from: oW1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6344oW1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6344oW1(String str, CS cs) {
        super(2, cs);
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C6344oW1 c6344oW1 = (C6344oW1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c6344oW1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6344oW1 c6344oW1 = new C6344oW1(this.S, cs);
        c6344oW1.R = obj;
        return c6344oW1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        ((C0224Cd1) this.R).e(IW1.z0, AbstractC1564Pa2.s0(this.S).toString());
        return C0589Fq2.a;
    }
}
