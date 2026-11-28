package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public interface I61 {
    default int a(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = 2;
            arrayList.add(new KV((F61) list.get(i2), i3, i3, 0));
        }
        return f(new C7708tz0(interfaceC5459kz0, interfaceC5459kz0.getLayoutDirection()), arrayList, I03.b(i, 0, 13)).a();
    }

    default int b(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new KV((F61) list.get(i2), 2, 1, 0));
        }
        return f(new C7708tz0(interfaceC5459kz0, interfaceC5459kz0.getLayoutDirection()), arrayList, I03.b(0, i, 7)).b();
    }

    J61 f(K61 k61, List list, long j);

    default int g(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new KV((F61) list.get(i2), 1, 2, 0));
        }
        return f(new C7708tz0(interfaceC5459kz0, interfaceC5459kz0.getLayoutDirection()), arrayList, I03.b(i, 0, 13)).a();
    }

    default int i(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = 1;
            arrayList.add(new KV((F61) list.get(i2), i3, i3, 0));
        }
        return f(new C7708tz0(interfaceC5459kz0, interfaceC5459kz0.getLayoutDirection()), arrayList, I03.b(0, i, 7)).b();
    }
}
