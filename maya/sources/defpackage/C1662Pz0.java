package defpackage;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: Pz0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1662Pz0 implements InvocationHandler {
    public final List a;
    public boolean b;
    public String c;

    public C1662Pz0(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        if (objArr == null) {
            objArr = new Object[0];
        }
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (TX2.b(name, "supports") && TX2.b(Boolean.TYPE, returnType)) {
            return Boolean.TRUE;
        }
        if (TX2.b(name, "unsupported") && TX2.b(Void.TYPE, returnType)) {
            this.b = true;
            return null;
        }
        boolean b = TX2.b(name, "protocols");
        List list = this.a;
        if (b && objArr.length == 0) {
            return list;
        }
        if ((TX2.b(name, "selectProtocol") || TX2.b(name, "select")) && String.class.equals(returnType) && objArr.length == 1) {
            Object obj2 = objArr[0];
            if (obj2 instanceof List) {
                List list2 = (List) obj2;
                int size = list2.size();
                if (size >= 0) {
                    int i = 0;
                    while (true) {
                        String str = (String) list2.get(i);
                        if (!list.contains(str)) {
                            if (i == size) {
                                break;
                            }
                            i++;
                        } else {
                            this.c = str;
                            return str;
                        }
                    }
                }
                String str2 = (String) list.get(0);
                this.c = str2;
                return str2;
            }
        }
        if ((!TX2.b(name, "protocolSelected") && !TX2.b(name, "selected")) || objArr.length != 1) {
            return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
        }
        this.c = (String) objArr[0];
        return null;
    }
}
