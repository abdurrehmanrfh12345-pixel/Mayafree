package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class XM1 implements Iterable {
    public UM1 N;
    public UM1 O;
    public final WeakHashMap P = new WeakHashMap();
    public int Q = 0;

    public UM1 d(Object obj) {
        UM1 um1 = this.N;
        while (um1 != null && !um1.N.equals(obj)) {
            um1 = um1.P;
        }
        return um1;
    }

    public Object e(Object obj) {
        UM1 d = d(obj);
        if (d == null) {
            return null;
        }
        this.Q--;
        WeakHashMap weakHashMap = this.P;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((WM1) it.next()).a(d);
            }
        }
        UM1 um1 = d.Q;
        if (um1 != null) {
            um1.P = d.P;
        } else {
            this.N = d.P;
        }
        UM1 um12 = d.P;
        if (um12 != null) {
            um12.Q = um1;
        } else {
            this.O = um1;
        }
        d.P = null;
        d.Q = null;
        return d.O;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0048, code lost:
    
        if (r3.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0050, code lost:
    
        if (((defpackage.TM1) r7).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0054, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof XM1)) {
            return false;
        }
        XM1 xm1 = (XM1) obj;
        if (this.Q != xm1.Q) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = xm1.iterator();
        while (true) {
            TM1 tm1 = (TM1) it;
            if (!tm1.hasNext()) {
                break;
            }
            TM1 tm12 = (TM1) it2;
            if (!tm12.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) tm1.next();
            Object next = tm12.next();
            if ((entry != null || next == null) && (entry == null || entry.equals(next))) {
            }
        }
        return false;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            TM1 tm1 = (TM1) it;
            if (!tm1.hasNext()) {
                return i;
            }
            i += ((Map.Entry) tm1.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        TM1 tm1 = new TM1(this.N, this.O, 0);
        this.P.put(tm1, Boolean.FALSE);
        return tm1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            TM1 tm1 = (TM1) it;
            if (!tm1.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) tm1.next()).toString());
            if (tm1.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
