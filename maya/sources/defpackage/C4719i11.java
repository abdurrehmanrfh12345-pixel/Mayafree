package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* renamed from: i11, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4719i11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ U41 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4719i11(MayaForegroundService mayaForegroundService, U41 u41, String str, Context context, long j, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = u41;
        this.U = str;
        this.V = context;
        this.W = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4719i11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4719i11(this.S, this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        U41 u41 = this.T;
        MayaForegroundService mayaForegroundService = this.S;
        if (i == 0) {
            LX2.c(obj);
            C4468h11 c4468h11 = new C4468h11(null, u41, mayaForegroundService);
            this.R = 1;
            obj = AbstractC6067nP2.e(1200000L, c4468h11, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                W5.c("GIFT line said");
                U41.V(u41, this.U, false, false, 6);
                return c0589Fq2;
            }
            LX2.c(obj);
        }
        Boolean bool = (Boolean) obj;
        if ((bool != null ? bool.booleanValue() : false) && mayaForegroundService.O == u41) {
            LV lv = AbstractC7349sY.b;
            C4217g11 c4217g11 = new C4217g11(this.V, this.W, null);
            this.R = 2;
            if (KX2.h(lv, c4217g11, this) == enumC7579tT) {
                return enumC7579tT;
            }
            W5.c("GIFT line said");
            U41.V(u41, this.U, false, false, 6);
        }
        return c0589Fq2;
    }
}
