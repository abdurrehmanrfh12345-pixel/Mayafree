package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: h11, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4468h11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ U41 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4468h11(CS cs, U41 u41, MayaForegroundService mayaForegroundService) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = u41;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4468h11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4468h11(cs, this.T, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            obj = MayaForegroundService.q0(this, this.T, this.S);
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
