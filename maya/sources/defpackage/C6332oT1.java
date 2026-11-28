package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: oT1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6332oT1 implements Iterable, PA0 {
    public final LinkedHashMap N = new LinkedHashMap();
    public boolean O;
    public boolean P;

    public final boolean d(AT1 at1) {
        return this.N.containsKey(at1);
    }

    public final Object e(AT1 at1) {
        Object obj = this.N.get(at1);
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Key not present: " + at1 + " - consider getOrElse or getOrNull");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6332oT1)) {
            return false;
        }
        C6332oT1 c6332oT1 = (C6332oT1) obj;
        return TX2.b(this.N, c6332oT1.N) && this.O == c6332oT1.O && this.P == c6332oT1.P;
    }

    public final void f(AT1 at1, Object obj) {
        boolean z = obj instanceof I0;
        LinkedHashMap linkedHashMap = this.N;
        if (!z || !linkedHashMap.containsKey(at1)) {
            linkedHashMap.put(at1, obj);
            return;
        }
        I0 i0 = (I0) linkedHashMap.get(at1);
        I0 i02 = (I0) obj;
        String str = i02.a;
        if (str == null) {
            str = i0.a;
        }
        InterfaceC0751Hf0 interfaceC0751Hf0 = i02.b;
        if (interfaceC0751Hf0 == null) {
            interfaceC0751Hf0 = i0.b;
        }
        linkedHashMap.put(at1, new I0(str, interfaceC0751Hf0));
    }

    public final int hashCode() {
        return Boolean.hashCode(this.P) + AbstractC2628Zg2.h(this.N.hashCode() * 31, 31, this.O);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.N.entrySet().iterator();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.O) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.P) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry entry : this.N.entrySet()) {
            AT1 at1 = (AT1) entry.getKey();
            Object value = entry.getValue();
            sb.append(str);
            sb.append(at1.a);
            sb.append(" : ");
            sb.append(value);
            str = ", ";
        }
        return AbstractC4853iY2.c(this) + "{ " + ((Object) sb) + " }";
    }
}
