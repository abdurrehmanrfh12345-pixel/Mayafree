package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: dJ0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3537dJ0 extends AbstractSet {
    public final /* synthetic */ int N;
    public final /* synthetic */ C4038fJ0 O;

    public /* synthetic */ C3537dJ0(C4038fJ0 c4038fJ0, int i) {
        this.N = i;
        this.O = c4038fJ0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.N) {
            case 0:
                this.O.clear();
                return;
            default:
                this.O.clear();
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean contains(Object obj) {
        C3787eJ0 a;
        Object obj2;
        Object value;
        switch (this.N) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                C4038fJ0 c4038fJ0 = this.O;
                c4038fJ0.getClass();
                Object key = entry.getKey();
                C3787eJ0 c3787eJ0 = null;
                if (key != null) {
                    try {
                        a = c4038fJ0.a(key, false);
                    } catch (ClassCastException unused) {
                    }
                    if (a != null && ((obj2 = a.T) == (value = entry.getValue()) || (obj2 != null && obj2.equals(value)))) {
                        c3787eJ0 = a;
                    }
                    return c3787eJ0 == null;
                }
                a = null;
                if (a != null) {
                    c3787eJ0 = a;
                }
                if (c3787eJ0 == null) {
                }
            default:
                return this.O.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.N) {
            case 0:
                return new C3286cJ0(this.O, 0);
            default:
                return new C3286cJ0(this.O, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean remove(Object obj) {
        C3787eJ0 a;
        Object obj2;
        Object value;
        switch (this.N) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                C4038fJ0 c4038fJ0 = this.O;
                c4038fJ0.getClass();
                Object key = entry.getKey();
                C3787eJ0 c3787eJ0 = null;
                if (key != null) {
                    try {
                        a = c4038fJ0.a(key, false);
                    } catch (ClassCastException unused) {
                    }
                    if (a != null && ((obj2 = a.T) == (value = entry.getValue()) || (obj2 != null && obj2.equals(value)))) {
                        c3787eJ0 = a;
                    }
                    if (c3787eJ0 != null) {
                        return false;
                    }
                    c4038fJ0.c(c3787eJ0, true);
                    return true;
                }
                a = null;
                if (a != null) {
                    c3787eJ0 = a;
                }
                if (c3787eJ0 != null) {
                }
            default:
                C4038fJ0 c4038fJ02 = this.O;
                c4038fJ02.getClass();
                C3787eJ0 c3787eJ02 = null;
                if (obj != null) {
                    try {
                        c3787eJ02 = c4038fJ02.a(obj, false);
                    } catch (ClassCastException unused2) {
                    }
                }
                if (c3787eJ02 != null) {
                    c4038fJ02.c(c3787eJ02, true);
                }
                return c3787eJ02 != null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.N) {
            case 0:
                return this.O.P;
            default:
                return this.O.P;
        }
    }
}
