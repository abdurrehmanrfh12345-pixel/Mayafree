package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: Km0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1091Km0 {
    public static final C1091Km0 a = new Object();
    public static final C3886ei b = new C3886ei();

    public final synchronized ArrayList a(long j) {
        ArrayList arrayList;
        C3886ei c3886ei = b;
        arrayList = new ArrayList();
        Iterator it = c3886ei.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((C0987Jm0) next).b >= j) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }
}
