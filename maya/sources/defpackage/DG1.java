package defpackage;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class DG1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ PackageManager S;
    public final /* synthetic */ Intent T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DG1(PackageManager packageManager, Intent intent, CS cs) {
        super(2, cs);
        this.S = packageManager;
        this.T = intent;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((DG1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        DG1 dg1 = new DG1(this.S, this.T, cs);
        dg1.R = obj;
        return dg1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [RK1] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.Collection, java.util.ArrayList] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        ?? rk1;
        LX2.c(obj);
        PackageManager packageManager = this.S;
        try {
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(this.T, 0);
            rk1 = new ArrayList(UK.t(queryIntentActivities, 10));
            for (ResolveInfo resolveInfo : queryIntentActivities) {
                String str = resolveInfo.activityInfo.name;
                CharSequence loadLabel = resolveInfo.loadLabel(packageManager);
                String obj2 = loadLabel != null ? loadLabel.toString() : null;
                if (obj2 == null) {
                    obj2 = "";
                }
                rk1.add(new C4027fG1(str, obj2));
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return rk1 instanceof RK1 ? H30.N : rk1;
    }
}
