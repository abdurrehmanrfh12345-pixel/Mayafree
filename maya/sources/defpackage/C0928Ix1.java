package defpackage;

/* renamed from: Ix1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0928Ix1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0204By1 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0928Ix1(C0204By1 c0204By1, String str, CS cs) {
        super(2, cs);
        this.R = c0204By1;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C0928Ix1 c0928Ix1 = (C0928Ix1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c0928Ix1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0928Ix1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0204By1 c0204By1 = this.R;
        C6502p91 c6502p91 = c0204By1.y;
        C0623Fz0 c = c6502p91.c(this.S);
        if (c != null && c.f.O) {
            c6502p91.a.remove(c.a);
        }
        c0204By1.C();
        return C0589Fq2.a;
    }
}
