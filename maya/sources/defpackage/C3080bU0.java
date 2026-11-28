package defpackage;

import android.content.Context;

/* renamed from: bU0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3080bU0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ J92 U;
    public final /* synthetic */ C2663Zp1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3080bU0(boolean z, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp1, CS cs) {
        super(2, cs);
        this.S = z;
        this.T = context;
        this.U = interfaceC1367Nd1;
        this.V = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3080bU0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3080bU0(this.S, this.T, (InterfaceC1367Nd1) this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            if (this.S) {
                this.R = 1;
                if (AbstractC4040fJ2.d(400L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
            return C0589Fq2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        AS as = AbstractC2102Uf0.a;
        String str = "BLOCK shown kind=" + ((C8962z0) this.U.getValue()).a + " price=" + (this.V.h() > 0 ? "known" : "unknown");
        Context context = this.T;
        AbstractC2102Uf0.b(context, str);
        AbstractC2102Uf0.a(context);
        return C0589Fq2.a;
    }
}
