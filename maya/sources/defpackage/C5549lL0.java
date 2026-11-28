package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;

/* renamed from: lL0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5549lL0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ String S;
    public final /* synthetic */ File T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5549lL0(Context context, String str, File file, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = str;
        this.T = file;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5549lL0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5549lL0(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        Object rk12;
        CharSequence loadLabel;
        LX2.c(obj);
        Context context = this.R;
        File file = this.T;
        PackageManager packageManager = context.getPackageManager();
        try {
            rk1 = packageManager.getPackageArchiveInfo(file.getPath(), 0);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        PackageInfo packageInfo = (PackageInfo) rk1;
        if (packageInfo == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        if (applicationInfo != null) {
            try {
                applicationInfo.sourceDir = file.getPath();
            } catch (Throwable th2) {
                rk12 = new RK1(th2);
            }
        }
        if (applicationInfo != null) {
            applicationInfo.publicSourceDir = file.getPath();
        }
        rk12 = (applicationInfo == null || (loadLabel = applicationInfo.loadLabel(packageManager)) == null) ? null : loadLabel.toString();
        if (rk12 instanceof RK1) {
            rk12 = null;
        }
        String str = (String) rk12;
        if (str == null) {
            str = "";
        }
        long longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
        String str2 = packageInfo.packageName;
        if (str2 == null) {
            return null;
        }
        if (AbstractC2396Xa2.p(str)) {
            str = packageInfo.packageName;
        }
        return new C0018Ae(this.S, longVersionCode, str2, str);
    }
}
