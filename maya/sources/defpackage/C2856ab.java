package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.util.TypedValue;
import java.io.File;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: ab, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2856ab implements InterfaceC4727i30, InterfaceC8613xb1 {
    public final Context N;

    public C2856ab(Context context, int i) {
        switch (i) {
            case 1:
                this.N = context.getApplicationContext();
                return;
            case 2:
                this.N = context;
                return;
            default:
                this.N = context.getApplicationContext();
                return;
        }
    }

    @Override // defpackage.InterfaceC4727i30
    public void a(AbstractC9062zO2 abstractC9062zO2) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC4563hP("EmojiCompatInitializer", 0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new RunnableC3221c3(this, abstractC9062zO2, threadPoolExecutor, 8));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(C7045rK1 c7045rK1, CS cs) {
        C2601Za c2601Za;
        int i;
        C2856ab c2856ab;
        if (cs instanceof C2601Za) {
            c2601Za = (C2601Za) cs;
            int i2 = c2601Za.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2601Za.U = i2 - Integer.MIN_VALUE;
                Object obj = c2601Za.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2601Za.U;
                if (i != 0) {
                    LX2.c(obj);
                    if (!(c7045rK1 instanceof C7045rK1)) {
                        throw new IllegalArgumentException("Unknown font type: " + c7045rK1);
                    }
                    c2601Za.Q = this;
                    c2601Za.R = c7045rK1;
                    c2601Za.U = 2;
                    C1865Ry c1865Ry = new C1865Ry(1, UX2.b(c2601Za));
                    c1865Ry.w();
                    int i3 = c7045rK1.a;
                    C3107bb c3107bb = new C3107bb(c1865Ry, c7045rK1);
                    ThreadLocal threadLocal = AbstractC8795yK1.a;
                    Context context = this.N;
                    if (context.isRestricted()) {
                        c3107bb.a(-4);
                    } else {
                        AbstractC8795yK1.b(context, i3, new TypedValue(), 0, c3107bb, false);
                    }
                    obj = c1865Ry.u();
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2856ab = this;
                } else {
                    if (i == 1) {
                        LX2.c(obj);
                        return obj;
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c7045rK1 = c2601Za.R;
                    c2856ab = c2601Za.Q;
                    LX2.c(obj);
                }
                return DS2.d((Typeface) obj, c7045rK1.d, c2856ab.N);
            }
        }
        c2601Za = new C2601Za(this, cs);
        Object obj2 = c2601Za.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2601Za.U;
        if (i != 0) {
        }
        return DS2.d((Typeface) obj2, c7045rK1.d, c2856ab.N);
    }

    public Typeface c(C7045rK1 c7045rK1) {
        Object rk1;
        Typeface typeface;
        if (!(c7045rK1 instanceof C7045rK1)) {
            return null;
        }
        int i = c7045rK1.e;
        boolean q = AbstractC2819aR2.q(i, 0);
        Context context = this.N;
        if (q) {
            typeface = AbstractC8795yK1.a(context, c7045rK1.a);
        } else {
            if (!AbstractC2819aR2.q(i, 1)) {
                if (AbstractC2819aR2.q(i, 2)) {
                    throw new UnsupportedOperationException("Unsupported Async font load path");
                }
                throw new IllegalArgumentException("Unknown loading type " + ((Object) AbstractC2819aR2.s(c7045rK1.e)));
            }
            try {
                rk1 = AbstractC8795yK1.a(context, c7045rK1.a);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            typeface = (Typeface) (rk1 instanceof RK1 ? null : rk1);
        }
        return DS2.d(typeface, c7045rK1.d, context);
    }

    @Override // defpackage.InterfaceC8613xb1
    public InterfaceC9186zt2 g() {
        C3494d81 c3494d81 = C3494d81.a;
        Context context = this.N;
        File d = C3494d81.d(context);
        if (d == null || C3494d81.a(context, C3494d81.c(context)) != 1) {
            return null;
        }
        AbstractC8312wO2 g = AbstractC7062rO2.g(d, 2);
        if (!(g instanceof C2721a30)) {
            if (g instanceof Y20) {
                File file = W5.a;
                AbstractC8195vw.y(new StringBuilder("MEMSEARCH model failed: "), ((Y20) g).b);
                return null;
            }
            if (g.equals(Z20.c)) {
                W5.c("MEMSEARCH model: no runtime on this phone");
                return null;
            }
            if (g.equals(Z20.b)) {
                return null;
            }
            throw new RuntimeException();
        }
        Long c = C3494d81.c(context);
        C2972b30 c2972b30 = ((C2721a30) g).b;
        if (c == null) {
            c2972b30.n0("Neha ka birthday kab hai mujhe yaad dilana");
            long nanoTime = System.nanoTime();
            c2972b30.n0("Neha ka birthday kab hai mujhe yaad dilana");
            long j = 1000000;
            long nanoTime2 = (System.nanoTime() - nanoTime) / j;
            context.getSharedPreferences("memsearch", 0).edit().putLong("warm_ms", nanoTime2).putString("warm_tag", c2972b30.P).apply();
            int a = C3494d81.a(context, Long.valueOf(nanoTime2));
            File file2 = W5.a;
            StringBuilder f = AbstractC8232w42.f(nanoTime2, "MEMSEARCH gate warm_ms=", " threads=2 verdict=");
            f.append(AbstractC3830eU.d(a));
            W5.c(f.toString());
            if (a != 1) {
                c2972b30.close();
                if (TX2.b(d.getAbsolutePath(), C71.o.c(context).getAbsolutePath())) {
                    context.getSharedPreferences("memsearch", 0).edit().putBoolean("fetched_slow", true).apply();
                    File[] listFiles = d.listFiles();
                    long j2 = 0;
                    if (listFiles != null) {
                        for (File file3 : listFiles) {
                            j2 += file3.length();
                        }
                    }
                    AbstractC1250Ma0.f(d);
                    File file4 = W5.a;
                    W5.c("MEMSEARCH fetch dropped: too slow on this phone, freed_mb=" + (j2 / j));
                }
                return null;
            }
        }
        return c2972b30;
    }

    @Override // defpackage.InterfaceC8613xb1
    public String j() {
        C3494d81 c3494d81 = C3494d81.a;
        Context context = this.N;
        File d = C3494d81.d(context);
        if (d != null && C3494d81.a(context, C3494d81.c(context)) == 1) {
            return AbstractC7062rO2.j(d);
        }
        return null;
    }
}
