package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: t21, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7473t21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7473t21(MayaForegroundService mayaForegroundService, String str, String str2, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = str;
        this.U = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7473t21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7473t21(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        MayaForegroundService mayaForegroundService = this.S;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            obj = MayaForegroundService.h(15000L, this, mayaForegroundService);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (!booleanValue) {
            return c0589Fq2;
        }
        U41 u41 = mayaForegroundService.O;
        if (u41 != null) {
            U41.V(u41, this.T, true, false, 4);
        }
        String str = this.U;
        if (str != null && !AbstractC2396Xa2.p(str)) {
            C8266wD0 c8266wD0 = C8266wD0.a;
            C8266wD0.d(str);
        }
        return c0589Fq2;
    }
}
