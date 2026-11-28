package defpackage;

import android.content.Context;
import com.getmaya.android.core.engine.turn.TurnNative;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* renamed from: vp2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8170vp2 implements InterfaceC8920yp2 {
    public static volatile C3472d3 O;
    public static final C8170vp2 N = new Object();
    public static final AtomicBoolean P = new AtomicBoolean(false);
    public static final AtomicReference Q = new AtomicReference(null);
    public static final AtomicBoolean R = new AtomicBoolean(false);
    public static final ExecutorService S = Executors.newSingleThreadExecutor(new ThreadFactoryC2720a3(14));

    public static int b() {
        String obj;
        C3472d3 c3472d3 = O;
        String str = c3472d3 != null ? c3472d3.b : null;
        if (str == null || (obj = AbstractC1564Pa2.s0(str).toString()) == null) {
            return 0;
        }
        int length = obj.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (!Character.isDigit(obj.charAt(i))) {
                obj = obj.substring(0, i);
                break;
            }
            i++;
        }
        Integer k = AbstractC2292Wa2.k(10, obj);
        if (k != null) {
            return k.intValue();
        }
        return 0;
    }

    public static void d(Context context) {
        Object rk1;
        int i = 2;
        if (!TurnNative.INSTANCE.getAvailable()) {
            W5.c("TURN detector unavailable: no native runtime on this phone");
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        C9170zp2 c9170zp2 = C9170zp2.o;
        String f = c9170zp2.f(context);
        try {
            File file = new File(c9170zp2.c(context), "pieces.tsv");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), GC.a), 8192);
            try {
                ArrayList arrayList = new ArrayList(48000);
                PO2.b(bufferedReader, new C1354Na0(arrayList, i));
                C0377Dp2 c0377Dp2 = new C0377Dp2(arrayList);
                PZ2.s(bufferedReader, null);
                try {
                    rk1 = e(AbstractC1250Ma0.k(new File(c9170zp2.c(context), c9170zp2.c)));
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                Object c0689Gp2 = new C0689Gp2();
                if (rk1 instanceof RK1) {
                    rk1 = c0689Gp2;
                }
                C0689Gp2 c0689Gp22 = (C0689Gp2) rk1;
                C9170zp2 c9170zp22 = C9170zp2.o;
                c9170zp22.getClass();
                long nativeOpen = TurnNative.nativeOpen(new File(c9170zp22.c(context), "model.onnx").getAbsolutePath(), 2);
                if (nativeOpen == 0) {
                    File file2 = W5.a;
                    AbstractC8195vw.v("TURN detector: model ", f, " did not load");
                    return;
                }
                C0556Fi1 c0556Fi1 = new C0556Fi1(c0377Dp2);
                long[] p = c0556Fi1.p("hello maya", H30.N);
                if (p != null) {
                    TurnNative.nativeScore(nativeOpen, p);
                }
                C3472d3 c3472d3 = O;
                O = new C3472d3(nativeOpen, c0556Fi1, c0689Gp22, f);
                if (c3472d3 != null) {
                    TurnNative.nativeClose(c3472d3.a);
                }
                File file3 = W5.a;
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                float f2 = c0689Gp22.a;
                float f3 = c0689Gp22.e;
                StringBuilder n = AbstractC8195vw.n("TURN detector ", f, " loaded in ", currentTimeMillis2);
                n.append("ms threshold=");
                n.append(f2);
                n.append(" low=");
                n.append(f3);
                W5.c(n.toString());
            } finally {
            }
        } catch (Throwable th2) {
            File file4 = W5.a;
            AbstractC8195vw.v("TURN detector: tokenizer unreadable (", th2.getClass().getSimpleName(), ")");
        }
    }

    public static C0689Gp2 e(String str) {
        JSONObject optJSONObject = new JSONObject(str).optJSONObject("runtime");
        if (optJSONObject == null) {
            return new C0689Gp2();
        }
        float optDouble = (float) optJSONObject.optDouble("threshold", 0.5f);
        return new C0689Gp2(optDouble, optJSONObject.optLong("min_delay_ms", 400L), optJSONObject.optLong("incomplete_delay_ms", 1500L), optJSONObject.optLong("max_delay_ms", 3000L), (float) optJSONObject.optDouble("low_threshold", optDouble));
    }

    @Override // defpackage.InterfaceC8920yp2
    public final boolean a() {
        return O != null;
    }

    @Override // defpackage.InterfaceC8920yp2
    public final C0689Gp2 c() {
        C0689Gp2 c0689Gp2;
        C3472d3 c3472d3 = O;
        return (c3472d3 == null || (c0689Gp2 = (C0689Gp2) c3472d3.d) == null) ? new C0689Gp2() : c0689Gp2;
    }

    @Override // defpackage.InterfaceC8920yp2
    public final void l(List list, String str, InterfaceC0959Jf0 interfaceC0959Jf0) {
        if (O == null || AbstractC2396Xa2.p(str)) {
            return;
        }
        Q.set(new C7920up2(list, str, interfaceC0959Jf0));
        if (R.compareAndSet(false, true)) {
            S.execute(new WB1(this, 15));
        }
    }
}
