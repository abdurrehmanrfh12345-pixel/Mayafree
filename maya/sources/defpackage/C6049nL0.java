package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;

/* renamed from: nL0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6049nL0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ C0018Ae S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6049nL0(Context context, C0018Ae c0018Ae, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = c0018Ae;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6049nL0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6049nL0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        try {
            PackageInfo packageInfo = this.R.getPackageManager().getPackageInfo(this.S.b, 0);
            return new C1058Ke(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode, packageInfo.lastUpdateTime);
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return null;
        }
    }
}
