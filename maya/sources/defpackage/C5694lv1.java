package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.io.File;
import java.security.MessageDigest;
import java.util.List;
import org.json.JSONObject;

/* renamed from: lv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5694lv1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4625he1 R;
    public Context S;
    public String T;
    public int U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5694lv1(CS cs, Context context, String str) {
        super(2, cs);
        this.V = context;
        this.W = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5694lv1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5694lv1(cs, this.V, this.W);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C4625he1 c4625he1;
        Context context;
        String str;
        Object obj2;
        C2371Wu1 e;
        C4625he1 c4625he12;
        Object obj3;
        Object obj4;
        String str2;
        long longValue;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        if (i == 0) {
            LX2.c(obj);
            c4625he1 = C6444ov1.a;
            this.R = c4625he1;
            context = this.V;
            this.S = context;
            String str3 = this.W;
            this.T = str3;
            this.U = 1;
            if (c4625he1.d(this, null) == enumC7579tT) {
                return enumC7579tT;
            }
            str = str3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = this.T;
            context = this.S;
            c4625he1 = this.R;
            LX2.c(obj);
        }
        try {
            C4625he1 c4625he13 = C6444ov1.a;
            e = C6444ov1.e(context);
        } catch (Throwable th) {
            th = th;
            obj2 = null;
            c4625he1.f(obj2);
            throw th;
        }
        try {
            if (e == null) {
                obj3 = C6444ov1.d(context).contains("pin_record") ? new C4942iv1("record unreadable") : C4442gv1.a;
            } else {
                C7693tv1 f = C6444ov1.f(context);
                List list = AbstractC7943uv1.a;
                long a = AbstractC7943uv1.a(f, System.currentTimeMillis(), SystemClock.elapsedRealtime());
                if (a > 0) {
                    obj3 = new C4191fv1(a);
                } else {
                    try {
                        char[] charArray = str.toCharArray();
                        try {
                            boolean isEqual = MessageDigest.isEqual(AbstractC4327gS2.b(charArray, e.b, e.c, C6444ov1.a()), e.d);
                            try {
                                AbstractC6140ni.p(charArray);
                                if (isEqual) {
                                    C6444ov1.d(context).edit().putString("pin_waits", new JSONObject().put("f", 0).put("w", 0L).put("sw", 0L).put("se", 0L).put("b", 0L).toString()).commit();
                                    obj3 = C4693hv1.a;
                                    c4625he12 = c4625he1;
                                } else {
                                    long currentTimeMillis = System.currentTimeMillis();
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    try {
                                        long b = C6444ov1.b(context);
                                        int i2 = f.a;
                                        int i3 = i2 + 1;
                                        c4625he12 = c4625he1;
                                        if (i3 < 5) {
                                            str2 = "pin_waits";
                                            longValue = 0;
                                        } else {
                                            int i4 = i2 - 4;
                                            List list2 = AbstractC7943uv1.a;
                                            str2 = "pin_waits";
                                            int size = list2.size() - 1;
                                            if (i4 > size) {
                                                i4 = size;
                                            }
                                            longValue = ((Number) list2.get(i4)).longValue();
                                        }
                                        C6444ov1.d(context).edit().putString(str2, new JSONObject().put("f", i3).put("w", longValue).put("sw", currentTimeMillis).put("se", elapsedRealtime).put("b", b).toString()).commit();
                                        File file = W5.a;
                                        W5.c("APPLOCK pin wrong failures=" + i3 + " wait_ms=" + longValue);
                                        int i5 = 5 - i3;
                                        obj3 = new C5193jv1(i5 < 0 ? 0 : i5, longValue);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        C4625he1 c4625he14 = c4625he1;
                                        c4625he1 = c4625he14;
                                        obj2 = null;
                                        c4625he1.f(obj2);
                                        throw th;
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                obj2 = null;
                                c4625he1.f(obj2);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            c4625he12 = c4625he1;
                            try {
                                File file2 = W5.a;
                                W5.c("APPLOCK pin check unavailable ".concat(th4.getClass().getSimpleName()));
                                C4942iv1 c4942iv1 = new C4942iv1(th4.getClass().getSimpleName());
                                AbstractC6140ni.p(charArray);
                                obj3 = c4942iv1;
                            } catch (Throwable th5) {
                                AbstractC6140ni.p(charArray);
                                throw th5;
                            }
                        }
                        c4625he1 = c4625he12;
                        obj4 = null;
                        c4625he1.f(obj4);
                        return obj3;
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
            }
            obj4 = null;
            c4625he1.f(obj4);
            return obj3;
        } catch (Throwable th7) {
            th = th7;
            obj2 = null;
            c4625he1.f(obj2);
            throw th;
        }
    }
}
