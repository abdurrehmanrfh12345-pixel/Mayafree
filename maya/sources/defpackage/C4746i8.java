package defpackage;

import android.content.Context;

/* renamed from: i8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4746i8 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4746i8(Context context, CS cs) {
        super(2, cs);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4746i8) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4746i8 c4746i8 = new C4746i8(this.T, cs);
        c4746i8.S = obj;
        return c4746i8;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                Context context = this.T;
                if (C0767Hj0.S(context)) {
                    C5496l8 c5496l8 = C5496l8.a;
                    this.R = 1;
                    if (C5496l8.g(3, 12, 0L, this, context, false) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
