package defpackage;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Vn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2240Vn2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C2344Wn2 R;
    public final /* synthetic */ Y8 S;
    public final /* synthetic */ List T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2240Vn2(C2344Wn2 c2344Wn2, Y8 y8, List list, CS cs) {
        super(2, cs);
        this.R = c2344Wn2;
        this.S = y8;
        this.T = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2240Vn2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2240Vn2(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        boolean z = (this.R.h && (this.S == null && this.T.isEmpty())) ? false : true;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (!z) {
            return c0589Fq2;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            Y8 y8 = this.S;
            C2344Wn2 c2344Wn2 = this.R;
            List list = this.T;
            if (y8 != null) {
                jSONObject.put("current", C2344Wn2.a(c2344Wn2, y8));
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(C2344Wn2.a(c2344Wn2, (Y8) it.next()));
            }
            jSONObject.put("recent", jSONArray);
            AbstractC4084fU2.j(this.R.a, jSONObject.toString());
        } catch (Exception unused) {
        }
        return c0589Fq2;
    }
}
