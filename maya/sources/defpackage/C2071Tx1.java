package defpackage;

/* renamed from: Tx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2071Tx1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C0204By1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2071Tx1(C0204By1 c0204By1, CS cs) {
        super(2, cs);
        this.T = c0204By1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2071Tx1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C2071Tx1 c2071Tx1 = new C2071Tx1(this.T, cs);
        c2071Tx1.S = obj;
        return c2071Tx1;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00b1  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        String str;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C0204By1 c0204By1 = this.T;
        try {
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (i == 0) {
            LX2.c(obj);
            IW1 d = IW1.g.d(c0204By1.a);
            this.R = 1;
            obj = AbstractC7070rQ2.i(d.f, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    return c0589Fq2;
                }
                str = (String) this.S;
                LX2.c(obj);
                if (((AbstractC4701hx1) obj) instanceof C4199fx1) {
                    try {
                        c0204By1.a.getApplicationContext().getSharedPreferences("maya_play", 0).edit().putBoolean("name_offered", true).apply();
                    } catch (Throwable unused) {
                    }
                    C6702px1 c6702px1 = new C6702px1(c0204By1, str, 7);
                    this.S = null;
                    this.R = 3;
                    if (c0204By1.y(c6702px1, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                return c0589Fq2;
            }
            LX2.c(obj);
        }
        rk1 = ((V41) obj).h;
        if (rk1 instanceof RK1) {
            rk1 = "";
        }
        String str2 = (String) rk1;
        boolean a = GD1.a("ownerMode");
        String obj2 = str2 != null ? AbstractC1564Pa2.s0(str2).toString() : null;
        String str3 = obj2 != null ? obj2 : "";
        if (str3.length() == 0) {
            str = null;
        } else {
            RS2 d2 = TS2.d(str3, a);
            C3956ez1 c3956ez1 = d2 instanceof C3956ez1 ? (C3956ez1) d2 : null;
            str = c3956ez1 != null ? c3956ez1.N : null;
        }
        if (str == null) {
            return c0589Fq2;
        }
        C3334cV0 c3334cV0 = new C3334cV0(str, 14);
        this.S = str;
        this.R = 2;
        obj = C0204By1.i(this.T, 0L, c3334cV0, this, 3);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        if (((AbstractC4701hx1) obj) instanceof C4199fx1) {
        }
        return c0589Fq2;
    }
}
