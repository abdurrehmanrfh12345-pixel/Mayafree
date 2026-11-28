package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: mU1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5836mU1 {
    public final InterfaceC5586lU1 a;

    public C5836mU1(ArrayList arrayList, Executor executor, C6450ox c6450ox) {
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new C5336kU1(arrayList, executor, c6450ox);
        } else {
            this.a = new C5085jU1(arrayList, executor, c6450ox);
        }
    }

    public static ArrayList a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((OutputConfiguration) ((C9165zo1) it.next()).a.c());
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5836mU1)) {
            return false;
        }
        return this.a.equals(((C5836mU1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
