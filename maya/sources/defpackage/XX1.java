package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class XX1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ XX1(Context context, int i) {
        super(0);
        this.O = i;
        this.P = context;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        boolean z = true;
        int i = 6;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Context context = this.P;
        switch (this.O) {
            case 0:
                AbstractC4040fJ2.a(context);
                return c0589Fq2;
            case 1:
                boolean z2 = false;
                try {
                    if (!IW1.g.d(context.getApplicationContext()).t()) {
                        if (!(!AbstractC2396Xa2.p(r1.g()))) {
                            z = false;
                        }
                    }
                    z2 = z;
                } catch (Exception unused) {
                }
                return AbstractC6217o03.g(Boolean.valueOf(z2), C7562tO2.d0);
            case 2:
                C7752u92 c7752u92 = C7752u92.a;
                return Boolean.valueOf(C7752u92.c(context));
            case 3:
                M92 m92 = AbstractC1177Lh2.a;
                AbstractC1177Lh2.c(context, true);
                return c0589Fq2;
            case 4:
                C7892ui2 c7892ui2 = C7892ui2.a;
                C7892ui2.j(context, context);
                return c0589Fq2;
            case 5:
                C7892ui2 c7892ui22 = C7892ui2.a;
                C7892ui2.a(context);
                return c0589Fq2;
            case 6:
                C7892ui2 c7892ui23 = C7892ui2.a;
                C7892ui2.a(context);
                return c0589Fq2;
            case 7:
                C7892ui2 c7892ui24 = C7892ui2.a;
                C7892ui2.j(context, context);
                return c0589Fq2;
            case 8:
                C3419cq1 c3419cq1 = AbstractC4983j5.a;
                AbstractC4983j5.b(context, null);
                return c0589Fq2;
            case 9:
                C1589Ph c1589Ph = C1589Ph.a;
                O31 o31 = AbstractC2985b61.b;
                C1589Ph.b.setValue(o31);
                C1589Ph.f(context, "palette", o31.a);
                SV0.Q.getClass();
                SV0 sv0 = SV0.R;
                C1589Ph.c.setValue(sv0);
                C1589Ph.f(context, "font", sv0.N);
                Z51.R.getClass();
                Z51 z51 = Z51.S;
                C1589Ph.d.setValue(z51);
                C1589Ph.f(context, "text_scale", z51.N);
                PV0.Q.getClass();
                PV0 pv0 = PV0.R;
                C1589Ph.e.setValue(pv0);
                C1589Ph.f(context, "corners", pv0.N);
                Y51.Q.getClass();
                Y51 y51 = Y51.R;
                C1589Ph.f.setValue(y51);
                C1589Ph.f(context, "surface_style", y51.N);
                return c0589Fq2;
            case 10:
                C8170vp2 c8170vp2 = C8170vp2.N;
                C8170vp2.S.execute(new RunnableC2971b3(context.getApplicationContext(), i));
                return c0589Fq2;
            case 11:
                C8170vp2 c8170vp22 = C8170vp2.N;
                C8170vp2.S.execute(new RunnableC2971b3(context.getApplicationContext(), i));
                return c0589Fq2;
            case 12:
                return Boolean.valueOf(AbstractC3599dY2.h(context, "https://getmaya.online/android"));
            default:
                AbstractC3599dY2.h(context, AbstractC5894mj.j(C4536hI0.x, "/dashboard"));
                return c0589Fq2;
        }
    }
}
