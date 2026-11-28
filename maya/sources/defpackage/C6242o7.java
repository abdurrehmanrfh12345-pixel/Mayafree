package defpackage;

import java.util.List;

/* renamed from: o7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6242o7 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C6527pF2 S;
    public final /* synthetic */ C6707py2 T;
    public final /* synthetic */ C8741y7 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6242o7(C6527pF2 c6527pF2, C6707py2 c6707py2, C8741y7 c8741y7, CS cs) {
        super(2, cs);
        this.S = c6527pF2;
        this.T = c6707py2;
        this.U = c8741y7;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C6242o7 c6242o7 = (C6242o7) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c6242o7.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6242o7 c6242o7 = new C6242o7(this.S, this.T, this.U, cs);
        c6242o7.R = obj;
        return c6242o7;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        for (C6707py2 c6707py2 : (List) this.S.P) {
            try {
                c6707py2.b.close();
                E72 e72 = c6707py2.c;
                if (e72 != null) {
                    e72.close();
                }
            } catch (Throwable unused) {
            }
        }
        if (this.T != null && !this.U.t0) {
            try {
                this.T.b.b();
            } catch (Throwable unused2) {
            }
        }
        return C0589Fq2.a;
    }
}
