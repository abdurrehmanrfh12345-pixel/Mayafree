package defpackage;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* renamed from: bM2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3050bM2 implements Map, Serializable {
    public final /* synthetic */ int N;
    public final transient Object[] O;
    public transient AbstractCollection P;
    public transient AbstractCollection Q;
    public transient AbstractCollection R;

    public /* synthetic */ C3050bM2(Object[] objArr, int i) {
        this.N = i;
        this.O = objArr;
    }

    @Override // java.util.Map
    public final void clear() {
        switch (this.N) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.N) {
            case 0:
                return get(obj) != null;
            default:
                return get(obj) != null;
        }
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        switch (this.N) {
            case 0:
                ZL2 zl2 = (ZL2) this.R;
                if (zl2 == null) {
                    zl2 = new ZL2(this.O, 1);
                    this.R = zl2;
                }
                return zl2.contains(obj);
            default:
                C13 c13 = (C13) this.R;
                if (c13 == null) {
                    c13 = new C13(this.O, 1);
                    this.R = c13;
                }
                return c13.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.N) {
            case 0:
                VL2 vl2 = (VL2) this.P;
                if (vl2 != null) {
                    return vl2;
                }
                VL2 vl22 = new VL2(this, this.O);
                this.P = vl22;
                return vl22;
            default:
                C2715a13 c2715a13 = (C2715a13) this.P;
                if (c2715a13 != null) {
                    return c2715a13;
                }
                C2715a13 c2715a132 = new C2715a13(this, this.O);
                this.P = c2715a132;
                return c2715a132;
        }
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        switch (this.N) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
            default:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.N) {
            case 0:
                if (obj != null) {
                    Object[] objArr = this.O;
                    Object obj4 = objArr[0];
                    Objects.requireNonNull(obj4);
                    if (obj4.equals(obj)) {
                        obj2 = objArr[1];
                        Objects.requireNonNull(obj2);
                        if (obj2 != null) {
                            return null;
                        }
                        return obj2;
                    }
                }
                obj2 = null;
                if (obj2 != null) {
                }
            default:
                if (obj != null) {
                    Object[] objArr2 = this.O;
                    Object obj5 = objArr2[0];
                    obj5.getClass();
                    if (obj5.equals(obj)) {
                        obj3 = objArr2[1];
                        obj3.getClass();
                        if (obj3 != null) {
                            return null;
                        }
                        return obj3;
                    }
                }
                obj3 = null;
                if (obj3 != null) {
                }
        }
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        switch (this.N) {
            case 0:
                Object obj3 = get(obj);
                return obj3 != null ? obj3 : obj2;
            default:
                Object obj4 = get(obj);
                return obj4 != null ? obj4 : obj2;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        switch (this.N) {
            case 0:
                VL2 vl2 = (VL2) this.P;
                if (vl2 == null) {
                    vl2 = new VL2(this, this.O);
                    this.P = vl2;
                }
                return AbstractC4088fV2.h(vl2);
            default:
                C2715a13 c2715a13 = (C2715a13) this.P;
                if (c2715a13 == null) {
                    c2715a13 = new C2715a13(this, this.O);
                    this.P = c2715a13;
                }
                Iterator it = c2715a13.iterator();
                int i = 0;
                while (true) {
                    C5595lW2 c5595lW2 = (C5595lW2) it;
                    if (!c5595lW2.hasNext()) {
                        return i;
                    }
                    Object next = c5595lW2.next();
                    i += next != null ? next.hashCode() : 0;
                }
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        switch (this.N) {
            case 0:
                return false;
            default:
                return size() == 0;
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.N) {
            case 0:
                XL2 xl2 = (XL2) this.Q;
                if (xl2 != null) {
                    return xl2;
                }
                XL2 xl22 = new XL2(this, new ZL2(this.O, 0));
                this.Q = xl22;
                return xl22;
            default:
                n13 n13Var = (n13) this.Q;
                if (n13Var != null) {
                    return n13Var;
                }
                n13 n13Var2 = new n13(this, new C13(this.O, 0));
                this.Q = n13Var2;
                return n13Var2;
        }
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        switch (this.N) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        switch (this.N) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        switch (this.N) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final int size() {
        switch (this.N) {
            case 0:
                return 1;
            default:
                return 1;
        }
    }

    public final String toString() {
        switch (this.N) {
            case 0:
                boolean z = true;
                StringBuilder sb = new StringBuilder((int) Math.min(1 * 8, 1073741824L));
                sb.append('{');
                Iterator it = ((VL2) entrySet()).iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!z) {
                        sb.append(", ");
                    }
                    sb.append(entry.getKey());
                    sb.append('=');
                    sb.append(entry.getValue());
                    z = false;
                }
                sb.append('}');
                return sb.toString();
            default:
                StringBuilder sb2 = new StringBuilder((int) Math.min(1 * 8, 1073741824L));
                sb2.append('{');
                boolean z2 = true;
                for (Map.Entry entry2 : entrySet()) {
                    if (!z2) {
                        sb2.append(", ");
                    }
                    sb2.append(entry2.getKey());
                    sb2.append('=');
                    sb2.append(entry2.getValue());
                    z2 = false;
                }
                sb2.append('}');
                return sb2.toString();
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        switch (this.N) {
            case 0:
                ZL2 zl2 = (ZL2) this.R;
                if (zl2 != null) {
                    return zl2;
                }
                ZL2 zl22 = new ZL2(this.O, 1);
                this.R = zl22;
                return zl22;
            default:
                C13 c13 = (C13) this.R;
                if (c13 != null) {
                    return c13;
                }
                C13 c132 = new C13(this.O, 1);
                this.R = c132;
                return c132;
        }
    }
}
