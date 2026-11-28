package defpackage;

import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import com.getmaya.android.wallpaper.MayaWallpaperService;
import java.io.File;
import java.util.Locale;

/* renamed from: Lz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1248Lz2 {
    public static final C1248Lz2 a = new Object();
    public static final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0099, code lost:
    
        if (r10.equals(r7) != false) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C1664Pz2 a(Context context) {
        Object rk1;
        boolean z;
        Object rk12;
        WallpaperInfo wallpaperInfo;
        Object rk13;
        Object obj = EnumC1560Oz2.O;
        Object obj2 = EnumC1560Oz2.N;
        EnumC1560Oz2 enumC1560Oz2 = EnumC1560Oz2.P;
        Object obj3 = EnumC1560Oz2.Q;
        try {
            rk1 = WallpaperManager.getInstance(context);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        WallpaperManager wallpaperManager = (WallpaperManager) rk1;
        if (wallpaperManager == null) {
            return f();
        }
        int i = Build.VERSION.SDK_INT;
        C1352Mz2 c1352Mz2 = new C1352Mz2(context.getPackageName(), MayaWallpaperService.class.getName());
        z = true;
        try {
            WallpaperInfo wallpaperInfo2 = wallpaperManager.getWallpaperInfo();
            C1352Mz2 c1352Mz22 = wallpaperInfo2 != null ? new C1352Mz2(wallpaperInfo2.getPackageName(), wallpaperInfo2.getServiceName()) : null;
            rk12 = c1352Mz22 == null ? i == 33 ? obj3 : enumC1560Oz2 : c1352Mz22.equals(c1352Mz2) ? obj2 : obj;
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        if (rk12 instanceof RK1) {
            rk12 = obj3;
        }
        EnumC1560Oz2 enumC1560Oz22 = (EnumC1560Oz2) rk12;
        if (i >= 34) {
            try {
                wallpaperInfo = wallpaperManager.getWallpaperInfo(2);
                C1352Mz2 c1352Mz23 = wallpaperInfo != null ? new C1352Mz2(wallpaperInfo.getPackageName(), wallpaperInfo.getServiceName()) : null;
                if (c1352Mz23 == null) {
                    obj = enumC1560Oz2;
                }
            } catch (Throwable th3) {
                obj2 = new RK1(th3);
            }
            if (!(obj instanceof RK1)) {
                obj3 = obj;
            }
            enumC1560Oz2 = (EnumC1560Oz2) obj3;
        }
        try {
            if (wallpaperManager.getWallpaperId(2) >= 0) {
                z = false;
            }
            rk13 = Boolean.valueOf(z);
        } catch (Throwable th4) {
            rk13 = new RK1(th4);
        }
        return new C1664Pz2(enumC1560Oz22, enumC1560Oz2, ((Number) MayaWallpaperService.P.getValue()).intValue(), (Boolean) (rk13 instanceof RK1 ? null : rk13));
        obj = obj2;
        if (!(obj instanceof RK1)) {
        }
        enumC1560Oz2 = (EnumC1560Oz2) obj3;
        if (wallpaperManager.getWallpaperId(2) >= 0) {
        }
        rk13 = Boolean.valueOf(z);
        return new C1664Pz2(enumC1560Oz22, enumC1560Oz2, ((Number) MayaWallpaperService.P.getValue()).intValue(), (Boolean) (rk13 instanceof RK1 ? null : rk13));
    }

    public static String c(C1664Pz2 c1664Pz2) {
        String name = c1664Pz2.a.name();
        Locale locale = Locale.ROOT;
        StringBuilder o = AbstractC8195vw.o("home=", name.toLowerCase(locale), " lock=", c1664Pz2.b.name().toLowerCase(locale), " engines=");
        o.append(c1664Pz2.c);
        o.append(" lockOwn=");
        o.append(c1664Pz2.d);
        return o.toString();
    }

    public static C1664Pz2 f() {
        return new C1664Pz2(EnumC1560Oz2.Q, EnumC1560Oz2.P, ((Number) MayaWallpaperService.P.getValue()).intValue(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum b(Context context, EnumC1768Qz2 enumC1768Qz2, CS cs) {
        C0417Dz2 c0417Dz2;
        int i;
        int i2;
        if (cs instanceof C0417Dz2) {
            c0417Dz2 = (C0417Dz2) cs;
            int i3 = c0417Dz2.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0417Dz2.S = i3 - Integer.MIN_VALUE;
                Object obj = c0417Dz2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0417Dz2.S;
                if (i != 0) {
                    LX2.c(obj);
                    int ordinal = enumC1768Qz2.ordinal();
                    if (ordinal != 0) {
                        i2 = 2;
                        if (ordinal != 1) {
                            if (ordinal != 2) {
                                throw new RuntimeException();
                            }
                            i2 = 3;
                        }
                    } else {
                        i2 = 1;
                    }
                    C0521Ez2 c0521Ez2 = new C0521Ez2(KX2.b(b, null, new C0625Fz2(context, i2, null), 3), null);
                    c0417Dz2.S = 1;
                    obj = AbstractC6067nP2.e(8000L, c0521Ez2, c0417Dz2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                EnumC0209Bz2 enumC0209Bz2 = (EnumC0209Bz2) obj;
                return enumC0209Bz2 != null ? EnumC0209Bz2.TIMED_OUT : enumC0209Bz2;
            }
        }
        c0417Dz2 = new C0417Dz2(this, cs);
        Object obj2 = c0417Dz2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0417Dz2.S;
        if (i != 0) {
        }
        EnumC0209Bz2 enumC0209Bz22 = (EnumC0209Bz2) obj2;
        if (enumC0209Bz22 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0106 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Context context, CS cs) {
        C0729Gz2 c0729Gz2;
        int i;
        EnumC1560Oz2 enumC1560Oz2;
        C1248Lz2 c1248Lz2;
        Context context2;
        C1664Pz2 c1664Pz2;
        EnumC1560Oz2 enumC1560Oz22;
        C1248Lz2 c1248Lz22;
        Context context3;
        EnumC1560Oz2 enumC1560Oz23;
        C1248Lz2 c1248Lz23;
        Context context4;
        EnumC1560Oz2 enumC1560Oz24;
        EnumC1560Oz2 enumC1560Oz25;
        boolean z;
        boolean z2;
        EnumC1768Qz2 enumC1768Qz2;
        C1248Lz2 c1248Lz24;
        C1664Pz2 c1664Pz22;
        Context context5;
        EnumC1768Qz2 enumC1768Qz22;
        EnumC0209Bz2 enumC0209Bz2;
        C1664Pz2 c1664Pz23;
        C1664Pz2 c1664Pz24;
        EnumC0209Bz2 enumC0209Bz22;
        C1248Lz2 c1248Lz25;
        EnumC1768Qz2 enumC1768Qz23;
        if (cs instanceof C0729Gz2) {
            c0729Gz2 = (C0729Gz2) cs;
            int i2 = c0729Gz2.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0729Gz2.W = i2 - Integer.MIN_VALUE;
                Object obj = c0729Gz2.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0729Gz2.W;
                EnumC1560Oz2 enumC1560Oz26 = EnumC1560Oz2.Q;
                enumC1560Oz2 = EnumC1560Oz2.N;
                if (i != 0) {
                    LX2.c(obj);
                    Context applicationContext = context.getApplicationContext();
                    W5.b(applicationContext);
                    c0729Gz2.Q = this;
                    c0729Gz2.R = applicationContext;
                    c0729Gz2.W = 1;
                    Object e = e(applicationContext, c0729Gz2);
                    if (e == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1248Lz2 = this;
                    context2 = applicationContext;
                    obj = e;
                } else if (i == 1) {
                    Context context6 = (Context) c0729Gz2.R;
                    C1248Lz2 c1248Lz26 = c0729Gz2.Q;
                    LX2.c(obj);
                    context2 = context6;
                    c1248Lz2 = c1248Lz26;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            enumC0209Bz22 = (EnumC0209Bz2) c0729Gz2.T;
                            enumC1768Qz23 = (EnumC1768Qz2) c0729Gz2.S;
                            c1664Pz23 = (C1664Pz2) c0729Gz2.R;
                            c1248Lz25 = c0729Gz2.Q;
                            LX2.c(obj);
                            c1664Pz24 = (C1664Pz2) obj;
                            c1248Lz24 = c1248Lz25;
                            enumC0209Bz2 = enumC0209Bz22;
                            enumC1768Qz22 = enumC1768Qz23;
                            boolean z3 = c1664Pz24.a != enumC1560Oz2 || c1664Pz24.b == enumC1560Oz2 || c1664Pz24.c > 0;
                            File file = W5.a;
                            c1248Lz24.getClass();
                            String c = c(c1664Pz23);
                            String name = enumC1768Qz22.name();
                            Locale locale = Locale.ROOT;
                            String lowerCase = name.toLowerCase(locale);
                            String lowerCase2 = enumC0209Bz2.name().toLowerCase(locale);
                            String c2 = c(c1664Pz24);
                            String str = z3 ? "STILL SET" : "gone";
                            int i3 = Build.VERSION.SDK_INT;
                            String str2 = Build.MANUFACTURER;
                            StringBuilder o = AbstractC8195vw.o("WALLPAPER remove: ", c, " -> clear ", lowerCase, " ");
                            AbstractC3637di0.o(o, lowerCase2, " -> ", c2, " ");
                            AbstractC6454oy.h(i3, str, " sdk=", " rom=", o);
                            o.append(str2);
                            W5.c(o.toString());
                            return new C0313Cz2(true, z3);
                        }
                        EnumC1768Qz2 enumC1768Qz24 = (EnumC1768Qz2) c0729Gz2.T;
                        C1664Pz2 c1664Pz25 = (C1664Pz2) c0729Gz2.S;
                        Context context7 = (Context) c0729Gz2.R;
                        C1248Lz2 c1248Lz27 = c0729Gz2.Q;
                        LX2.c(obj);
                        enumC1768Qz22 = enumC1768Qz24;
                        c1664Pz22 = c1664Pz25;
                        context5 = context7;
                        c1248Lz24 = c1248Lz27;
                        enumC0209Bz2 = (EnumC0209Bz2) obj;
                        if (enumC0209Bz2.N) {
                            c1664Pz23 = c1664Pz22;
                            c1664Pz24 = c1664Pz23;
                            if (c1664Pz24.a != enumC1560Oz2) {
                            }
                            File file2 = W5.a;
                            c1248Lz24.getClass();
                            String c3 = c(c1664Pz23);
                            String name2 = enumC1768Qz22.name();
                            Locale locale2 = Locale.ROOT;
                            String lowerCase3 = name2.toLowerCase(locale2);
                            String lowerCase22 = enumC0209Bz2.name().toLowerCase(locale2);
                            String c22 = c(c1664Pz24);
                            if (z3) {
                            }
                            int i32 = Build.VERSION.SDK_INT;
                            String str22 = Build.MANUFACTURER;
                            StringBuilder o2 = AbstractC8195vw.o("WALLPAPER remove: ", c3, " -> clear ", lowerCase3, " ");
                            AbstractC3637di0.o(o2, lowerCase22, " -> ", c22, " ");
                            AbstractC6454oy.h(i32, str, " sdk=", " rom=", o2);
                            o2.append(str22);
                            W5.c(o2.toString());
                            return new C0313Cz2(true, z3);
                        }
                        C7686tt2 c7686tt2 = C7686tt2.k0;
                        c0729Gz2.Q = c1248Lz24;
                        c0729Gz2.R = c1664Pz22;
                        c0729Gz2.S = enumC1768Qz22;
                        c0729Gz2.T = enumC0209Bz2;
                        c0729Gz2.W = 4;
                        C1664Pz2 c1664Pz26 = c1664Pz22;
                        EnumC1768Qz2 enumC1768Qz25 = enumC1768Qz22;
                        Object g = c1248Lz24.g(context5, 4000L, c7686tt2, c0729Gz2);
                        if (g == enumC7579tT) {
                            return enumC7579tT;
                        }
                        enumC0209Bz22 = enumC0209Bz2;
                        obj = g;
                        c1664Pz23 = c1664Pz26;
                        c1248Lz25 = c1248Lz24;
                        enumC1768Qz23 = enumC1768Qz25;
                        c1664Pz24 = (C1664Pz2) obj;
                        c1248Lz24 = c1248Lz25;
                        enumC0209Bz2 = enumC0209Bz22;
                        enumC1768Qz22 = enumC1768Qz23;
                        if (c1664Pz24.a != enumC1560Oz2) {
                        }
                        File file22 = W5.a;
                        c1248Lz24.getClass();
                        String c32 = c(c1664Pz23);
                        String name22 = enumC1768Qz22.name();
                        Locale locale22 = Locale.ROOT;
                        String lowerCase32 = name22.toLowerCase(locale22);
                        String lowerCase222 = enumC0209Bz2.name().toLowerCase(locale22);
                        String c222 = c(c1664Pz24);
                        if (z3) {
                        }
                        int i322 = Build.VERSION.SDK_INT;
                        String str222 = Build.MANUFACTURER;
                        StringBuilder o22 = AbstractC8195vw.o("WALLPAPER remove: ", c32, " -> clear ", lowerCase32, " ");
                        AbstractC3637di0.o(o22, lowerCase222, " -> ", c222, " ");
                        AbstractC6454oy.h(i322, str, " sdk=", " rom=", o22);
                        o22.append(str222);
                        W5.c(o22.toString());
                        return new C0313Cz2(true, z3);
                    }
                    context4 = (Context) c0729Gz2.R;
                    c1248Lz23 = c0729Gz2.Q;
                    LX2.c(obj);
                    c1664Pz2 = (C1664Pz2) obj;
                    context3 = context4;
                    c1248Lz22 = c1248Lz23;
                    enumC1560Oz24 = c1664Pz2.a;
                    enumC1560Oz25 = c1664Pz2.b;
                    if (enumC1560Oz24 != enumC1560Oz2 || enumC1560Oz25 == enumC1560Oz2 || c1664Pz2.c > 0) {
                        z = enumC1560Oz24 != enumC1560Oz2;
                        boolean z4 = enumC1560Oz25 != enumC1560Oz2;
                        if (enumC1560Oz25 != EnumC1560Oz2.O) {
                            if (!TX2.b(c1664Pz2.d, Boolean.TRUE)) {
                                z2 = false;
                                EnumC1768Qz2 enumC1768Qz26 = EnumC1768Qz2.P;
                                if (z || !z4) {
                                    if (z) {
                                        if (z2) {
                                            enumC1768Qz2 = EnumC1768Qz2.N;
                                        }
                                    } else if (z4) {
                                        enumC1768Qz2 = EnumC1768Qz2.O;
                                    }
                                }
                                enumC1768Qz2 = enumC1768Qz26;
                            }
                        }
                        z2 = true;
                        EnumC1768Qz2 enumC1768Qz262 = EnumC1768Qz2.P;
                        if (z) {
                        }
                        if (z) {
                        }
                    } else {
                        enumC1768Qz2 = null;
                    }
                    if (enumC1768Qz2 == null) {
                        File file3 = W5.a;
                        c1248Lz22.getClass();
                        W5.c("WALLPAPER remove: nothing of ours is set (" + c(c1664Pz2) + ")");
                        return new C0313Cz2(false, false);
                    }
                    c0729Gz2.Q = c1248Lz22;
                    c0729Gz2.R = context3;
                    c0729Gz2.S = c1664Pz2;
                    c0729Gz2.T = enumC1768Qz2;
                    c0729Gz2.W = 3;
                    Enum b2 = c1248Lz22.b(context3, enumC1768Qz2, c0729Gz2);
                    if (b2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1248Lz24 = c1248Lz22;
                    c1664Pz22 = c1664Pz2;
                    obj = b2;
                    context5 = context3;
                    enumC1768Qz22 = enumC1768Qz2;
                    enumC0209Bz2 = (EnumC0209Bz2) obj;
                    if (enumC0209Bz2.N) {
                    }
                }
                c1664Pz2 = (C1664Pz2) obj;
                enumC1560Oz22 = c1664Pz2.a;
                if (enumC1560Oz22 != enumC1560Oz2 || (enumC1560Oz23 = c1664Pz2.b) == enumC1560Oz2 || c1664Pz2.c <= 0 || enumC1560Oz22 == enumC1560Oz26 || enumC1560Oz23 == enumC1560Oz26) {
                    c1248Lz22 = c1248Lz2;
                    context3 = context2;
                    enumC1560Oz24 = c1664Pz2.a;
                    enumC1560Oz25 = c1664Pz2.b;
                    if (enumC1560Oz24 != enumC1560Oz2) {
                    }
                    if (enumC1560Oz24 != enumC1560Oz2) {
                    }
                    if (enumC1560Oz25 != enumC1560Oz2) {
                    }
                    if (enumC1560Oz25 != EnumC1560Oz2.O) {
                    }
                    z2 = true;
                    EnumC1768Qz2 enumC1768Qz2622 = EnumC1768Qz2.P;
                    if (z) {
                    }
                    if (z) {
                    }
                } else {
                    C7686tt2 c7686tt22 = C7686tt2.j0;
                    c0729Gz2.Q = c1248Lz2;
                    c0729Gz2.R = context2;
                    c0729Gz2.W = 2;
                    C1248Lz2 c1248Lz28 = c1248Lz2;
                    Context context8 = context2;
                    obj = c1248Lz2.g(context2, 2000L, c7686tt22, c0729Gz2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1248Lz23 = c1248Lz28;
                    context4 = context8;
                    c1664Pz2 = (C1664Pz2) obj;
                    context3 = context4;
                    c1248Lz22 = c1248Lz23;
                    enumC1560Oz24 = c1664Pz2.a;
                    enumC1560Oz25 = c1664Pz2.b;
                    if (enumC1560Oz24 != enumC1560Oz2) {
                    }
                    if (enumC1560Oz24 != enumC1560Oz2) {
                    }
                    if (enumC1560Oz25 != enumC1560Oz2) {
                    }
                    if (enumC1560Oz25 != EnumC1560Oz2.O) {
                    }
                    z2 = true;
                    EnumC1768Qz2 enumC1768Qz26222 = EnumC1768Qz2.P;
                    if (z) {
                    }
                    if (z) {
                    }
                }
            }
        }
        c0729Gz2 = new C0729Gz2(this, cs);
        Object obj2 = c0729Gz2.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0729Gz2.W;
        EnumC1560Oz2 enumC1560Oz262 = EnumC1560Oz2.Q;
        enumC1560Oz2 = EnumC1560Oz2.N;
        if (i != 0) {
        }
        c1664Pz2 = (C1664Pz2) obj2;
        enumC1560Oz22 = c1664Pz2.a;
        if (enumC1560Oz22 != enumC1560Oz2) {
        }
        c1248Lz22 = c1248Lz2;
        context3 = context2;
        enumC1560Oz24 = c1664Pz2.a;
        enumC1560Oz25 = c1664Pz2.b;
        if (enumC1560Oz24 != enumC1560Oz2) {
        }
        if (enumC1560Oz24 != enumC1560Oz2) {
        }
        if (enumC1560Oz25 != enumC1560Oz2) {
        }
        if (enumC1560Oz25 != EnumC1560Oz2.O) {
        }
        z2 = true;
        EnumC1768Qz2 enumC1768Qz262222 = EnumC1768Qz2.P;
        if (z) {
        }
        if (z) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Context context, CS cs) {
        C0833Hz2 c0833Hz2;
        int i;
        C1248Lz2 c1248Lz2;
        C1664Pz2 c1664Pz2;
        if (cs instanceof C0833Hz2) {
            c0833Hz2 = (C0833Hz2) cs;
            int i2 = c0833Hz2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0833Hz2.T = i2 - Integer.MIN_VALUE;
                Object obj = c0833Hz2.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0833Hz2.T;
                if (i != 0) {
                    LX2.c(obj);
                    C0937Iz2 c0937Iz2 = new C0937Iz2(KX2.b(b, null, new C1041Jz2(context.getApplicationContext(), null), 3), null);
                    c0833Hz2.Q = this;
                    c0833Hz2.T = 1;
                    obj = AbstractC6067nP2.e(2000L, c0937Iz2, c0833Hz2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1248Lz2 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c1248Lz2 = c0833Hz2.Q;
                    LX2.c(obj);
                }
                c1664Pz2 = (C1664Pz2) obj;
                if (c1664Pz2 == null) {
                    return c1664Pz2;
                }
                c1248Lz2.getClass();
                return f();
            }
        }
        c0833Hz2 = new C0833Hz2(this, cs);
        Object obj2 = c0833Hz2.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0833Hz2.T;
        if (i != 0) {
        }
        c1664Pz2 = (C1664Pz2) obj2;
        if (c1664Pz2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00b0 -> B:12:0x0034). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Context context, long j, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        C1145Kz2 c1145Kz2;
        int i;
        C1248Lz2 c1248Lz2;
        Context context2;
        long j2;
        C1664Pz2 c1664Pz2;
        Context context3;
        InterfaceC0543Ff0 interfaceC0543Ff02;
        if (cs instanceof C1145Kz2) {
            c1145Kz2 = (C1145Kz2) cs;
            int i2 = c1145Kz2.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1145Kz2.W = i2 - Integer.MIN_VALUE;
                Object obj = c1145Kz2.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1145Kz2.W;
                if (i != 0) {
                    LX2.c(obj);
                    long elapsedRealtime = j + SystemClock.elapsedRealtime();
                    c1145Kz2.Q = this;
                    c1145Kz2.R = context;
                    c1145Kz2.S = interfaceC0543Ff0;
                    c1145Kz2.T = elapsedRealtime;
                    c1145Kz2.W = 1;
                    obj = e(context, c1145Kz2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c1248Lz2 = this;
                    context2 = context;
                    j2 = elapsedRealtime;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            j2 = c1145Kz2.T;
                            interfaceC0543Ff02 = c1145Kz2.S;
                            context3 = c1145Kz2.R;
                            c1248Lz2 = c1145Kz2.Q;
                            LX2.c(obj);
                            c1145Kz2.Q = c1248Lz2;
                            c1145Kz2.R = context3;
                            c1145Kz2.S = interfaceC0543Ff02;
                            c1145Kz2.T = j2;
                            c1145Kz2.W = 3;
                            obj = c1248Lz2.e(context3, c1145Kz2);
                            if (obj == enumC7579tT) {
                            }
                            Context context4 = context3;
                            interfaceC0543Ff0 = interfaceC0543Ff02;
                            context2 = context4;
                            c1664Pz2 = (C1664Pz2) obj;
                            if (((Boolean) interfaceC0543Ff0.l(c1664Pz2)).booleanValue()) {
                            }
                            return c1664Pz2;
                        }
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j2 = c1145Kz2.T;
                        interfaceC0543Ff02 = c1145Kz2.S;
                        context3 = c1145Kz2.R;
                        c1248Lz2 = c1145Kz2.Q;
                        LX2.c(obj);
                        Context context42 = context3;
                        interfaceC0543Ff0 = interfaceC0543Ff02;
                        context2 = context42;
                        c1664Pz2 = (C1664Pz2) obj;
                        if (!((Boolean) interfaceC0543Ff0.l(c1664Pz2)).booleanValue() || SystemClock.elapsedRealtime() >= j2) {
                            return c1664Pz2;
                        }
                        c1145Kz2.Q = c1248Lz2;
                        c1145Kz2.R = context2;
                        c1145Kz2.S = interfaceC0543Ff0;
                        c1145Kz2.T = j2;
                        c1145Kz2.W = 2;
                        if (AbstractC4040fJ2.d(250L, c1145Kz2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        InterfaceC0543Ff0 interfaceC0543Ff03 = interfaceC0543Ff0;
                        context3 = context2;
                        interfaceC0543Ff02 = interfaceC0543Ff03;
                        c1145Kz2.Q = c1248Lz2;
                        c1145Kz2.R = context3;
                        c1145Kz2.S = interfaceC0543Ff02;
                        c1145Kz2.T = j2;
                        c1145Kz2.W = 3;
                        obj = c1248Lz2.e(context3, c1145Kz2);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        Context context422 = context3;
                        interfaceC0543Ff0 = interfaceC0543Ff02;
                        context2 = context422;
                        c1664Pz2 = (C1664Pz2) obj;
                        if (((Boolean) interfaceC0543Ff0.l(c1664Pz2)).booleanValue()) {
                        }
                        return c1664Pz2;
                    }
                    j2 = c1145Kz2.T;
                    interfaceC0543Ff0 = c1145Kz2.S;
                    context2 = c1145Kz2.R;
                    c1248Lz2 = c1145Kz2.Q;
                    LX2.c(obj);
                }
                c1664Pz2 = (C1664Pz2) obj;
                if (((Boolean) interfaceC0543Ff0.l(c1664Pz2)).booleanValue()) {
                }
                return c1664Pz2;
            }
        }
        c1145Kz2 = new C1145Kz2(this, cs);
        Object obj2 = c1145Kz2.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1145Kz2.W;
        if (i != 0) {
        }
        c1664Pz2 = (C1664Pz2) obj2;
        if (((Boolean) interfaceC0543Ff0.l(c1664Pz2)).booleanValue()) {
        }
        return c1664Pz2;
    }
}
