package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.io.IOException;

/* renamed from: lD1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5518lD1 {
    public static final C6296oK1 a = new Object();
    public static final Object b = new Object();
    public static C3160bo0 c = null;

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? AbstractC5017jD1.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static C3160bo0 b() {
        C3160bo0 c3160bo0 = new C3160bo0(10);
        c = c3160bo0;
        a.i(c3160bo0);
        return c;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:14|(1:79)(1:18)|19|(1:78)(1:23)|24|25|26|(2:64|65)(1:28)|29|(8:36|(1:40)|(1:59)(1:47)|48|(2:55|56)|52|53|54)|(1:63)|(1:40)|(1:42)|59|48|(1:50)|55|56|52|53|54) */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x009d, code lost:
    
        r4 = 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(Context context, boolean z) {
        C5268kD1 a2;
        C5268kD1 c5268kD1;
        int i;
        if (z || c == null) {
            synchronized (b) {
                if (!z) {
                    try {
                        if (c != null) {
                            return;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 28 && i2 != 30) {
                    File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length = file.length();
                    int i3 = 0;
                    boolean z2 = file.exists() && length > 0;
                    File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    long length2 = file2.length();
                    boolean z3 = file2.exists() && length2 > 0;
                    try {
                        long a3 = a(context);
                        File file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                a2 = C5268kD1.a(file3);
                            } catch (IOException unused) {
                                b();
                                return;
                            }
                        } else {
                            a2 = null;
                        }
                        if (a2 != null && a2.c == a3 && (i = a2.b) != 2) {
                            i3 = i;
                            if (z && z3 && i3 != 1) {
                                i3 = 2;
                            }
                            c5268kD1 = new C5268kD1(1, (a2 == null && a2.b == 2 && i3 == 1 && length < a2.d) ? 3 : i3, a3, length2);
                            if (a2 != null || !a2.equals(c5268kD1)) {
                                c5268kD1.b(file3);
                            }
                            b();
                            return;
                        }
                        if (z3) {
                            i3 = 2;
                        }
                        if (z) {
                            i3 = 2;
                        }
                        c5268kD1 = new C5268kD1(1, (a2 == null && a2.b == 2 && i3 == 1 && length < a2.d) ? 3 : i3, a3, length2);
                        if (a2 != null) {
                        }
                        c5268kD1.b(file3);
                        b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused2) {
                        b();
                        return;
                    }
                }
                b();
            }
        }
    }
}
