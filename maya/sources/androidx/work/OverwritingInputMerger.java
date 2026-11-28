package androidx.work;

import defpackage.AbstractC6951qx0;
import defpackage.C4804iM1;
import defpackage.C9083zU;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/work/OverwritingInputMerger;", "Lqx0;", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class OverwritingInputMerger extends AbstractC6951qx0 {
    @Override // defpackage.AbstractC6951qx0
    public final C9083zU a(ArrayList arrayList) {
        C4804iM1 c4804iM1 = new C4804iM1(20);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            linkedHashMap.putAll(Collections.unmodifiableMap(((C9083zU) it.next()).a));
        }
        c4804iM1.B(linkedHashMap);
        C9083zU c9083zU = new C9083zU((HashMap) c4804iM1.O);
        C9083zU.b(c9083zU);
        return c9083zU;
    }
}
