package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* loaded from: classes2.dex */
public abstract class YK extends XK {
    public static void w(Iterable iterable, Collection collection) {
        if (iterable instanceof Collection) {
            collection.addAll((Collection) iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }

    public static final boolean x(Iterable iterable, InterfaceC0543Ff0 interfaceC0543Ff0) {
        Iterator it = iterable.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((Boolean) interfaceC0543Ff0.l(it.next())).booleanValue()) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static boolean y(List list, InterfaceC0543Ff0 interfaceC0543Ff0) {
        if (!(list instanceof RandomAccess)) {
            if (!(list instanceof PA0) || (list instanceof QA0)) {
                return x(list, interfaceC0543Ff0);
            }
            AbstractC1416Np2.q(list, "kotlin.collections.MutableIterable");
            throw null;
        }
        C8954yy0 it = new C8704xy0(0, TK.l(list), 1).iterator();
        int i = 0;
        while (it.P) {
            int a = it.a();
            Object obj = list.get(a);
            if (!((Boolean) interfaceC0543Ff0.l(obj)).booleanValue()) {
                if (i != a) {
                    list.set(i, obj);
                }
                i++;
            }
        }
        if (i >= list.size()) {
            return false;
        }
        int l = TK.l(list);
        if (i <= l) {
            while (true) {
                list.remove(l);
                if (l == i) {
                    break;
                }
                l--;
            }
        }
        return true;
    }

    public static Object z(List list) {
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(0);
    }
}
