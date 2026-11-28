package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.AbstractC7962v0;
import defpackage.AbstractC8082vT2;
import defpackage.F2;
import defpackage.XX2;

/* loaded from: classes.dex */
public final class Scope extends AbstractC7962v0 implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new F2(22);
    public final int N;
    public final String O;

    public Scope(int i, String str) {
        AbstractC8082vT2.j(str, "scopeUri must not be null or empty");
        this.N = i;
        this.O = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.O.equals(((Scope) obj).O);
    }

    public final int hashCode() {
        return this.O.hashCode();
    }

    public final String toString() {
        return this.O;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 1, 4);
        parcel.writeInt(this.N);
        XX2.f(parcel, 2, this.O);
        XX2.k(parcel, j);
    }
}
