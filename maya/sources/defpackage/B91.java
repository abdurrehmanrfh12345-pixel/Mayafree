package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class B91 {
    public final C6510pB1 a;
    public final LT b;
    public final HashMap c;

    public B91(Context context, LT lt) {
        C6510pB1 c6510pB1 = new C6510pB1((Object) context, 11);
        this.c = new HashMap();
        this.a = c6510pB1;
        this.b = lt;
    }

    public final synchronized InterfaceC2348Wo2 a(String str) {
        if (this.c.containsKey(str)) {
            return (InterfaceC2348Wo2) this.c.get(str);
        }
        CctBackendFactory k = this.a.k(str);
        if (k == null) {
            return null;
        }
        LT lt = this.b;
        InterfaceC2348Wo2 create = k.create(new C2896al(lt.a, lt.b, lt.c, str));
        this.c.put(str, create);
        return create;
    }
}
