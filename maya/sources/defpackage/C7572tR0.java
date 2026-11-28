package defpackage;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: tR0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7572tR0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C7822uR0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7572tR0(C7822uR0 c7822uR0, CS cs) {
        super(2, cs);
        this.R = c7822uR0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7572tR0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7572tR0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C7822uR0.a(this.R);
        C8322wR0 c8322wR0 = (C8322wR0) this.R.d.getValue();
        List list = (List) this.R.f.getValue();
        boolean z = (this.R.c && (c8322wR0 == null && list.isEmpty())) ? false : true;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (!z) {
            return c0589Fq2;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            C7822uR0 c7822uR0 = this.R;
            if (c8322wR0 != null) {
                jSONObject.put("current", C7822uR0.b(c7822uR0, c8322wR0));
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(C7822uR0.b(c7822uR0, (C8322wR0) it.next()));
            }
            jSONObject.put("recent", jSONArray);
            AbstractC4084fU2.j(this.R.a, jSONObject.toString());
        } catch (Exception unused) {
        }
        return c0589Fq2;
    }
}
