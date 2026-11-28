package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: uD2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7768uD2 {
    public final List a;
    public final int b;
    public final int c;
    public final String d;
    public final long e;
    public final long f;
    public final int g;

    public C7768uD2(ArrayList arrayList, int i, int i2, String str, long j, long j2) {
        this.a = arrayList;
        this.b = i;
        this.c = i2;
        this.d = str;
        this.e = j;
        this.f = j2;
        Iterator it = arrayList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            i3 += ((C7518tD2) it.next()).b;
        }
        this.g = i3;
    }
}
