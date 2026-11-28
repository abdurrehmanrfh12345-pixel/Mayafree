package defpackage;

import android.content.Context;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: s71, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7243s71 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public File R;
    public JSONObject S;
    public JSONArray T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ File W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7243s71(File file, Context context, int i, CS cs) {
        super(2, cs);
        this.W = file;
        this.X = context;
        this.Y = i;
    }

    public static final void x(File file, String str) {
        try {
            AbstractC1250Ma0.d(file, System.currentTimeMillis() + " " + str + "\n");
        } catch (Throwable unused) {
        }
        File file2 = W5.a;
        YK1.d("MEMSEARCH bench ", str);
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7243s71) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7243s71 c7243s71 = new C7243s71(this.W, this.X, this.Y, cs);
        c7243s71.V = obj;
        return c7243s71;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b6 A[Catch: all -> 0x00bd, TryCatch #5 {all -> 0x00bd, blocks: (B:20:0x00a8, B:22:0x00b6, B:23:0x00c0), top: B:19:0x00a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bf  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        JSONArray jSONArray;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        File file;
        JSONArray jSONArray2;
        Context context;
        File file2;
        int i;
        C6362ob c6362ob;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.U;
        File file3 = this.W;
        try {
            if (i2 == 0) {
                LX2.c(obj);
                InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.V;
                File file4 = new File(file3, "bench_progress.txt");
                JSONObject jSONObject3 = new JSONObject();
                JSONArray jSONArray3 = new JSONArray();
                try {
                    file4.delete();
                    new File(file3, "bench_result.json").delete();
                    x(file4, "start");
                    C7493t71 c7493t71 = C7493t71.a;
                    context = this.X;
                    file2 = this.W;
                    i = this.Y;
                    c6362ob = new C6362ob(interfaceC7329sT, file4);
                    this.V = interfaceC7329sT;
                    this.R = file4;
                    this.S = jSONObject3;
                    this.T = jSONArray3;
                    this.U = 1;
                    jSONArray = jSONArray3;
                    jSONObject = jSONObject3;
                } catch (Throwable th) {
                    th = th;
                    jSONArray = jSONArray3;
                    jSONObject = jSONObject3;
                }
                try {
                    if (C7493t71.a(context, file2, i, jSONObject3, jSONArray3, c6362ob, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    jSONObject2 = jSONObject;
                    file = file4;
                    jSONArray2 = jSONArray;
                } catch (Throwable th2) {
                    th = th2;
                    jSONObject2 = jSONObject;
                    file = file4;
                    jSONArray2 = jSONArray;
                    String simpleName = th.getClass().getSimpleName();
                    String message = th.getMessage();
                    if (message == null) {
                    }
                    jSONArray2.put(simpleName + ": " + (message == null ? AbstractC1564Pa2.p0(200, message) : null));
                    x(file, "failed ".concat(th.getClass().getSimpleName()));
                    jSONObject2.put("errors", jSONArray2);
                    AbstractC1250Ma0.o(new File(file3, "bench_result.json"), jSONObject2.toString(2));
                    C7493t71.b.set(false);
                    return C0589Fq2.a;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jSONArray2 = this.T;
                jSONObject2 = this.S;
                file = this.R;
                try {
                    LX2.c(obj);
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        String simpleName2 = th.getClass().getSimpleName();
                        String message2 = th.getMessage();
                        jSONArray2.put(simpleName2 + ": " + (message2 == null ? AbstractC1564Pa2.p0(200, message2) : null));
                        x(file, "failed ".concat(th.getClass().getSimpleName()));
                        jSONObject2.put("errors", jSONArray2);
                        AbstractC1250Ma0.o(new File(file3, "bench_result.json"), jSONObject2.toString(2));
                        C7493t71.b.set(false);
                        return C0589Fq2.a;
                    } catch (Throwable th4) {
                        jSONObject2.put("errors", jSONArray2);
                        try {
                            AbstractC1250Ma0.o(new File(file3, "bench_result.json"), jSONObject2.toString(2));
                        } catch (Throwable unused) {
                        }
                        C7493t71.b.set(false);
                        throw th4;
                    }
                }
            }
            x(file, "done");
            jSONObject2.put("errors", jSONArray2);
            AbstractC1250Ma0.o(new File(file3, "bench_result.json"), jSONObject2.toString(2));
        } catch (Throwable unused2) {
        }
        C7493t71.b.set(false);
        return C0589Fq2.a;
    }
}
