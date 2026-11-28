package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: aZ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2849aZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ long S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2849aZ0(long j, CS cs, MayaForegroundService mayaForegroundService) {
        super(2, cs);
        this.S = j;
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2849aZ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2849aZ0(this.S, cs, this.T);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            M92 m92 = MayaForegroundService.D5;
            EnumC5732m41 enumC5732m41 = EnumC5732m41.O;
            m92.getClass();
            m92.j(null, enumC5732m41);
            long j = this.S;
            this.R = 1;
            if (AbstractC4040fJ2.d(j, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        boolean z = this.T.i2;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (z) {
            return c0589Fq2;
        }
        U41 u41 = this.T.O;
        if (u41 != null) {
            u41.b0(true);
        }
        MayaForegroundService mayaForegroundService = this.T;
        mayaForegroundService.O = null;
        MayaForegroundService.g3(mayaForegroundService, true, false, 2);
        return c0589Fq2;
    }
}
