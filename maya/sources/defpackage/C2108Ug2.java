package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Ug2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2108Ug2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2108Ug2(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C2108Ug2 c2108Ug2 = (C2108Ug2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c2108Ug2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2108Ug2(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        JSONArray optJSONArray;
        LX2.c(obj);
        C2212Vg2 c2212Vg2 = C2212Vg2.a;
        File file = new File(this.R.getApplicationContext().getFilesDir(), "terminal/history.json");
        C1074Ki c = T03.c(file, C7002r92.q0);
        C2212Vg2.f = T03.d(c);
        String str = c.a;
        List b = str != null ? KZ2.b(str) : null;
        if (b == null) {
            b = H30.N;
        }
        if (str != null) {
            try {
                rk1 = new JSONObject(str);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            JSONObject jSONObject = (JSONObject) rk1;
            if (jSONObject != null && (optJSONArray = jSONObject.optJSONArray("runs")) != null) {
                C9204zy0 v = BU2.v(0, optJSONArray.length());
                ArrayList arrayList = new ArrayList();
                C8954yy0 it = v.iterator();
                while (it.P) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(it.a());
                    Long valueOf = optJSONObject != null ? Long.valueOf(optJSONObject.optLong("id")) : null;
                    if (valueOf != null) {
                        arrayList.add(valueOf);
                    }
                }
                if (arrayList.size() != SK.t0(arrayList).size()) {
                    AbstractC4084fU2.j(file, KZ2.d(b));
                }
            }
        }
        M92 m92 = C2212Vg2.c;
        m92.getClass();
        m92.j(null, b);
        C2212Vg2.e = true;
        return C0589Fq2.a;
    }
}
