package defpackage;

import org.json.JSONObject;

/* renamed from: Jy2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1037Jy2 extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public int R;
    public final /* synthetic */ C2076Ty2 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ boolean W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1037Jy2(C2076Ty2 c2076Ty2, String str, String str2, boolean z, boolean z2, CS cs) {
        super(1, cs);
        this.S = c2076Ty2;
        this.T = str;
        this.U = str2;
        this.V = z;
        this.W = z2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        boolean z = this.V;
        boolean z2 = this.W;
        return new C1037Jy2(this.S, this.T, this.U, z, z2, (CS) obj).u(C0589Fq2.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008b A[RETURN] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C0725Gy2 a;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            C2076Ty2 c2076Ty2 = this.S;
            c2076Ty2.getClass();
            String str = this.T;
            String s = AbstractC5894mj.s("voicenote:", AbstractC1564Pa2.s0(str).toString());
            String str2 = this.U;
            boolean z = this.V;
            if (z && (a = AbstractC0205By2.a(s, str2)) != null) {
                String g = AbstractC6454oy.g(AbstractC1815Rl1.i(AbstractC1564Pa2.s0(str2).toString(), "\n[voice:"), a.c, "]");
                if (JT1.b(s, g)) {
                    obj = c2076Ty2.i(str, str2, a, this.W, true, true, this);
                } else if (JT1.a(s, g)) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", "CONFIRM_REQUIRED — user ne abhi tak 'haan' nahi bola, isliye voice note bheja NAHI. Preview unhe suna do (agar nahi sunaya) aur unke jawab ka intezaar karo; 'haan' ke baad hi confirmed=true ke saath dobara bulao.", true);
                    obj = s2;
                    if (!AbstractC2396Xa2.p("needs_input")) {
                        s2.put("_reason", "needs_input");
                        obj = s2;
                    }
                }
                if (obj != enumC7579tT) {
                    return enumC7579tT;
                }
            }
            obj = c2076Ty2.e(str, str2, z, this);
            if (obj != enumC7579tT) {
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
