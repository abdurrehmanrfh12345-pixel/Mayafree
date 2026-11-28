package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;

/* renamed from: Mj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1285Mj implements InterfaceC1151Lb0 {
    public final /* synthetic */ int N = 1;
    public final /* synthetic */ Context O;

    public C1285Mj(InterfaceC7329sT interfaceC7329sT, Context context) {
        this.O = context;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:20|(1:22)(3:38|(1:42)|36)|23|24|25|26|27|28|(3:30|(1:32)(1:35)|33)|36) */
    @Override // defpackage.InterfaceC1151Lb0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(Object obj, CS cs) {
        boolean z;
        switch (this.N) {
            case 0:
                AbstractC3925er2 abstractC3925er2 = (AbstractC3925er2) obj;
                boolean z2 = abstractC3925er2 instanceof C3424cr2;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (!z2) {
                    if ((abstractC3925er2 instanceof C3174br2) && AbstractC2628Zg2.f(((C3174br2) abstractC3925er2).a)) {
                        z = false;
                    }
                    return c0589Fq2;
                }
                z = ((C3424cr2) abstractC3925er2).a.a.e;
                SharedPreferences sharedPreferences = C6648pk.b.G(this.O).a;
                if (sharedPreferences.getBoolean("support_granted", false) != z) {
                    sharedPreferences.edit().putBoolean("support_granted", z).apply();
                    File file = W5.a;
                    W5.c("SUPPORT pack ".concat(z ? "present" : "gone"));
                }
                return c0589Fq2;
            default:
                if (((Boolean) obj).booleanValue()) {
                    C3707e c3707e = C3707e.a;
                    MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
                    MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                    if (TX2.b(mayaAccessibilityService2 != null ? mayaAccessibilityService2.k() : null, "com.instagram.android")) {
                        PG1 pg1 = PG1.a;
                        if (PG1.d(this.O) || PG1.c(this.O)) {
                            pg1.h(this.O);
                        }
                    }
                } else {
                    PG1.a.i("Maya is off");
                }
                return C0589Fq2.a;
        }
    }

    public C1285Mj(Context context) {
        this.O = context;
    }
}
