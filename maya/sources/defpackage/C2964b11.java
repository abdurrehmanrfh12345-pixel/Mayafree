package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: b11, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2964b11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public long R;
    public U41 S;
    public int T;
    public final /* synthetic */ long U;
    public final /* synthetic */ MayaForegroundService V;
    public final /* synthetic */ long W;
    public final /* synthetic */ long X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2964b11(long j, MayaForegroundService mayaForegroundService, long j2, long j3, CS cs) {
        super(2, cs);
        this.U = j;
        this.V = mayaForegroundService;
        this.W = j2;
        this.X = j3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2964b11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2964b11(this.U, this.V, this.W, this.X, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0094 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0066 -> B:26:0x0069). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        long j;
        U41 u41;
        U41 u412;
        U41 u413;
        MayaForegroundService mayaForegroundService;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            long j2 = this.U;
            this.T = 1;
            if (AbstractC4040fJ2.d(j2, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    u413 = this.S;
                    LX2.c(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        return c0589Fq2;
                    }
                    u412 = u413;
                    if (!this.V.i2 && !this.V.d0) {
                        mayaForegroundService = this.V;
                        if (mayaForegroundService.O == u412) {
                            mayaForegroundService.B1();
                            this.V.u3("goaway");
                            U41 u414 = this.V.O;
                            if (u414 != null) {
                                u414.b0(true);
                            }
                            MayaForegroundService mayaForegroundService2 = this.V;
                            mayaForegroundService2.O = null;
                            MayaForegroundService.g3(mayaForegroundService2, true, false, 2);
                        }
                    }
                    return c0589Fq2;
                }
                j = this.R;
                LX2.c(obj);
                j += 250;
                u41 = this.V.O;
                if (u41 == null && u41.e0.R() && j < this.W) {
                    this.R = j;
                    this.T = 2;
                    if (AbstractC4040fJ2.d(250L, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    j += 250;
                    u41 = this.V.O;
                    if (u41 == null) {
                    }
                    if (!this.V.i2) {
                        MayaForegroundService mayaForegroundService3 = this.V;
                        u412 = mayaForegroundService3.O;
                        if (u412 != null) {
                        }
                        if (!this.V.i2) {
                        }
                    }
                    return c0589Fq2;
                }
                if (!this.V.i2 && !this.V.d0) {
                    MayaForegroundService mayaForegroundService32 = this.V;
                    u412 = mayaForegroundService32.O;
                    if (u412 != null) {
                        long j3 = this.X;
                        this.S = u412;
                        this.T = 3;
                        obj = MayaForegroundService.h1(mayaForegroundService32, u412, j3, this);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        u413 = u412;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                    }
                    if (!this.V.i2) {
                        mayaForegroundService = this.V;
                        if (mayaForegroundService.O == u412) {
                        }
                    }
                }
                return c0589Fq2;
            }
            LX2.c(obj);
        }
        if (!this.V.i2 && !this.V.d0) {
            j = 0;
            u41 = this.V.O;
            if (u41 == null) {
            }
            if (!this.V.i2) {
            }
        }
        return c0589Fq2;
    }
}
