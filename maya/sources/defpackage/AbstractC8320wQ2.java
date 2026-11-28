package defpackage;

import android.content.Context;
import android.content.res.Resources;
import java.util.Arrays;

/* renamed from: wQ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8320wQ2 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C1089Kl2 c1089Kl2, MU mu, Throwable th, CS cs) {
        C1982Tb0 c1982Tb0;
        int i;
        try {
            if (cs instanceof C1982Tb0) {
                C1982Tb0 c1982Tb02 = (C1982Tb0) cs;
                int i2 = c1982Tb02.S;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c1982Tb02.S = i2 - Integer.MIN_VALUE;
                    c1982Tb0 = c1982Tb02;
                    Object obj = c1982Tb0.R;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i = c1982Tb0.S;
                    C0589Fq2 c0589Fq2 = C0589Fq2.a;
                    if (i != 0) {
                        LX2.c(obj);
                        c1982Tb0.Q = th;
                        c1982Tb0.S = 1;
                        mu.i(c1089Kl2, th, c1982Tb0);
                        if (c0589Fq2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = c1982Tb0.Q;
                        LX2.c(obj);
                    }
                    return c0589Fq2;
                }
            }
            if (i != 0) {
            }
            return c0589Fq2;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                AbstractC4817iP2.c(th2, th);
            }
            throw th2;
        }
        c1982Tb0 = new DS(cs);
        Object obj2 = c1982Tb0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1982Tb0.S;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
    }

    public static final String g(Context context, int i, int i2, Object... objArr) {
        Object obj = C6425oq2.a;
        Resources resources = C6425oq2.f(context).getResources();
        return objArr.length == 0 ? resources.getQuantityString(i, i2) : resources.getQuantityString(i, i2, Arrays.copyOf(objArr, objArr.length));
    }

    public static final String h(Context context, int i, Object... objArr) {
        Object obj = C6425oq2.a;
        Context f = C6425oq2.f(context);
        return objArr.length == 0 ? f.getString(i) : f.getString(i, Arrays.copyOf(objArr, objArr.length));
    }

    public abstract boolean b(Z z, U u, U u2);

    public abstract boolean c(Z z, Object obj, Object obj2);

    public abstract boolean d(Z z, Y y, Y y2);

    public abstract void e(Y y, Y y2);

    public abstract void f(Y y, Thread thread);
}
