package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: kJ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5291kJ0 extends AbstractC5791mJ0 {
    public static final Class c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* JADX WARN: Multi-variable type inference failed */
    public static List d(Object obj, long j, int i) {
        SF0 sf0;
        List list = (List) AbstractC9178zr2.c.i(obj, j);
        if (list.isEmpty()) {
            List sf02 = list instanceof TF0 ? new SF0(i) : new ArrayList(i);
            AbstractC9178zr2.s(obj, j, sf02);
            return sf02;
        }
        if (c.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i);
            arrayList.addAll(list);
            AbstractC9178zr2.s(obj, j, arrayList);
            sf0 = arrayList;
        } else {
            if (!(list instanceof C6679pr2)) {
                return list;
            }
            SF0 sf03 = new SF0(list.size() + i);
            sf03.addAll((C6679pr2) list);
            AbstractC9178zr2.s(obj, j, sf03);
            sf0 = sf03;
        }
        return sf0;
    }

    @Override // defpackage.AbstractC5791mJ0
    public final void a(Object obj, long j) {
        Object unmodifiableList;
        List list = (List) AbstractC9178zr2.c.i(obj, j);
        if (list instanceof TF0) {
            unmodifiableList = ((TF0) list).getUnmodifiableView();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            } else {
                unmodifiableList = Collections.unmodifiableList(list);
            }
        }
        AbstractC9178zr2.s(obj, j, unmodifiableList);
    }

    @Override // defpackage.AbstractC5791mJ0
    public final void b(Object obj, Object obj2, long j) {
        List list = (List) AbstractC9178zr2.c.i(obj2, j);
        List d = d(obj, j, list.size());
        int size = d.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            d.addAll(list);
        }
        if (size > 0) {
            list = d;
        }
        AbstractC9178zr2.s(obj, j, list);
    }

    @Override // defpackage.AbstractC5791mJ0
    public final List c(Object obj, long j) {
        return d(obj, j, 10);
    }
}
