package defpackage;

import android.os.Parcel;

/* renamed from: yH2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC8784yH2 extends AbstractBinderC6785qH2 implements HH2 {
    @Override // defpackage.AbstractBinderC6785qH2
    public final boolean f(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 3:
                AbstractC8534xH2.b(parcel);
                break;
            case 4:
                AbstractC8534xH2.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                AbstractC8534xH2.b(parcel);
                break;
            case 7:
                AbstractC8534xH2.b(parcel);
                break;
            case 8:
                SH2 sh2 = (SH2) AbstractC8534xH2.a(parcel, SH2.CREATOR);
                AbstractC8534xH2.b(parcel);
                DH2 dh2 = (DH2) this;
                dh2.c.post(new RunnableC2622Zf0((Object) dh2, (Object) sh2, false, 19));
                break;
            case 9:
                AbstractC8534xH2.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
