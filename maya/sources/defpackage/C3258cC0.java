package defpackage;

import android.content.Context;

/* renamed from: cC0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3258cC0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ EnumC4759iB0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3258cC0(Context context, EnumC4759iB0 enumC4759iB0, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = enumC4759iB0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C3258cC0 c3258cC0 = (C3258cC0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c3258cC0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3258cC0 c3258cC0 = new C3258cC0(this.S, this.T, cs);
        c3258cC0.R = obj;
        return c3258cC0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        Context context = this.S;
        EnumC4759iB0 enumC4759iB0 = this.T;
        try {
            String c = AbstractC6353oY2.c(IW1.g.d(context).r());
            AS as = AbstractC3759eC0.a;
            AbstractC3759eC0.f = c.equals(AbstractC3759eC0.g) ? 1 + AbstractC3759eC0.f : 1;
            AbstractC3759eC0.g = c;
            AbstractC3759eC0.e = new C5008jB0(enumC4759iB0, c, System.currentTimeMillis());
            AS as2 = AbstractC2102Uf0.a;
            AbstractC2102Uf0.b(context, "KEYGATE key refused at session start reason=" + enumC4759iB0.N + " times=" + AbstractC3759eC0.f);
            AbstractC3759eC0.a("rejected_at_start");
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
