package defpackage;

import android.content.Context;

/* renamed from: zl1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9153zl1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ HQ1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9153zl1(HQ1 hq1, String str, Context context, CS cs) {
        super(2, cs);
        this.S = hq1;
        this.T = str;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C9153zl1 c9153zl1 = (C9153zl1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c9153zl1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C9153zl1 c9153zl1 = new C9153zl1(this.S, this.T, this.U, cs);
        c9153zl1.R = obj;
        return c9153zl1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        HQ1 hq1 = this.S;
        Context context = this.U;
        LX2.c(obj);
        try {
            C0048Al1 c0048Al1 = C0048Al1.a;
            AbstractC1250Ma0.f(C0048Al1.p(context, hq1));
        } catch (Throwable unused) {
        }
        C0048Al1 c0048Al12 = C0048Al1.a;
        C0048Al1.s("TTS-LOCAL pack " + hq1.a + " damaged " + AbstractC1564Pa2.p0(120, this.T) + ": removed");
        try {
            c0048Al12.k(context);
        } catch (Throwable unused2) {
        }
        M92 m92 = C0048Al1.e;
        if (!(m92.getValue() instanceof C6154nl1)) {
            C0048Al1 c0048Al13 = C0048Al1.a;
            HQ1 hq12 = C0048Al1.b;
            InterfaceC7403sl1 r = C0048Al1.r(C0048Al1.j(C0048Al1.p(context, hq12), hq12), hq12.f);
            m92.getClass();
            m92.j(null, r);
        }
        return C0589Fq2.a;
    }
}
