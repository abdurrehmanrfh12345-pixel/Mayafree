package defpackage;

import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: yb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8864yb2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4363gb2 R;
    public String S;
    public String T;
    public List U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ C9114zb2 X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ List a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8864yb2(C9114zb2 c9114zb2, String str, String str2, List list, CS cs) {
        super(2, cs);
        this.X = c9114zb2;
        this.Y = str;
        this.Z = str2;
        this.a0 = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8864yb2) r((CS) obj2, (C4363gb2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8864yb2 c8864yb2 = new C8864yb2(this.X, this.Y, this.Z, this.a0, cs);
        c8864yb2.W = obj;
        return c8864yb2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object obj2;
        List<String> list;
        String str;
        String str2;
        C9114zb2 c9114zb2;
        C4363gb2 c4363gb2;
        String b;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.V;
        if (i == 0) {
            LX2.c(obj);
            C4363gb2 c4363gb22 = (C4363gb2) this.W;
            C9114zb2 c9114zb22 = this.X;
            String str3 = this.Y;
            String str4 = this.Z;
            List list2 = this.a0;
            this.W = c9114zb22;
            this.R = c4363gb22;
            this.S = str3;
            this.T = str4;
            this.U = list2;
            this.V = 1;
            C4697hw1 c4697hw1 = (C4697hw1) this.O.P(C4697hw1.P);
            obj2 = c4697hw1 != null ? c4697hw1.O : null;
            if (obj2 == enumC7579tT) {
                return enumC7579tT;
            }
            list = list2;
            str = str3;
            str2 = str4;
            c9114zb2 = c9114zb22;
            c4363gb2 = c4363gb22;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = this.U;
            str2 = this.T;
            String str5 = this.S;
            C4363gb2 c4363gb23 = this.R;
            C9114zb2 c9114zb23 = (C9114zb2) this.W;
            LX2.c(obj);
            c9114zb2 = c9114zb23;
            c4363gb2 = c4363gb23;
            str = str5;
            obj2 = obj;
        }
        String str6 = (String) obj2;
        HashMap hashMap = C9114zb2.d;
        String h = c9114zb2.h(c4363gb2);
        if (c4363gb2.c()) {
            C3193bw1 c3193bw1 = new C3193bw1(0, str6, null, 61);
            JSONArray put = new JSONArray().put(new JSONObject().put("type", "text").put("text", str2));
            for (String str7 : list) {
                put.put(AbstractC8195vw.q("type", "image_url").put("image_url", new JSONObject().put("url", "data:image/jpeg;base64," + str7)));
            }
            return new C5365kb2(c3193bw1.b(new JSONArray().put(new JSONObject().put("role", "system").put("content", str)).put(new JSONObject().put("role", "user").put("content", put))), c3193bw1.g);
        }
        int i2 = 0;
        if (c4363gb2.b()) {
            C7886uh0 c7886uh0 = new C7886uh0(h, C9114zb2.j(c9114zb2, c4363gb2), 0, false, false, 60);
            boolean z = c7886uh0.c;
            return new C5365kb2(c7886uh0.b(c7886uh0.a(str, str2, list, z), AbstractC6329oS2.a(str, list.size(), str2), z ? c7886uh0.a(str, str2, list, false) : null), c7886uh0.h, c7886uh0.i, c7886uh0.j, c7886uh0.k, c7886uh0.l);
        }
        if (c4363gb2.a()) {
            C1158Ld c1158Ld = new C1158Ld(i2, 12, h, c4363gb2.e);
            JSONArray jSONArray = new JSONArray();
            for (String str8 : list) {
                JSONObject k = AT0.k("type", "image");
                JSONObject r = AbstractC8195vw.r("type", "base64", "media_type", "image/jpeg");
                r.put("data", str8);
                k.put("source", r);
                jSONArray.put(k);
            }
            jSONArray.put(new JSONObject().put("type", "text").put("text", str2));
            return new C5365kb2(c1158Ld.c(str, jSONArray, c1158Ld.c), c1158Ld.e);
        }
        C1798Rh0 c1798Rh0 = new C1798Rh0(h, c4363gb2.c, c4363gb2.e, c4363gb2.b, (Integer) null, 48);
        if (c1798Rh0.i()) {
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(new JSONObject().put("type", "text").put("text", str2));
            for (String str9 : list) {
                JSONObject k2 = AT0.k("type", "image_url");
                k2.put("image_url", new JSONObject().put("url", "data:image/jpeg;base64," + str9));
                jSONArray2.put(k2);
            }
            JSONArray jSONArray3 = new JSONArray();
            jSONArray3.put(c1798Rh0.j(str));
            jSONArray3.put(new JSONObject().put("role", "user").put("content", jSONArray2));
            b = AbstractC5295kK0.b(c1798Rh0, jSONArray3);
        } else {
            b = null;
        }
        return new C5365kb2(b, c1798Rh0.a);
    }
}
