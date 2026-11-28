package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.agentic.HunterSttNative;
import java.io.File;
import java.util.List;
import org.json.JSONObject;

/* renamed from: pr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC6677pr0 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C8176vr0 O;

    public /* synthetic */ RunnableC6677pr0(C8176vr0 c8176vr0, int i) {
        this.N = i;
        this.O = c8176vr0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object rk1;
        Object rk12;
        GE2 ge2;
        switch (this.N) {
            case 0:
                C8176vr0 c8176vr0 = this.O;
                if (c8176vr0.V || c8176vr0.W) {
                    return;
                }
                c8176vr0.a.e();
                return;
            case 1:
                this.O.O = 0L;
                return;
            case 2:
                C8176vr0 c8176vr02 = this.O;
                long longValue = ((Number) c8176vr02.c.a()).longValue();
                if (!HunterSttNative.INSTANCE.getAvailable()) {
                    c8176vr02.h("native library not on this phone");
                    return;
                }
                Context context = c8176vr02.e;
                C3923er0 c3923er0 = c8176vr02.d;
                try {
                    c3923er0.getClass();
                    JSONObject jSONObject = new JSONObject(AbstractC1250Ma0.k(new File(c3923er0.c(context), c3923er0.c)));
                    rk1 = new C3672dr0(jSONObject.optString("version"), jSONObject.getInt("blank"));
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                C3672dr0 c3672dr0 = (C3672dr0) rk1;
                try {
                    byte[] bArr = AbstractC6177nr0.a;
                    C3923er0 c3923er02 = c8176vr02.d;
                    Context context2 = c8176vr02.e;
                    c3923er02.getClass();
                    rk12 = AbstractC6177nr0.e(AbstractC1250Ma0.k(new File(c3923er02.c(context2), "pieces.tsv")));
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
                Object obj = H30.N;
                if (rk12 instanceof RK1) {
                    rk12 = obj;
                }
                List list = (List) rk12;
                if (c3672dr0 == null || list.isEmpty() || !c8176vr02.d.g(c8176vr02.e)) {
                    c8176vr02.h("model not installed");
                    return;
                }
                C0767Hj0 c0767Hj0 = C0767Hj0.W;
                long G = c0767Hj0.G(c8176vr02.e, c8176vr02.d, c3672dr0);
                if (G == 0) {
                    c8176vr02.h("model would not open");
                    return;
                }
                if (c8176vr02.V) {
                    return;
                }
                c8176vr02.O = G;
                c8176vr02.P = c3672dr0.b;
                c8176vr02.Q = list;
                boolean nativeHasLogprobs = HunterSttNative.nativeHasLogprobs(G);
                c8176vr02.R = nativeHasLogprobs;
                if (nativeHasLogprobs) {
                    Context context3 = c8176vr02.e;
                    C3923er0 c3923er03 = c8176vr02.d;
                    String str = c3672dr0.a;
                    synchronized (c0767Hj0) {
                        if (C0767Hj0.d0 != c3923er03 || !C0767Hj0.c0.equals(str) || (ge2 = C0767Hj0.b0) == null) {
                            File file = new File(c3923er03.c(context3), "lm.bin");
                            if (!c3923er03.e.contains("lm.bin") || !file.isFile()) {
                                file = null;
                            }
                            if (file != null) {
                                int i = GE2.l;
                                ge2 = AbstractC4084fU2.e(file);
                            } else {
                                ge2 = null;
                            }
                            C0767Hj0.b0 = ge2;
                            C0767Hj0.c0 = str;
                            C0767Hj0.d0 = c3923er03;
                        }
                    }
                } else {
                    ge2 = null;
                }
                c8176vr02.S = ge2;
                C0332De1 c0332De1 = C1402Nm0.a;
                Context context4 = c8176vr02.e;
                InterfaceC0543Ff0 interfaceC0543Ff0 = c8176vr02.b;
                if (ge2 == null) {
                    C1402Nm0.a = null;
                    C1402Nm0.c = null;
                } else {
                    long currentTimeMillis = System.currentTimeMillis();
                    if ((C1402Nm0.a == null || C1402Nm0.c != ge2 || C1402Nm0.d || currentTimeMillis - C1402Nm0.b > 86400000) && C1402Nm0.f.compareAndSet(false, true)) {
                        Thread thread = new Thread(new RunnableC3221c3(context4.getApplicationContext(), ge2, interfaceC0543Ff0, 13), "hstt-names");
                        thread.setDaemon(true);
                        thread.start();
                    }
                }
                C4275gF2 c4275gF2 = c8176vr02.L;
                SharedPreferences sharedPreferences = (SharedPreferences) c4275gF2.P;
                c8176vr02.M = !TX2.b(sharedPreferences.getString("session", null), ((EnumC6267oD0) c4275gF2.O).name()) ? new C6517pD0(null, null, 0, 15, 0) : new C6517pD0(C4275gF2.m(sharedPreferences.getString("habit", null)), C4275gF2.m(sharedPreferences.getString("seen", null)), sharedPreferences.getInt("agree", 0), sharedPreferences.getInt("against", 0));
                C6745q72 c6745q72 = C6745q72.a;
                Context context5 = c8176vr02.e;
                InterfaceC0543Ff0 interfaceC0543Ff02 = c8176vr02.b;
                InterfaceC0543Ff0 interfaceC0543Ff03 = AbstractC2442Xm0.a;
                C6745q72.d = context5.getApplicationContext();
                try {
                    C6745q72.j.execute(new WB1(interfaceC0543Ff02));
                } catch (Throwable unused) {
                }
                c8176vr02.X = true;
                InterfaceC0543Ff0 interfaceC0543Ff04 = c8176vr02.b;
                String str2 = c3672dr0.a;
                long longValue2 = ((Number) c8176vr02.c.a()).longValue() - longValue;
                boolean z = c8176vr02.R;
                boolean z2 = c8176vr02.d == C3923er0.o;
                Object obj2 = c8176vr02.M.a;
                if (obj2 == null) {
                    obj2 = "open";
                }
                GE2 ge22 = c8176vr02.S;
                int length = ge22 != null ? ge22.e.length + ge22.g.length + ge22.i.length : 0;
                StringBuilder n = AbstractC8195vw.n("STT connect hunter model=", str2, " open_ms=", longValue2);
                n.append(" one_script=");
                n.append(z);
                n.append(" bangla_model=");
                n.append(z2);
                n.append(" habit=");
                n.append(obj2);
                n.append(" lm=");
                n.append(length);
                interfaceC0543Ff04.l(n.toString());
                c8176vr02.a.a();
                return;
            default:
                C8176vr0 c8176vr03 = this.O;
                if (c8176vr03.V || c8176vr03.W) {
                    return;
                }
                c8176vr03.a.d("");
                return;
        }
    }
}
