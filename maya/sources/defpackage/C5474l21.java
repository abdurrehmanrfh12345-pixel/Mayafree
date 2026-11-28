package defpackage;

import android.content.Context;

/* renamed from: l21, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5474l21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5474l21(Context context, CS cs) {
        super(2, cs);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5474l21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5474l21(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        F82 f82;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            G81 m = G81.o.m(this.S);
            C3494d81 c3494d81 = C3494d81.a;
            C71 c71 = C71.o;
            if (c71.i.get() && (f82 = c71.k) != null) {
                f82.g(null);
            }
            m.k.r();
            this.R = 1;
            if (m.o(this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            ((SK1) obj).getClass();
        }
        return C0589Fq2.a;
    }
}
