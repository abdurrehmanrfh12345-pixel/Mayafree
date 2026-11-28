package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: Od0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1470Od0 {
    public static final C0899Iq0 a = new C0899Iq0(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final ZY1 d;

    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.util.concurrent.ThreadFactory, UJ1] */
    static {
        ?? obj = new Object();
        obj.a = "fonts-androidx";
        obj.b = 10;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, ModuleDescriptor.MODULE_VERSION, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), (ThreadFactory) obj);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new ZY1(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1366Nd0 a(String str, Context context, C6484p5 c6484p5, int i) {
        C0899Iq0 c0899Iq0 = a;
        Typeface typeface = (Typeface) c0899Iq0.a(str);
        if (typeface != null) {
            return new C1366Nd0(typeface);
        }
        try {
            C8155vm d2 = NJ2.d(context, c6484p5);
            int i2 = 1;
            C3871ee0[] c3871ee0Arr = (C3871ee0[]) d2.b;
            int i3 = d2.a;
            if (i3 != 0) {
                if (i3 == 1) {
                    i2 = -2;
                    if (i2 != 0) {
                        return new C1366Nd0(i2);
                    }
                    Typeface f = AbstractC1624Pp2.a.f(context, c3871ee0Arr, i);
                    if (f == null) {
                        return new C1366Nd0(-3);
                    }
                    c0899Iq0.c(str, f);
                    return new C1366Nd0(f);
                }
                i2 = -3;
                if (i2 != 0) {
                }
            } else {
                if (c3871ee0Arr != null && c3871ee0Arr.length != 0) {
                    int length = c3871ee0Arr.length;
                    i2 = 0;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length) {
                            break;
                        }
                        int i5 = c3871ee0Arr[i4].e;
                        if (i5 == 0) {
                            i4++;
                        } else if (i5 >= 0) {
                            i2 = i5;
                        }
                    }
                }
                if (i2 != 0) {
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            return new C1366Nd0(-1);
        }
    }
}
