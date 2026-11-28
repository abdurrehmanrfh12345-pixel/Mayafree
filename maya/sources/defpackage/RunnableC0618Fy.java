package defpackage;

import android.content.Context;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* renamed from: Fy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0618Fy implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ long O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ RunnableC0618Fy(int i, long j, Object obj, Object obj2, Object obj3) {
        this.N = i;
        this.P = obj;
        this.Q = obj2;
        this.O = j;
        this.R = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object, SG1] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        C7268sD2 c7268sD2;
        Object rk1;
        String str;
        boolean z2;
        String obj;
        C2338Wm0 c2338Wm0;
        C2026Tm0 c2026Tm0;
        switch (this.N) {
            case 0:
                C0722Gy c0722Gy = (C0722Gy) this.P;
                Context context = c0722Gy.i;
                Executor executor = (Executor) this.Q;
                executor.execute(new RunnableC5199jx(1, this.O, c0722Gy, context, executor, (C2165Uv) this.R));
                return;
            case 1:
                C8176vr0 c8176vr0 = (C8176vr0) this.P;
                C7768uD2 c7768uD2 = (C7768uD2) this.Q;
                long j = this.O;
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.R;
                long longValue = ((Number) c8176vr0.c.a()).longValue();
                if (c8176vr0.V || c8176vr0.W) {
                    z = true;
                    c7268sD2 = new C7268sD2(null, "closed");
                } else {
                    ?? obj2 = new Object();
                    obj2.N = c7768uD2.c;
                    byte[] bArr = new byte[c7768uD2.g];
                    int i = 0;
                    for (C7518tD2 c7518tD2 : c7768uD2.a) {
                        byte[] bArr2 = c7518tD2.a;
                        int i2 = c7518tD2.b;
                        System.arraycopy(bArr2, 0, bArr, i, i2);
                        i += i2;
                    }
                    C7926ur0 l = c8176vr0.l(bArr, true, new A1((Object) obj2, c7768uD2, c8176vr0, 26));
                    int b = l != null ? DU2.b(l.a, l.b, l.c, c8176vr0.N.e()) : 0;
                    String str2 = l != null ? l.a : null;
                    float f = l != null ? l.b : 0.0f;
                    int i3 = obj2.N;
                    if (str2 == null || (obj = AbstractC1564Pa2.s0(str2).toString()) == null) {
                        z = true;
                        c7268sD2 = new C7268sD2(null, "failed");
                    } else {
                        if (obj.length() == 0) {
                            c7268sD2 = new C7268sD2(null, "empty");
                        } else if (b != 1) {
                            c7268sD2 = new C7268sD2(null, b != 0 ? AbstractC3637di0.h(b) : "failed");
                        } else if (i3 > 0) {
                            c7268sD2 = new C7268sD2(null, "unsure");
                        } else {
                            String str3 = c7768uD2.d;
                            int length = str3.length();
                            boolean z3 = false;
                            int i4 = 0;
                            for (int i5 = 0; i5 < length; i5++) {
                                if (AbstractC5857mZ2.c(str3.charAt(i5))) {
                                    z3 = false;
                                } else if (!z3) {
                                    i4++;
                                    z3 = true;
                                }
                            }
                            z = true;
                            int length2 = obj.length();
                            boolean z4 = false;
                            int i6 = 0;
                            for (int i7 = 0; i7 < length2; i7++) {
                                if (AbstractC5857mZ2.c(obj.charAt(i7))) {
                                    z4 = false;
                                } else if (!z4) {
                                    i6++;
                                    z4 = true;
                                }
                            }
                            double d = i6;
                            double d2 = i4;
                            c7268sD2 = d < 0.6d * d2 ? new C7268sD2(null, "fewer") : (d >= d2 * 0.85d || f >= 0.7f) ? new C7268sD2(obj, "whole") : new C7268sD2(null, "fewer_unsure");
                        }
                        z = true;
                    }
                }
                C7268sD2 c7268sD22 = c7268sD2;
                try {
                    String str4 = c7268sD22.a;
                    if (str4 == null) {
                        str4 = c7768uD2.d;
                    }
                    rk1 = (Boolean) interfaceC0543Ff0.l(str4);
                    rk1.getClass();
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                Object obj3 = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                    rk1 = obj3;
                }
                boolean booleanValue = ((Boolean) rk1).booleanValue();
                String str5 = c7268sD22.a;
                boolean z5 = (str5 == null || !booleanValue) ? false : z;
                InterfaceC0543Ff0 interfaceC0543Ff02 = c8176vr0.b;
                String str6 = z5 ? "whole" : "joined";
                int i8 = c7768uD2.b;
                int i9 = c7768uD2.c;
                String str7 = (str5 == null || booleanValue) ? c7268sD22.b : "late";
                if (!z5 || TX2.b(str5, c7768uD2.d)) {
                    str = str7;
                    z2 = false;
                } else {
                    str = str7;
                    z2 = z;
                }
                long j2 = c7768uD2.e;
                String str8 = c7268sD22.a;
                if (str8 == null) {
                    str8 = c7768uD2.d;
                }
                int length3 = str8.length();
                long longValue2 = ((Number) c8176vr0.c.a()).longValue() - longValue;
                long j3 = longValue - j;
                long j4 = c7768uD2.f;
                StringBuilder q = AbstractC5894mj.q("STT turn=", i8, str6, " frags=", " unsure=");
                AbstractC8195vw.t(i9, " why=", str, " changed=", q);
                q.append(z2);
                q.append(" clip_ms=");
                q.append(j2);
                q.append(" chars=");
                q.append(length3);
                q.append(" ms=");
                q.append(longValue2);
                YK1.f(q, " waited_ms=", j3, " expected_ms=");
                q.append(j4);
                interfaceC0543Ff02.l(q.toString());
                return;
            default:
                Future future = (Future) this.P;
                if (future.isDone()) {
                    c2338Wm0 = (C2338Wm0) future.get();
                    if (c2338Wm0 != null) {
                        return;
                    }
                    InterfaceC0543Ff0 interfaceC0543Ff03 = AbstractC2442Xm0.a;
                    List singletonList = Collections.singletonList(c2338Wm0);
                    ((C6745q72) this.Q).getClass();
                    AD0 ad0 = C6745q72.g;
                    if (ad0 == null || (c2026Tm0 = ad0.g) == null) {
                        c2026Tm0 = AbstractC2442Xm0.b;
                    }
                    C2130Um0 a = AbstractC2442Xm0.a(singletonList, false, true, c2026Tm0);
                    if (a == null) {
                        return;
                    }
                    AbstractC2442Xm0.e.y(a, this.O);
                    ((InterfaceC0543Ff0) this.R).l("HASI over_her " + a + " level_db=" + String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c2338Wm0.e)}, 1)));
                    return;
                }
                c2338Wm0 = null;
                if (c2338Wm0 != null) {
                }
                break;
        }
    }

    public /* synthetic */ RunnableC0618Fy(Future future, long j, C9202zx2 c9202zx2) {
        this.N = 2;
        C6745q72 c6745q72 = C6745q72.a;
        this.P = future;
        this.Q = c6745q72;
        this.O = j;
        this.R = c9202zx2;
    }
}
