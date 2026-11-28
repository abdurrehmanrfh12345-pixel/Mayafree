package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* loaded from: classes.dex */
public final class WY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WY0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((WY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new WY0(this.S, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x008e  */
    /* JADX WARN: Type inference failed for: r1v3, types: [vd2, Jf0] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                S82 s82 = new S82(this.S.getApplicationContext());
                ?? abstractC8122vd2 = new AbstractC8122vd2(2, null);
                this.R = 1;
                obj = S82.c(s82, 6000L, abstractC8122vd2, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    if (this.S.d0) {
                        MayaForegroundService mayaForegroundService = this.S;
                        if (mayaForegroundService.O == null && mayaForegroundService.f0 == null) {
                            mayaForegroundService.j3();
                        }
                    }
                    return C0589Fq2.a;
                }
                LX2.c(obj);
            }
            L82 l82 = (L82) obj;
            this.S.b4 = false;
            if (l82 instanceof I82) {
                W5.c("APPLOCK SOS words heard with the wake word off - starting a session");
                MayaForegroundService.c1(this.S, ((I82) l82).a);
            } else if (l82 instanceof K82) {
                File file = W5.a;
                AbstractC8195vw.v("APPLOCK SOS ears unavailable (", ((K82) l82).a, ") - a session instead, SOS must not be lost");
                MayaForegroundService.c1(this.S, null);
            } else if (TX2.b(l82, J82.a)) {
                W5.c("APPLOCK no SOS words - back to standby");
                this.R = 2;
                if (AbstractC4040fJ2.d(200L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                if (this.S.d0) {
                }
            }
            return C0589Fq2.a;
        } catch (Throwable th) {
            this.S.b4 = false;
            throw th;
        }
    }
}
