package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: Yp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2559Yp1 extends T92 implements Parcelable, InterfaceC3984f52, InterfaceC1367Nd1, J92 {
    public static final Parcelable.Creator<C2559Yp1> CREATOR = new F2(6);
    public C3232c52 O;

    public C2559Yp1(float f) {
        C3232c52 c3232c52 = new C3232c52(f);
        if (AbstractC2731a52.a.g() != null) {
            C3232c52 c3232c522 = new C3232c52(f);
            c3232c522.a = 1;
            c3232c52.b = c3232c522;
        }
        this.O = c3232c52;
    }

    @Override // defpackage.InterfaceC3984f52
    public final InterfaceC4486h52 b() {
        return C7562tO2.d0;
    }

    @Override // defpackage.S92
    public final V92 d() {
        return this.O;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.S92
    public final V92 e(V92 v92, V92 v922, V92 v923) {
        if (((C3232c52) v922).c == ((C3232c52) v923).c) {
            return v922;
        }
        return null;
    }

    @Override // defpackage.S92
    public final void f(V92 v92) {
        this.O = (C3232c52) v92;
    }

    @Override // defpackage.J92
    public Object getValue() {
        return Float.valueOf(h());
    }

    public final float h() {
        return ((C3232c52) AbstractC2731a52.t(this.O, this)).c;
    }

    public final void i(float f) {
        V42 k;
        C3232c52 c3232c52 = (C3232c52) AbstractC2731a52.i(this.O);
        if (c3232c52.c == f) {
            return;
        }
        C3232c52 c3232c522 = this.O;
        synchronized (AbstractC2731a52.b) {
            k = AbstractC2731a52.k();
            ((C3232c52) AbstractC2731a52.o(c3232c522, this, k, c3232c52)).c = f;
        }
        AbstractC2731a52.n(k, this);
    }

    @Override // defpackage.InterfaceC1367Nd1
    public void setValue(Object obj) {
        i(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((C3232c52) AbstractC2731a52.i(this.O)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(h());
    }
}
