package defpackage;

import android.app.PendingIntent;
import android.os.Build;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

/* renamed from: ph1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6638ph1 {
    public final Bundle a;
    public IconCompat b;
    public final QI1[] c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final boolean g;
    public final int h;
    public final CharSequence i;
    public final PendingIntent j;
    public final boolean k;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6638ph1(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, QI1[] qi1Arr, QI1[] qi1Arr2, boolean z, int i, boolean z2, boolean z3, boolean z4) {
        this.e = true;
        this.b = iconCompat;
        if (iconCompat != null) {
            int i2 = iconCompat.a;
            if (i2 == -1) {
                int i3 = Build.VERSION.SDK_INT;
                Object obj = iconCompat.b;
                if (i3 >= 28) {
                    i2 = AbstractC0387Ds0.c(obj);
                } else {
                    try {
                        i2 = ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
                    } catch (IllegalAccessException unused) {
                        Objects.toString(obj);
                        i2 = -1;
                        if (i2 == 2) {
                        }
                        this.i = C6888qh1.c(charSequence);
                        this.j = pendingIntent;
                        this.a = bundle == null ? new Bundle() : bundle;
                        this.c = qi1Arr;
                        this.d = z;
                        this.f = i;
                        this.e = z2;
                        this.g = z3;
                        this.k = z4;
                    } catch (NoSuchMethodException unused2) {
                        Objects.toString(obj);
                        i2 = -1;
                        if (i2 == 2) {
                        }
                        this.i = C6888qh1.c(charSequence);
                        this.j = pendingIntent;
                        this.a = bundle == null ? new Bundle() : bundle;
                        this.c = qi1Arr;
                        this.d = z;
                        this.f = i;
                        this.e = z2;
                        this.g = z3;
                        this.k = z4;
                    } catch (InvocationTargetException unused3) {
                        Objects.toString(obj);
                        i2 = -1;
                        if (i2 == 2) {
                        }
                        this.i = C6888qh1.c(charSequence);
                        this.j = pendingIntent;
                        this.a = bundle == null ? new Bundle() : bundle;
                        this.c = qi1Arr;
                        this.d = z;
                        this.f = i;
                        this.e = z2;
                        this.g = z3;
                        this.k = z4;
                    }
                }
            }
            if (i2 == 2) {
                this.h = iconCompat.b();
            }
        }
        this.i = C6888qh1.c(charSequence);
        this.j = pendingIntent;
        this.a = bundle == null ? new Bundle() : bundle;
        this.c = qi1Arr;
        this.d = z;
        this.f = i;
        this.e = z2;
        this.g = z3;
        this.k = z4;
    }
}
