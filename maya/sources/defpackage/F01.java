package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.List;

/* loaded from: classes.dex */
public final class F01 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F01(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((F01) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new F01(this.S, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0076 A[RETURN] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            long j = this.S.L2;
            this.R = 1;
            if (AbstractC4040fJ2.d(j, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else if (i == 1) {
            LX2.c(obj);
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                if (!this.S.i2) {
                    return c0589Fq2;
                }
                MayaForegroundService.g3(this.S, true, false, 2);
                return c0589Fq2;
            }
            LX2.c(obj);
            if (!this.S.i2) {
                return c0589Fq2;
            }
            this.S.j2 = null;
            U41 u41 = this.S.O;
            if (u41 != null) {
                List list = U41.R0;
                u41.b0(false);
            }
            this.S.O = null;
            this.R = 3;
            if (AbstractC4040fJ2.d(800L, this) == enumC7579tT) {
                return enumC7579tT;
            }
            if (!this.S.i2) {
            }
        }
        if (this.S.i2) {
            return c0589Fq2;
        }
        MayaForegroundService mayaForegroundService = this.S;
        this.R = 2;
        if (mayaForegroundService.y1(15000L, this) == enumC7579tT) {
            return enumC7579tT;
        }
        if (!this.S.i2) {
        }
    }
}
