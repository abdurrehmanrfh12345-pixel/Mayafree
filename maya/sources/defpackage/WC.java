package defpackage;

import android.content.Context;
import android.content.Intent;
import com.getmaya.android.core.MayaForegroundService;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class WC extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WC(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        WC wc = (WC) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        wc.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new WC(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        H30 h30;
        LX2.c(obj);
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        Context context = this.R;
        OC v = OC.k.v(context);
        synchronized (v) {
            v.c();
            M92 m92 = v.g;
            h30 = H30.N;
            m92.getClass();
            m92.j(null, h30);
            M92 m922 = v.e;
            m922.getClass();
            m922.j(null, h30);
            v.i = System.currentTimeMillis();
            v.d = false;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("currentStartedAt", v.i);
            jSONObject.put("current", new JSONArray());
            jSONObject.put("past", new JSONArray());
            String jSONObject2 = jSONObject.toString();
            v.c.set(null);
            KX2.d(v.b, null, 0, new MC(v, jSONObject2, null), 3);
        }
        M92 m923 = MayaForegroundService.L5;
        m923.getClass();
        m923.j(null, h30);
        M92 m924 = MayaForegroundService.N5;
        m924.getClass();
        m924.j(null, h30);
        if (MayaForegroundService.D5.getValue() != EnumC5732m41.N) {
            try {
                context.startService(new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.CLEAR_TRANSCRIPT"));
            } catch (Throwable unused) {
            }
        }
        return C0589Fq2.a;
    }
}
