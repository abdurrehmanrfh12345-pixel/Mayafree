package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: gX0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4345gX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4345gX0(CS cs, MayaForegroundService mayaForegroundService, String str) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4345gX0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4345gX0(cs, this.S, this.T);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        MayaForegroundService mayaForegroundService = this.S;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (MayaForegroundService.l1(mayaForegroundService, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        U41 u41 = mayaForegroundService.O;
        String str = this.T;
        if (u41 == null || ((Boolean) MayaForegroundService.t6.getValue()).booleanValue()) {
            mayaForegroundService.H2(str, "session went down while waiting");
        } else {
            U41.V(u41, str, false, false, 6);
        }
        return C0589Fq2.a;
    }
}
