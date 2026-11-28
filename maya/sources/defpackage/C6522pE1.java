package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: pE1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6522pE1 implements InterfaceC8119vd {
    public final ArrayList N;

    public C6522pE1() {
        this.N = new ArrayList();
    }

    public boolean a(Class cls) {
        Iterator it = this.N.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(((InterfaceC6272oE1) it.next()).getClass())) {
                return true;
            }
        }
        return false;
    }

    public InterfaceC6272oE1 b(Class cls) {
        Iterator it = this.N.iterator();
        while (it.hasNext()) {
            InterfaceC6272oE1 interfaceC6272oE1 = (InterfaceC6272oE1) it.next();
            if (interfaceC6272oE1.getClass() == cls) {
                return interfaceC6272oE1;
            }
        }
        return null;
    }

    public ArrayList c(Class cls) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.N.iterator();
        while (it.hasNext()) {
            InterfaceC6272oE1 interfaceC6272oE1 = (InterfaceC6272oE1) it.next();
            if (cls.isAssignableFrom(interfaceC6272oE1.getClass())) {
                arrayList.add(interfaceC6272oE1);
            }
        }
        return arrayList;
    }

    @Override // defpackage.InterfaceC8119vd
    public InterfaceC0215Cb0 get(int i) {
        return (C0423Eb0) this.N.get(i);
    }

    public C6522pE1(ArrayList arrayList) {
        this.N = new ArrayList(arrayList);
    }

    public C6522pE1(float f, float f2, AbstractC7869ud abstractC7869ud) {
        C9204zy0 v = BU2.v(0, abstractC7869ud.b());
        ArrayList arrayList = new ArrayList(UK.t(v, 10));
        Iterator it = v.iterator();
        while (((C8954yy0) it).P) {
            arrayList.add(new C0423Eb0(f, f2, abstractC7869ud.a(((AbstractC7704ty0) it).a())));
        }
        this.N = arrayList;
    }
}
