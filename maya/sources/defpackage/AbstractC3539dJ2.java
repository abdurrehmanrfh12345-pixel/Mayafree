package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: dJ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3539dJ2 {
    public static final int[] a = new int[0];
    public static final long[] b = new long[0];
    public static final Object[] c = new Object[0];
    public static C1854Rv0 d;

    public static final int a(int i, int i2, int[] iArr) {
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static final int b(long[] jArr, int i, long j) {
        int i2 = i - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            long j2 = jArr[i4];
            if (j2 < j) {
                i3 = i4 + 1;
            } else {
                if (j2 <= j) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return ~i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1159Ld0 c(Context context) {
        ProviderInfo providerInfo;
        C6484p5 c6484p5;
        ApplicationInfo applicationInfo;
        UG ug = Build.VERSION.SDK_INT >= 28 ? new UG(26) : new UG(26);
        PackageManager packageManager = context.getPackageManager();
        AbstractC9082zT2.g(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo != null) {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] I = ug.I(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : I) {
                    arrayList.add(signature.toByteArray());
                }
                c6484p5 = new C6484p5(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (c6484p5 != null) {
                return null;
            }
            return new C1159Ld0(new C1055Kd0(context, c6484p5));
        }
        c6484p5 = null;
        if (c6484p5 != null) {
        }
    }

    public static final long d(String str, long j, long j2, long j3) {
        String str2;
        int i = AbstractC2100Ue2.a;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        if (str2 == null) {
            return j;
        }
        Long l = AbstractC2292Wa2.l(str2);
        if (l == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
        }
        long longValue = l.longValue();
        if (j2 <= longValue && longValue <= j3) {
            return longValue;
        }
        StringBuilder n = AbstractC8195vw.n("System property '", str, "' should be in range ", j2);
        YK1.f(n, "..", j3, ", but is '");
        n.append(longValue);
        n.append('\'');
        throw new IllegalStateException(n.toString().toString());
    }

    public static int e(int i, int i2, int i3, int i4, String str) {
        if ((i4 & 4) != 0) {
            i2 = 1;
        }
        if ((i4 & 8) != 0) {
            i3 = Reader.READ_DONE;
        }
        return (int) d(str, i, i2, i3);
    }
}
