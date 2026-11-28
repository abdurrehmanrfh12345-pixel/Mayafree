package defpackage;

import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import android.graphics.BitmapFactory;
import java.io.InputStream;
import org.json.JSONObject;

/* renamed from: ou1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6440ou1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C7939uu1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ int U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6440ou1(C7939uu1 c7939uu1, String str, int i, String str2, CS cs) {
        super(2, cs);
        this.S = c7939uu1;
        this.T = str;
        this.U = i;
        this.V = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6440ou1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6440ou1 c6440ou1 = new C6440ou1(this.S, this.T, this.U, this.V, cs);
        c6440ou1.R = obj;
        return c6440ou1;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        Object rk12;
        boolean z;
        InputStream o;
        int stream;
        boolean z2;
        String str = this.T;
        LX2.c(obj);
        C7939uu1 c7939uu1 = this.S;
        WallpaperManager wallpaperManager = WallpaperManager.getInstance(c7939uu1.a);
        if (!wallpaperManager.isWallpaperSupported() || !wallpaperManager.isSetWallpaperAllowed()) {
            JSONObject s = AbstractC8195vw.s("success", "message", "Is phone pe apps ko wallpaper badalne ki ijazat nahi hai (device policy). Kuch set nahi hua.", false);
            if (!AbstractC2396Xa2.p("blocked_by_os")) {
                s.put("_reason", "blocked_by_os");
            }
            return s;
        }
        c7939uu1.getClass();
        try {
            o = c7939uu1.o(str);
            if (o != null) {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeStream(o, null, options);
                    if (options.outWidth > 0) {
                        if (options.outHeight > 0) {
                            z2 = true;
                            PZ2.s(o, null);
                        }
                    }
                    z2 = false;
                    PZ2.s(o, null);
                } finally {
                }
            } else {
                z2 = false;
            }
            rk1 = Boolean.valueOf(z2);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj2;
        }
        if (!((Boolean) rk1).booleanValue()) {
            JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' khul nahi paya ya wo picture nahi hai (file nahi mili, ya padhne ki permission nahi). Wallpaper nahi badla."), false);
            if (!AbstractC2396Xa2.p("not_found")) {
                s2.put("_reason", "not_found");
            }
            return s2;
        }
        int i = this.U;
        try {
            if ((i & 1) != 0) {
                try {
                    WallpaperInfo wallpaperInfo = wallpaperManager.getWallpaperInfo();
                    rk12 = Boolean.valueOf(TX2.b(wallpaperInfo != null ? wallpaperInfo.getPackageName() : null, c7939uu1.a.getPackageName()));
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
                Object obj3 = Boolean.FALSE;
                if (rk12 instanceof RK1) {
                    rk12 = obj3;
                }
                if (((Boolean) rk12).booleanValue()) {
                    z = true;
                    o = c7939uu1.o(str);
                    if (o == null) {
                        try {
                            stream = wallpaperManager.setStream(o, null, true, i);
                            PZ2.s(o, null);
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    } else {
                        stream = 0;
                    }
                    if (stream != 0) {
                        JSONObject s3 = AbstractC8195vw.s("success", "message", "Phone ne wallpaper lene se mana kar diya - kuch nahi badla.", false);
                        if (!AbstractC2396Xa2.p("blocked_by_os")) {
                            s3.put("_reason", "blocked_by_os");
                        }
                        return s3;
                    }
                    StringBuilder sb = new StringBuilder();
                    if (z) {
                        sb.append(" Maya ka live wallpaper home screen se hat gaya hai.");
                    }
                    if ((i & 2) != 0) {
                        sb.append(" Kuch phones (MIUI, ColorOS) lock screen pe apna alag wallpaper dikhate hain - wahan na dikhe to unki lock screen setting se lagana padega.");
                    }
                    return AbstractC8195vw.s("success", "message", AbstractC5894mj.k(this.V, " pe laga diya.", sb.toString(), new StringBuilder("Wallpaper ")), true);
                }
            }
            o = c7939uu1.o(str);
            if (o == null) {
            }
            if (stream != 0) {
            }
        } catch (Exception e) {
            JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Wallpaper set nahi ho paya: ", e.getClass().getSimpleName(), ". Kuch nahi badla."), false);
            if (!AbstractC2396Xa2.p("error")) {
                s4.put("_reason", "error");
            }
            return s4;
        }
        z = false;
    }
}
