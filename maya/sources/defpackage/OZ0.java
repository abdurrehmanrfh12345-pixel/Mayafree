package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class OZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public long R;
    public int S;
    public final /* synthetic */ C8811yO1 T;
    public final /* synthetic */ MayaForegroundService U;
    public final /* synthetic */ long V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OZ0(C8811yO1 c8811yO1, MayaForegroundService mayaForegroundService, long j, String str, CS cs) {
        super(2, cs);
        this.T = c8811yO1;
        this.U = mayaForegroundService;
        this.V = j;
        this.W = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((OZ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new OZ0(this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        long j;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            j = this.T.j + 1800000;
        } else {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                return C0589Fq2.a;
            }
            j = this.R;
            LX2.c(obj);
        }
        do {
            if ((!this.U.t0 && !this.U.r0 && !this.U.p0) || System.currentTimeMillis() >= j) {
                if (this.U.t0 || this.U.r0 || this.U.p0) {
                    MayaForegroundService mayaForegroundService = this.U;
                    C8811yO1 c8811yO1 = this.T;
                    this.S = 2;
                    if (mayaForegroundService.K1(c8811yO1, "phone call", this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    MayaForegroundService mayaForegroundService2 = this.U;
                    long j2 = this.V;
                    String str = this.W;
                    this.S = 3;
                    if (MayaForegroundService.g0(mayaForegroundService2, j2, str, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                return C0589Fq2.a;
            }
            this.R = j;
            this.S = 1;
        } while (AbstractC4040fJ2.d(15000L, this) != enumC7579tT);
        return enumC7579tT;
    }
}
