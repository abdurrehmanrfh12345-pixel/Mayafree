package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: Ha1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0732Ha1 {
    public static final Object b = new Object();
    public static C0732Ha1 c;
    public C5552lM a;

    public static C0732Ha1 c() {
        C0732Ha1 c0732Ha1;
        synchronized (b) {
            AbstractC8082vT2.m("MlKitContext has not been initialized", c != null);
            c0732Ha1 = c;
            AbstractC8082vT2.k(c0732Ha1);
        }
        return c0732Ha1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
    
        monitor-enter(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
    
        r1 = new java.util.HashMap(r8.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006d, code lost:
    
        monitor-exit(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006e, code lost:
    
        r8.j(r1, true);
     */
    /* JADX WARN: Type inference failed for: r1v3, types: [Ha1, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0732Ha1 d(Context context) {
        C0732Ha1 c0732Ha1;
        synchronized (b) {
            AbstractC8082vT2.m("MlKitContext is already initialized", c == null);
            ?? obj = new Object();
            c = obj;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList j = new C4275gF2(5, context, new CP(19)).j();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            arrayList.addAll(j);
            arrayList2.add(VL.b(context, Context.class, new Class[0]));
            arrayList2.add(VL.b(obj, C0732Ha1.class, new Class[0]));
            C5552lM c5552lM = new C5552lM(arrayList, arrayList2);
            obj.a = c5552lM;
            AtomicReference atomicReference = c5552lM.e;
            Boolean bool = Boolean.TRUE;
            while (true) {
                if (atomicReference.compareAndSet(null, bool)) {
                    break;
                }
                if (atomicReference.get() != null) {
                    break;
                }
            }
            c0732Ha1 = c;
        }
        return c0732Ha1;
    }

    public final Object a(Class cls) {
        AbstractC8082vT2.m("MlKitContext has been deleted", c == this);
        AbstractC8082vT2.k(this.a);
        return this.a.e(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
