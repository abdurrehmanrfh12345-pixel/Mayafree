package defpackage;

import android.content.Context;

/* renamed from: nq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6175nq2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6175nq2(Context context, CS cs) {
        super(2, cs);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6175nq2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6175nq2 c6175nq2 = new C6175nq2(this.T, cs);
        c6175nq2.S = obj;
        return c6175nq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        Object rk12;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
                IW1 d = IW1.g.d(this.T);
                this.S = interfaceC7329sT;
                this.R = 1;
                obj = d.w(this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            rk1 = (String) obj;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str = (String) rk1;
        if (str == null) {
            return C0589Fq2.a;
        }
        Object obj2 = C6425oq2.a;
        Context context = this.T;
        synchronized (obj2) {
            if (C6425oq2.c) {
                return C0589Fq2.a;
            }
            try {
                Object obj3 = C6425oq2.a;
                rk12 = C6425oq2.g(context).getString("conversation_language", null);
            } catch (Throwable th2) {
                rk12 = new RK1(th2);
            }
            if (rk12 instanceof RK1) {
                rk12 = null;
            }
            if (TX2.b((String) rk12, str)) {
                return C0589Fq2.a;
            }
            try {
                Object obj4 = C6425oq2.a;
                C6425oq2.g(context).edit().putString("conversation_language", str).apply();
            } catch (Throwable unused) {
            }
            M92 m92 = C6425oq2.d;
            Object obj5 = C6425oq2.a;
            EnumC5425kq2 h = C6425oq2.h(C6425oq2.a(context), str);
            m92.getClass();
            m92.j(null, h);
            return C0589Fq2.a;
        }
    }
}
