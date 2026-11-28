package defpackage;

import android.content.Context;
import com.getmaya.android.MayaApplication;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: Kv0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1127Kv0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ C9184zt0 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1127Kv0(String str, C9184zt0 c9184zt0, String str2, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = c9184zt0;
        this.T = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1127Kv0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1127Kv0(this.R, this.S, this.T, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x012c  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        AI1 e;
        AI1 c9037zI1;
        LX2.c(obj);
        C5744m71 c5744m71 = C2586Yw0.a;
        String str = this.R;
        String str2 = (String) this.S.b.getValue();
        String str3 = this.T;
        String g = YO2.g("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
        if (g.length() == 0) {
            return new C7537tI1("no_relay");
        }
        Context context = MayaApplication.N;
        Context context2 = MayaApplication.N;
        if (context2 == null) {
            return new C7537tI1("no_context");
        }
        List list = DI1.a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("instruction", DI1.b(str));
        jSONObject.put("image", str2);
        AbstractC2396Xa2.p("image/jpeg");
        jSONObject.put("mime", "image/jpeg");
        List list2 = DI1.a;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (TX2.b(((C1727Qp1) it.next()).N, "")) {
                    jSONObject.put("aspect", "");
                    break;
                }
            }
        }
        if (DI1.c.e(str3)) {
            jSONObject.put("request_id", str3);
        }
        String jSONObject2 = jSONObject.toString();
        long currentTimeMillis = System.currentTimeMillis();
        AbstractC9098zX2 n = C2586Yw0.n(context2, g, "/v1/image/edit", jSONObject2, (C0868Ii1) C2586Yw0.j.getValue());
        if (!(n instanceof C1650Pw0)) {
            if (n instanceof C1546Ow0) {
                C1546Ow0 c1546Ow0 = (C1546Ow0) n;
                if (c1546Ow0.c) {
                    e = new C6788qI1("reply too big");
                } else {
                    c9037zI1 = new C9037zI1(c1546Ow0.b, 0);
                    e = c9037zI1;
                }
            } else {
                if (!(n instanceof C1442Nw0)) {
                    throw new RuntimeException();
                }
                C1442Nw0 c1442Nw0 = (C1442Nw0) n;
                e = DI1.e(c1442Nw0.b, new String(c1442Nw0.c, GC.a));
            }
            File file = W5.a;
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            int length = ((str2.length() * 3) / 4) / 1024;
            W5.c("RELAY image_edit ms=" + currentTimeMillis2 + " kb=" + length + " rid=" + ((str3.length() == 0 ? 1 : 0) ^ 1) + " " + C2586Yw0.h(e));
            return e;
        }
        AbstractC7348sX2 i = C2586Yw0.i(((C1650Pw0) n).b);
        if (i instanceof C0819Hw0) {
            c9037zI1 = new C8537xI1(((C0819Hw0) i).a, 0);
        } else {
            if (i.equals(C0715Gw0.a)) {
                e = new C7537tI1("no_lease");
                File file2 = W5.a;
                long currentTimeMillis22 = System.currentTimeMillis() - currentTimeMillis;
                int length2 = ((str2.length() * 3) / 4) / 1024;
                W5.c("RELAY image_edit ms=" + currentTimeMillis22 + " kb=" + length2 + " rid=" + ((str3.length() == 0 ? 1 : 0) ^ 1) + " " + C2586Yw0.h(e));
                return e;
            }
            if (!(i instanceof C0923Iw0)) {
                throw new RuntimeException();
            }
            c9037zI1 = new C9037zI1(((C0923Iw0) i).a, 0);
        }
        e = c9037zI1;
        File file22 = W5.a;
        long currentTimeMillis222 = System.currentTimeMillis() - currentTimeMillis;
        int length22 = ((str2.length() * 3) / 4) / 1024;
        W5.c("RELAY image_edit ms=" + currentTimeMillis222 + " kb=" + length22 + " rid=" + ((str3.length() == 0 ? 1 : 0) ^ 1) + " " + C2586Yw0.h(e));
        return e;
    }
}
