package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.AbstractC4939iu2;
import defpackage.C5190ju2;
import java.nio.charset.Charset;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x00ac. Please report as an issue. */
    public static IconCompat read(AbstractC4939iu2 abstractC4939iu2) {
        IconCompat iconCompat = new IconCompat();
        int i = iconCompat.a;
        if (abstractC4939iu2.e(1)) {
            i = ((C5190ju2) abstractC4939iu2).e.readInt();
        }
        iconCompat.a = i;
        byte[] bArr = iconCompat.c;
        if (abstractC4939iu2.e(2)) {
            Parcel parcel = ((C5190ju2) abstractC4939iu2).e;
            int readInt = parcel.readInt();
            if (readInt < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[readInt];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.c = bArr;
        iconCompat.d = abstractC4939iu2.f(iconCompat.d, 3);
        int i2 = iconCompat.e;
        if (abstractC4939iu2.e(4)) {
            i2 = ((C5190ju2) abstractC4939iu2).e.readInt();
        }
        iconCompat.e = i2;
        int i3 = iconCompat.f;
        if (abstractC4939iu2.e(5)) {
            i3 = ((C5190ju2) abstractC4939iu2).e.readInt();
        }
        iconCompat.f = i3;
        iconCompat.g = (ColorStateList) abstractC4939iu2.f(iconCompat.g, 6);
        String str = iconCompat.i;
        if (abstractC4939iu2.e(7)) {
            str = ((C5190ju2) abstractC4939iu2).e.readString();
        }
        iconCompat.i = str;
        String str2 = iconCompat.j;
        if (abstractC4939iu2.e(8)) {
            str2 = ((C5190ju2) abstractC4939iu2).e.readString();
        }
        iconCompat.j = str2;
        iconCompat.h = PorterDuff.Mode.valueOf(iconCompat.i);
        switch (iconCompat.a) {
            case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                Parcelable parcelable = iconCompat.d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.d;
                if (parcelable2 != null) {
                    iconCompat.b = parcelable2;
                } else {
                    byte[] bArr3 = iconCompat.c;
                    iconCompat.b = bArr3;
                    iconCompat.a = 3;
                    iconCompat.e = 0;
                    iconCompat.f = bArr3.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str3 = new String(iconCompat.c, Charset.forName("UTF-16"));
                iconCompat.b = str3;
                if (iconCompat.a == 2 && iconCompat.j == null) {
                    iconCompat.j = str3.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.b = iconCompat.c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, AbstractC4939iu2 abstractC4939iu2) {
        abstractC4939iu2.getClass();
        iconCompat.i = iconCompat.h.name();
        switch (iconCompat.a) {
            case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 1:
            case 5:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 2:
                iconCompat.c = ((String) iconCompat.b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.c = (byte[]) iconCompat.b;
                break;
            case 4:
            case 6:
                iconCompat.c = iconCompat.b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.a;
        if (-1 != i) {
            abstractC4939iu2.h(1);
            ((C5190ju2) abstractC4939iu2).e.writeInt(i);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            abstractC4939iu2.h(2);
            int length = bArr.length;
            Parcel parcel = ((C5190ju2) abstractC4939iu2).e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            abstractC4939iu2.h(3);
            ((C5190ju2) abstractC4939iu2).e.writeParcelable(parcelable, 0);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            abstractC4939iu2.h(4);
            ((C5190ju2) abstractC4939iu2).e.writeInt(i2);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            abstractC4939iu2.h(5);
            ((C5190ju2) abstractC4939iu2).e.writeInt(i3);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            abstractC4939iu2.h(6);
            ((C5190ju2) abstractC4939iu2).e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.i;
        if (str != null) {
            abstractC4939iu2.h(7);
            ((C5190ju2) abstractC4939iu2).e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            abstractC4939iu2.h(8);
            ((C5190ju2) abstractC4939iu2).e.writeString(str2);
        }
    }
}
