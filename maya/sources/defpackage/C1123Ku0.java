package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.InputStream;

/* renamed from: Ku0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1123Ku0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ AbstractC2054Tt0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1123Ku0(CS cs, AbstractC2054Tt0 abstractC2054Tt0, Context context) {
        super(2, cs);
        this.S = context;
        this.T = abstractC2054Tt0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1123Ku0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1123Ku0(cs, this.T, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i != 0) {
            if (i == 1) {
                LX2.c(obj);
                return (AbstractC0395Du0) obj;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            return (AbstractC0395Du0) obj;
        }
        LX2.c(obj);
        Context applicationContext = this.S.getApplicationContext();
        AbstractC2054Tt0 abstractC2054Tt0 = this.T;
        if (!(abstractC2054Tt0 instanceof C1846Rt0)) {
            if (!(abstractC2054Tt0 instanceof C1950St0)) {
                throw new RuntimeException();
            }
            CI1 ci1 = ((C1950St0) abstractC2054Tt0).a;
            C1538Ou0 c1538Ou0 = C1538Ou0.a;
            String str = ci1.a;
            this.R = 2;
            obj = C1538Ou0.a(applicationContext, str, ci1.d, ci1.g, null, ci1.b, false, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            return (AbstractC0395Du0) obj;
        }
        C2678Zt0 c2678Zt0 = ((C1846Rt0) abstractC2054Tt0).a;
        C1538Ou0 c1538Ou02 = C1538Ou0.a;
        String str2 = c2678Zt0.b;
        try {
            boolean z = false;
            if (AbstractC2396Xa2.u(str2, "content://", false)) {
                InputStream openInputStream = applicationContext.getContentResolver().openInputStream(Uri.parse(str2));
                if (openInputStream != null) {
                    PZ2.s(openInputStream, null);
                    z = true;
                }
            } else {
                z = new File(str2).isFile();
            }
            rk1 = Boolean.valueOf(z);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj2;
        }
        if (((Boolean) rk1).booleanValue()) {
            return new C8188vu0(c2678Zt0.b);
        }
        if (c2678Zt0.j.length() == 0) {
            return C8438wu0.a;
        }
        C1538Ou0 c1538Ou03 = C1538Ou0.a;
        C6216o02 c6216o02 = new C6216o02(c2678Zt0.e, c2678Zt0.f, "custom", c2678Zt0.d);
        this.R = 1;
        obj = C1538Ou0.a(applicationContext, c2678Zt0.j, c2678Zt0.i, c2678Zt0.c, c6216o02, c2678Zt0.k, true, this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        return (AbstractC0395Du0) obj;
    }
}
