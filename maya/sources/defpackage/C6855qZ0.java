package defpackage;

import android.content.pm.PackageInfo;
import com.getmaya.android.core.MayaForegroundService;

/* renamed from: qZ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6855qZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6855qZ0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6855qZ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6855qZ0 c6855qZ0 = new C6855qZ0(this.T, cs);
        c6855qZ0.S = obj;
        return c6855qZ0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095 A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        IW1 d;
        long j;
        long j2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        Object obj2 = this.R;
        MayaForegroundService mayaForegroundService = this.T;
        if (obj2 == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            try {
                AX2.c(mayaForegroundService.getApplicationContext());
            } catch (Throwable unused) {
            }
            try {
                AbstractC6293oJ2.d(mayaForegroundService.getApplicationContext());
            } catch (Throwable unused2) {
            }
            IW1 d2 = IW1.g.d(mayaForegroundService.getApplicationContext());
            this.S = interfaceC7329sT;
            this.R = 1;
            obj2 = interfaceC7329sT;
            if (d2.y(this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (obj2 != 1) {
                if (obj2 != 2) {
                    if (obj2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    return C0589Fq2.a;
                }
                LX2.c(obj);
                PackageInfo packageInfo = mayaForegroundService.getPackageManager().getPackageInfo(mayaForegroundService.getPackageName(), 0);
                d = IW1.g.d(mayaForegroundService.getApplicationContext());
                j = packageInfo.firstInstallTime;
                j2 = packageInfo.lastUpdateTime;
                this.S = null;
                this.R = 3;
                if (d.a(j, j2, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                return C0589Fq2.a;
            }
            InterfaceC7329sT interfaceC7329sT2 = (InterfaceC7329sT) this.S;
            LX2.c(obj);
            obj2 = interfaceC7329sT2;
        }
        IW1 d3 = IW1.g.d(mayaForegroundService.getApplicationContext());
        this.S = obj2;
        this.R = 2;
        if (d3.z(this) == enumC7579tT) {
            return enumC7579tT;
        }
        PackageInfo packageInfo2 = mayaForegroundService.getPackageManager().getPackageInfo(mayaForegroundService.getPackageName(), 0);
        d = IW1.g.d(mayaForegroundService.getApplicationContext());
        j = packageInfo2.firstInstallTime;
        j2 = packageInfo2.lastUpdateTime;
        this.S = null;
        this.R = 3;
        if (d.a(j, j2, this) == enumC7579tT) {
        }
        return C0589Fq2.a;
    }
}
