package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class LE0 {
    public final List a;
    public int b;

    public LE0(int i, List list) {
        this.b = i;
        this.a = list;
    }

    public boolean a() {
        return this.b < this.a.size();
    }

    public LE0(ArrayList arrayList, int i) {
        this.a = arrayList;
        this.b = i;
    }

    public LE0(ArrayList arrayList) {
        this.a = arrayList;
    }
}
