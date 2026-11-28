package defpackage;

import android.net.Uri;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class YC2 extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public Object R;
    public C5269kD2 S;
    public int T;
    public final /* synthetic */ C5269kD2 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ C4242g71 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ boolean a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YC2(C5269kD2 c5269kD2, String str, String str2, boolean z, C4242g71 c4242g71, String str3, boolean z2, CS cs) {
        super(1, cs);
        this.U = c5269kD2;
        this.V = str;
        this.W = str2;
        this.X = z;
        this.Y = c4242g71;
        this.Z = str3;
        this.a0 = z2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        String str = this.Z;
        boolean z = this.a0;
        return new YC2(this.U, this.V, this.W, this.X, this.Y, str, z, (CS) obj).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        C5269kD2 c5269kD2;
        JSONObject jSONObject;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        String str2 = this.V;
        C5269kD2 c5269kD22 = this.U;
        if (i == 0) {
            LX2.c(obj);
            if (C4039fJ1.c(c5269kD22.i, str2)) {
                return AbstractC8195vw.s("success", "message", AbstractC6454oy.g(new StringBuilder("Ye file '"), this.W, "' ko abhi bheji hi thi — dobara nahi bhej rahi (repeat rok diya)."), true);
            }
            String l = C5269kD2.l();
            C9014zC2 f = c5269kD22.f(this.X);
            C4242g71 c4242g71 = this.Y;
            Uri uri = c4242g71.b;
            this.R = l;
            this.S = c5269kD22;
            this.T = 1;
            Object O = f.O(this.W, uri, c4242g71.d, this.Z, this.a0, this);
            if (O == enumC7579tT) {
                return enumC7579tT;
            }
            str = l;
            obj = O;
            c5269kD2 = c5269kD22;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jSONObject = (JSONObject) this.R;
                LX2.c(obj);
                return jSONObject;
            }
            c5269kD2 = this.S;
            str = (String) this.R;
            LX2.c(obj);
        }
        C3208c00 c3208c00 = C5269kD2.n;
        c5269kD2.getClass();
        JSONObject p = C5269kD2.p((PB2) obj);
        if (!p.optBoolean("success")) {
            c5269kD22.i.b(str2);
            return p;
        }
        this.R = p;
        this.S = null;
        this.T = 2;
        if (c5269kD22.n(str, this) == enumC7579tT) {
            return enumC7579tT;
        }
        jSONObject = p;
        return jSONObject;
    }
}
