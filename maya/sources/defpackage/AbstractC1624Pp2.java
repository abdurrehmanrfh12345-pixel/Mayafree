package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: Pp2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1624Pp2 {
    public static final AbstractC6571pQ2 a;
    public static final C0899Iq0 b;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new AbstractC6571pQ2();
        } else if (i >= 28) {
            a = new C1832Rp2();
        } else {
            a = new C1832Rp2();
        }
        b = new C0899Iq0(16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        if (r5.equals(r6) == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, InterfaceC1782Rd0 interfaceC1782Rd0, Resources resources, int i, String str, int i2, int i3, HX2 hx2, boolean z) {
        Typeface e;
        Typeface typeface;
        Typeface typeface2;
        int i4 = 23;
        int i5 = 0;
        int i6 = 2;
        int i7 = -3;
        if (interfaceC1782Rd0 instanceof C2094Ud0) {
            C2094Ud0 c2094Ud0 = (C2094Ud0) interfaceC1782Rd0;
            String str2 = c2094Ud0.d;
            e = null;
            if (str2 != null && !str2.isEmpty()) {
                typeface = Typeface.create(str2, 0);
                Typeface create = Typeface.create(Typeface.DEFAULT, 0);
                if (typeface != null) {
                }
            }
            typeface = null;
            if (typeface != null) {
                if (hx2 != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC4731i40(i4, hx2, typeface));
                }
                return typeface;
            }
            boolean z2 = !z ? hx2 != null : c2094Ud0.c != 0;
            int i8 = z ? c2094Ud0.b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            C2258Vs0 c2258Vs0 = new C2258Vs0(28);
            c2258Vs0.O = hx2;
            C6484p5 c6484p5 = c2094Ud0.a;
            WW ww = new WW(3, c2258Vs0, handler);
            if (z2) {
                C0899Iq0 c0899Iq0 = AbstractC1470Od0.a;
                String str3 = ((String) c6484p5.f) + "-" + i3;
                typeface2 = (Typeface) AbstractC1470Od0.a.a(str3);
                if (typeface2 != null) {
                    handler.post(new RunnableC2622Zf0(i6, c2258Vs0, typeface2));
                } else if (i8 == -1) {
                    C1366Nd0 a2 = AbstractC1470Od0.a(str3, context, c6484p5, i3);
                    ww.s(a2);
                    e = a2.a;
                } else {
                    try {
                        try {
                            try {
                                C1366Nd0 c1366Nd0 = (C1366Nd0) AbstractC1470Od0.b.submit(new CallableC1262Md0(str3, context, c6484p5, i3, 0)).get(i8, TimeUnit.MILLISECONDS);
                                ww.s(c1366Nd0);
                                e = c1366Nd0.a;
                            } catch (InterruptedException e2) {
                                throw e2;
                            }
                        } catch (ExecutionException e3) {
                            throw new RuntimeException(e3);
                        } catch (TimeoutException unused) {
                            throw new InterruptedException("timeout");
                        }
                    } catch (InterruptedException unused2) {
                        ((Handler) ww.P).post(new RunnableC2581Yv((C2258Vs0) ww.O, i7, i5));
                    }
                }
            } else {
                C0899Iq0 c0899Iq02 = AbstractC1470Od0.a;
                String str4 = ((String) c6484p5.f) + "-" + i3;
                typeface2 = (Typeface) AbstractC1470Od0.a.a(str4);
                if (typeface2 != null) {
                    handler.post(new RunnableC2622Zf0(i6, c2258Vs0, typeface2));
                } else {
                    C7222s20 c7222s20 = new C7222s20(ww, 1);
                    synchronized (AbstractC1470Od0.c) {
                        try {
                            ZY1 zy1 = AbstractC1470Od0.d;
                            ArrayList arrayList = (ArrayList) zy1.get(str4);
                            if (arrayList != null) {
                                arrayList.add(c7222s20);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(c7222s20);
                                zy1.put(str4, arrayList2);
                                CallableC1262Md0 callableC1262Md0 = new CallableC1262Md0(str4, context, c6484p5, i3, 1);
                                ThreadPoolExecutor threadPoolExecutor = AbstractC1470Od0.b;
                                C7222s20 c7222s202 = new C7222s20(str4, 2);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                DQ dq = new DQ();
                                dq.O = callableC1262Md0;
                                dq.P = c7222s202;
                                dq.Q = handler2;
                                threadPoolExecutor.execute(dq);
                            }
                        } finally {
                        }
                    }
                }
            }
            e = typeface2;
        } else {
            e = a.e(context, (C1886Sd0) interfaceC1782Rd0, resources, i3);
            if (hx2 != null) {
                if (e != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC4731i40(i4, hx2, e));
                } else {
                    hx2.a(-3);
                }
            }
        }
        if (e != null) {
            b.c(b(resources, i, str, i2, i3), e);
        }
        return e;
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
