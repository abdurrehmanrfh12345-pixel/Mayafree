package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class XF {
    public final HashMap a = new HashMap();
    public final Map b;

    public XF(HashMap hashMap) {
        this.b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            EnumC5787mI0 enumC5787mI0 = (EnumC5787mI0) entry.getValue();
            List list = (List) this.a.get(enumC5787mI0);
            if (list == null) {
                list = new ArrayList();
                this.a.put(enumC5787mI0, list);
            }
            list.add((YF) entry.getKey());
        }
    }

    public static void a(List list, InterfaceC9036zI0 interfaceC9036zI0, EnumC5787mI0 enumC5787mI0, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                YF yf = (YF) list.get(size);
                yf.getClass();
                try {
                    int i = yf.a;
                    Method method = yf.b;
                    if (i == 0) {
                        method.invoke(obj, null);
                    } else if (i == 1) {
                        method.invoke(obj, interfaceC9036zI0);
                    } else if (i == 2) {
                        method.invoke(obj, interfaceC9036zI0, enumC5787mI0);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException("Failed to call observer method", e2.getCause());
                }
            }
        }
    }
}
