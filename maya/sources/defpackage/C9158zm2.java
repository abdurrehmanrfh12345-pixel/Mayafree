package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: zm2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9158zm2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C0157Bm2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9158zm2(C0157Bm2 c0157Bm2, int i) {
        super(0);
        this.O = i;
        this.P = c0157Bm2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                JSONArray d = C0157Bm2.d(this.P.g);
                Set t0 = SK.t0(C0157Bm2.r);
                ArrayList arrayList = new ArrayList(d.length());
                int length = d.length();
                for (int i = 0; i < length; i++) {
                    JSONObject optJSONObject = d.optJSONObject(i);
                    if (optJSONObject != null) {
                        String optString = optJSONObject.optString("name");
                        if (!(!AbstractC2396Xa2.p(optString))) {
                            optString = null;
                        }
                        String str = optString;
                        if (str != null) {
                            String optString2 = optJSONObject.optString("description");
                            String a = AbstractC8658xm2.a(str);
                            Map map = C8408wm2.b;
                            LinkedHashSet f = AbstractC7835uU1.f(C3180bt0.t(str), C3180bt0.t(optString2));
                            arrayList.add(new C8908ym2(str, a, SK.j0(AbstractC7835uU1.f(f, (Set) C3180bt0.g(f, H30.N).P)), optString2, AbstractC8658xm2.b(str), t0.contains(str) || C0157Bm2.n.contains(str), C0157Bm2.p.contains(str)));
                        }
                    }
                }
                return arrayList;
            case 1:
                List list = (List) this.P.k.getValue();
                int e = CP0.e(UK.t(list, 10));
                if (e < 16) {
                    e = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(e);
                for (Object obj : list) {
                    linkedHashMap.put(((C8908ym2) obj).a, obj);
                }
                return linkedHashMap;
            case 2:
                return (C8408wm2) this.P.j.getValue();
            case 3:
                return this.P.i;
            default:
                return (Boolean) this.P.h.a();
        }
    }
}
