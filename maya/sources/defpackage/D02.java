package defpackage;

/* loaded from: classes.dex */
public final class D02 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ E02 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D02(E02 e02, String str, CS cs) {
        super(2, cs);
        this.R = e02;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((D02) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new D02(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        E02 e02 = this.R;
        B02 b02 = e02.b;
        String str = this.S;
        C6965r02 e = b02.e(str);
        if (e != null) {
            return e;
        }
        e02.b.getClass();
        return B02.d(str);
    }
}
