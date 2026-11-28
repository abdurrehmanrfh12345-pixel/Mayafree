package defpackage;

/* renamed from: p21, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6474p21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Z71 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6474p21(Z71 z71, CS cs) {
        super(2, cs);
        this.S = z71;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C6474p21 c6474p21 = (C6474p21) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c6474p21.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6474p21 c6474p21 = new C6474p21(this.S, cs);
        c6474p21.R = obj;
        return c6474p21;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        try {
            Z71.e(this.S);
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
