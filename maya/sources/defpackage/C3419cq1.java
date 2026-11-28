package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: cq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3419cq1 extends T92 implements Parcelable, InterfaceC3984f52 {
    public static final Parcelable.Creator<C3419cq1> CREATOR = new C3169bq1(0);
    public final InterfaceC4486h52 O;
    public C4235g52 P;

    public C3419cq1(Object obj, InterfaceC4486h52 interfaceC4486h52) {
        this.O = interfaceC4486h52;
        C4235g52 c4235g52 = new C4235g52(obj);
        if (AbstractC2731a52.a.g() != null) {
            C4235g52 c4235g522 = new C4235g52(obj);
            c4235g522.a = 1;
            c4235g52.b = c4235g522;
        }
        this.P = c4235g52;
    }

    @Override // defpackage.InterfaceC3984f52
    public final InterfaceC4486h52 b() {
        return this.O;
    }

    @Override // defpackage.S92
    public final V92 d() {
        return this.P;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.S92
    public final V92 e(V92 v92, V92 v922, V92 v923) {
        if (this.O.f(((C4235g52) v922).c, ((C4235g52) v923).c)) {
            return v922;
        }
        return null;
    }

    @Override // defpackage.S92
    public final void f(V92 v92) {
        this.P = (C4235g52) v92;
    }

    @Override // defpackage.J92
    public final Object getValue() {
        return ((C4235g52) AbstractC2731a52.t(this.P, this)).c;
    }

    @Override // defpackage.InterfaceC1367Nd1
    public final void setValue(Object obj) {
        V42 k;
        C4235g52 c4235g52 = (C4235g52) AbstractC2731a52.i(this.P);
        if (this.O.f(c4235g52.c, obj)) {
            return;
        }
        C4235g52 c4235g522 = this.P;
        synchronized (AbstractC2731a52.b) {
            k = AbstractC2731a52.k();
            ((C4235g52) AbstractC2731a52.o(c4235g522, this, k, c4235g52)).c = obj;
        }
        AbstractC2731a52.n(k, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((C4235g52) AbstractC2731a52.i(this.P)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        UG ug = UG.Y;
        InterfaceC4486h52 interfaceC4486h52 = this.O;
        if (TX2.b(interfaceC4486h52, ug)) {
            i2 = 0;
        } else if (TX2.b(interfaceC4486h52, C7562tO2.d0)) {
            i2 = 1;
        } else {
            if (!TX2.b(interfaceC4486h52, C8356wZ2.a0)) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i2 = 2;
        }
        parcel.writeInt(i2);
    }
}
