package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: x80, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8496x80 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8496x80(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8496x80) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8496x80(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        Object rk12;
        Object rk13;
        LX2.c(obj);
        Context context = this.R;
        PackageManager packageManager = context.getPackageManager();
        Intent addCategory = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER");
        Set h = HP2.h(context);
        String packageName = context.getPackageName();
        try {
            rk1 = packageManager.queryIntentActivities(addCategory, 0);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj2 = H30.N;
        if (rk1 instanceof RK1) {
            rk1 = obj2;
        }
        List<ResolveInfo> list = (Iterable) rk1;
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ResolveInfo) it.next()).activityInfo.packageName);
        }
        List E = SK.E(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : E) {
            if (!AbstractC7746u80.a((String) obj3, packageName, h)) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            try {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
                try {
                    rk13 = AbstractC4797iK2.c(packageManager.getApplicationIcon(applicationInfo));
                } catch (Throwable th2) {
                    rk13 = new RK1(th2);
                }
                if (rk13 instanceof RK1) {
                    rk13 = null;
                }
                Bitmap bitmap = (Bitmap) rk13;
                rk12 = new C1381Nh(str, packageManager.getApplicationLabel(applicationInfo).toString(), bitmap != null ? new C4109fb(bitmap) : null);
            } catch (Throwable th3) {
                rk12 = new RK1(th3);
            }
            C1381Nh c1381Nh = (C1381Nh) (rk12 instanceof RK1 ? null : rk12);
            if (c1381Nh != null) {
                arrayList3.add(c1381Nh);
            }
        }
        return arrayList3;
    }
}
