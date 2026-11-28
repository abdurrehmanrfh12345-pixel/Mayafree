package defpackage;

import android.content.Context;

/* renamed from: hk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4649hk1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ J40 U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4649hk1(Context context, J40 j40, Object obj, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = j40;
        this.V = obj;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4649hk1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4649hk1 c4649hk1 = new C4649hk1(this.T, this.U, this.V, cs);
        c4649hk1.S = obj;
        return c4649hk1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1974Sz0 interfaceC1974Sz0;
        Throwable th;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            F82 d = KX2.d((InterfaceC7329sT) this.S, null, 0, new C4398gk1(this.T, this.V, null), 3);
            try {
                C0767Hj0 c0767Hj0 = C0767Hj0.g0;
                Context context = this.T;
                GA1 ga1 = GA1.a;
                J40 j40 = this.U;
                Object obj2 = this.V;
                this.S = d;
                this.R = 1;
                Object r = c0767Hj0.r(context, ga1, j40, obj2, this);
                if (r == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC1974Sz0 = d;
                obj = r;
            } catch (Throwable th2) {
                interfaceC1974Sz0 = d;
                th = th2;
                interfaceC1974Sz0.g(null);
                throw th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1974Sz0 = (InterfaceC1974Sz0) this.S;
            try {
                LX2.c(obj);
            } catch (Throwable th3) {
                th = th3;
                interfaceC1974Sz0.g(null);
                throw th;
            }
        }
        InterfaceC2639Zj1 interfaceC2639Zj1 = (InterfaceC2639Zj1) obj;
        interfaceC1974Sz0.g(null);
        return interfaceC2639Zj1;
    }
}
