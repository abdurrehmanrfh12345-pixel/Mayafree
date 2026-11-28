package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: Ye1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2515Ye1 extends AbstractC0089Av2 {
    public static final C2411Xe1 c = new Object();
    public final LinkedHashMap b = new LinkedHashMap();

    @Override // defpackage.AbstractC0089Av2
    public final void c() {
        LinkedHashMap linkedHashMap = this.b;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((C0609Fv2) it.next()).a();
        }
        linkedHashMap.clear();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavControllerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} ViewModelStores (");
        Iterator it = this.b.keySet().iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
