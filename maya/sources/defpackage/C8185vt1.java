package defpackage;

import android.content.Context;

/* renamed from: vt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8185vt1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ boolean R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ EnumC0392Dt1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8185vt1(boolean z, Context context, EnumC0392Dt1 enumC0392Dt1, CS cs) {
        super(2, cs);
        this.R = z;
        this.S = context;
        this.T = enumC0392Dt1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8185vt1 c8185vt1 = (C8185vt1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c8185vt1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8185vt1(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        if (this.R) {
            C1994Te0 c1994Te0 = C1994Te0.a;
            Context context = this.S;
            String str = this.T.N;
            Context applicationContext = context.getApplicationContext();
            synchronized (C1994Te0.c) {
                F82 f82 = C1994Te0.d;
                if (f82 == null || !f82.c()) {
                    C1994Te0.e = "";
                    C1994Te0.d = KX2.d(C1994Te0.b, null, 0, new C1059Ke0(null, applicationContext, str), 3);
                }
            }
        }
        return C0589Fq2.a;
    }
}
