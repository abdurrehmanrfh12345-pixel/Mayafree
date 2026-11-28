package defpackage;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class XV0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ LA2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XV0(LA2 la2, CS cs) {
        super(2, cs);
        this.S = la2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((XV0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new XV0(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            JSONObject jSONObject = new JSONObject();
            this.R = 1;
            obj = this.S.c("get_weather", jSONObject, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        if (jSONObject2.optBoolean("success")) {
            return jSONObject2.optString("message");
        }
        return null;
    }
}
