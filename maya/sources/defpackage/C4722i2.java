package defpackage;

import org.json.JSONObject;

/* renamed from: i2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4722i2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C4971j2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4722i2(C4971j2 c4971j2, CS cs) {
        super(2, cs);
        this.T = c4971j2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4722i2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4722i2 c4722i2 = new C4722i2(this.T, cs);
        c4722i2.S = obj;
        return c4722i2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|2|(1:(1:5)(2:18|19))(8:20|(2:22|(1:24))|7|8|9|(1:11)|13|14)|6|7|8|9|(0)|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0055 A[Catch: all -> 0x0058, TRY_LEAVE, TryCatch #1 {all -> 0x0058, blocks: (B:9:0x0051, B:11:0x0055), top: B:8:0x0051 }] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC0439Ef0 interfaceC0439Ef0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C4971j2 c4971j2 = this.T;
        if (i == 0) {
            LX2.c(obj);
            if (c4971j2.i()) {
                JSONObject jSONObject = new JSONObject();
                this.R = 1;
                obj = KX2.h(AbstractC7349sY.b, new R1(c4971j2, "POST", "/auth/unlink-device", jSONObject, null), this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            }
            c4971j2.h().edit().clear().apply();
            interfaceC0439Ef0 = c4971j2.e;
            if (interfaceC0439Ef0 != null) {
                interfaceC0439Ef0.a();
            }
            return C0589Fq2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        c4971j2.h().edit().clear().apply();
        interfaceC0439Ef0 = c4971j2.e;
        if (interfaceC0439Ef0 != null) {
        }
        return C0589Fq2.a;
    }
}
