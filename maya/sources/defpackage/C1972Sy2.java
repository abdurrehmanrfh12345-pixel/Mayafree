package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: Sy2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1972Sy2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C2076Ty2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1972Sy2(C2076Ty2 c2076Ty2, CS cs) {
        super(2, cs);
        this.T = c2076Ty2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1972Sy2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1972Sy2 c1972Sy2 = new C1972Sy2(this.T, cs);
        c1972Sy2.S = obj;
        return c1972Sy2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        String str;
        String str2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                IW1 d = IW1.g.d(this.T.a);
                this.R = 1;
                obj = AbstractC7070rQ2.i(d.f, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            rk1 = (V41) obj;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        V41 v41 = (V41) rk1;
        EnumC0392Dt1 enumC0392Dt1 = (EnumC0392Dt1) MayaForegroundService.J6.N.getValue();
        C7935ut1 a = AbstractC0600Ft1.a(enumC0392Dt1);
        String obj2 = (v41 == null || (str2 = v41.I) == null) ? null : AbstractC1564Pa2.s0(str2).toString();
        if (obj2 == null) {
            obj2 = "";
        }
        String obj3 = (v41 == null || (str = v41.h) == null) ? null : AbstractC1564Pa2.s0(str).toString();
        String str3 = obj3 != null ? obj3 : "";
        boolean b = TX2.b(v41 != null ? v41.j : null, "female");
        if (obj2.length() == 0 || obj2.equalsIgnoreCase("maya")) {
            obj2 = a.b;
        }
        return new C5396kj1(str3, obj2, b, AbstractC0600Ft1.b(enumC0392Dt1));
    }
}
