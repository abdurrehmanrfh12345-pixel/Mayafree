package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: hf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4629hf1 {
    public final AbstractC0024Af1 a;
    public final int b;
    public final String c;
    public final LinkedHashMap d;
    public final ArrayList e;
    public final LinkedHashMap f;
    public final C0128Bf1 g;
    public final String h;
    public final ArrayList i;

    public C4629hf1(C0128Bf1 c0128Bf1, String str) {
        c0128Bf1.getClass();
        this.a = c0128Bf1.b(AbstractC5297kK2.b(C4879if1.class));
        this.b = -1;
        this.c = str;
        this.d = new LinkedHashMap();
        this.e = new ArrayList();
        this.f = new LinkedHashMap();
        this.i = new ArrayList();
        this.g = c0128Bf1;
        this.h = "home";
    }

    public final AbstractC3876ef1 a() {
        AbstractC3876ef1 a = this.a.a();
        a.P = null;
        Iterator it = this.d.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            AbstractC8232w42.l(entry.getValue());
            throw null;
        }
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            a.d((C3375cf1) it2.next());
        }
        Iterator it3 = this.f.entrySet().iterator();
        if (it3.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it3.next();
            ((Number) entry2.getKey()).intValue();
            AbstractC8232w42.l(entry2.getValue());
            throw null;
        }
        String str = this.c;
        if (str != null) {
            a.i(str);
        }
        int i = this.b;
        if (i != -1) {
            a.T = i;
        }
        return a;
    }
}
