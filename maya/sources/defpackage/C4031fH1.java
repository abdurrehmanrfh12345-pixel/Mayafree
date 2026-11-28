package defpackage;

import android.provider.Settings;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: fH1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4031fH1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4282gH1 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4031fH1(C4282gH1 c4282gH1, String str, CS cs) {
        super(2, cs);
        this.R = c4282gH1;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4031fH1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4031fH1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C4282gH1 c4282gH1 = this.R;
        LX2.c(obj);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("license_key", this.S);
            String string = Settings.Secure.getString(c4282gH1.a.getContentResolver(), "android_id");
            if (string == null) {
                string = "unknown";
            }
            jSONObject.put("device_id", string);
            OJ1 oj1 = new OJ1();
            oj1.f(C4536hI0.x + "/api/android/referral");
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
            JK1 f = c4282gH1.e.b(oj1.a()).f();
            try {
                YE1 ye1 = f.T;
                String y = ye1 != null ? ye1.y() : null;
                if (y == null) {
                    y = "";
                }
                JSONObject jSONObject3 = new JSONObject(y);
                if (!jSONObject3.optBoolean("success", false)) {
                    PZ2.s(f, null);
                    return null;
                }
                C3530dH1 a2 = C4282gH1.a(c4282gH1, jSONObject3);
                PZ2.s(f, null);
                return a2;
            } finally {
            }
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }
}
