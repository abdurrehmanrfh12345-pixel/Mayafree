package defpackage;

import java.io.File;

/* loaded from: classes.dex */
public final class D61 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ E61 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D61(E61 e61, CS cs) {
        super(2, cs);
        this.T = e61;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((D61) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        D61 d61 = new D61(this.T, cs);
        d61.S = obj;
        return d61;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        try {
            if (i == 0) {
                LX2.c(obj);
                E61 e61 = this.T;
                this.R = 1;
                if (E61.a(e61, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            rk1 = c0589Fq2;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Throwable a = SK1.a(rk1);
        if (a != null) {
            File file = W5.a;
            W5.c("WALLPAPER loadPack failed: ".concat(a.getClass().getSimpleName()));
        }
        this.T.B = false;
        E61 e612 = this.T;
        if (e612.C) {
            e612.f(false);
        }
        return c0589Fq2;
    }
}
