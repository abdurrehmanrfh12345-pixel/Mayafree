package defpackage;

import android.content.pm.PackageManager;
import java.util.List;

/* renamed from: hh1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4637hh1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4887ih1 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4637hh1(C4887ih1 c4887ih1, String str, CS cs) {
        super(2, cs);
        this.R = c4887ih1;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4637hh1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4637hh1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        C2419Xg1 b;
        LX2.c(obj);
        C4887ih1 c4887ih1 = this.R;
        String str = this.S;
        if (str != null) {
            List list = C4887ih1.b;
            c4887ih1.getClass();
            if (!AbstractC2396Xa2.p(str) && (b = c4887ih1.b(str, true)) != null) {
                return b;
            }
        }
        PackageManager packageManager = c4887ih1.a.getPackageManager();
        for (String str2 : C4887ih1.b) {
            if (packageManager.getLaunchIntentForPackage(str2) != null) {
                try {
                    rk1 = packageManager.getApplicationLabel(packageManager.getApplicationInfo(str2, 0)).toString();
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                String str3 = (String) rk1;
                if (str3 == null) {
                    str3 = "Notes";
                }
                return new C2419Xg1(str2, str3);
            }
        }
        C2419Xg1 b2 = c4887ih1.b("notes", false);
        if (b2 != null) {
            return b2;
        }
        C2419Xg1 b3 = c4887ih1.b("notepad", false);
        if (b3 != null) {
            return b3;
        }
        C2419Xg1 b4 = c4887ih1.b("memo", false);
        return b4 == null ? c4887ih1.b("keep", false) : b4;
    }
}
