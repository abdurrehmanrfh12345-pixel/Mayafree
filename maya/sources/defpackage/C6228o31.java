package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* renamed from: o31, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6228o31 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ long T;
    public final /* synthetic */ long U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6228o31(MayaForegroundService mayaForegroundService, long j, long j2, int i, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = j;
        this.U = j2;
        this.V = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6228o31) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6228o31(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(25000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        long j = this.S.g4;
        long j2 = this.T;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (j == j2 && !this.S.d0) {
            MayaForegroundService mayaForegroundService = this.S;
            U41 u41 = mayaForegroundService.O;
            long j3 = this.T;
            long j4 = this.U;
            int C = AbstractC8195vw.C((mayaForegroundService.O0 >= j3 || (this.S.U0 || (u41 != null && u41.e0.R()))) ? 1 : ((this.S.h4 >= j4 || this.S.i4 >= j4) && this.V < 2) ? 2 : 3);
            if (C == 1) {
                String str = this.S.i4 >= this.U ? "the ears switched" : "socket dropped";
                File file = W5.a;
                W5.c("WAKE follow-up window restarted — " + str + " inside it (n=" + (this.V + 1) + ")");
                this.S.F3(this.V + 1);
            } else {
                if (C != 2 || u41 == null) {
                    return c0589Fq2;
                }
                W5.c("WAKE no follow-up in 25s — back to standby");
                this.S.U1();
            }
        }
        return c0589Fq2;
    }
}
