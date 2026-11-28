package defpackage;

import android.content.Context;
import android.content.Intent;
import com.getmaya.android.MainActivity;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;

/* loaded from: classes.dex */
public final class OY1 {
    public static final OY1 a = new Object();
    public static final M92 b = AbstractC8066vP2.b(null);
    public static final M92 c = AbstractC8066vP2.b(null);

    /* JADX WARN: Removed duplicated region for block: B:24:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j, CS cs, Context context, String str) {
        NY1 ny1;
        EnumC7579tT enumC7579tT;
        int i;
        Object rk1;
        String str2;
        long currentTimeMillis;
        MayaAccessibilityService mayaAccessibilityService;
        Object rk12;
        M92 m92;
        boolean b2;
        if (cs instanceof NY1) {
            ny1 = (NY1) cs;
            int i2 = ny1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ny1.V = i2 - Integer.MIN_VALUE;
                Object obj = ny1.T;
                enumC7579tT = EnumC7579tT.N;
                i = ny1.V;
                if (i != 0) {
                    LX2.c(obj);
                    b.i(str);
                    Intent putExtra = new Intent(context, (Class<?>) MainActivity.class).addFlags(805306368).putExtra("open_route", "my_pictures");
                    try {
                        C3707e c3707e = C3707e.a;
                        MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                        mayaAccessibilityService = MayaAccessibilityService.U;
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (mayaAccessibilityService != null) {
                        try {
                            mayaAccessibilityService.startActivity(putExtra);
                            rk12 = C0589Fq2.a;
                        } catch (Throwable th2) {
                            rk12 = new RK1(th2);
                        }
                        if (!(rk12 instanceof RK1)) {
                            rk1 = "a11y";
                            if (SK1.a(rk1) != null) {
                                rk1 = "failed";
                            }
                            str2 = (String) rk1;
                            currentTimeMillis = System.currentTimeMillis() + j;
                        }
                    }
                    context.startActivity(putExtra);
                    rk1 = "service";
                    if (SK1.a(rk1) != null) {
                    }
                    str2 = (String) rk1;
                    currentTimeMillis = System.currentTimeMillis() + j;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    currentTimeMillis = ny1.S;
                    str2 = ny1.R;
                    str = ny1.Q;
                    LX2.c(obj);
                }
                do {
                    m92 = c;
                    if (!TX2.b(m92.getValue(), str) || System.currentTimeMillis() >= currentTimeMillis) {
                        b2 = TX2.b(m92.getValue(), str);
                        if (!b2) {
                            M92 m922 = b;
                            if (TX2.b(m922.getValue(), str)) {
                                m922.i(null);
                            }
                        }
                        File file = W5.a;
                        W5.c("IMAGE show via=" + str2 + " on_screen=" + b2);
                        return Boolean.valueOf(b2);
                    }
                    ny1.Q = str;
                    ny1.R = str2;
                    ny1.S = currentTimeMillis;
                    ny1.V = 1;
                } while (AbstractC4040fJ2.d(100L, ny1) != enumC7579tT);
                return enumC7579tT;
            }
        }
        ny1 = new NY1(this, cs);
        Object obj2 = ny1.T;
        enumC7579tT = EnumC7579tT.N;
        i = ny1.V;
        if (i != 0) {
        }
        do {
            m92 = c;
            if (TX2.b(m92.getValue(), str)) {
            }
            b2 = TX2.b(m92.getValue(), str);
            if (!b2) {
            }
            File file2 = W5.a;
            W5.c("IMAGE show via=" + str2 + " on_screen=" + b2);
            return Boolean.valueOf(b2);
        } while (AbstractC4040fJ2.d(100L, ny1) != enumC7579tT);
        return enumC7579tT;
    }
}
