package defpackage;

import android.location.Location;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class LA2 implements InterfaceC6659pm2 {
    public final LL0 a;
    public final C0868Ii1 b;
    public final List c;

    public LA2(LL0 ll0) {
        this.a = ll0;
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(10L, timeUnit);
        this.b = AbstractC8195vw.d(c0764Hi1, 15L, timeUnit, c0764Hi1);
        this.c = Collections.singletonList("get_weather");
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.c;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return Collections.singletonList(C0573Fm2.a("get_weather"));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00bf A[PHI: r12
      0x00bf: PHI (r12v17 java.lang.Object) = (r12v10 java.lang.Object), (r12v1 java.lang.Object) binds: [B:36:0x00bc, B:10:0x002b] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, QG1] */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        JA2 ja2;
        int i;
        LA2 la2;
        QG1 qg1;
        Location location;
        if (cs instanceof JA2) {
            ja2 = (JA2) cs;
            int i2 = ja2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ja2.U = i2 - Integer.MIN_VALUE;
                Object obj = ja2.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = ja2.U;
                if (i != 0) {
                    LX2.c(obj);
                    if (!TX2.b(str, "get_weather")) {
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str), false);
                    }
                    ?? obj2 = new Object();
                    ja2.Q = this;
                    ja2.R = obj2;
                    ja2.U = 1;
                    AtomicBoolean atomicBoolean = LL0.c;
                    obj = this.a.h(6000L, ja2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    la2 = this;
                    qg1 = obj2;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    QG1 qg12 = ja2.R;
                    la2 = ja2.Q;
                    LX2.c(obj);
                    qg1 = qg12;
                }
                location = (Location) obj;
                if (location == null) {
                    location = LL0.g(la2.a);
                    if (location != null) {
                        qg1.N = true;
                    } else {
                        location = null;
                    }
                    if (location == null) {
                        LL0 ll0 = la2.a;
                        String str2 = ll0.j() ? "Location abhi mil nahi rahi — GPS on hai? Khidki ke paas ja ke ya thodi der baad phir bolo." : "Mausam batane ke liye location chahiye — Permissions screen se 'Location' allow karo.";
                        String str3 = ll0.j() ? "nothing_to_do" : "needs_permission";
                        JSONObject s = AbstractC8195vw.s("success", "message", str2, false);
                        if (!AbstractC2396Xa2.p(str3)) {
                            s.put("_reason", str3);
                        }
                        return s;
                    }
                }
                LV lv = AbstractC7349sY.b;
                KA2 ka2 = new KA2(location, la2, qg1, null);
                ja2.Q = null;
                ja2.R = null;
                ja2.U = 2;
                obj = KX2.h(lv, ka2, ja2);
                return obj != enumC7579tT ? enumC7579tT : obj;
            }
        }
        ja2 = new JA2(this, cs);
        Object obj3 = ja2.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = ja2.U;
        if (i != 0) {
        }
        location = (Location) obj3;
        if (location == null) {
        }
        LV lv2 = AbstractC7349sY.b;
        KA2 ka22 = new KA2(location, la2, qg1, null);
        ja2.Q = null;
        ja2.R = null;
        ja2.U = 2;
        obj3 = KX2.h(lv2, ka22, ja2);
        if (obj3 != enumC7579tT2) {
        }
    }
}
