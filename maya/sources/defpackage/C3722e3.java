package defpackage;

import android.content.Context;
import com.getmaya.android.core.engine.turn.TurnNative;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: e3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3722e3 implements Z2 {
    public static volatile C3472d3 b;
    public static final C3722e3 a = new Object();
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final AtomicInteger d = new AtomicInteger(0);
    public static final ExecutorService e = Executors.newSingleThreadExecutor(new ThreadFactoryC2720a3(0));

    public static void a(Context context) {
        if (!TurnNative.INSTANCE.getAvailable()) {
            W5.c("ATTEND model unavailable: no native runtime on this phone");
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        C3973f3 c3973f3 = C3973f3.o;
        String f = c3973f3.f(context);
        try {
            File file = new File(c3973f3.c(context), "pieces.tsv");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), GC.a), 8192);
            try {
                ArrayList arrayList = new ArrayList(48000);
                PO2.b(bufferedReader, new C1354Na0(arrayList, 2));
                C0377Dp2 c0377Dp2 = new C0377Dp2(arrayList);
                PZ2.s(bufferedReader, null);
                try {
                    C6510pB1 g = C0493Es2.g(AbstractC1250Ma0.k(new File(c3973f3.c(context), c3973f3.c)));
                    long nativeOpen = TurnNative.nativeOpen(new File(c3973f3.c(context), "model.onnx").getAbsolutePath(), 1);
                    if (nativeOpen == 0) {
                        File file2 = W5.a;
                        AbstractC8195vw.v("ATTEND model ", f, " did not load");
                        return;
                    }
                    C1476Oe2 c1476Oe2 = new C1476Oe2(c0377Dp2, (Y2) g.P);
                    long[] t = c1476Oe2.t("hello maya", H30.N);
                    if (t != null) {
                        TurnNative.nativeScore(nativeOpen, t);
                    }
                    C3472d3 c3472d3 = b;
                    b = new C3472d3(nativeOpen, c1476Oe2, (X2) g.O, f);
                    if (c3472d3 != null) {
                        TurnNative.nativeClose(c3472d3.a);
                    }
                    File file3 = W5.a;
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    X2 x2 = (X2) g.O;
                    float f2 = x2.a;
                    float f3 = x2.b;
                    StringBuilder n = AbstractC8195vw.n("ATTEND model ", f, " loaded in ", currentTimeMillis2);
                    n.append("ms low=");
                    n.append(f2);
                    n.append(" high=");
                    n.append(f3);
                    W5.c(n.toString());
                } catch (Throwable th) {
                    File file4 = W5.a;
                    AbstractC8195vw.v("ATTEND model: addressee.json unreadable (", th.getClass().getSimpleName(), ")");
                }
            } finally {
            }
        } catch (Throwable th2) {
            File file5 = W5.a;
            AbstractC8195vw.v("ATTEND model: tokenizer unreadable (", th2.getClass().getSimpleName(), ")");
        }
    }
}
