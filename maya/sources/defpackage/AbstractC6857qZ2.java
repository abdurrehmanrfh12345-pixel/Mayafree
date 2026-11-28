package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: qZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6857qZ2 {
    public static C1854Rv0 a;

    public static final long a(InterfaceC8360wa2 interfaceC8360wa2) {
        if (interfaceC8360wa2 instanceof C7610ta2) {
            return Long.MIN_VALUE;
        }
        if (interfaceC8360wa2 instanceof C8110va2) {
            return ((C8110va2) interfaceC8360wa2).a;
        }
        if (interfaceC8360wa2 instanceof C7860ua2) {
            return ((C7860ua2) interfaceC8360wa2).d;
        }
        throw new RuntimeException();
    }

    public static boolean b(OX1 ox1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        List list = ox1.d;
        if (!ox1.f) {
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((Boolean) interfaceC0543Ff0.l(it.next())).booleanValue()) {
                }
            }
            return true;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((Boolean) interfaceC0543Ff0.l(it2.next())).booleanValue()) {
                    return true;
                }
            }
        }
        return false;
    }
}
