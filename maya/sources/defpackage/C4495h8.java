package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: h8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4495h8 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4495h8(Context context, int i) {
        super(2);
        this.O = i;
        this.P = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        Object c5679lr2;
        switch (this.O) {
            case 0:
                String str = (String) obj;
                Long l = (Long) obj2;
                C5744m71 c5744m71 = Y7.a;
                Context context = this.P;
                String g = YO2.g("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
                if (g.length() == 0) {
                    return new C5429kr2(3, "no_relay");
                }
                String concat = g.concat("/v1/agentic/unlock");
                int[] iArr = C1099Ko0.a;
                if (!C1099Ko0.b(concat)) {
                    return new C5429kr2(6, "host");
                }
                C5744m71 c5744m712 = C2586Yw0.a;
                String b = C2586Yw0.b(context);
                if (b.length() == 0 || b.equals("unknown")) {
                    return new C5429kr2(6, "bad_device");
                }
                if (l != null && l.longValue() > 0) {
                    Y7.b = l.longValue() - System.currentTimeMillis();
                }
                int[] iArr2 = C0723Gy0.a;
                String d = C0723Gy0.d(context);
                String str2 = "";
                if (d == null) {
                    d = "";
                }
                boolean z = C0723Gy0.c;
                String a = AbstractC5036jI0.a();
                JSONObject r = AbstractC8195vw.r("device_id", b, "app_version", "5.2.67");
                r.put("signature_hash", d);
                r.put("tamper", z);
                r.put("nonce", a);
                r.put("rules_want", 1);
                if (str.length() > 0) {
                    r.put("rules_have", str);
                }
                String jSONObject = r.toString();
                OJ1 g2 = AbstractC4244g8.g(concat);
                for (Map.Entry entry : C2586Yw0.j(System.currentTimeMillis() + Y7.b, b, jSONObject).entrySet()) {
                    g2.c((String) entry.getKey(), (String) entry.getValue());
                }
                C5744m71 c5744m713 = Y7.a;
                Charset charset = GC.a;
                if (c5744m713 != null) {
                    Charset a2 = c5744m713.a(null);
                    if (a2 == null) {
                        Pattern pattern = C5744m71.d;
                        c5744m713 = AbstractC8195vw.c(c5744m713, "; charset=utf-8");
                    } else {
                        charset = a2;
                    }
                }
                byte[] bytes = jSONObject.getBytes(charset);
                int length = bytes.length;
                AbstractC1013Js2.c(bytes.length, 0, length);
                g2.d("POST", new RJ1(c5744m713, length, bytes, 0));
                try {
                    JK1 f = ((C0868Ii1) Y7.c.getValue()).b(g2.a()).f();
                    try {
                        int i = f.Q;
                        String d2 = f.S.d("X-Maya-Relay");
                        if (d2 == null) {
                            d2 = null;
                        }
                        boolean b2 = TX2.b(d2, "1");
                        YE1 ye1 = f.T;
                        String y = ye1 != null ? ye1.y() : null;
                        if (y != null) {
                            str2 = y;
                        }
                        c5679lr2 = PQ2.e(str2, i, b2);
                        PZ2.s(f, null);
                    } finally {
                    }
                } catch (Exception e) {
                    c5679lr2 = new C5679lr2(1, e.getClass().getSimpleName());
                }
                return c5679lr2;
            case 1:
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                Context context2 = this.P;
                C3160bo0.E(context2, new Intent(context2, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.START_CODING").putExtra("extra_code_slug", (String) obj).putExtra("extra_text", (String) obj2));
                return C0589Fq2.a;
            case 2:
                C3160bo0 c3160bo02 = MayaForegroundService.p5;
                Context context3 = this.P;
                C3160bo0.E(context3, new Intent(context3, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.SEND_IMAGE").putExtra("extra_image_uri", ((Uri) obj).toString()).putExtra("extra_text", (String) obj2));
                return C0589Fq2.a;
            case 3:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    RX2.c(new C6819qQ0(this.P, 9), null, false, null, null, null, null, null, null, AbstractC7055rN.a, to, 805306368, 510);
                }
                return C0589Fq2.a;
            case 4:
                J40 j40 = (J40) obj;
                double doubleValue = ((Number) obj2).doubleValue();
                Context context4 = this.P;
                String z2 = C0767Hj0.z(j40);
                int p = C0767Hj0.p();
                long currentTimeMillis = System.currentTimeMillis();
                GA1 ga1 = GA1.a;
                long j = GA1.k;
                SharedPreferences.Editor e2 = AbstractC8195vw.e(0, context4, "ondevice_voice");
                String s = AbstractC5894mj.s("speed.", j40.b());
                long round = Math.round(1000.0d * doubleValue);
                StringBuilder sb = new StringBuilder();
                sb.append(z2);
                sb.append("|");
                sb.append(p);
                sb.append("|0|");
                sb.append(round);
                YK1.f(sb, "|0|", currentTimeMillis, "|");
                e2.putString(s, AbstractC5894mj.h(j, "|session", sb)).apply();
                try {
                    File file = W5.a;
                    W5.c("TTS-LOCAL speed pack=" + j40.b() + " TOO SLOW in a conversation rtf=" + C0767Hj0.A(doubleValue) + " - remembered for a day");
                } catch (Throwable unused) {
                }
                return C0589Fq2.a;
            default:
                String str3 = (String) obj;
                String str4 = (String) obj2;
                C7752u92 c7752u92 = C7752u92.a;
                Context context5 = this.P;
                Y72 y72 = C7752u92.b;
                if (y72 == null) {
                    y72 = new Y72(context5);
                    C7752u92.b = y72;
                }
                return y72.a(str3, "hunter-ondevice", str4);
        }
    }
}
