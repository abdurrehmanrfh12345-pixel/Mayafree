package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: pw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6699pw2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6699pw2(String str, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6699pw2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6699pw2(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        LX2.c(obj);
        ArrayList arrayList = AbstractC1444Nw2.a;
        String str2 = (String) this.S.getValue();
        String str3 = (String) this.T.getValue();
        String str4 = this.R;
        O7 o7 = new O7(str2, str4, str3, false, 0, false, null, null, 0L, null, 1016);
        IW1.g.getClass();
        boolean f = UU1.f(str4);
        H30 h30 = H30.N;
        if (!f) {
            return h30;
        }
        String Z = AbstractC1564Pa2.Z(o7.i, "/chat/completions");
        try {
            OJ1 oj1 = new OJ1();
            oj1.f(Z.concat("/models"));
            oj1.c.p("Authorization", "Bearer ".concat(str4));
            JK1 f2 = LR2.e().b(oj1.a()).f();
            try {
                if (!f2.c()) {
                    PZ2.s(f2, null);
                    return h30;
                }
                YE1 ye1 = f2.T;
                String y = ye1 != null ? ye1.y() : null;
                if (y == null) {
                    y = "";
                }
                JSONArray optJSONArray = new JSONObject(y).optJSONArray("data");
                if (optJSONArray == null) {
                    PZ2.s(f2, null);
                    return h30;
                }
                C9204zy0 v = BU2.v(0, optJSONArray.length());
                ArrayList arrayList2 = new ArrayList();
                C8954yy0 it = v.iterator();
                while (it.P) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(it.a());
                    if (optJSONObject == null || (str = optJSONObject.optString("id")) == null || str.length() <= 0) {
                        str = null;
                    }
                    if (str != null) {
                        arrayList2.add(str);
                    }
                }
                ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    String str5 = (String) it2.next();
                    if (o7.l) {
                        str5 = AbstractC1564Pa2.X("models/", str5);
                    }
                    arrayList3.add(str5);
                }
                List j0 = SK.j0(SK.E(arrayList3));
                PZ2.s(f2, null);
                return j0;
            } finally {
            }
        } catch (Exception unused) {
            return h30;
        }
    }
}
