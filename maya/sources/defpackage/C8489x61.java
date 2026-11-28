package defpackage;

import android.content.Context;
import com.getmaya.android.wallpaper.MayaWallpaperService;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: x61, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8489x61 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6906qm S;
    public final /* synthetic */ MayaWallpaperService T;
    public final /* synthetic */ E61 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8489x61(C6906qm c6906qm, MayaWallpaperService mayaWallpaperService, E61 e61, CS cs) {
        super(2, cs);
        this.S = c6906qm;
        this.T = mayaWallpaperService;
        this.U = e61;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8489x61) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8489x61(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            File file = W5.a;
            C6906qm c6906qm = this.S;
            YK1.d("WALLPAPER self-heal refetch ", c6906qm.a);
            ConcurrentHashMap concurrentHashMap = AbstractC0570Fm.a;
            MayaWallpaperService mayaWallpaperService = this.T;
            AbstractC0570Fm.a(mayaWallpaperService.getApplicationContext(), c6906qm);
            C0021Ae2 c0021Ae2 = C1401Nm.a;
            Context applicationContext = mayaWallpaperService.getApplicationContext();
            this.R = 1;
            if (KX2.h(AbstractC7349sY.b, new C1297Mm(applicationContext, c6906qm, C2085Ub.q0, null), this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        E61 e61 = this.U;
        e61.r = false;
        RV rv = AbstractC7349sY.a;
        C2646Zl0 c2646Zl0 = AbstractC5315kP0.a;
        C8239w61 c8239w61 = new C8239w61(e61, null);
        this.R = 2;
        if (KX2.h(c2646Zl0, c8239w61, this) == enumC7579tT) {
            return enumC7579tT;
        }
        return C0589Fq2.a;
    }
}
