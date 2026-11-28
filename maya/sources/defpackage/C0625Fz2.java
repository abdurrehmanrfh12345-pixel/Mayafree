package defpackage;

import android.app.WallpaperManager;
import android.content.Context;
import java.io.File;

/* renamed from: Fz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0625Fz2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0625Fz2(Context context, int i, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0625Fz2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0625Fz2 c0625Fz2 = new C0625Fz2(this.S, this.T, cs);
        c0625Fz2.R = obj;
        return c0625Fz2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        Object rk12;
        Object rk13;
        LX2.c(obj);
        C1248Lz2 c1248Lz2 = C1248Lz2.a;
        try {
            rk1 = WallpaperManager.getInstance(this.S);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        WallpaperManager wallpaperManager = (WallpaperManager) rk1;
        if (wallpaperManager == null) {
            return EnumC0209Bz2.NO_SERVICE;
        }
        try {
            rk12 = Boolean.valueOf(wallpaperManager.isWallpaperSupported() && wallpaperManager.isSetWallpaperAllowed());
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        Object obj2 = Boolean.TRUE;
        if (rk12 instanceof RK1) {
            rk12 = obj2;
        }
        if (!((Boolean) rk12).booleanValue()) {
            return EnumC0209Bz2.NOT_ALLOWED;
        }
        try {
            wallpaperManager.clear(this.T);
            rk13 = C0589Fq2.a;
        } catch (Throwable th3) {
            rk13 = new RK1(th3);
        }
        Throwable a = SK1.a(rk13);
        if (a == null) {
            return EnumC0209Bz2.RAN;
        }
        File file = W5.a;
        W5.c("WALLPAPER clear threw ".concat(a.getClass().getSimpleName()));
        return EnumC0209Bz2.THREW;
    }
}
