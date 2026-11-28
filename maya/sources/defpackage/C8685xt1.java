package defpackage;

import android.content.Context;

/* renamed from: xt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8685xt1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6906qm S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8685xt1(C6906qm c6906qm, CS cs, Context context) {
        super(2, cs);
        this.S = c6906qm;
        this.T = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8685xt1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8685xt1(this.S, cs, this.T);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C0362Dm c0362Dm = C0362Dm.a;
            C6906qm c6906qm = this.S;
            String str = c6906qm.a;
            Z6 z6 = new Z6(this.T, c6906qm, null, 8);
            this.R = 1;
            obj = c0362Dm.d(str, z6, this);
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
