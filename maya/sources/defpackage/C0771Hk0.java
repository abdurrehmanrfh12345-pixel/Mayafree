package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: Hk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0771Hk0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public String R;
    public long[] S;
    public int T;
    public int U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ Context X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0771Hk0(Context context, CS cs) {
        super(2, cs);
        this.X = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0771Hk0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0771Hk0 c0771Hk0 = new C0771Hk0(this.X, cs);
        c0771Hk0.W = obj;
        return c0771Hk0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0194 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x019f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x01a7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0192 -> B:6:0x0195). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        long[] jArr;
        InterfaceC7329sT interfaceC7329sT;
        int i;
        String str;
        int i2;
        boolean z;
        InterfaceC1974Sz0 i3;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i4 = this.V;
        if (i4 == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT2 = (InterfaceC7329sT) this.W;
            Context context = this.X;
            try {
                C2172Uw2 c2172Uw2 = C2172Uw2.a;
                C2172Uw2.y(context);
            } catch (Throwable unused) {
            }
            String g = AbstractC8195vw.g(this.X, "maya_guardian_models", 0, "chosen_model", null);
            if (!(!(g == null || AbstractC2396Xa2.p(g)))) {
                C2172Uw2 c2172Uw22 = C2172Uw2.a;
                String m = C2172Uw2.m();
                if (m != null) {
                    if (!m.equals("rdn2b6s") && !m.equals("ecapa6s") && !m.equals("mvid1")) {
                        m = null;
                    }
                    if (m != null) {
                        Context context2 = this.X;
                        if (m.equals("ecapa6s") || m.equals("mvid1")) {
                            m = "rdn2b6s";
                        }
                        context2.getApplicationContext().getSharedPreferences("maya_guardian_models", 0).edit().putString("chosen_model", m).apply();
                    }
                }
            }
            C0979Jk0 c0979Jk0 = C0979Jk0.a;
            Context context3 = this.X;
            if (C0979Jk0.j(context3, "ecapa6s") && C0979Jk0.j(context3, "rdn2b6s")) {
                C2172Uw2 c2172Uw23 = C2172Uw2.a;
                if (C2172Uw2.i) {
                    synchronized (C2172Uw2.j) {
                        ArrayList arrayList = C2172Uw2.k;
                        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                JSONObject jSONObject = (JSONObject) it.next();
                                C2172Uw2 c2172Uw24 = C2172Uw2.a;
                                if (C2172Uw2.H(jSONObject).equals("ecapa6s")) {
                                    z = true;
                                    break;
                                }
                            }
                        }
                        z = false;
                    }
                } else {
                    z = true;
                }
                if (!z) {
                    c0979Jk0.g("ecapa6s");
                    KX2.d(C0979Jk0.c, null, 0, new C0563Fk0(null, context3.getApplicationContext(), "ecapa6s"), 3);
                }
            }
            C2172Uw2 c2172Uw25 = C2172Uw2.a;
            if (!C2172Uw2.z()) {
                return C0589Fq2.a;
            }
            String d = AbstractC2827aT2.d(this.X);
            C0979Jk0 c0979Jk02 = C0979Jk0.a;
            if (C0979Jk0.j(this.X, d) || C0979Jk0.d(this.X, d) > 0) {
                return C0589Fq2.a;
            }
            File file = W5.a;
            AbstractC8195vw.v("GUARDIAN model ", d, " missing with the Guardian on — fetching");
            jArr = new long[]{0, 15000, 90000};
            interfaceC7329sT = interfaceC7329sT2;
            i = 3;
            str = d;
            i2 = 0;
            if (i2 < i) {
            }
        } else if (i4 == 1) {
            i = this.U;
            i2 = this.T;
            jArr = this.S;
            str = this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.W;
            LX2.c(obj);
            i3 = C0979Jk0.a.i(this.X, str);
            this.W = interfaceC7329sT;
            this.R = str;
            this.S = jArr;
            this.T = i2;
            this.U = i;
            this.V = 2;
            if (i3.r0(this) == enumC7579tT) {
            }
            C0979Jk0 c0979Jk03 = C0979Jk0.a;
            if (C0979Jk0.j(this.X, str)) {
            }
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.U;
            i2 = this.T;
            jArr = this.S;
            str = this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.W;
            LX2.c(obj);
            C0979Jk0 c0979Jk032 = C0979Jk0.a;
            if (C0979Jk0.j(this.X, str)) {
                try {
                    C2172Uw2 c2172Uw26 = C2172Uw2.a;
                    C2172Uw2.E();
                } catch (Throwable unused2) {
                }
                return C0589Fq2.a;
            }
            i2++;
            if (i2 < i) {
                File file2 = W5.a;
                AbstractC8195vw.v("GUARDIAN model ", str, " still missing after retries — recognition off until downloaded");
                return C0589Fq2.a;
            }
            long j = jArr[i2];
            if (j > 0) {
                this.W = interfaceC7329sT;
                this.R = str;
                this.S = jArr;
                this.T = i2;
                this.U = i;
                this.V = 1;
                if (AbstractC4040fJ2.d(j, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
            i3 = C0979Jk0.a.i(this.X, str);
            this.W = interfaceC7329sT;
            this.R = str;
            this.S = jArr;
            this.T = i2;
            this.U = i;
            this.V = 2;
            if (i3.r0(this) == enumC7579tT) {
                return enumC7579tT;
            }
            C0979Jk0 c0979Jk0322 = C0979Jk0.a;
            if (C0979Jk0.j(this.X, str)) {
            }
        }
    }
}
