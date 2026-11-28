package defpackage;

/* renamed from: dW1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3590dW1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3590dW1(String str, CS cs) {
        super(2, cs);
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C3590dW1 c3590dW1 = (C3590dW1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c3590dW1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3590dW1 c3590dW1 = new C3590dW1(this.S, cs);
        c3590dW1.R = obj;
        return c3590dW1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        ((C0224Cd1) this.R).e(IW1.m0, this.S);
        return C0589Fq2.a;
    }
}
