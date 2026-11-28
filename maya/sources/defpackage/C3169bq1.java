package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: bq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3169bq1 implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ int a;

    public /* synthetic */ C3169bq1(int i) {
        this.a = i;
    }

    public static C3419cq1 a(Parcel parcel, ClassLoader classLoader) {
        InterfaceC4486h52 interfaceC4486h52;
        if (classLoader == null) {
            classLoader = C3169bq1.class.getClassLoader();
        }
        Object readValue = parcel.readValue(classLoader);
        int readInt = parcel.readInt();
        if (readInt == 0) {
            interfaceC4486h52 = UG.Y;
        } else if (readInt == 1) {
            interfaceC4486h52 = C7562tO2.d0;
        } else {
            if (readInt != 2) {
                throw new IllegalStateException(AbstractC5894mj.i("Unsupported MutableState policy ", readInt, " was restored"));
            }
            interfaceC4486h52 = C8356wZ2.a0;
        }
        return new C3419cq1(readValue, interfaceC4486h52);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                return a(parcel, classLoader);
            case 1:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbstractC8211w.O;
                }
                throw new IllegalStateException("superState must be null");
            case 2:
                return new C5073jR1(parcel, classLoader);
            default:
                return new C2340Wm2(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new C3419cq1[i];
            case 1:
                return new AbstractC8211w[i];
            case 2:
                return new C5073jR1[i];
            default:
                return new C2340Wm2[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return a(parcel, null);
            case 1:
                if (parcel.readParcelable(null) == null) {
                    return AbstractC8211w.O;
                }
                throw new IllegalStateException("superState must be null");
            case 2:
                return new C5073jR1(parcel, null);
            default:
                return new C2340Wm2(parcel, null);
        }
    }
}
