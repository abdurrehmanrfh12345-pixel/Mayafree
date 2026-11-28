package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* renamed from: ne, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6124ne extends AbstractC7962v0 {
    public static final Parcelable.Creator<C6124ne> CREATOR = new F2(14);
    public final List N;
    public final boolean O;
    public final String P;
    public final String Q;

    public C6124ne(ArrayList arrayList, boolean z, String str, String str2) {
        AbstractC8082vT2.k(arrayList);
        this.N = arrayList;
        this.O = z;
        this.P = str;
        this.Q = str2;
    }

    public static C6124ne a(List list, boolean z) {
        TreeSet treeSet = new TreeSet(C6108na.g);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((InterfaceC6412on1) it.next()).c());
        }
        return new C6124ne(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C6124ne)) {
            return false;
        }
        C6124ne c6124ne = (C6124ne) obj;
        return this.O == c6124ne.O && AbstractC8312wO2.a(this.N, c6124ne.N) && AbstractC8312wO2.a(this.P, c6124ne.P) && AbstractC8312wO2.a(this.Q, c6124ne.Q);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.O), this.N, this.P, this.Q});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.i(parcel, 1, this.N);
        XX2.l(parcel, 2, 4);
        parcel.writeInt(this.O ? 1 : 0);
        XX2.f(parcel, 3, this.P);
        XX2.f(parcel, 4, this.Q);
        XX2.k(parcel, j);
    }
}
