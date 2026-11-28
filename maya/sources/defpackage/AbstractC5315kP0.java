package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* renamed from: kP0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC5315kP0 {
    public static final C2646Zl0 a;

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, Ra] */
    static {
        String str;
        int i = AbstractC2100Ue2.a;
        Object obj = null;
        try {
            str = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null) {
            Boolean.parseBoolean(str);
        }
        try {
            List m = XT1.m(XT1.d(Arrays.asList(new Object()).iterator()));
            Iterator it = m.iterator();
            if (it.hasNext()) {
                obj = it.next();
                if (it.hasNext()) {
                    int b = ((C1769Ra) obj).b();
                    do {
                        Object next = it.next();
                        int b2 = ((C1769Ra) next).b();
                        if (b < b2) {
                            obj = next;
                            b = b2;
                        }
                    } while (it.hasNext());
                }
            }
            C1769Ra c1769Ra = (C1769Ra) obj;
            if (c1769Ra != null) {
                try {
                    C2646Zl0 a2 = c1769Ra.a(m);
                    if (a2 != null) {
                        a = a2;
                        return;
                    }
                } catch (Throwable th) {
                    c1769Ra.c();
                    throw th;
                }
            }
            throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }
}
