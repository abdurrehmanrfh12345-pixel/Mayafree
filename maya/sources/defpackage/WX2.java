package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class WX2 {
    public static byte[] a(Parcel parcel, int i) {
        int m = m(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (m == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + m);
        return createByteArray;
    }

    public static Parcelable b(Parcel parcel, int i, Parcelable.Creator creator) {
        int m = m(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (m == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + m);
        return parcelable;
    }

    public static String c(Parcel parcel, int i) {
        int m = m(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (m == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + m);
        return readString;
    }

    public static String[] d(Parcel parcel, int i) {
        int m = m(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (m == 0) {
            return null;
        }
        String[] createStringArray = parcel.createStringArray();
        parcel.setDataPosition(dataPosition + m);
        return createStringArray;
    }

    public static Object[] e(Parcel parcel, int i, Parcelable.Creator creator) {
        int m = m(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (m == 0) {
            return null;
        }
        Object[] createTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + m);
        return createTypedArray;
    }

    public static ArrayList f(Parcel parcel, int i, Parcelable.Creator creator) {
        int m = m(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (m == 0) {
            return null;
        }
        ArrayList createTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(dataPosition + m);
        return createTypedArrayList;
    }

    public static void g(Parcel parcel, int i) {
        if (parcel.dataPosition() != i) {
            throw new TL(AbstractC4244g8.j("Overread allowed size end=", i), parcel);
        }
    }

    public static final boolean h(float[] fArr, float[] fArr2) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        float f10 = fArr[9];
        float f11 = fArr[10];
        float f12 = fArr[11];
        float f13 = fArr[12];
        float f14 = fArr[13];
        float f15 = fArr[14];
        float f16 = fArr[15];
        float f17 = (f * f6) - (f2 * f5);
        float f18 = (f * f7) - (f3 * f5);
        float f19 = (f * f8) - (f4 * f5);
        float f20 = (f2 * f7) - (f3 * f6);
        float f21 = (f2 * f8) - (f4 * f6);
        float f22 = (f3 * f8) - (f4 * f7);
        float f23 = (f9 * f14) - (f10 * f13);
        float f24 = (f9 * f15) - (f11 * f13);
        float f25 = (f9 * f16) - (f12 * f13);
        float f26 = (f10 * f15) - (f11 * f14);
        float f27 = (f10 * f16) - (f12 * f14);
        float f28 = (f11 * f16) - (f12 * f15);
        float f29 = (f22 * f23) + (((f20 * f25) + ((f19 * f26) + ((f17 * f28) - (f18 * f27)))) - (f21 * f24));
        if (f29 == 0.0f) {
            return false;
        }
        float f30 = 1.0f / f29;
        fArr2[0] = AbstractC4244g8.q(f8, f26, (f6 * f28) - (f7 * f27), f30);
        fArr2[1] = (((f3 * f27) + ((-f2) * f28)) - (f4 * f26)) * f30;
        fArr2[2] = AbstractC4244g8.q(f16, f20, (f14 * f22) - (f15 * f21), f30);
        fArr2[3] = (((f11 * f21) + ((-f10) * f22)) - (f12 * f20)) * f30;
        float f31 = -f5;
        fArr2[4] = (((f7 * f25) + (f31 * f28)) - (f8 * f24)) * f30;
        fArr2[5] = AbstractC4244g8.q(f4, f24, (f * f28) - (f3 * f25), f30);
        float f32 = -f13;
        fArr2[6] = (((f15 * f19) + (f32 * f22)) - (f16 * f18)) * f30;
        fArr2[7] = AbstractC4244g8.q(f12, f18, (f9 * f22) - (f11 * f19), f30);
        fArr2[8] = AbstractC4244g8.q(f8, f23, (f5 * f27) - (f6 * f25), f30);
        fArr2[9] = (((f25 * f2) + ((-f) * f27)) - (f4 * f23)) * f30;
        fArr2[10] = AbstractC4244g8.q(f16, f17, (f13 * f21) - (f14 * f19), f30);
        fArr2[11] = (((f19 * f10) + ((-f9) * f21)) - (f12 * f17)) * f30;
        fArr2[12] = (((f6 * f24) + (f31 * f26)) - (f7 * f23)) * f30;
        fArr2[13] = AbstractC4244g8.q(f3, f23, (f * f26) - (f2 * f24), f30);
        fArr2[14] = (((f14 * f18) + (f32 * f20)) - (f15 * f17)) * f30;
        fArr2[15] = AbstractC4244g8.q(f11, f17, (f9 * f20) - (f10 * f18), f30);
        return true;
    }

    public static boolean i(Parcel parcel, int i) {
        p(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static double j(Parcel parcel, int i) {
        p(parcel, i, 8);
        return parcel.readDouble();
    }

    public static int k(Parcel parcel, int i) {
        p(parcel, i, 4);
        return parcel.readInt();
    }

    public static long l(Parcel parcel, int i) {
        p(parcel, i, 8);
        return parcel.readLong();
    }

    public static int m(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    public static void n(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + m(parcel, i));
    }

    public static int o(Parcel parcel) {
        int readInt = parcel.readInt();
        int m = m(parcel, readInt);
        char c = (char) readInt;
        int dataPosition = parcel.dataPosition();
        if (c != 20293) {
            throw new TL("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(readInt))), parcel);
        }
        int i = m + dataPosition;
        if (i < dataPosition || i > parcel.dataSize()) {
            throw new TL(AbstractC3637di0.k(dataPosition, i, "Size read is invalid start=", " end="), parcel);
        }
        return i;
    }

    public static void p(Parcel parcel, int i, int i2) {
        int m = m(parcel, i);
        if (m == i2) {
            return;
        }
        throw new TL(AbstractC6454oy.g(AbstractC5894mj.p(i2, m, "Expected size ", " got ", " (0x"), Integer.toHexString(m), ")"), parcel);
    }
}
