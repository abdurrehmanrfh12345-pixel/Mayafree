package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class B51 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C51 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B51(C51 c51, String str, CS cs) {
        super(2, cs);
        this.R = c51;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        B51 b51 = (B51) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        b51.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new B51(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C1589Ph c1589Ph = C1589Ph.a;
        Context context = this.R.a;
        Z51.R.getClass();
        Z51 j = C5435kt0.j(this.S);
        C1589Ph.d.setValue(j);
        C1589Ph.f(context, "text_scale", j.N);
        return C0589Fq2.a;
    }
}
