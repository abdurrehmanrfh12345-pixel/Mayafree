package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes.dex */
public abstract class XX2 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0031 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(String str) {
        switch (str.hashCode()) {
            case -1367590532:
                return !str.equals("carrom") ? "game" : "carrom";
            case -898031821:
                if (str.equals("snakes")) {
                    return "saanp-seedhi";
                }
                break;
            case 3333076:
                if (str.equals("ludo")) {
                    return "Ludo";
                }
                break;
            case 94627584:
                if (str.equals("chess")) {
                    return "chess";
                }
                break;
        }
    }

    public static String b(String str, String str2) {
        return AbstractC2628Zg2.l(FZ2.d(str), " (", a(str2), ")");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String c(String str, String str2, boolean z) {
        String str3;
        String d = FZ2.d(str2);
        String a = a(str);
        if (!z) {
            StringBuilder h = AbstractC8232w42.h(AbstractC1815Rl1.g("[SYSTEM EVENT - dost ke saath ", a(str), "]"), " ", d, " ne ", a);
            h.append(" ka invite mana kar diya ya wo time pe nahi aaye. Koi tool mat chalao.");
            return h.toString();
        }
        String g = AbstractC1815Rl1.g("[SYSTEM EVENT - dost ke saath ", a(str), "]");
        switch (str.hashCode()) {
            case -1367590532:
                if (str.equals("carrom")) {
                    str3 = "Boss safed goti se hain ya kaali, aur break kiska, ye board pe dikhega.";
                    break;
                }
                str3 = "Kaun kis taraf hai, ye board pe dikhega.";
                break;
            case -898031821:
                if (str.equals("snakes")) {
                    str3 = "Boss ki goti ka rang aur pehle kaun phenkega, ye board pe dikhega.";
                    break;
                }
                str3 = "Kaun kis taraf hai, ye board pe dikhega.";
                break;
            case 3333076:
                if (str.equals("ludo")) {
                    str3 = "Boss ka rang (laal, hara, peela ya neela) aur pehli baari kiski, ye board pe dikhega.";
                    break;
                }
                str3 = "Kaun kis taraf hai, ye board pe dikhega.";
                break;
            case 94627584:
                if (str.equals("chess")) {
                    str3 = "Boss safed hain ya kaale, ye board pe dikhega.";
                    break;
                }
                str3 = "Kaun kis taraf hai, ye board pe dikhega.";
                break;
            default:
                str3 = "Kaun kis taraf hai, ye board pe dikhega.";
                break;
        }
        return AbstractC5894mj.k(" ka invite accept kar liya, board khul raha hai. ", str3, " Koi tool mat chalao.", AbstractC8232w42.h(g, " ", d, " ne ", a));
    }

    public static void d(Parcel parcel, int i, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int j = j(parcel, i);
        parcel.writeByteArray(bArr);
        k(parcel, j);
    }

    public static void e(Parcel parcel, int i, Parcelable parcelable, int i2) {
        if (parcelable == null) {
            return;
        }
        int j = j(parcel, i);
        parcelable.writeToParcel(parcel, i2);
        k(parcel, j);
    }

    public static void f(Parcel parcel, int i, String str) {
        if (str == null) {
            return;
        }
        int j = j(parcel, i);
        parcel.writeString(str);
        k(parcel, j);
    }

    public static void g(Parcel parcel, int i, String[] strArr) {
        if (strArr == null) {
            return;
        }
        int j = j(parcel, i);
        parcel.writeStringArray(strArr);
        k(parcel, j);
    }

    public static void h(Parcel parcel, int i, Parcelable[] parcelableArr, int i2) {
        if (parcelableArr == null) {
            return;
        }
        int j = j(parcel, i);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i2);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        k(parcel, j);
    }

    public static void i(Parcel parcel, int i, List list) {
        if (list == null) {
            return;
        }
        int j = j(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            Parcelable parcelable = (Parcelable) list.get(i2);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        k(parcel, j);
    }

    public static int j(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void k(Parcel parcel, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(dataPosition - i);
        parcel.setDataPosition(dataPosition);
    }

    public static void l(Parcel parcel, int i, int i2) {
        parcel.writeInt(i | (i2 << 16));
    }
}
