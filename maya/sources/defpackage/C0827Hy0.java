package defpackage;

import android.content.Context;
import android.provider.Settings;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: Hy0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0827Hy0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0827Hy0(Context context, CS cs) {
        super(2, cs);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C0827Hy0 c0827Hy0 = (C0827Hy0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c0827Hy0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0827Hy0 c0827Hy0 = new C0827Hy0(this.S, cs);
        c0827Hy0.R = obj;
        return c0827Hy0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        Context context = this.S;
        try {
            JSONObject jSONObject = new JSONObject();
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            if (string == null) {
                string = "unknown";
            }
            jSONObject.put("device_id", string);
            jSONObject.put("app_version", "5.2.67");
            int[] iArr = C0723Gy0.a;
            String d = C0723Gy0.d(context);
            Object obj2 = "";
            if (d == null) {
                d = "";
            }
            jSONObject.put("signature_hash", d);
            jSONObject.put("tamper", C0723Gy0.c);
            AS as = AbstractC0931Iy0.a;
            try {
                rk1 = new URI(C4536hI0.x).getHost();
                if (rk1 == null) {
                    rk1 = "";
                }
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (!(rk1 instanceof RK1)) {
                obj2 = rk1;
            }
            jSONObject.put("license_host", (String) obj2);
            OJ1 oj1 = new OJ1();
            oj1.f(YO2.g("V+VWCrcycZxirgL5borwc0v0UBO3ZDfFdPkD9CyL63g=").concat("/telemetry/integrity"));
            String jSONObject2 = jSONObject.toString();
            Pattern pattern = C5744m71.d;
            C5744m71 c = AbstractC7583tU.c("application/json");
            Charset charset = GC.a;
            Charset a = c.a(null);
            if (a == null) {
                c = AbstractC7583tU.d(c + "; charset=utf-8");
            } else {
                charset = a;
            }
            byte[] bytes = jSONObject2.getBytes(charset);
            int length = bytes.length;
            AbstractC1013Js2.c(bytes.length, 0, length);
            oj1.d("POST", new RJ1(c, length, bytes, 0));
            ((C0868Ii1) AbstractC0931Iy0.b.getValue()).b(oj1.a()).f().close();
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
