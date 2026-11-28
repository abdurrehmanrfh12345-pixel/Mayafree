package defpackage;

import android.media.AudioRecord;
import android.util.Range;
import android.util.Rational;
import java.util.ArrayList;
import java.util.Collections;

/* renamed from: jU2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5086jU2 {
    public static final boolean a(String str) {
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    public static int b(int i, int i2, int i3, int i4, int i5, Range range) {
        Rational rational = new Rational(i2, i3);
        int doubleValue = (int) (new Rational(i4, i5).doubleValue() * rational.doubleValue() * i);
        if (YZ2.a(3, "AudioConfigUtil")) {
            String.format("Base Bitrate(%dbps) * Channel Count Ratio(%d / %d) * Sample Rate Ratio(%d / %d) = %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(doubleValue));
        }
        if (!C1393Nk.f.equals(range)) {
            Integer num = (Integer) range.clamp(Integer.valueOf(doubleValue));
            doubleValue = num.intValue();
            if (YZ2.a(3, "AudioConfigUtil")) {
                String.format("\nClamped to range %s -> %dbps", range, num);
            }
        }
        return doubleValue;
    }

    public static int c(Range range, int i, int i2, int i3) {
        ArrayList arrayList = null;
        int i4 = 0;
        int i5 = i3;
        while (true) {
            if (!range.contains((Range) Integer.valueOf(i5))) {
                range.toString();
            } else if (i5 > 0 && i > 0) {
                if (AudioRecord.getMinBufferSize(i5, i == 1 ? 16 : 12, i2) > 0) {
                    return i5;
                }
            }
            if (arrayList == null) {
                arrayList = new ArrayList(C1289Mk.e);
                Collections.sort(arrayList, new C1697Qi(i3, 0));
            }
            if (i4 >= arrayList.size()) {
                return 44100;
            }
            i5 = ((Integer) arrayList.get(i4)).intValue();
            i4++;
        }
    }
}
