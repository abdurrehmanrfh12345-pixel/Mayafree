package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: jR1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5073jR1 extends AbstractC8211w {
    public static final Parcelable.Creator<C5073jR1> CREATOR = new C3169bq1(2);
    public boolean P;

    public C5073jR1(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.P = ((Boolean) parcel.readValue(null)).booleanValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchView.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" isIconified=");
        return YK1.c(sb, this.P, "}");
    }

    @Override // defpackage.AbstractC8211w, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeValue(Boolean.valueOf(this.P));
    }
}
