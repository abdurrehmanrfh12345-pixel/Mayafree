package defpackage;

import android.content.Context;

/* renamed from: q92, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6753q92 extends AbstractC8122vd2 implements InterfaceC1063Kf0 {
    public int R;
    public /* synthetic */ String S;
    public /* synthetic */ long T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6753q92(Context context, int i, CS cs) {
        super(3, cs);
        this.U = context;
        this.V = i;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        long longValue = ((Number) obj2).longValue();
        C6753q92 c6753q92 = new C6753q92(this.U, this.V, (CS) obj3);
        c6753q92.S = (String) obj;
        c6753q92.T = longValue;
        return c6753q92.u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            String str = this.S;
            long j = this.T;
            C7752u92 c7752u92 = C7752u92.a;
            this.R = 1;
            obj = C7752u92.a(this.U, str, j, this.V, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
