package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;

/* renamed from: m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5712m extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5712m(Context context, CS cs) {
        super(2, cs);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5712m) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5712m c5712m = new C5712m(this.T, cs);
        c5712m.S = obj;
        return c5712m;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0049  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        boolean z;
        boolean z2;
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
            MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
            if (mayaAccessibilityService2 != null) {
                RV rv = AbstractC7349sY.a;
                C2646Zl0 c2646Zl0 = AbstractC5315kP0.a;
                C5462l c5462l = new C5462l(mayaAccessibilityService2, null);
                this.S = interfaceC7329sT;
                this.R = 1;
                obj = KX2.h(c2646Zl0, c5462l, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            }
            z = false;
            if (!z && this.T.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0) {
                Context context = this.T;
                try {
                    C1727Qp1 k = UG.k(context);
                    String str = (String) k.N;
                    String str2 = (String) k.O;
                    ContentResolver contentResolver = context.getContentResolver();
                    rk1 = Boolean.valueOf(Settings.Secure.putString(contentResolver, "enabled_accessibility_services", AbstractC6571pQ2.l(Settings.Secure.getString(contentResolver, "enabled_accessibility_services"), str, str2)));
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (!(rk1 instanceof RK1)) {
                    z2 = true;
                    File file = W5.a;
                    W5.c("A11Y turn-off self=" + z + " setting=" + z2);
                    return Boolean.valueOf(!z || z2);
                }
            }
            z2 = false;
            File file2 = W5.a;
            W5.c("A11Y turn-off self=" + z + " setting=" + z2);
            return Boolean.valueOf(!z || z2);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        if (((Boolean) obj).booleanValue()) {
            z = true;
            if (!z) {
                Context context2 = this.T;
                C1727Qp1 k2 = UG.k(context2);
                String str3 = (String) k2.N;
                String str22 = (String) k2.O;
                ContentResolver contentResolver2 = context2.getContentResolver();
                rk1 = Boolean.valueOf(Settings.Secure.putString(contentResolver2, "enabled_accessibility_services", AbstractC6571pQ2.l(Settings.Secure.getString(contentResolver2, "enabled_accessibility_services"), str3, str22)));
                if (!(rk1 instanceof RK1)) {
                }
            }
            z2 = false;
            File file22 = W5.a;
            W5.c("A11Y turn-off self=" + z + " setting=" + z2);
            return Boolean.valueOf(!z || z2);
        }
        z = false;
        if (!z) {
        }
        z2 = false;
        File file222 = W5.a;
        W5.c("A11Y turn-off self=" + z + " setting=" + z2);
        return Boolean.valueOf(!z || z2);
    }
}
