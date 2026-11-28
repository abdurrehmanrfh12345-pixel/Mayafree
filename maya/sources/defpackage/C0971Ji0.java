package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: Ji0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0971Ji0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ InterfaceC0959Jf0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0971Ji0(InterfaceC0959Jf0 interfaceC0959Jf0, String str, String str2, CS cs) {
        super(2, cs);
        this.S = interfaceC0959Jf0;
        this.T = str;
        this.U = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0971Ji0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0971Ji0(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                InterfaceC0959Jf0 interfaceC0959Jf0 = this.S;
                C0659Gi0 c0659Gi0 = new C0659Gi0(new C8890yi0(this.T), this.U);
                this.R = 1;
                obj = interfaceC0959Jf0.j(c0659Gi0, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            return (JSONObject) obj;
        } catch (C0763Hi0 e) {
            JSONObject i2 = IB0.i("success", false);
            i2.put("message", e.N);
            return i2;
        } catch (JSONException unused) {
            return AbstractC8195vw.s("success", "message", "GitHub ka jawab samajh nahi aaya — thodi der me phir try karti hoon.", false);
        }
    }
}
