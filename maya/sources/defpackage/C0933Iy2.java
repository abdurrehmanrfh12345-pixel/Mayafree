package defpackage;

import org.json.JSONObject;

/* renamed from: Iy2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0933Iy2 extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public int R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C2076Ty2 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ boolean X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0933Iy2(String str, String str2, C2076Ty2 c2076Ty2, String str3, boolean z, boolean z2, CS cs) {
        super(1, cs);
        this.S = str;
        this.T = str2;
        this.U = c2076Ty2;
        this.V = str3;
        this.W = z;
        this.X = z2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        boolean z = this.W;
        boolean z2 = this.X;
        return new C0933Iy2(this.S, this.T, this.U, this.V, z, z2, (CS) obj).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        String str = this.S;
        if (i == 0) {
            LX2.c(obj);
            if (C4039fJ1.c(AbstractC0621Fy2.b, str)) {
                return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(new StringBuilder("Ye same voice note '"), this.T, "' ko abhi bheja hi tha — dobara nahi bhej rahi (repeat rok diya)."), true);
            }
            this.R = 1;
            obj = C2076Ty2.d(this.U, this.T, this.V, this.W, this.X, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (!jSONObject.optBoolean("success") && AbstractC0621Fy2.a.a(AbstractC0389Ds2.a.get(), System.currentTimeMillis(), this.T) == null) {
            AbstractC0621Fy2.b.b(str);
        }
        return jSONObject;
    }
}
