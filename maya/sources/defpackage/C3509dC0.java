package defpackage;

import android.content.Context;

/* renamed from: dC0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3509dC0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ boolean U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3509dC0(Context context, boolean z, boolean z2, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = z;
        this.U = z2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C3509dC0 c3509dC0 = (C3509dC0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c3509dC0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3509dC0 c3509dC0 = new C3509dC0(this.S, this.T, this.U, cs);
        c3509dC0.R = obj;
        return c3509dC0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        try {
            UU1 uu1 = IW1.g;
            Context context = this.S;
            boolean z = !AbstractC2396Xa2.p(uu1.d(context).r());
            int c = AbstractC3759eC0.c(context);
            boolean z2 = this.T;
            boolean z3 = this.U;
            int i = z2 ? 3 : (!z3 || z) ? c : 4;
            if (i != c) {
                AbstractC3759eC0.b(context, i);
                AS as = AbstractC2102Uf0.a;
                AbstractC2102Uf0.b(context, "KEYGATE server key " + AbstractC3637di0.d(c) + " -> " + AbstractC3637di0.d(i));
            }
            if (z3 && !z) {
                AbstractC3759eC0.a("server_no_key");
            }
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
