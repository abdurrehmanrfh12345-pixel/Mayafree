package defpackage;

import org.json.JSONObject;

/* renamed from: xa1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8609xa1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C9109za1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8609xa1(C9109za1 c9109za1, String str, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.S = c9109za1;
        this.T = str;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8609xa1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8609xa1(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            RV rv = AbstractC7349sY.a;
            C8359wa1 c8359wa1 = new C8359wa1(this.S, this.T, this.U, null);
            this.R = 1;
            obj = KX2.h(rv, c8359wa1, this);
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
